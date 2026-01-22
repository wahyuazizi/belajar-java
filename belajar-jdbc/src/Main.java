import java.sql.*;

public class Main {
    public static void main(String[] args) {

//        createProductPrepareStatement("Keyboard", 250000);
        //        createProductPrepareStatement("Keyboard", 100000);
//        createProductPrepareStatement("Keyboard', 0); DELETE FROM product; --", 99999);

//        createProductPrepare("Keyboard", 100000);
//        createProductStatement("Keyboard', 0); DELETE FROM product; --", 99999);
//        System.out.println("Login normal");
//        System.out.println(login("admin", "rahasia"));

//        System.out.println("Login SQL Injection");
//        System.out.println(login("admin", "' OR '1'='1"));
//        fetchAllProducts();
//        updateProduct(1, "KeyBoard UV", 2500000);
        createTransaction();
    }

    static void createTransaction(){
        try(Connection connection = getConnection()) {
            connection.setAutoCommit(false);

            String insertProduct1 = "INSERT INTO product (name, price) VALUES (?,?)";
            String insertProduct2 = "INSERT INTO product (name, price) VALUES (?,?)";

            try(PreparedStatement preparedStatement1 = connection.prepareStatement(insertProduct1);
                PreparedStatement preparedStatement2 = connection.prepareStatement(insertProduct2);) {

//                Insert first Prod
                preparedStatement1.setString(1,"Product A");
                preparedStatement1.setInt(2, 250000);
                preparedStatement1.executeUpdate();
//
//                Insert second Prod
                preparedStatement2.setString(1,"Product B");
                preparedStatement2.setInt(2, 320000);
                preparedStatement2.executeUpdate();

//                commit
                connection.commit();
                System.out.println("Transaction committed successfully");


            } catch (SQLException e) {
                connection.rollback();
                e.printStackTrace();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void createProductStatement(String productName, int price){
        try(Connection connection = getConnection()) {
            Statement statement = connection.createStatement();
            String sql = "INSERT INTO product (name, price) VALUES ('" + productName + "', " + price + ")";
            System.out.println("SQL yang dijalankan: " + sql);

            statement.executeUpdate(sql);
            System.out.println("Product has been created");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void createProductPrepareStatement(String productName, int price){
        try (Connection conn = getConnection()) {
            String sql = "INSERT INTO product (name, price) VALUES (?, ?)";
            try(PreparedStatement preparedStatement = conn.prepareStatement(sql)) {
                preparedStatement.setString(1, productName);
                preparedStatement.setInt(2, price);
                int rowsInserted = preparedStatement.executeUpdate();
                if(rowsInserted>0){
                    System.out.println("Product " + productName + " has been inserted");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    static Connection getConnection() {
        String URL = "jdbc:postgresql://localhost:5432/db_jdbc";
        String USER = "postgres";
        String PW = "123";

        Connection conn = null;

        try {
            conn = DriverManager.getConnection(URL, USER, PW);

            System.out.println("connection: "+conn);
            System.out.println("Connection successful");

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }
        return conn;
    }

    static  boolean login(String username, String password) {
        try(Connection connection = getConnection()) {
            Statement statement = connection.createStatement();

            String sql = "SELETC * FROM users WHERE username = '" + username + "' AND password = '" + password + "';";
            System.out.println("SQL yang dijalankan: " + sql);
            ResultSet resultSet = statement.executeQuery(sql);

            return resultSet.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    static void fetchAllProducts(){
        String sql = "SELECT * FROM product;";
        try(Connection connection = getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int price = resultSet.getInt("price");
                System.out.println("ID: " + id + " name: " + name + " price: " + price);
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void updateProduct(int id, String newName, int newPrice){
        String sql = "UPDATE product SET name=?, price=? WHERE id=?;";
        try(Connection connection = getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);) {
            preparedStatement.setString(1, newName);
            preparedStatement.setInt(2, newPrice);
            preparedStatement.setInt(3, id);

            int rowsUpdated = preparedStatement.executeUpdate();
            if(rowsUpdated>0){
                System.out.println("Product updated successfully");
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }
}