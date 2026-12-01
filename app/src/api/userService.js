import axiosClient from './axiosClient'

export const userService = {
  // Listar todos los usuarios
  async getAll() {
    const response = await axiosClient.get('/users')
    return response.data
  },

  // Obtener usuario por documento
  async getByDocument(documentNumber) {
    const response = await axiosClient.get(`/users/${documentNumber}`)
    return response.data
  },

  // Crear nuevo usuario
  async create(userData) {
    const response = await axiosClient.post('/users', userData)
    return response.data
  },

  // Actualizar usuario existente
  async update(documentNumber, userData) {
    const response = await axiosClient.put(`/users/${documentNumber}`, userData)
    return response.data
  },

  // Eliminar usuario
  async delete(documentNumber) {
    const response = await axiosClient.delete(`/users/${documentNumber}`)
    return response.data
  }
}
