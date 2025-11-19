public interface Element <T extends Entity> {
    int accept(Visitor<T> visitor);
}
