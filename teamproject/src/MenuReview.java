public class MenuReview extends Item {
    private int rating;
    private int price;

    public MenuReview(int id, String title, int price, int rating, String content){
        super(id, title, content);
        this.price = price;
        this.rating = rating;
    }

    public String toString(){
        return getDispalyInfo();
    }

    public int getPrice(){ return price; }
    public int getRating(){ return rating; }

    @Override
    public String getDispalyInfo(){
        return "[" + getId() + "] " + getTitle() + " " + price + "원 " + rating + "점";
    }

    public void setRating(int rating){ this.rating = rating; }
    public void setPrice(int price){ this.price = price; }
}
