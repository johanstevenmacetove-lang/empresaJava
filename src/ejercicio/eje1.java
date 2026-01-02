package ejercicio;

import java.sql.*;

public class eje1 {

    public static void main(String[] args) {

    	String url = "jdbc:mysql://127.0.0.1:3306/empresajava_dam";
        String usuario = "johan";
        String contraseña = "0000";

        // Consulta SQL
        String sql = "SELECT * FROM empleados"; 
        // Try-with-resources para cerrar todo automáticamente
        try (Connection conexion = DriverManager.getConnection(url, usuario, contraseña);
             Statement sentencia = conexion.createStatement();
             ResultSet resultado = sentencia.executeQuery(sql)) {

            System.out.println("Conexión exitosa\n");

            // Mostrar resultados
            while (resultado.next()) {
                int emp_no = resultado.getInt("emp_no");
                String apellido = resultado.getString("apellido");
                String oficio = resultado.getString("oficio");
                double salario = resultado.getDouble("salario");
                int dept_no = resultado.getInt("dept_no");

                System.out.println(emp_no + " - " + apellido + " - " + oficio + " - " + salario + " - " + dept_no);
            }

        } catch (SQLException e) {
            System.out.println("Conexión incorrecta");
            e.printStackTrace();
        }
    }
}
