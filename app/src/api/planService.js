import axiosClient from './axiosClient'

export const planService = {
  // Listar los 4 planes de membresía
  async getAll() {
    const response = await axiosClient.get('/plans')
    return response.data
  },

  // Obtener plan por ID
  async getById(id) {
    const response = await axiosClient.get(`/plans/${id}`)
    return response.data
  }
}
