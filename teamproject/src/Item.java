public abstract class Item {
    private String title;
    private int id;
    private String content;

    public abstract String getDispalyInfo();

    public Item(int id, String title, String content){
        this.id = id;
        this.title = title;
        this.content = content;
    }

    public String getTitle(){ return title; }
    public void setTitle(String title){ this.title = title; }

    public int getId(){ return id; }

    public void setContent(String content){ this.content = content; }
    public String getContent(){ return content; }
}
