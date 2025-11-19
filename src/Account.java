import java.util.ArrayList;
import java.util.Arrays;
import java.util.SortedSet;

public class Account {
    Information info;
    ArrayList<Character> characters;
    int gamesNumber;
    public static class  Information{
        private Credentials credentials;
        private SortedSet<String> favoriteGames;
        private String name;
        private String country;

        private Information(Builder builder){
            this.credentials = builder.credentials;
            this.favoriteGames = builder.favoriteGames;
            this.name = builder.name;
            this.country = builder.country;
        }

        public Credentials getCredentials(){
            return credentials;
        }

        public String getName(){
            return name;
        }

        public static class Builder {
            private Credentials credentials;
            private SortedSet<String> favoriteGames;
            private String name;
            private String country;

            public Builder setCredentials(Credentials credentials){
                this.credentials = credentials;
                return this;
            }

            public Builder setFavoriteGames(SortedSet<String> favoriteGames){
                this.favoriteGames = favoriteGames;
                return this;
            }

            public Builder setName(String name){
                this.name = name;
                return this;
            }

            public Builder setCountry(String country){
                this.country = country;
                return this;
            }

            public Information build(){
                return new Information(this);
            }
        }
    }

    public Account(ArrayList<Character> characters, int gamesNumber, Information info){
        this.characters = characters;
        this.gamesNumber = gamesNumber;
        this.info = info;
    }
}
