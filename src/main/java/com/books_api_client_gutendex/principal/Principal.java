package com.books_api_client_gutendex.principal;

import com.books_api_client_gutendex.models.Libro;
import com.books_api_client_gutendex.service.MapperDeLibros;

import java.util.*;
import java.util.stream.Collectors;

public class Principal {
    private Scanner scanner = new Scanner(System.in);//Cree una instancia de ConsumoApi donde esta mi HTTPClient, la request y la response
    private final String URL_API = "https://gutendex.com/books";

    public void mostrarMenu() {
        System.out.println("Cual es el libro que deseas buscar?");
        var libroABuscar = scanner.nextLine();
        var urlBusquedaLibros = URL_API + "?languages=en,es&search=" + libroABuscar.replace(" ", "%20"); //Cree una variable con la estructura basica de la URL que necesito para hacer la busqueda en la API, ademas de que permite buscar tanto en ingles como en español, por ultimo use replace para cambiar los espacios por %20 que es lo que se usa en las URL´s

        MapperDeLibros libros = new MapperDeLibros(); // Cree una instancia de MapperDeLibros para poder trabajar con el metodo ConstructorArrayLibros que es el que me permite convertir el JSON en una lista de libros

        var busquedaLibro = libros.ConstructorArrayLibros(urlBusquedaLibros); //Uso el metodo ConstructorArrayLibros de la clase MapperDeLibros para obtener la lista de libros que coinciden con la busqueda

        //Mostrar los 5 libros mas descargados de la busqueda
        System.out.println("Un listado de los 5 libros mas descargados que contienen '" + libroABuscar + "' en su titulo: ");
        busquedaLibro.stream() // Uso el metodo stream para poder trabajar con la lista de libros obtenida
                .filter(conteo -> conteo.getConteoDescargas() != null) //Filtro los libros que tienen conteoDescargas nulo para evitar errores al momento de ordenar
                .sorted(Comparator.comparing(Libro::getConteoDescargas).reversed()) // Utilizo Comparator.comparing para ordenar los libros por conteoDescargas de mayor a menor
                .limit(5)
                .forEach(System.out::println);

        var urlSort = URL_API + "?sort"; //Creo la variable con la URL que necesito para obtener los libros ordenados por descargas

        var topTenBooks = libros.ConstructorArrayLibros(urlSort); //Uso el metodo ConstructorArrayLibros de la clase MapperDeLibros para obtener la lista de libros ordenados por descargas ya que le paso como parametro la url que cree llamada urlSort que segun la documentacion de la API devuelve los libros ordenados por descargas

        System.out.println("-------------------------------------------------------");
        System.out.println("Los 10 libros mas descargados de la API Gutendex son: ");
        topTenBooks.stream()
                .filter(conteo -> conteo.getConteoDescargas() != null)
                .sorted(Comparator.comparing(Libro::getConteoDescargas).reversed()) // Utilizo Comparator.comparing para ordenar los libros por conteoDescargas de mayor a menor
                .limit(10)
                .forEach(libro -> System.out.println(libro.getNombreLibro().toUpperCase())); // Por cada libro imprimo su nombre en mayusculas

        System.out.println("-------------------------------------------------------");
        System.out.println("Las estadisticas de la busqueda son: ");
        DoubleSummaryStatistics estadisticasLibros = busquedaLibro.stream() // Aqui uso la clase DoubleSummaryStatistics que sirve para obtener estadisticas de un conjunto de datos numericos, en este caso lo usare para el conteo de descargas de los libros
                .filter(libro -> libro.getConteoDescargas() > 0) //Filtro los libros que tienen conteoDescargas mayor a 0 para evitar errores en las estadisticas
                .collect(Collectors.summarizingDouble(Libro::getConteoDescargas)); // Uso Collectors que sirve para agrupar los datos de un stream, en este caso uso el metodo summarizingDouble que recibe una funcion que indica el atributo numerico del cual quiero obtener las estadisticas, en este caso es el conteoDescargas
        System.out.println("Calificacion promedio de los libros con ese nombre: " + estadisticasLibros.getAverage()); // Con el metodo getAverage() obtengo el promedio de descargas
        System.out.println("El libro con mejor calificacion tiene: " + estadisticasLibros.getMax() + " descargas"); // Con el metodo getMax() obtengo el valor maximo de descargas
        System.out.println("El libro con peor calificacion tiene: " + estadisticasLibros.getMin() + " descargas"); // Con el metodo getMin() obtengo el valor minimo de descargas
        System.out.println("El total de descargas de los libros con ese nombre es: " + estadisticasLibros.getSum() + " descargas"); // Con el metodo getSum() obtengo la suma total de descargas

    }
}
