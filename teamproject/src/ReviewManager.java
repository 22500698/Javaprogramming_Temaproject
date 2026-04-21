import java.util.ArrayList;

public class ReviewManager implements Managable {
    private int nextID;
    private ArrayList<MenuReview> reveiwList;

    public void add(MenuReview review){
        reveiwList.add(review);
    }

    public ReviewManager(){
        reveiwList = new ArrayList<MenuReview>();
        nextID = 1;
        reveiwList.add(new MenuReview(nextID++, "아메리카노", 4500, 5, "진하고 깔끔해요"));
        reveiwList.add(new MenuReview(nextID++, "카페라떼", 5000, 4, "우유 거품 부드러움"));
        reveiwList.add(new MenuReview(nextID++, "바닐라라떼", 5500, 3, "단맛이 좀 강함"));
    }

    public MenuReview getByID(int id){
        for(int i = 0; i < reveiwList.size(); i++){
            if(reveiwList.get(i).getId() == id){
                return reveiwList.get(i);
            }
        }
        return null;
    }

    public void createReveiw(String title, int price, int rating, String content) throws InvalidReviewException {
        if(title == null || title.trim().equals("")){
            throw new InvalidReviewException("메뉴 이름을 입력하세요.");
        }
        if(price < 0){
            throw new InvalidReviewException("가격은 0원 이상이어야 합니다.");
        }
        if(rating < 1 || rating > 5){
            throw new InvalidReviewException("별점은 1~5 사이여야 합니다.");
        }
        MenuReview review = new MenuReview(nextID, title, price, rating, content);
        add(review);
        nextID++;
    }

    public boolean delete(int id){
        MenuReview review = getByID(id);
        if(review == null) return false;
        reveiwList.remove(review);
        return true;
    }

    public ArrayList<MenuReview> getAll(){
        return reveiwList;
    }

    public boolean updateReveiw(int id, String title, int price, int rating, String content) throws InvalidReviewException {
        if(title == null || title.trim().equals("")){
            throw new InvalidReviewException("메뉴 이름을 입력하세요.");
        }
        if(price < 0){
            throw new InvalidReviewException("가격은 0원 이상이어야 합니다.");
        }
        if(rating < 1 || rating > 5){
            throw new InvalidReviewException("별점은 1~5 사이여야 합니다.");
        }
        MenuReview review = getByID(id);
        if(review == null) return false;
        review.setTitle(title);
        review.setPrice(price);
        review.setRating(rating);
        review.setContent(content);
        return true;
    }
}
