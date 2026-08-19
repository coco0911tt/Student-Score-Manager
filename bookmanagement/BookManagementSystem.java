import java.util.Scanner;

public class BookManagementSystem {
    private static final int MAX_BOOKS = 100;

    private final Book[] books = new Book[MAX_BOOKS];
    private final Scanner scanner = new Scanner(System.in);
    private int bookCount = 0;

    public static void main(String[] args) {
        BookManagementSystem system = new BookManagementSystem();
        system.run();
    }

    public void run() {
        System.out.println("图书管理系统启动成功");

        int choice;
        do {
            showMenu();
            choice = readInt("请选择操作：");

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    deleteBook();
                    break;
                case 3:
                    updateBookPrice();
                    break;
                case 4:
                    queryBook();
                    break;
                case 5:
                    displayAllBooks();
                    break;
                case 6:
                    calculateAveragePrice();
                    break;
                case 7:
                    sortByPrice();
                    break;
                case 0:
                    System.out.println("系统已退出");
                    break;
                default:
                    System.out.println("没有这个功能，请重新选择");
            }
        } while (choice != 0);

        scanner.close();
    }

    private void showMenu() {
        System.out.println("\n=== 图书管理系统 ===");
        System.out.println("1. 添加图书");
        System.out.println("2. 删除图书");
        System.out.println("3. 修改图书价格");
        System.out.println("4. 根据编号查询图书");
        System.out.println("5. 显示所有图书");
        System.out.println("6. 计算图书平均价格");
        System.out.println("7. 按价格从高到低排序");
        System.out.println("0. 退出系统");
    }

    private void addBook() {
        if (bookCount >= books.length) {
            System.out.println("图书数量已达到上限");
            return;
        }

        int id = readInt("请输入图书编号：");
        if (findBookIndexById(id) != -1) {
            System.out.println("该图书编号已经存在");
            return;
        }

        String name = readRequiredText("请输入书名：");
        double price = readNonNegativeDouble("请输入价格：");
        String author = readRequiredText("请输入作者：");

        books[bookCount] = new Book(id, name, price, author);
        bookCount++;
        System.out.println("图书添加成功");
    }

    private void deleteBook() {
        if (bookCount == 0) {
            System.out.println("当前没有图书，无法删除");
            return;
        }

        int id = readInt("请输入要删除的图书编号：");
        int index = findBookIndexById(id);

        if (index == -1) {
            System.out.println("没有找到这本书");
            return;
        }

        for (int i = index; i < bookCount - 1; i++) {
            books[i] = books[i + 1];
        }

        books[bookCount - 1] = null;
        bookCount--;
        System.out.println("图书删除成功");
    }

    private void updateBookPrice() {
        int id = readInt("请输入要修改价格的图书编号：");
        int index = findBookIndexById(id);

        if (index == -1) {
            System.out.println("没有找到这本书");
            return;
        }

        double newPrice = readNonNegativeDouble("请输入新价格：");
        books[index].setPrice(newPrice);
        System.out.println("图书价格修改成功");
    }

    private void queryBook() {
        int id = readInt("请输入要查询的图书编号：");
        int index = findBookIndexById(id);

        if (index == -1) {
            System.out.println("没有找到这本书");
            return;
        }

        System.out.println(books[index].getInfo());
    }

    private void displayAllBooks() {
        if (bookCount == 0) {
            System.out.println("当前没有图书");
            return;
        }

        System.out.println("--- 全部图书 ---");
        for (int i = 0; i < bookCount; i++) {
            System.out.println(books[i].getInfo());
        }
    }

    private void calculateAveragePrice() {
        if (bookCount == 0) {
            System.out.println("当前没有图书，无法计算平均价格");
            return;
        }

        double totalPrice = 0;
        for (int i = 0; i < bookCount; i++) {
            totalPrice += books[i].getPrice();
        }

        double averagePrice = totalPrice / bookCount;
        System.out.printf("图书平均价格为：%.2f%n", averagePrice);
    }

    private void sortByPrice() {
        if (bookCount < 2) {
            System.out.println("图书数量不足2本，不需要排序");
            return;
        }

        for (int i = 0; i < bookCount - 1; i++) {
            for (int j = 0; j < bookCount - 1 - i; j++) {
                if (books[j].getPrice() < books[j + 1].getPrice()) {
                    Book temp = books[j];
                    books[j] = books[j + 1];
                    books[j + 1] = temp;
                }
            }
        }

        System.out.println("已按照价格从高到低排序");
        displayAllBooks();
    }

    private int findBookIndexById(int id) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getId() == id) {
                return i;
            }
        }
        return -1;
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("输入错误，请输入整数");
            }
        }
    }

    private double readNonNegativeDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                double number = Double.parseDouble(input);
                if (number >= 0) {
                    return number;
                }
                System.out.println("价格不能小于0");
            } catch (NumberFormatException exception) {
                System.out.println("输入错误，请输入数字");
            }
        }
    }

    private String readRequiredText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim();

            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("输入内容不能为空");
        }
    }
}
