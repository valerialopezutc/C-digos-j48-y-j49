import javax.swing.*;
import java.awt.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
/* JSlider
    Es el componente gráfico de la barra deslizante.
    Le indicamos su valor mínimo, máximo y dónde debe arrancar.
- El Contrato (ChangeListener): Es la interfaz encargada
    de escuchar cambios continuos de estado.
- slider.getValue(): Es el método que le pregunta en
    tiempo real a la barra en qué número exacto se
    encuentra posicionada la perilla.
*/
public class J48 {
    public static void main(String[] args) {
        // 1. Creamos la ventana principal
        JFrame ventana = new JFrame("j48_ControlDeslizante - Ajuste de Audio");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(480, 260);
        ventana.setLayout(new FlowLayout());
        ventana.setLocationRelativeTo(null);
        // 2. Creamos el primer control deslizante
        JSlider deslizador = new JSlider(0, 200, 100);
        deslizador.setMajorTickSpacing(50);
        deslizador.setPaintTicks(true);
        deslizador.setPaintLabels(true);
        JLabel etiqueta = new JLabel("Nivel de volumen: 100");
        // 3. Creamos el segundo control deslizante
        JSlider deslizador2 = new JSlider(-10, 10, 0);
        deslizador2.setMajorTickSpacing(5);
        deslizador2.setPaintTicks(true);
        deslizador2.setPaintLabels(true);
        JLabel etiqueta2 = new JLabel("Balance actual: 0");
        // -----------------
        // 4. PROGRAMANDO EL CHANGEListener DEL PRIMER SLIDER
        // -----------------
        deslizador.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                int valorActual = deslizador.getValue();
                etiqueta.setText("Nivel de volumen: " + valorActual);
            }
        });
        // -----------------
        // 5. PROGRAMANDO EL CHANGEListener DEL SEGUNDO SLIDER
        // -----------------
        deslizador2.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                int valorActual2 = deslizador2.getValue();
                etiqueta2.setText("Balance actual: " + valorActual2);
            }
        });
        // 6. Añadimos los elementos ordenadamente a la ventana
        ventana.add(new JLabel("Control de volumen (0 a 200):"));
        ventana.add(deslizador);
        ventana.add(etiqueta);
        ventana.add(new JLabel("Control de balance (-10 a 10):"));
        ventana.add(deslizador2);
        ventana.add(etiqueta2);
        // 7. Hacemos visible la ventana
        ventana.setVisible(true);
    }
}