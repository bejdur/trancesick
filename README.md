
# Caso TranceSick

## Contexto del proyecto

TranceSick es una tienda dedicada a la comercialización de
artículos musicales en formatos físicos, como CD, vinilos
y casetes.

El proyecto consiste en una aplicación de escritorio que
permite gestionar los artículos musicales y sus proveedores,
facilitando el registro, búsqueda, actualización y eliminación
de información mediante una base de datos.

## Funcionalidades

- Registro de artículos musicales y proveedores.
- Búsqueda por código, RUT o razón social del proveedor.
- Edición y eliminación de artículos.
- Cálculo automático del precio según el tipo de artículo.
- Validación de los datos ingresados.
- Persistencia de datos mediante MySQL.

## Variantes asignadas

- R2: Límite máximo de 10 artículos por proveedor.
- I2: Diferenciación visual de las filas según el estado
  del artículo.

## Arquitectura del proyecto

- Model: clases y lógica del negocio.
- Controller: comunicación entre la interfaz y el Repository.
- Repository: operaciones y validaciones del negocio.
- DAO: operaciones SQL y persistencia de datos.
- Connection: configuración de la conexión a MySQL.

## Modelo Entidad-Relación (MER)

![MER](dbscript/MER.PNG)
