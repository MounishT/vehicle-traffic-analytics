import client from './client';
import { AuthResponse, LoginRequest, RegisterRequest, RefreshTokenRequest, ForgotPasswordRequest, ResetPasswordRequest, ChangePasswordRequest, User } from '@/types/auth.types';

export const authApi = {
  login: (data: LoginRequest) =>
    client.post<AuthResponse>('/auth/login', data).then((res) => res.data),

  register: (data: RegisterRequest) =>
    client.post<AuthResponse>('/auth/register', data).then((res) => res.data),

  refreshToken: (data: RefreshTokenRequest) =>
    client.post<AuthResponse>('/auth/refresh', data).then((res) => res.data),

  logout: (refreshToken?: string) =>
    client.post('/auth/logout', { refreshToken }).then((res) => res.data),

  forgotPassword: (data: ForgotPasswordRequest) =>
    client.post('/auth/forgot-password', data).then((res) => res.data),

  resetPassword: (data: ResetPasswordRequest) =>
    client.post('/auth/reset-password', data).then((res) => res.data),

  changePassword: (data: ChangePasswordRequest) =>
    client.post('/auth/change-password', data).then((res) => res.data),

  getMe: () =>
    client.get<User>('/auth/me').then((res) => res.data),

  validateResetToken: (token: string) =>
    client.get(`/auth/validate-reset-token?token=${token}`).then((res) => res.data),

  updateProfile: (data: Partial<User>) =>
    client.put<User>('/auth/profile', data).then((res) => res.data),
};
