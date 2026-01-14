package product;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// 唯一的public类，文件名需为ProductManagementSystem.java
public class ProductManagementSystem {
    // 全局Scanner和ProductDAO实例
    private static Scanner scanner = new Scanner(System.in);
    private static ProductDAO productDAO = new ProductDAO();

    public static void main(String[] args) {
        // 循环菜单交互
        while (true) {
            System.out.println("========== 商品管理系统（课程设计） ==========");
            System.out.println("1. 新增商品");
            System.out.println("2. 查询所有商品");
            System.out.println("3. 根据ID查询单个商品");
            System.out.println("4. 修改商品信息");
            System.out.println("5. 删除商品");
            System.out.println("0. 退出系统");
            System.out.println("==========================================");
            System.out.print("请输入操作编号（0-5）：");

            // 菜单编号输入校验
            int menuNum;
            try {
                menuNum = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("输入无效！请输入数字编号！\n");
                continue;
            }

            // 分支执行对应功能
            switch (menuNum) {
                case 1:
                    addProductByInput();
                    break;
                case 2:
                    queryAllProducts();
                    break;
                case 3:
                    queryProductByIdByInput();
                    break;
                case 4:
                    updateProductByInput();
                    break;
                case 5:
                    deleteProductByIdByInput();
                    break;
                case 0:
                    System.out.println("感谢使用，程序退出！");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("输入错误！请选择0-5之间的编号！\n");
                    break;
            }
        }
    }

    // 1. 手动输入新增商品
    private static void addProductByInput() {
        System.out.println("\n===== 新增商品 =====");
        System.out.print("请输入商品名称：");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("商品名称不能为空！新增失败！\n");
            return;
        }

        System.out.print("请输入商品价格：");
        double price;
        try {
            price = Double.parseDouble(scanner.nextLine());
            if (price < 0) {
                System.out.println("价格不能为负数！新增失败！\n");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("价格输入无效！请输入数字！新增失败！\n");
            return;
        }

        System.out.print("请输入商品库存：");
        int stock;
        try {
            stock = Integer.parseInt(scanner.nextLine());
            if (stock < 0) {
                System.out.println("库存不能为负数！新增失败！\n");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("库存输入无效！请输入整数！新增失败！\n");
            return;
        }

        Product product = new Product(name, price, stock);
        boolean success = productDAO.addProduct(product);
        if (success) {
            System.out.println("商品新增成功！商品ID：" + product.getId() + "\n");
        } else {
            System.out.println("商品新增失败！\n");
        }
    }

    // 2. 查询所有商品
    private static void queryAllProducts() {
        System.out.println("\n===== 所有商品列表 =====");
        List<Product> productList = productDAO.getAllProducts();
        if (productList.isEmpty()) {
            System.out.println("暂无商品数据！\n");
            return;
        }

        // 格式化表格输出
        System.out.printf("%-5s %-20s %-10s %-5s\n", "ID", "商品名称", "价格", "库存");
        System.out.println("----------------------------------------");
        for (Product p : productList) {
            System.out.printf("%-5d %-20s %-10.2f %-5d\n",
                    p.getId(), p.getName(), p.getPrice(), p.getStock());
        }
        System.out.println();
    }

    // 3. 根据ID查询商品
    private static void queryProductByIdByInput() {
        System.out.println("\n===== 根据ID查询商品 =====");
        System.out.print("请输入商品ID：");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID输入无效！请输入整数！\n");
            return;
        }

        Product product = productDAO.getProductById(id);
        if (product != null) {
            System.out.println("查询到商品信息：");
            System.out.println("ID：" + product.getId());
            System.out.println("名称：" + product.getName());
            System.out.println("价格：" + String.format("%.2f", product.getPrice()));
            System.out.println("库存：" + product.getStock() + "\n");
        } else {
            System.out.println("未查询到ID为" + id + "的商品！\n");
        }
    }

    // 4. 手动输入修改商品
    private static void updateProductByInput() {
        System.out.println("\n===== 修改商品 =====");
        System.out.print("请输入要修改的商品ID：");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID输入无效！请输入整数！\n");
            return;
        }

        Product product = productDAO.getProductById(id);
        if (product == null) {
            System.out.println("未查询到该商品！修改失败！\n");
            return;
        }

        // 输入新名称（支持保留原值）
        System.out.print("新商品名称（原：" + product.getName() + "，回车保留原值）：");
        String newName = scanner.nextLine().trim();
        if (!newName.isEmpty()) {
            product.setName(newName);
        }

        // 输入新价格（支持保留原值）
        System.out.print("新商品价格（原：" + String.format("%.2f", product.getPrice()) + "，回车保留原值）：");
        String priceStr = scanner.nextLine().trim();
        if (!priceStr.isEmpty()) {
            try {
                double newPrice = Double.parseDouble(priceStr);
                if (newPrice >= 0) {
                    product.setPrice(newPrice);
                } else {
                    System.out.println("价格不能为负数！保留原值！");
                }
            } catch (NumberFormatException e) {
                System.out.println("价格输入无效！保留原值！");
            }
        }

        // 输入新库存（支持保留原值）
        System.out.print("新商品库存（原：" + product.getStock() + "，回车保留原值）：");
        String stockStr = scanner.nextLine().trim();
        if (!stockStr.isEmpty()) {
            try {
                int newStock = Integer.parseInt(stockStr);
                if (newStock >= 0) {
                    product.setStock(newStock);
                } else {
                    System.out.println("库存不能为负数！保留原值！");
                }
            } catch (NumberFormatException e) {
                System.out.println("库存输入无效！保留原值！");
            }
        }

        boolean success = productDAO.updateProduct(product);
        if (success) {
            System.out.println("商品修改成功！修改后信息：");
            System.out.println("ID：" + product.getId() + "，名称：" + product.getName() +
                    "，价格：" + String.format("%.2f", product.getPrice()) + "，库存：" + product.getStock() + "\n");
        } else {
            System.out.println("商品修改失败！\n");
        }
    }

    // 5. 手动输入删除商品
    private static void deleteProductByIdByInput() {
        System.out.println("\n===== 删除商品 =====");
        System.out.print("请输入要删除的商品ID：");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID输入无效！请输入整数！\n");
            return;
        }

        // 二次确认防误删
        System.out.print("确认删除ID为" + id + "的商品吗？（y/Y确认，其他取消）：");
        String confirm = scanner.nextLine().trim().toUpperCase();
        if (!"Y".equals(confirm)) {
            System.out.println("已取消删除！\n");
            return;
        }

        boolean success = productDAO.deleteProductById(id);
        if (success) {
            System.out.println("商品删除成功！\n");
        } else {
            System.out.println("商品删除失败（商品不存在或数据库异常）！\n");
        }
    }

    // 内部类：Product
    static class Product {
        private int id;
        private String name;
        private double price;
        private int stock;

        public Product() {}
        public Product(String name, double price, int stock) {
            this.name = name;
            this.price = price;
            this.stock = stock;
        }

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
        public int getStock() { return stock; }
        public void setStock(int stock) { this.stock = stock; }
    }

    // 内部类：ProductDAO（数据库操作类）
    static class ProductDAO {
        private static final String DB_URL = "jdbc:mysql://localhost:3306/product_db?useSSL=false&serverTimezone=UTC";
        private static final String DB_USER = "root"; 
        private static final String DB_PWD = "mima"; 

        // 获取数据库连接
        private Connection getConnection() throws SQLException {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                throw new SQLException("MySQL驱动加载失败！");
            }
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PWD);
        }

        // 新增商品
        public boolean addProduct(Product product) {
            String sql = "INSERT INTO products(name, price, stock) VALUES (?, ?, ?)";
            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                pstmt.setString(1, product.getName());
                pstmt.setDouble(2, product.getPrice());
                pstmt.setInt(3, product.getStock());
                int affectedRows = pstmt.executeUpdate();

                // 获取自增ID
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    product.setId(rs.getInt(1));
                }
                return affectedRows > 0;
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }

        // 查询所有商品
        public List<Product> getAllProducts() {
            List<Product> productList = new ArrayList<>();
            String sql = "SELECT * FROM products";
            try (Connection conn = getConnection();
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                while (rs.next()) {
                    Product product = new Product();
                    product.setId(rs.getInt("id"));
                    product.setName(rs.getString("name"));
                    product.setPrice(rs.getDouble("price"));
                    product.setStock(rs.getInt("stock"));
                    productList.add(product);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return productList;
        }

        // 根据ID查询商品
        public Product getProductById(int id) {
            String sql = "SELECT * FROM products WHERE id = ?";
            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setInt(1, id);
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    Product product = new Product();
                    product.setId(rs.getInt("id"));
                    product.setName(rs.getString("name"));
                    product.setPrice(rs.getDouble("price"));
                    product.setStock(rs.getInt("stock"));
                    return product;
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return null;
        }

        // 修改商品
        public boolean updateProduct(Product product) {
            if (getProductById(product.getId()) == null) {
                return false;
            }
            String sql = "UPDATE products SET name = ?, price = ?, stock = ? WHERE id = ?";
            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, product.getName());
                pstmt.setDouble(2, product.getPrice());
                pstmt.setInt(3, product.getStock());
                pstmt.setInt(4, product.getId());
                int affectedRows = pstmt.executeUpdate();
                return affectedRows > 0;
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }

        // 删除商品
        public boolean deleteProductById(int id) {
            if (getProductById(id) == null) {
                return false;
            }
            String sql = "DELETE FROM products WHERE id = ?";
            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setInt(1, id);
                int affectedRows = pstmt.executeUpdate();
                return affectedRows > 0;
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }
    }
}
