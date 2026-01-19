/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reto5;

import java.sql.*;
import java.util.Scanner;

/*
 * @author btrod
 */
public class Principal {

    public static void main(String[] args) throws SQLException {
        //Establecemos conexion con ferreteria

        String url = "jdbc:mysql://localhost:3306/ferreteria";
        Connection con = DriverManager.getConnection(url, "ferreteria_user", "ferreteria123");

        System.out.println("Conexion correcta");

       
        
        //Creo un Statement para manipular la base de datos
        Statement sentencia = con.createStatement();
        
        //Crear un prcedimiento almacenado
        try{
            sentencia.execute("DROP PROCEDURE IF EXISTS insertarArticulo");
        } catch (SQLException e){
            
        }
        
        String sqlProce = """
                          CREATE PROCEDURE insertarArticulo (
                                                        IN p_idArticulo INT,
                                                        IN p_descripcion VARCHAR(40),
                                                        IN p_pvp DECIMAL(12, 2),
                                                        IN p_stock INT
                                                    )
                                                    BEGIN
                                              
                                                            INSERT INTO articulos (idArticulo, descripcion, pvp, stock)
                                                            VALUES (p_idArticulo, p_descripcion, p_pvp, p_stock);
                                                    END
                          """;
        
        sentencia.execute(sqlProce);
        System.out.println("Procedimiento creado");
        
        //Borramos registros
        try {
            String sqlBorrado = "DELETE FROM articulos";
            sentencia.executeUpdate(sqlBorrado);
            System.out.println("Se han borrado los registro(s)");
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }

        //Insertamos resgistros
        try {
            String sql1 = "INSERT IGNORE INTO articulos VALUES (1,'alicate',12.50,7)";
            String sql2 = "INSERT IGNORE INTO articulos VALUES (2,'llave allen',1.99,12)";
            String sql3 = "INSERT IGNORE INTO articulos VALUES (3,'destornillador estrella',3.60,10)";

            sentencia.executeUpdate(sql1);
            System.out.println("Se ha insertado el registro");
            sentencia.executeUpdate(sql2);
            System.out.println("Se ha insertado el registro");
            sentencia.executeUpdate(sql3);
            System.out.println("Se ha insertado el registro");
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }

        //imprimir registros de la tabla articulos
        imprimirRegistros(con);

        //modificar un registro por id
        try {
            String sql4 = "UPDATE articulos SET descripcion = 'destornillador plano' WHERE idArticulo = 3";
            sentencia.executeUpdate(sql4);
            System.out.println("Registro modificado");
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        imprimirRegistros(con);

        //Pedimos datos al usuario para insertar un registro
        String sqlP1 = "INSERT IGNORE INTO articulos VALUES (?,?,?,?)";

        Scanner teclado = new Scanner(System.in);

        //Pedimos el id
        System.out.println("Dime el número de id del articulo: ");
        int idArticulo = teclado.nextInt();

        //Pedimos la descripcion
        System.out.println("Dime la descripcion del articulo: ");
        String descripcion = teclado.next();

        //Pedimos precio
        System.out.println("Dime el precio del articulo: ");
        float pvp = teclado.nextFloat();

        //Pedimos la cantidad de articulos que hay en el almacen
        System.out.println("Dime la cantidad de articulos que hay en el almacen: ");
        int stock = teclado.nextInt();

        try (PreparedStatement sentenciaP1 = con.prepareStatement(sqlP1)) {
            sentenciaP1.setInt(1, idArticulo);
            sentenciaP1.setString(2, descripcion);
            sentenciaP1.setFloat(3, pvp);
            sentenciaP1.setInt(4, stock);
            sentenciaP1.executeUpdate();
            System.out.println("Registro insertado");
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }

        imprimirRegistros(con);

        //Pedir datos al usuario para mostrar por ID
        System.out.println("Diga el id del articulo que desea ver: ");
        int idArt = teclado.nextInt();
        String sql5 = "SELECT * FROM articulos WHERE idArticulo =?";
        try (PreparedStatement sentenciaP2 = con.prepareStatement(sql5)) {
            sentenciaP2.setInt(1, idArt);
            try (ResultSet cursorP = sentenciaP2.executeQuery()) {
                if (cursorP.next()) {
                    System.out.println("Registro encontrado");
                    System.out.println("idArticulo " + cursorP.getInt(1)
                            + ", descripcion: " + cursorP.getString(2)
                            + ", pvp: " + cursorP.getFloat(3)
                            + ", stock: " + cursorP.getInt(4));
                } else {
                    System.out.println("Articulo no encontrado");
                }
            }
        }

        //Pedir ID al usuario para borrar un registro
        System.out.println("Diga el id del articulo que desea borrar: ");
        idArt = teclado.nextInt();
        String sql6 = "DELETE FROM articulos WHERE idArticulo =?";
        try (PreparedStatement sentenciaP3 = con.prepareStatement(sql6)) {
            sentenciaP3.setInt(1, idArt);
            sentenciaP3.executeUpdate();

            System.out.println("Registro borrado");

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        
        imprimirRegistros(con);
        
        //Llamar al procedimiento almacenado con datos que se piden al usuario
        //Pedimos el id
        System.out.println("Dime el id del articulo que desea insertar: ");
        idArticulo = teclado.nextInt();

        //Pedimos la descripcion
        System.out.println("Dime la descripcion del articulo: ");
        descripcion = teclado.next();

        //Pedimos precio
        System.out.println("Dime el precio del articulo: ");
        pvp = teclado.nextFloat();

        //Pedimos la cantidad de articulos que hay en el almacen
        System.out.println("Dime la cantidad de articulos que hay en el almacen: ");
        stock = teclado.nextInt();
        
        //Llamada al procedimiento
        String sqlCall = "{call insertarArticulo (?,?,?,?)}";
        
        try (CallableStatement sentenciaCall = con.prepareCall(sqlCall)){
            sentenciaCall.setInt(1, idArticulo);
            sentenciaCall.setString(2, descripcion);
            sentenciaCall.setFloat(3, pvp);
            sentenciaCall.setInt(4, stock);
            sentenciaCall.execute();
            System.out.println("Articulo insertado");
        }
        
        imprimirRegistros(con);
        
        sentencia.close();
        con.close();
    }

    //Creamos un metodo estatico para imprimir los registros de la tabla articulo ya debe hacerse continuamente
    public static void imprimirRegistros(Connection con) throws SQLException {
        String sqlSelect = "SELECT * FROM articulos";
        try (Statement sentencia = con.createStatement(); ResultSet cursor = sentencia.executeQuery(sqlSelect)) {

            int reg = 0;
            while (cursor.next()) {

                reg++;
                int idArticulo = cursor.getInt("idArticulo");
                String descripcion = cursor.getString(2);
                float pvp = cursor.getFloat(3);
                int stock = cursor.getInt(4);
                System.out.println(idArticulo + " - " + descripcion + " - " + pvp + " - " + stock);

            }
            System.out.println("Tenía " + reg + " registros");
            sentencia.close();
        }

    }
}
