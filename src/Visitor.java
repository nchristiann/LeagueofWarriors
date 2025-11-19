public interface Visitor<T extends Entity> {
    int visit(T entity);
}
