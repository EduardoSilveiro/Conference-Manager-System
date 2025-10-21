import axios from 'axios';
import type { Conference, ConferenceRequest, Submission, SubmissionRequest, ReviewRequest } from '../types/api';

const API_URL = '/api';

export const conferenceApi = {
  // Conferences
  getAllConferences: async (): Promise<Conference[]> => {
    const response = await axios.get<Conference[]>(`${API_URL}/conferences`);
    return response.data;
  },

  getConferenceById: async (id: number): Promise<Conference> => {
    const response = await axios.get<Conference>(`${API_URL}/conferences/${id}`);
    return response.data;
  },

  getConferencesByStatus: async (status: string): Promise<Conference[]> => {
    const response = await axios.get<Conference[]>(`${API_URL}/conferences/status/${status}`);
    return response.data;
  },

  getMyConferences: async (): Promise<Conference[]> => {
    const response = await axios.get<Conference[]>(`${API_URL}/conferences/my`);
    return response.data;
  },

  createConference: async (data: ConferenceRequest): Promise<Conference> => {
    const response = await axios.post<Conference>(`${API_URL}/conferences`, data);
    return response.data;
  },

  updateConference: async (id: number, data: ConferenceRequest): Promise<Conference> => {
    const response = await axios.put<Conference>(`${API_URL}/conferences/${id}`, data);
    return response.data;
  },

  uploadLogo: async (id: number, file: File): Promise<Conference> => {
    const formData = new FormData();
    formData.append('file', file);
    const response = await axios.post<Conference>(`${API_URL}/conferences/${id}/logo`, formData, {
      headers: {
        'Content-Type': 'multipart/form-data',
      },
    });
    return response.data;
  },

  getLogoUrl: (id: number): string => {
    return `${API_URL}/conferences/${id}/logo`;
  },

  deleteConference: async (id: number): Promise<void> => {
    await axios.delete(`${API_URL}/conferences/${id}`);
  },

  // Submissions
  getAllSubmissions: async (): Promise<Submission[]> => {
    const response = await axios.get<Submission[]>(`${API_URL}/submissions`);
    return response.data;
  },

  getSubmissionById: async (id: number): Promise<Submission> => {
    const response = await axios.get<Submission>(`${API_URL}/submissions/${id}`);
    return response.data;
  },

  getSubmissionsByConference: async (conferenceId: number): Promise<Submission[]> => {
    const response = await axios.get<Submission[]>(`${API_URL}/submissions/conference/${conferenceId}`);
    return response.data;
  },

  getMySubmissions: async (): Promise<Submission[]> => {
    const response = await axios.get<Submission[]>(`${API_URL}/submissions/my`);
    return response.data;
  },

  createSubmission: async (data: SubmissionRequest): Promise<Submission> => {
    const response = await axios.post<Submission>(`${API_URL}/submissions`, data);
    return response.data;
  },

  updateSubmission: async (id: number, data: SubmissionRequest): Promise<Submission> => {
    const response = await axios.put<Submission>(`${API_URL}/submissions/${id}`, data);
    return response.data;
  },

  uploadPaper: async (id: number, file: File): Promise<Submission> => {
    const formData = new FormData();
    formData.append('file', file);
    const response = await axios.post<Submission>(`${API_URL}/submissions/${id}/paper`, formData, {
      headers: {
        'Content-Type': 'multipart/form-data',
      },
    });
    return response.data;
  },

  downloadPaper: async (id: number): Promise<Blob> => {
    const response = await axios.get(`${API_URL}/submissions/${id}/paper`, {
      responseType: 'blob',
    });
    return response.data;
  },

  reviewSubmission: async (id: number, review: ReviewRequest): Promise<Submission> => {
    const response = await axios.post<Submission>(`${API_URL}/submissions/${id}/review`, review);
    return response.data;
  },

  deleteSubmission: async (id: number): Promise<void> => {
    await axios.delete(`${API_URL}/submissions/${id}`);
  },
};
