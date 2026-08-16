import client from './client';

export const categoryApi = {
  getCategories: async () => {
    const response = await client.get('/api/v1/post-categories');
    return response.data;
  },

  getCategoryById: async (id) => {
    const response = await client.get(`/api/v1/post-categories/${id}`);
    return response.data;
  },

  createCategory: async (name) => {
    const response = await client.post('/api/v1/post-categories', { name });
    return response.data;
  },

  updateCategory: async (id, name) => {
    const response = await client.patch(`/api/v1/post-categories/${id}`, { name });
    return response.data;
  },

  deleteCategory: async (id) => {
    const response = await client.delete(`/api/v1/post-categories/${id}`);
    return response.data;
  },
};
