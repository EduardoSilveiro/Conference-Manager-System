// API Types
export interface LoginRequest {
  username: string;
  password: string;
}

export interface RegisterRequest {
  username: string;
  password: string;
  email: string;
  roles: string[];
}

export interface AuthResponse {
  token: string;
  type: string;
  username: string;
  email: string;
  roles: string[];
  capabilities: string[];
}

export interface Conference {
  id: number;
  name: string;
  description?: string;
  startDate: string;
  endDate: string;
  location?: string;
  website?: string;
  organizerUsername?: string;
  hasLogo: boolean;
  logoImageType?: string;
  status: string;
  createdAt: string;
  updatedAt?: string;
}

export interface ConferenceRequest {
  name: string;
  description?: string;
  startDate: string;
  endDate: string;
  location?: string;
  website?: string;
  status: string;
}

export interface Submission {
  id: number;
  conferenceId: number;
  conferenceName?: string;
  title: string;
  abstract?: string;
  authorUsername: string;
  authors: string[];
  hasPaperFile: boolean;
  paperFileType?: string;
  paperFileName?: string;
  status: string;
  reviewerComments?: string;
  createdAt: string;
  updatedAt?: string;
}

export interface SubmissionRequest {
  conferenceId: number;
  title: string;
  abstract?: string;
  authors: string[];
}

export interface ReviewRequest {
  status: string;
  comments?: string;
}
