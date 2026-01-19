
package reto6;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author btrod
 */
class LecturaBufferedReader {
    public static void main(String[] args) throws FileNotFoundException, IOException{
        
    
 
        //Creamos el lector del archivo
        BufferedReader fichero= new BufferedReader(new FileReader("codigoFuente.txt"));
        
        //Comparamos linea a linea las palabras buscadas con contains.
        String linea;
        while((linea = fichero.readLine())!=null){
            
         System.out.println(linea);
         
         if (linea.contains("display:none")){
             System.out.println("Black SEO detectado, palabras claves ocultas");
         }
         else if(linea.contains("font-size:0px")){
             System.out.println("Black SEO detectado, Texto invisible");
         }
         else if(linea.contains("visibility:hidden")){
             System.out.println("Black SEO detectado, enlace Spam");
         }
         else{
             System.out.println("Black SEO no detectado");
         }
        }
        
    }
}
