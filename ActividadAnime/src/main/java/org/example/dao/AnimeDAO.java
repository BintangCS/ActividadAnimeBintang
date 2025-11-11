package org.example.dao;

import org.example.model.Anime;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AnimeDAO {
    private static final SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

    public void guardar(Anime anime) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.merge(anime);
            tx.commit();
            System.out.println("Anime guardado correctamente.");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Anime añadirAnime() {
        Scanner leer = new Scanner(System.in);

        System.out.println("Introduce el título del anime: ");
        String title = leer.nextLine();
        System.out.println("Introduce los géneros (separados por comas): ");
        String genres = leer.nextLine();
        System.out.println("Introduce la puntuación: ");
        double score = leer.nextDouble();
        System.out.println("Introduce el número de episodios: ");
        double episodes = leer.nextDouble();
        leer.nextLine(); // limpiar buffer
        System.out.println("Introduce el estudio: ");
        String studios = leer.nextLine();
        System.out.println("Introduce el año: ");
        double year = leer.nextDouble();
        System.out.println("Introduce la popularidad: ");
        int popularity = leer.nextInt();
        System.out.println("Introduce la cantidad de miembros: ");
        int members = leer.nextInt();
        leer.nextLine(); // limpiar buffer
        System.out.println("Introduce una sinopsis: ");
        String synopsis = leer.nextLine();

        Anime anime = new Anime();
        anime.setTitle(title);
        anime.setGenres(genres);
        anime.setScore(score);
        anime.setEpisodes(episodes);
        anime.setStudios(studios);
        anime.setYear(year);
        anime.setPopularity(popularity);
        anime.setMembers(members);
        anime.setSynopsis(synopsis);

        return anime;
    }

    public ArrayList<Anime> listar() {
        try (Session session = sessionFactory.openSession()) {
            return (ArrayList<Anime>) session.createQuery("FROM Anime", Anime.class).list();
        }
    }

    public Anime buscarPorId(Long id) {
        try (Session session = sessionFactory.openSession()) {
            return session.find(Anime.class, id);
        }
    }

    public void actualizar(Anime anime) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.merge(anime);
            session.getTransaction().commit();
        }
    }

    public void eliminar(Anime anime) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.remove(anime);
            session.getTransaction().commit();
        }
    }

    public List<Anime> buscarEntreNotas(double notaMin, double notaMax) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Anime a WHERE a.score BETWEEN :min AND :max", Anime.class)
                    .setParameter("min", notaMin).setParameter("max", notaMax).list();
        }
    }

    public List<Anime> buscarPorGenero(String genero) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Anime a WHERE a.genres LIKE :gen", Anime.class)
                    .setParameter("gen", "%" + genero + "%").list();
        }
    }

    public void contarAnimesPorDebajoDeLaMedia() {
        try (Session session = sessionFactory.openSession()) {
            Double media = session.createQuery("SELECT AVG(a.score) FROM Anime a", Double.class).getSingleResult();
            System.out.println("Nota media: " + media);

            Long cantidad = session.createQuery("SELECT COUNT(a) FROM Anime a WHERE a.score < :media", Long.class)
                    .setParameter("media", media).getSingleResult();

            System.out.println("Hay " + cantidad + " animes por debajo de la media.");
        }
    }

    public void mostrarAnimesMasViejoYNuevo() {
        try (Session session = sessionFactory.openSession()) {
            Double anioMin = session.createQuery("SELECT MIN(a.year) FROM Anime a", Double.class)
                    .getSingleResult();
            Double anioMax = session.createQuery("SELECT MAX(a.year) FROM Anime a", Double.class)
                    .getSingleResult();

            System.out.println("Año más viejo: " + anioMin);
            System.out.println("Año más nuevo: " + anioMax);

            List<Anime> masViejos = session.createQuery("FROM Anime a WHERE a.year = :min", Anime.class)
                    .setParameter("min", anioMin).list();

            List<Anime> masNuevos = session.createQuery("FROM Anime a WHERE a.year = :max", Anime.class)
                    .setParameter("max", anioMax).list();

            System.out.println("Anime más viejo:");
            masViejos.forEach(System.out::println);

            System.out.println("Anime más nuevo:");
            masNuevos.forEach(System.out::println);
        }
    }

    public void cerrar() {
        sessionFactory.close();
    }
}
