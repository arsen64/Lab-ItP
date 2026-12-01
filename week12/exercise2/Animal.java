import java.util.Objects;

public class Animal {
    private final String nickname;

    public Animal(String nickname) {
        this.nickname = nickname;
    }

    public String getNickname() {
        return nickname;
    }

    public void voice() {
        System.out.println(nickname + " makes some sound");
    }

    // needed for sets: the same class and nickname - the same animal
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Animal other = (Animal) o;
        return nickname.equals(other.nickname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass().getSimpleName(), nickname);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + nickname;
    }
}
