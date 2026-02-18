package streambox;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class StreamBoxService {

    List<Content> catalog = new ArrayList<>();


    public Content addContent(String title, Genre genre, int lengthMinutes, int ageRating) {
        validateTitle(title);
        validateGenre(genre);
        validateLengthMinutes(lengthMinutes);
        validateAgeRating(ageRating);
        int id = catalog.size() + 1;
        Content movie = new Content(id, title, genre, lengthMinutes, ageRating);
        catalog.add(movie);
        return movie;
    }

    public void validateTitle(String title) throws IllegalArgumentException {
        if (title.isBlank()) {
            throw new IllegalArgumentException("No title inputted");
        }
    }

    public void validateGenre(Genre genre) throws IllegalArgumentException {
        if (genre == null) {
            throw new IllegalArgumentException("Genre is null");
        }
    }

    public void validateLengthMinutes(int lengthMinutes) throws IllegalArgumentException {
        if (lengthMinutes <= 0) {
            throw new IllegalArgumentException("Length is less or equal to ZER0");
        } else if (lengthMinutes > 600) {
            throw new IllegalArgumentException("Lenght is too long");
            //wouldn't be me :(
        }
    }

    public void validateAgeRating(int ageRating) throws IllegalArgumentException {
        switch (ageRating) {
            case 0:
                break;
            case 7:
                break;
            case 11:
                break;
            case 15:
                break;
            case 18:
                break;
            default:
                throw new IllegalArgumentException("Invalid ageRating");
        }
    }

    public List<Content> getCatalog() {
        return catalog;
    }

    public Optional<Content> findById(int id) {
        for (Content content : catalog){
            if (content.getId() == id) {
                return Optional.of(content);
            }
        }
        return Optional.empty();
    }

    public boolean play(int contentId, int userAge) {
        boolean played = false;
        for (Content content : catalog){
            if (content.getId() == contentId){
                validateUserAge(userAge);
                if (userAge > content.getAgeRating()) {
                    content.incrementViews();
                    played = true;
                } else {
                    played = false;
                }
            } else{
                played = false;
            }

        }
        return played;
    }

    public void validateUserAge(int userAge)throws IllegalArgumentException{
        if (userAge < 0){
            throw new IllegalArgumentException("User age is less than 0");
        }
    }

    public List<Content> findByGenre(Genre genre) {
        List<Content> byGenreCatalog = new ArrayList<>();
        for (Content content : catalog){
            if (content.getGenre() == genre){
                byGenreCatalog.add(content);
            }
        }
        byGenreCatalog.sort(Comparator.comparing(Content::getTitle));



        return byGenreCatalog;
    }

    public int totalRuntimeByGenre(Genre genre) {
        int totalRuntimeByGenre = 0;
        for (Content content : catalog){
            if (content.getGenre() == genre){
                 totalRuntimeByGenre += content.getLengthMinutes();
            }
        }
        return totalRuntimeByGenre;
    }

    public List<Content> topTrending(int n) {
        List<Content> topRated = new ArrayList<>();
        catalog.sort(Comparator.comparingInt(Content::getViews).reversed().thenComparing(Content::getTitle));
        validateN(n);
        for (int i = 1; i <= n; i++){
            topRated.add(catalog.get(i - 1));
        }
        return topRated;
    }
    public void validateN(int n) throws IllegalArgumentException{
        if (n <= 0){
            throw new IllegalArgumentException("Inputted 0 or a negative amount");
        }
    }

    public Optional<Content> mostViewedInGenre(Genre genre) {
        List<Content> contentGenre = new ArrayList<>();
        for (Content content : catalog){
            if (content.getGenre() == genre){
                contentGenre.add(content);
            }
        }
        if(contentGenre.isEmpty()){
            return Optional.empty();
        }
        contentGenre.sort(Comparator.comparingInt(Content::getViews).reversed().thenComparing(Content::getTitle));
        return Optional.ofNullable(contentGenre.getFirst());
    }

    public boolean removeById(int id) {
        boolean successful = false;
        Content content1 = null;
        for (Content content : catalog){
            if (content.getId() == id){
              content1 = content;
              successful = true;
            }
        }
        catalog.remove(content1);
        return successful;
    }
}
