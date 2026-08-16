import axios from 'axios';

const client = axios.create({
  baseURL: '',
  withCredentials: true,
  headers: {
    'Content-Type': 'application/json',
  },
});

// 응답 에러 공통 처리
client.interceptors.response.use(
  (response) => response,
  (error) => {
    // 백엔드 에러 메시지 추출
    const message =
      error.response?.data?.message ||
      error.response?.data?.error ||
      error.message ||
      '오류가 발생했습니다.';
    return Promise.reject(new Error(message));
  }
);

export default client;
