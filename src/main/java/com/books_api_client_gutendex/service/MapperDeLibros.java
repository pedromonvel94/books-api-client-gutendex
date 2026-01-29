package com.books_api_client_gutendex.service;

import com.books_api_client_gutendex.models.DatosLibros;
import com.books_api_client_gutendex.models.DatosResultadoBusqueda;
import com.books_api_client_gutendex.models.Libro;

import java.util.List;
import java.util.stream.Collectors;

public class MapperDeLibros {
    private ConsumoApi consumoApi = new ConsumoApi(); //Cree una instancia de ConsumoApi donde esta mi HTTPClient, la request y la response
    private ConvierteDatos convierteDatos = new ConvierteDatos(); //Creo la instancia de la clase ConvierteDatos la cual usare para convertir el JSON en objetos Java

    public MapperDeLibros(){}

    public List<Libro> ConstructorArrayLibros (String url) {
        var json = consumoApi.obtenerDatos(url); //Ahora usando el metodo obtenerDatos de la clase ConvierteDatos obtengo el JSON de la API y lo guardo en la variable json
        var datosResultado = convierteDatos.obtenerDatos(json, DatosResultadoBusqueda.class); //Ya que los datos de los libros estan dentro de un array en el resultado de la busqueda primero convierto el JSON a DatosResultadoBusqueda para luego obtener el array de libros que esta dentro de este objeto

        List<DatosLibros> datosLibros = datosResultado.resultados(); //Ahora si, ya que en DatosResultadoBusqueda cree un atributo de tipo List<DatosLibros> llamado resultados, puedo obtener directamente la lista de libros que obtuve en la busqueda

        return datosLibros.stream()//Creo una Lista que recibe los datos de tipo Libro llamada libros, donde uso datosLibros.stream() para convertir la lista de datosLibros en un stream y poder trabajar con ella
                .map(datosLibro -> new Libro(//Por cada datoLibro en el stream creo un nuevo objeto de tipo Libro usando los atributos que yo quiero mostrar en consola
                        datosLibro.idLibro(),
                        datosLibro.nombreLibro(),
                        datosLibro.autores().stream()
                                .map(autor -> autor.nombreAutor())
                                .collect(Collectors.toList()),
                        datosLibro.conteoDescargas()))
                .collect(Collectors.toList()); //Finalmente convierto el stream de objetos Libro a una lista mutable usando collect(Collectors.toList())
    }

    /*
    EL METODO ANTERIOR ES LO MISMO QUE ESTO PERO REUTILIZABLE

    *  Aqui lo que hice fue convertir los datosLibros a una lista de mi clase Libro la cual tiene solo los atributos que yo quiero mostrar en consola
        List<Libro> libros1 = datosLibros.stream()//Creo una Lista que recibe los datos de tipo Libro llamada libros, donde uso datosLibros.stream() para convertir la lista de datosLibros en un stream y poder trabajar con ella
                .map(datosLibro -> new Libro(
                        datosLibro.idLibro(), //Por cada datoLibro en el stream creo un nuevo objeto de tipo Libro usando los atributos que yo quiero mostrar en consola
                        datosLibro.nombreLibro(),
                        datosLibro.autores().stream()
                                .map(autor -> autor.nombreAutor())
                                .collect(Collectors.toList()),
                        datosLibro.conteoDescargas()))
                .collect(Collectors.toList()); //Finalmente convierto el stream de objetos Libro a una lista mutable usando collect(Collectors.toList())

    * */

}
