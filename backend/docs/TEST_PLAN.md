# Plan de Pruebas — Sistema de Gestión de Membresías de Gimnasio

## Objetivos de las Pruebas

En mi proyecto hice un sistema para administrar las membresías de un gimnasio. El objetivo de las pruebas es comprobar que lo que programé sí funciona como lo pensé, y encontrar los errores antes de entregar el trabajo. Así me aseguro de que la recepcionista pueda inscribir afiliados, consultarlos, cambiarlos o darlos de baja sin problemas.

## Tipos de Pruebas

Según lo que he visto en clase, hice estas pruebas mezclando pruebas manuales (con Postman) y pruebas automatizadas (con código).

### Pruebas Funcionales

Estas son para comprobar que el sistema hace lo que debe hacer, o sea que cumple con lo que puse en las historias de usuario.

- Probé que se puede inscribir un afiliado con su documento, nombre, correo, edad y su plan de membresía.
- Probé que se puede buscar un afiliado por su número de documento, actualizar sus datos, cambiarle la membresía y eliminarlo.
- También probé las reglas del negocio: no pueden existir dos afiliados con el mismo documento o el mismo correo, el correo debe tener un formato correcto y el afiliado siempre debe tener un plan. Los planes son cuatro y el sistema los trae guardados desde el principio: día, quincena, mensualidad y año, cada uno con su precio.

### Pruebas Unitarias

Hice pruebas unitarias a los métodos CRUD que desarrollé.

- Estas pruebas prueban cada método por separado (crear, buscar, actualizar y eliminar), usando datos falsos con una librería que se llama Mockito. Así pude probar sin necesidad de que la base de datos estuviera corriendo.
- También probé que las consultas sobre los planes de membresía funcionan bien usando una base de datos en memoria que se llama H2.

### Pruebas de Volumen

Estas son para ver cómo se comporta el sistema cuando hay muchos datos a la vez.

- Metí 1.000 usuarios uno después del otro para ver que el sistema no se traba y no pierde datos.
- También hice listados con 10.000 usuarios y 1.000 planes para comprobar que entrega todos los registros completos.

### Pruebas de Usabilidad

Mi sistema funciona como una API, entonces la recepcionista lo usa desde Postman. Por eso la usabilidad la probé así:

- Revisé que las rutas del sistema sean fáciles de entender (habla de "usuarios" y de "planes").
- Los mensajes de error deben ser claros y fáciles de entender, y las respuestas deben traer siempre la información completa.
- También hice una guía en un documento para que la gente que quiera probar mi sistema sepa paso a paso qué hacer.

## Criterios de Aceptación

- Considero que las pruebas son exitosas si el sistema cumple con lo que dije en las historias de usuario.
- Si encuentro un error, lo anoto, lo arreglo y lo vuelvo a probar antes de entregar. Por ejemplo, encontré un error que al actualizar un afiliado mostraba la membresía vacía; lo corregí y quedó guardada con una prueba que evita que vuelva a pasar.
- El sistema también debe responder bien cuando hay muchos datos, y si algo se demora o falla hay que arreglarlo.

## Conclusión

En resumen, el plan de pruebas que elaboré para mi sistema de gestión de membresías de gimnasio es una parte fundamental para garantizar la calidad del software, porque me permitió revisar tanto lo funcional (lo que el sistema debe hacer) como lo que debe soportar cuando hay muchos datos.

A lo largo de este proceso me enfoqué en encontrar los errores temprano, antes de entregar el sistema. Eso me sirvió de verdad, porque a mitad del proyecto las mismas pruebas me ayudaron a descubrir un defecto que al actualizar un afiliado mostraba su membresía vacía; lo corregí y quedó cubierto con una prueba para que no vuelva a pasar. La combinación de pruebas manuales (con Postman y MySQL) y automatizadas (con Mockito y H2) me permitió comprobar de forma más completa tanto lo que hace el sistema como cómo responde cuando falla algo.

Con la guía de pruebas que escribí, cualquier persona puede volver a realizar el proceso paso a paso y comprobar por sí misma que el sistema funciona. Concluyo entonces que el sistema cumple con lo que se pidió en las historias de usuario, que los problemas encontrados quedaron corregidos y que el software está listo para que la recepcionista lo use en su día a día.
