public class Book {
    private final int id;
    private String name;
    private double price;
    private String author;

    public Book(int id, String name, double price, String author) {
        this.id = id;
        setName(name);
        setPrice(price);
        setAuthor(author);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("书名不能为空");
        }
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("图书价格不能小于0");
        }
        this.price = price;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("作者不能为空");
        }
        this.author = author;
    }

    public String getInfo() {
        return "编号：" + id
                + "，书名：" + name
                + "，价格：" + String.format("%.2f", price)
                + "，作者：" + author;
    }
}
