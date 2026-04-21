public interface Managable {
    void add(MenuReview review);
    MenuReview getByID(int id);
    boolean delete(int id);
}
