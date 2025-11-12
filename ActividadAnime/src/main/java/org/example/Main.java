package org.example;

import org.example.dao.AnimeDAO;
import org.example.model.Anime;
import org.example.model.Menu;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        AnimeDAO dao = new AnimeDAO();
        Scanner leer = new Scanner(System.in);

        String[] opciones = {
                "1. Guardar Anime",
                "2. Listar todos los Animes",
                "3. Buscar Anime por Id",
                "4. Actualizar Anime",
                "5. Eliminar Anime",
                "6. Buscar Anime entre scores",
                "7. Buscar por género",
                "8. Contar Animes por debajo de la media",
                "9. Mostrar el Anime más viejo y más nuevo"
        };

        Menu menu = new Menu(opciones);
        int opcion;

        do {
            opcion = menu.mostrarMenu();
            switch (opcion) {
                case 1 -> {
                    System.out.print("Introduce el título del anime: ");
                    String title = leer.nextLine();
                    System.out.print("Introduce los géneros (separados por comas): ");
                    String genres = leer.nextLine();
                    System.out.print("Introduce la puntuación: ");
                    double score = leer.nextDouble();
                    System.out.print("Introduce la popularidad: ");
                    int popularity = leer.nextInt();
                    System.out.print("Introduce el año de lanzamiento: ");
                    double year = leer.nextDouble();
                    leer.nextLine();

                    Anime anime = new Anime();
                    anime.setTitle(title);
                    anime.setGenres(genres);
                    anime.setScore(score);
                    anime.setPopularity(popularity);
                    anime.setYear(year);

                    dao.guardar(anime);
                }

                case 2 -> {
                    List<Anime> lista = dao.listar();
                    System.out.println(lista.size());
                    lista.forEach(System.out::println);

                }

                case 3 -> {
                    System.out.print("Introduce el ID del anime: ");
                    long id = leer.nextLong();
                    Anime anime = dao.buscarPorId(id);
                    if (anime != null)
                        System.out.println(anime);
                    else
                        System.out.println("No se encontró ningún anime con ese ID.");
                }

                case 4 -> {
                    System.out.print("Introduce el ID del anime a actualizar: ");
                    long id = leer.nextLong();
                    leer.nextLine();
                    Anime animeExistente = dao.buscarPorId(id);
                    if (animeExistente != null) {
                        System.out.print("Nuevo título: ");
                        String title = leer.nextLine();
                        System.out.print("Nueva puntuación: ");
                        double score = leer.nextDouble();
                        System.out.print("Nueva popularidad: ");
                        int popularity = leer.nextInt();
                        System.out.print("Nuevo año: ");
                        double year = leer.nextDouble();
                        leer.nextLine();

                        animeExistente.setTitle(title);
                        animeExistente.setScore(score);
                        animeExistente.setPopularity(popularity);
                        animeExistente.setYear(year);

                        dao.actualizar(animeExistente);
                        System.out.println("Anime actualizado correctamente.");
                    } else {
                        System.out.println("Anime no encontrado.");
                    }
                }

                case 5 -> {
                    System.out.print("Introduce el ID del anime a eliminar: ");
                    long id = leer.nextLong();
                    Anime anime = dao.buscarPorId(id);
                    if (anime != null) {
                        dao.eliminar(anime);
                        System.out.println("Anime eliminado correctamente.");
                    } else {
                        System.out.println("Anime no encontrado.");
                    }
                }

                case 6 -> {
                    System.out.print("Introduce puntuación mínima: ");
                    double min = leer.nextDouble();
                    System.out.print("Introduce puntuación máxima: ");
                    double max = leer.nextDouble();
                    leer.nextLine();
                    List<Anime> animes = dao.buscarEntreNotas(min, max);
                    animes.forEach(System.out::println);
                }

                case 7 -> {
                    System.out.print("Introduce el género a buscar: ");
                    String genero = leer.nextLine();
                    List<Anime> animes = dao.buscarPorGenero(genero);
                    animes.forEach(System.out::println);
                }

                case 8 -> dao.contarAnimesPorDebajoDeLaMedia();

                case 9 -> dao.mostrarAnimesMasViejoYNuevo();

                case 0 -> dao.cerrar();
            }
        } while (opcion != 0);
    }
}
