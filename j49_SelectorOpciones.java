import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/* ¿Qué conceptos nuevos aprendemos aquí?
- JComboBox<String>: Es la lista desplegable clásica de
    las interfaces gráficas.
- comboLenguajes.getSelectedItem(): Obtiene la opción
    seleccionada de la primera lista.
- comboSistemas.getSelectedItem(): Obtiene la opción
    seleccionada de la segunda lista.
- comboBasesDatos.getSelectedItem(): Obtiene la opción
    seleccionada de la tercera lista.
- ActionListener: Detecta cuando el usuario cambia
    una opción en cualquiera de las listas.
*/
public class J49 {
    public static void main(String[] args) {
        // 1. Creamos la ventana principal
        JFrame ventana = new JFrame("j49_SelectorOpciones - Menú Desplegable");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(450, 320);
        ventana.setLayout(new FlowLayout());
        ventana.setLocationRelativeTo(null);
        // 2. Creamos los elementos de la primera lista
        String[] lenguajes = {
                "Java", "Python", "JavaScript", "C++", "Ruby"
        };
        // Creamos el primer JComboBox
        JComboBox<String> comboLenguajes = new JComboBox<>(lenguajes);
        JLabel etiqueta = new JLabel("Selecciona un lenguaje de la lista.");
        // 3. Creamos los elementos de la segunda lista
        String[] sistemas = {
                "Windows", "Linux", "macOS", "Android", "iOS"
        };
        // Creamos el segundo JComboBox
        JComboBox<String> comboSistemas = new JComboBox<>(sistemas);
        JLabel etiqueta2 = new JLabel("Selecciona un sistema operativo.");
        // 4. Creamos los elementos de la tercera lista
        String[] basesDatos = {
                "MySQL", "PostgreSQL", "MongoDB", "SQLite", "Oracle"
        };
        // Creamos el tercer JComboBox
        JComboBox<String> comboBasesDatos = new JComboBox<>(basesDatos);
        JLabel etiqueta3 = new JLabel("Selecciona una base de datos.");
        // --------------------
        // 5. PROGRAMANDO EL EVENTO DE LA PRIMERA LISTA
        // --------------------
        comboLenguajes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Obtenemos el elemento seleccionado
                String seleccionado = (String) comboLenguajes.getSelectedItem();
                // Actualizamos la etiqueta
                etiqueta.setText("Has elegido el lenguaje: " + seleccionado);
            }
        });
        // --------------------
        // 6. PROGRAMANDO EL EVENTO DE LA SEGUNDA LISTA
        // --------------------
        comboSistemas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Obtenemos el sistema operativo seleccionado
                String seleccionado2 = (String) comboSistemas.getSelectedItem();
                // Actualizamos la segunda etiqueta
                etiqueta2.setText("Has elegido el sistema: " + seleccionado2);
            }
        });
        // --------------------
        // 7. PROGRAMANDO EL EVENTO DE LA TERCERA LISTA
        // --------------------
        comboBasesDatos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Obtenemos la base de datos seleccionada
                String seleccionado3 = (String) comboBasesDatos.getSelectedItem();
                // Actualizamos la tercera etiqueta
                etiqueta3.setText("Has elegido la base de datos: " + seleccionado3);
            }
        });
        ventana.add(new JLabel("Lenguaje favorito:"));
        ventana.add(comboLenguajes);
        ventana.add(etiqueta);
        ventana.add(new JLabel("Sistema operativo favorito:"));
        ventana.add(comboSistemas);
        ventana.add(etiqueta2);
        ventana.add(new JLabel("Base de datos favorita:"));
        ventana.add(comboBasesDatos);
        ventana.add(etiqueta3);
        ventana.setVisible(true);
    }
}