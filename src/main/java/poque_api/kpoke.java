
package poque_api;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import org.json.JSONObject;
        
        
public class kpoke {
   
public void MostrarPoke(JTable tbpokemon, JTextField buscar, JTextField Nombre, JTextField Peso, JTextField Altura, JTextField base_experience, JLabel foto, JLabel foto1 ) {
    
    DefaultTableModel modelo = new DefaultTableModel();
    String[] nombresColumas = {"Nombre","Peso","Altura"};
    modelo.setColumnIdentifiers(nombresColumas);
        
    tbpokemon.setModel(modelo);
    
    try{
        URL ur = new URL("https://pokeapi.co/api/v2/pokemon/"+ buscar.getText());
        
        HttpURLConnection conn = (HttpURLConnection) ur.openConnection();
        
        conn.setRequestMethod("GET");
        
        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();     
        String line;
        
    while ((line = reader.readLine()) != null) {
    response.append(line);

    }
    reader.close();    
        
        JSONObject jm = new JSONObject(response.toString());
        String name = jm.getString("name");
        int weight = jm.getInt("weight");
        int  height = jm.getInt("height");
        int experience = jm.getInt("base_experience");
    
        modelo.addRow(new Object[]{name,weight,height});
        
        Nombre.setText(name);
        Peso.setText(String.valueOf(weight));
        Altura.setText(String.valueOf(height));
        base_experience.setText(String.valueOf(experience));
        
        
        
        String imgeUrl = jm.getJSONObject("sprites").getString("front_default");
        
        ImageIcon ico =new ImageIcon(new URL(imgeUrl));
        
        foto.setIcon(ico);
        
        
        String imgeUr = jm.getJSONObject("sprites").getString("front_shiny");
        
        ImageIcon ic =new ImageIcon(new URL(imgeUr));
        
        foto1.setIcon(ic);
         
    }catch(Exception e){
    
      JOptionPane.showMessageDialog(null,"Insegese Solo Id o Nombre del Pokemon error:" +e.toString() );
        
    }
    }

}
