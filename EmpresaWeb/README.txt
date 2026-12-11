UD05.1 - Aplicacion Web de Nominas con Spring Boot MVC y servicios REST 
 
ESTADO DEL DESARROLLO 
- Aplicacion migrada a Spring Boot 4.2.0 con patron MVC y vistas Thymeleaf. 
- Servicios REST con JSON en /api/empleados: listar con filtros, consultar empleado, consultar salario y modificar empleado. 
- Errores de negocio convertidos a 404 si no existe y 400 si los datos no son validos. Fallos de SQL devuelven 500. 
- Verificado con Postman con 16 pruebas: casos correctos, limites, 400 y 404. 
- Limitacion conocida: una categoria decimal como 2.5 se trunca a 2 en lugar de rechazarse. Se corregira en UD05.2. 
 
DECISIONES DE DISENO 
- Spring Boot 4.2.0 con Thymeleaf en lugar de JSP, porque JSP necesita empaquetado war y configuracion extra. 
- Se mantiene JDBC con DAO y DataSource inyectado, sin JPA, para no reescribir la capa de datos. 
- Capa de servicio EmpleadoService compartida por los controladores MVC y el controlador REST, para tener la logica en un solo sitio. 
- Gestion de errores separada: GestorErrores para las paginas y ApiErrorHandler para la API, ambos a partir de NegocioException. 
- DTO como records de Java en la API, para no exponer directamente el modelo. 
