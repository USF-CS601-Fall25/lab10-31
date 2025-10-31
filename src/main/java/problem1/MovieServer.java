package problem1;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

// The MovieServer should respond to the following HTTP requests:
// GET /movies HTTP/1.1

// by sending a response containing the header plus the json with the movies.
// Test this by opening the browser and going to http://localhost:6500/movies
// Browser will automatically send an HTTP GET request to this server, and you should see the response (json with movies) in the browser
public class MovieServer {
    public static int PORT = 6500;
    private List<Movie> movies;

    public MovieServer() {
        movies = new ArrayList<>();
    }

    public void addMovie(Movie m) {
        movies.add(m);
    }

    /**
     * Creates a json object that contains movies
     * @return json object with movies
     */
    public JsonObject serializeMovies() {
        JsonObject obj = new JsonObject();
        JsonArray jsonArr = new JsonArray();
        for (Movie movie: movies) {
            JsonObject movieObj = movie.serializeMovie();
            jsonArr.add(movieObj);
        }
        obj.add("movies", jsonArr);
        return obj;
    }

    /**
     * Creates a json object that contains movies whose title contains the given search parameter
     * @return json object with movies
     */
    public JsonObject serialize(String searchParameter) {
        JsonObject obj = new JsonObject();
        JsonArray jsonArr = new JsonArray();
        int count = 0;
        for (Movie movie: movies) {
            if (movie.getName().contains(searchParameter)) {
                JsonObject movieObj = movie.serializeMovie();
                jsonArr.add(movieObj);
                count++;
            }
        }
        if (count > 0)
            obj.add("movies", jsonArr);
        return obj;
    }

    /**
     * Should creat
     * @param json
     * @return HTTP response header
     */
    public String createResponseHeader(String json) {
        String header = "";

        // FILL IN CODE:
        // Create a response header that looks like this:
        /*
        HTTP/1.1 200 OK
        Content-Type: application/json
        Content-Length: contentLength
         */
        // Note: the contentLength should be an integer, the size of the json file in bytes
        // You can compute the content length by first converting json to an array of bytes
        // byte[] jsonBytes = json.getBytes(StandardCharsets.UTF_8);
        // and then computing its length.

        // The date could be added to the response etc, but it is non-essential.
        // HTTP protocol defines line endings as \r\n explicitly.

        return header;
    }

    /**
     * Runs the movie server, responding to HTTP GET request to fetch movies:
     *
     */
    public void runServer() {
        // FILL IN CODE:
        // Open the welcoming socket passing the PORT specified on top of the class,
        // and listen for requests from clients.
        // Once the client connects, open input and output streams of the connection socket.
        // I recommend wrapping them in a BufferedReader and PrintWriter for convenience.

        // If the client's request is an HTTP GET request to get movies (so contains the line "GET /movies HTTP/1.1"),
        // the server should send back an HTTP response that contains the header, an empty line, and then the json with movies
        // Fill in code in createResponseHeader() that you will call from this method.
        // Your server  should be able to response to N requests (say, 5) before shutting down.

        // The server does not have to be multithreaded, although you are encouraged to make it multithreaded.
    }

    public static void main(String[] args) {
        MovieServer movieServer = new MovieServer();
        Movie m1 = new Movie("Inception", "Christopher Nolan", 2010);
        Movie m2 = new Movie("Titanic", "James Cameron", 1997);
        Movie m3 = new Movie("The Godfather", "Francis Ford Coppola", 1972);
        movieServer.addMovie(m1);
        movieServer.addMovie(m2);
        movieServer.addMovie(m3);

        movieServer.runServer();
    }

}
