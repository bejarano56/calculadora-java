import java.awt.*;
import java.awt.event.*;

public class calculadora extends Frame implements ActionListener {
    private TextField txtNumero1, txtNumero2;
    private Choice choiceOperacion;
    private Button btnCalcular;
    private Label lblResultado;

    public calculadora() {
        setTitle("Calculadora ");
        setSize(400, 250);
        setLayout(new GridLayout(3, 1))
        Panel panelNumeros = new Panel();
        panelNumeros.add(new Label("Número 1:"));
        txtNumero1 = new TextField(10);
        panelNumeros.add(txtNumero1);

        panelNumeros.add(new Label("Número 2:"));
        txtNumero2 = new TextField(10);
        panelNumeros.add(txtNumero2);

        add(panelNumeros);

        Panel panelOperacion = new Panel();
        choiceOperacion = new Choice();
        choiceOperacion.add("Suma");
        choiceOperacion.add("Resta");
        choiceOperacion.add("Multiplicación");
        choiceOperacion.add("División");
        panelOperacion.add(choiceOperacion);

        btnCalcular = new Button("Calcular");
        btnCalcular.addActionListener(this);
        panelOperacion.add(btnCalcular);

        add(panelOperacion);

        Panel panelResultado = new Panel(new BorderLayout());
        lblResultado = new Label("Resultado: ");
        lblResultado.setAlignment(Label.CENTER); 
        panelResultado.add(lblResultado, BorderLayout.CENTER);
        add(panelResultado);

        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        setLocation((screenSize.width - getWidth()) / 2, 
                    (screenSize.height - getHeight()) / 2);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double num1 = Double.parseDouble(txtNumero1.getText());
            double num2 = Double.parseDouble(txtNumero2.getText());
            double resultado = 0;

            String operacion = choiceOperacion.getSelectedItem();

            switch (operacion) {
                case "Suma":
                    resultado = num1 + num2;
                    break;
                case "Resta":
                    resultado = num1 - num2;
                    break;
                case "Multiplicación":
                    resultado = num1 * num2;
                    break;
                case "División":
                    if (num2 == 0) {
                        lblResultado.setText("Resultado: No se puede dividir entre 0");
                        return;
                    }
                    resultado = num1 / num2;
                    break;
            }

            lblResultado.setText("Resultado: " + resultado);
            validate(); 

        } catch (NumberFormatException ex) {
            lblResultado.setText("Resultado: Ingrese solo números válidos.");
        }
    }

    public static void main(String[] args) {
        new calculadora();
    }
}
