import axios from 'axios'

// Instancia base de Axios
const axiosClient = axios.create({
  baseURL: import.meta.env.VITE_API_URL || '/api',
  headers: {
    'Content-Type': 'application/json',
    'Accept': 'application/json'
  },
  timeout: 10000
})

// Interceptor para estandarizar el manejo de respuestas y errores
axiosClient.interceptors.response.use(
  (response) => response,
  (error) => {
    let message = 'Error de conexión con el servidor'

    if (error.response) {
      const status = error.response.status
      const data = error.response.data

      if (typeof data === 'string') {
        message = data
      } else if (data?.message) {
        message = data.message
      } else if (status === 404) {
        message = 'El registro solicitado no fue encontrado (404)'
      } else if (status === 409) {
        message = 'Conflicto: Ya existe un afiliado con este documento o correo (409)'
      } else if (status === 400) {
        message = 'Datos inválidos. Por favor revisa la información ingresada (400)'
      } else if (status === 500) {
        message = 'Error interno en el servidor backend (500)'
      }
    } else if (error.request) {
      message = 'No fue posible conectar con el backend (http://localhost:8080). Asegúrate de que esté iniciado.'
    }

    return Promise.reject(new Error(message))
  }
)

export default axiosClient
