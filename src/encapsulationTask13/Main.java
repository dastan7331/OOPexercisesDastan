package encapsulationTask13;

public class Main {
    public static void main(String[] args) {
        Movie movie = new Movie();
        movie.setTitle("Mr and Mrs Smith");
        movie.setDirector("I don't know sorry :)");
        movie.setDuration(152);

        System.out.println(movie.getMovieDetails());
    }
}