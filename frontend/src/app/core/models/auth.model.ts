export interface LoginRequest {
  username: string;
  password: string;
}

export interface LoginResponse {
  traceId: string;
  code: string;
  message: string;
  data: {
    token: string;
    tipo: string;
    username: string;
    rol: string;
  };
}

export interface ApiResponse<T> {
  traceId: string;
  code: string;
  message: string;
  data: T;
}

