package org.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "anime_data")
public class Anime {

    @Id
    @Column(name = "title")
    private String title;

    @Column(name = "score")
    private Double score;

    @Column(name = "genres")
    private String genres;

    @Column(name = "episodes")
    private Double episodes;

    @Column(name = "synopsis")
    private String synopsis;

    @Column(name = "popularity")
    private Integer popularity;

    @Column(name = "members")
    private Integer members;

    @Column(name = "studios")
    private String studios;

    @Column(name = "year")
    private Double year;

    public Anime() {}

    public Anime(String title, Double score, String genres, double episodes,
                 String synopsis, int popularity, int members, String studios, double year) {
        this.title = title;
        this.score = score;
        this.genres = genres;
        this.episodes = episodes;
        this.synopsis = synopsis;
        this.popularity = popularity;
        this.members = members;
        this.studios = studios;
        this.year = year;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }

    public String getGenres() { return genres; }
    public void setGenres(String genres) { this.genres = genres; }

    public double getEpisodes() { return episodes; }
    public void setEpisodes(double episodes) { this.episodes = episodes; }

    public String getSynopsis() { return synopsis; }
    public void setSynopsis(String synopsis) { this.synopsis = synopsis; }

    public int getPopularity() { return popularity; }
    public void setPopularity(int popularity) { this.popularity = popularity; }

    public int getMembers() { return members; }
    public void setMembers(int members) { this.members = members; }

    public String getStudios() { return studios; }
    public void setStudios(String studios) { this.studios = studios; }

    public double getYear() { return year; }
    public void setYear(double year) { this.year = year; }

    @Override
    public String toString() {
        return "Anime{" +
                "title='" + title + '\'' +
                ", score=" + score +
                ", genres='" + genres + '\'' +
                ", episodes=" + episodes +
                ", popularity=" + popularity +
                ", year=" + year +
                '}';
    }
}
