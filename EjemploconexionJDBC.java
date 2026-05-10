import java.sql.*;

public class EjemploconexionJDBC {

    public static void main(String[] args) {

        String usuario = "root";
        String password = "";
        String url = "jdbc:mysql://localhost:3306/prueba";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conexion = DriverManager.getConnection(url, usuario, password);
            System.out.println("Conexion exitosa");

            Statement statement = conexion.createStatement();

            // INSERTAR
            String insertar = "INSERT INTO usuario(username, userpassword) "
                    + "VALUES('Carlos', '12345')";
            statement.executeUpdate(insertar);
            System.out.println("Registro insertado");

           
           // SEGUNDO INSERT
            String insertar2 = "INSERT INTO usuario(username, userpassword) "
        + "VALUES('Angelica', '12345')";

        statement.executeUpdate(insertar2);

            System.out.println("Segundo registro insertado");


            
            // CONSULTAR
            ResultSet rs = statement.executeQuery("SELECT * FROM usuario");

            System.out.println("Consulta de usuarios:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("userid") + " | "
                        + rs.getString("username") + " | "
                        + rs.getString("userpassword")
                );
            }

            // ACTUALIZAR
            String actualizar = "UPDATE usuario SET username='CarlosActualizado', "
                    + "userpassword='99999' WHERE username='Carlos'";
            statement.executeUpdate(actualizar);
            System.out.println("Registro actualizado");

            // ELIMINAR
            String eliminar = "DELETE FROM usuario WHERE username='CarlosActualizado'";
            statement.executeUpdate(eliminar);
            System.out.println("Registro eliminado");

            rs.close();
            statement.close();
            conexion.close();

            System.out.println("Conexion cerrada");

        } catch (ClassNotFoundException e) {
            System.out.println("Error Driver: " + e.getMessage());

        } catch (SQLException e) {
            System.out.println("Error SQL: " + e.getMessage());
        }
    }
}