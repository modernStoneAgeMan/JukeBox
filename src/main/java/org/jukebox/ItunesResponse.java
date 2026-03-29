package org.jukebox;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ItunesResponse {

    private int resultCount;
    private List<Results> results;

    public ItunesResponse() {
    }

    public ItunesResponse(@JsonProperty("resultCount")int resultCount, @JsonProperty("results") List<Results> results) {
        this.resultCount = resultCount;
        this.results = results;
    }

    public int getResultCount(){
        return resultCount;
    }

    public List<Results> getResults(){
        return results;
    }

    @Override
    public String toString() {
        return "ItunesResponse{" +
                "resultCount=" + resultCount +
                ", results=" + results +
                '}';
    }
}
