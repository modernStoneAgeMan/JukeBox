package services;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.jukebox.ItunesResponse;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ItuneService {

    public ItunesResponse fetchAPI(String song) throws IOException, InterruptedException {

        List<String> searchWords = new ArrayList<>(Arrays.asList(song.trim().split(" ")));
        StringBuilder searchTerm = new StringBuilder();
        for (String word: searchWords) {
            searchTerm.append(word)
                    .append("+");}
        searchTerm.deleteCharAt(searchTerm.length()-1);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://itunes.apple.com/search?term="+searchTerm+"&media=music&limit=1"))
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return new ObjectMapper().readValue(response.body(),ItunesResponse.class);
    }

    public static void main(String[] args) throws IOException, InterruptedException {

        ItuneService ituneService = new ItuneService();
        ItunesResponse itunesResponse = ituneService.fetchAPI("low");

        System.out.println(itunesResponse);
    }
}
