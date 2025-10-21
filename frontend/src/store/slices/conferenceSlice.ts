import { createSlice, createAsyncThunk, PayloadAction } from '@reduxjs/toolkit';
import type { Conference, ConferenceRequest } from '../../types/api';
import { conferenceApi } from '../../services/conferenceService';

interface ConferenceState {
  conferences: Conference[];
  selectedConference: Conference | null;
  myConferences: Conference[];
  loading: boolean;
  error: string | null;
}

const initialState: ConferenceState = {
  conferences: [],
  selectedConference: null,
  myConferences: [],
  loading: false,
  error: null,
};

export const fetchConferences = createAsyncThunk(
  'conferences/fetchAll',
  async (_, { rejectWithValue }) => {
    try {
      const response = await conferenceApi.getAllConferences();
      return response;
    } catch (error: any) {
      return rejectWithValue(error.response?.data?.message || 'Failed to fetch conferences');
    }
  }
);

export const fetchConferenceById = createAsyncThunk(
  'conferences/fetchById',
  async (id: number, { rejectWithValue }) => {
    try {
      const response = await conferenceApi.getConferenceById(id);
      return response;
    } catch (error: any) {
      return rejectWithValue(error.response?.data?.message || 'Failed to fetch conference');
    }
  }
);

export const fetchMyConferences = createAsyncThunk(
  'conferences/fetchMy',
  async (_, { rejectWithValue }) => {
    try {
      const response = await conferenceApi.getMyConferences();
      return response;
    } catch (error: any) {
      return rejectWithValue(error.response?.data?.message || 'Failed to fetch conferences');
    }
  }
);

export const createConference = createAsyncThunk(
  'conferences/create',
  async (data: ConferenceRequest, { rejectWithValue }) => {
    try {
      const response = await conferenceApi.createConference(data);
      return response;
    } catch (error: any) {
      return rejectWithValue(error.response?.data?.message || 'Failed to create conference');
    }
  }
);

export const updateConference = createAsyncThunk(
  'conferences/update',
  async ({ id, data }: { id: number; data: ConferenceRequest }, { rejectWithValue }) => {
    try {
      const response = await conferenceApi.updateConference(id, data);
      return response;
    } catch (error: any) {
      return rejectWithValue(error.response?.data?.message || 'Failed to update conference');
    }
  }
);

export const deleteConference = createAsyncThunk(
  'conferences/delete',
  async (id: number, { rejectWithValue }) => {
    try {
      await conferenceApi.deleteConference(id);
      return id;
    } catch (error: any) {
      return rejectWithValue(error.response?.data?.message || 'Failed to delete conference');
    }
  }
);

const conferenceSlice = createSlice({
  name: 'conferences',
  initialState,
  reducers: {
    clearError: (state) => {
      state.error = null;
    },
    selectConference: (state, action: PayloadAction<Conference | null>) => {
      state.selectedConference = action.payload;
    },
  },
  extraReducers: (builder) => {
    builder
      // Fetch all
      .addCase(fetchConferences.pending, (state) => {
        state.loading = true;
      })
      .addCase(fetchConferences.fulfilled, (state, action: PayloadAction<Conference[]>) => {
        state.loading = false;
        state.conferences = action.payload;
      })
      .addCase(fetchConferences.rejected, (state, action) => {
        state.loading = false;
        state.error = action.payload as string;
      })
      // Fetch by ID
      .addCase(fetchConferenceById.fulfilled, (state, action: PayloadAction<Conference>) => {
        state.selectedConference = action.payload;
      })
      // Fetch my conferences
      .addCase(fetchMyConferences.fulfilled, (state, action: PayloadAction<Conference[]>) => {
        state.myConferences = action.payload;
      })
      // Create
      .addCase(createConference.fulfilled, (state, action: PayloadAction<Conference>) => {
        state.conferences.push(action.payload);
        state.myConferences.push(action.payload);
      })
      // Update
      .addCase(updateConference.fulfilled, (state, action: PayloadAction<Conference>) => {
        const index = state.conferences.findIndex(c => c.id === action.payload.id);
        if (index !== -1) {
          state.conferences[index] = action.payload;
        }
        const myIndex = state.myConferences.findIndex(c => c.id === action.payload.id);
        if (myIndex !== -1) {
          state.myConferences[myIndex] = action.payload;
        }
        if (state.selectedConference?.id === action.payload.id) {
          state.selectedConference = action.payload;
        }
      })
      // Delete
      .addCase(deleteConference.fulfilled, (state, action: PayloadAction<number>) => {
        state.conferences = state.conferences.filter(c => c.id !== action.payload);
        state.myConferences = state.myConferences.filter(c => c.id !== action.payload);
        if (state.selectedConference?.id === action.payload) {
          state.selectedConference = null;
        }
      });
  },
});

export const { clearError, selectConference } = conferenceSlice.actions;
export default conferenceSlice.reducer;
