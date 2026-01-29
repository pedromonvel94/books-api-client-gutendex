# Consumo de una API REST con Java (Spring Boot) + Ejercicios con Streams

Desafio con el cual se busca consumir una API RESTful pública utilizando Java y Spring Boot. El objetivo es obtener datos de la API REST, con la cual se puedan hacer ciertos ejercicios con streams().

En este caso se usara la API de Gutendex, la cual es una API pública que proporciona acceso a una gran colección de libros electrónicos gratuitos del Proyecto Gutenberg.

## API utilizada

### Gutendex API  
La cual es API pública que no requiere autenticación y permite buscar libros por título, autor y filtrar por idioma.

Repositorio de la API (referencia):  
https://github.com/garethbjohnson/gutendex

Link a la pagina de la API con toda la documentacion:
https://gutendex.com/

## Objetivo del desafío

- Consumir una API REST pública usando Java y Spring Boot.
- Convertir los datos obtenidos a objetos de nuestra aplicacion.
- Mostrar resultados de forma organizada para poder trabajar la información con streams().

## Funcionalidades y ejercicios

### 1. Consumo de la API
- Realizar peticiones HTTP a la API de Gutendex desde Spring Boot.
- Recibir la respuesta en formato JSON y validarla.

### 2. Tratamiento de datos
- Convertir los datos a objetos de nuestra aplicacion.
- Mapear propiedades relevantes de cada libro (título, autor, descargas, idioma, etc.).

### 3. Mostrar busquedas por nombre con un límite máximo de resultados
- Limitar la cantidad de objetos que se vayan a imprimir a un numero maximo.
- Mostrar la lista de libros de forma clara y ordenada.

### 4. Top 10 de libros más descargados de toda la API
- Crear un top 10 de los libros mas descargados mostrando solo los titulos de esos.
- Ordenar por descargas de mayor a menor.

### 5. Permitir las búsquedas en español
- Permitir buscar por nombres en español.
- Filtrar por idioma usando el parámetro `languages=es`.

### 6. Estadísticas del libro buscado
Usar estadisticas como:
- La media de descargas
- El numero mayor de descargas
- El numero de registros
- El libro con menos descargas  
  Todo basado en el resultado de la búsqueda realizada.

## Ejemplos de búsqueda

Búsqueda por texto en español:
- `https://gutendex.com/books?languages=es&search=don%20quijote%20de%20la%20mancha`
