export interface User {
  userId: number;
  email: string;
  token: string;
}

export interface AuthResponse {
  token: string;
  email: string;
  userId: number;
}

export interface LoginRequest {
  email: string;
  password: string;
}

export interface RegisterRequest {
  email: string;
  password: string;
}
