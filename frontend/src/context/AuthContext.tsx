import React, { createContext, useState, useCallback, useEffect, type ReactNode } from 'react';
import { AuthResponse, LoginRequest, RegisterRequest, User } from '@/types/auth.types';

const DEMO_USER: User = {
  id: 1,
  username: 'admin',
  email: 'admin@vta.com',
  firstName: 'System',
  lastName: 'Admin',
  phone: '+1-555-0100',
  avatarUrl: undefined,
  isActive: true,
  isAccountLocked: false,
  lastLoginAt: new Date().toISOString(),
  createdAt: '2024-01-01T00:00:00.000Z',
  roles: ['ADMIN', 'SUPERVISOR', 'TRAFFIC_OFFICER', 'VIEWER'],
  permissions: ['READ', 'CREATE', 'UPDATE', 'DELETE', 'EXPORT', 'MANAGE_USERS', 'MANAGE_CAMERAS', 'MANAGE_REPORTS', 'MANAGE_SETTINGS'],
};

interface AuthContextType {
  user: User | null;
  isAuthenticated: boolean;
  isLoading: boolean;
  login: (data: LoginRequest) => Promise<AuthResponse>;
  register: (data: RegisterRequest) => Promise<AuthResponse>;
  logout: () => Promise<void>;
  updateUser: (user: User) => void;
  hasPermission: (permission: string) => boolean;
  hasRole: (role: string) => boolean;
  updateProfile: (data: Partial<User>) => Promise<void>;
}

export const AuthContext = createContext<AuthContextType>({
  user: null,
  isAuthenticated: false,
  isLoading: true,
  login: async () => ({} as AuthResponse),
  register: async () => ({} as AuthResponse),
  logout: async () => {},
  updateUser: () => {},
  hasPermission: () => false,
  hasRole: () => false,
  updateProfile: async () => {},
});

export function AuthProvider({ children }: { children: ReactNode }) {
  const [user, setUser] = useState<User | null>(null);
  const [isLoading, setIsLoading] = useState(true);

  useEffect(() => {
    const stored = localStorage.getItem('user');
    if (stored) {
      try {
        setUser(JSON.parse(stored));
      } catch {
        setUser(DEMO_USER);
      }
    } else {
      setUser(DEMO_USER);
    }
    setIsLoading(false);
  }, []);

  const login = useCallback(async (data: LoginRequest) => {
    const response: AuthResponse = {
      id: DEMO_USER.id,
      username: DEMO_USER.username,
      email: DEMO_USER.email,
      firstName: DEMO_USER.firstName,
      lastName: DEMO_USER.lastName,
      accessToken: 'demo-token',
      refreshToken: 'demo-refresh-token',
      tokenType: 'Bearer',
      expiresIn: 86400000,
      roles: DEMO_USER.roles,
      permissions: DEMO_USER.permissions,
    };
    localStorage.setItem('accessToken', response.accessToken);
    localStorage.setItem('refreshToken', response.refreshToken);
    localStorage.setItem('user', JSON.stringify(DEMO_USER));
    setUser(DEMO_USER);
    return response;
  }, []);

  const register = useCallback(async (data: RegisterRequest) => {
    const response: AuthResponse = {
      id: 2,
      username: data.username,
      email: data.email,
      firstName: data.firstName || '',
      lastName: data.lastName || '',
      accessToken: 'demo-token',
      refreshToken: 'demo-refresh-token',
      tokenType: 'Bearer',
      expiresIn: 86400000,
      roles: ['VIEWER'],
      permissions: ['READ'],
    };
    localStorage.setItem('accessToken', response.accessToken);
    localStorage.setItem('refreshToken', response.refreshToken);
    return response;
  }, []);

  const logout = useCallback(async () => {
    localStorage.removeItem('accessToken');
    localStorage.removeItem('refreshToken');
    localStorage.removeItem('user');
    setUser(null);
  }, []);

  const updateUser = useCallback((updatedUser: User) => {
    setUser(updatedUser);
  }, []);

  const hasPermission = useCallback((permission: string) => {
    return user?.permissions.includes(permission) ?? false;
  }, [user]);

  const hasRole = useCallback((role: string) => {
    return user?.roles.includes(role) ?? false;
  }, [user]);

  const updateProfile = useCallback(async (data: Partial<User>) => {
    if (!user) return;
    setUser(prev => prev ? { ...prev, ...data } : null);
  }, [user]);

  return (
    <AuthContext.Provider
      value={{
        user,
        isAuthenticated: !!user,
        isLoading,
        login,
        register,
        logout,
        updateUser,
        hasPermission,
        hasRole,
        updateProfile,
      }}
    >
      {children}
    </AuthContext.Provider>
  );
}
