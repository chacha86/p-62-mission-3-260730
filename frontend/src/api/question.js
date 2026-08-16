import client from './client';

export const questionApi = {
  getQuestions: async (page = 0, size = 10, sort = 'createdDate,desc') => {
    const response = await client.get('/api/v1/questions', {
      params: { page, size, sort },
    });
    return response.data;
  },

  getQuestion: async (id) => {
    const response = await client.get(`/api/v1/questions/${id}`);
    return response.data;
  },

  createQuestion: async ({ title, content, category }) => {
    const response = await client.post('/api/v1/questions', {
      title,
      content,
      category,
    });
    return response.data;
  },

  updateQuestion: async (id, { title, content, category }) => {
    const response = await client.patch(`/api/v1/questions/${id}`, {
      title,
      content,
      category,
    });
    return response.data;
  },

  deleteQuestion: async (id) => {
    const response = await client.delete(`/api/v1/questions/${id}`);
    return response.data;
  },

  increaseViewCount: async (id) => {
    const response = await client.patch(`/api/v1/questions/${id}/view`);
    return response.data;
  },

  voteQuestion: async (id) => {
    const response = await client.post(`/api/v1/questions/${id}/vote`);
    return response.data;
  },

  getVoteCount: async (id) => {
    const response = await client.get(`/api/v1/questions/${id}/vote`);
    return response.data;
  },

  deleteVote: async (id) => {
    const response = await client.delete(`/api/v1/questions/${id}/vote`);
    return response.data;
  },
};
