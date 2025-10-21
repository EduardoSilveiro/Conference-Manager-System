import { configureStore } from '@reduxjs/toolkit';
import authReducer from './slices/authSlice';
import conferenceReducer from './slices/conferenceSlice';

export const store = configureStore({
  reducer: {
    auth: authReducer,
    conferences: conferenceReducer,
  },
});

export type RootState = ReturnType<typeof store.getState>;
export type AppDispatch = typeof store.dispatch;
