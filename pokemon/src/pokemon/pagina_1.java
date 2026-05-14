package pokemon;

//Importamos las líbrerías y la clase métodos.
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import App.Métodos;

//Declaramos que la clase es una ventana, con un panel principal (donde irán los elementos)
//y un campo de texto con el nombre de la ventana.
public class pagina_1 extends JFrame {
    private JPanel contentPane;
    private JTextField txtUsuario;

    //Creamos un main como punto de entrada.
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {	//Ejecuta la creación de la ventana
            try {
                new pagina_1().setVisible(true);			//Crea pagina_1 y la muestra con el setVisible.
            } catch (Exception e) { e.printStackTrace(); }		//Plantea una excepción en caso de falla
        });
    }
    
    //CONSTRUCTOR DE PAGINA_1

    public pagina_1() {		
        setTitle("Conexión Pokémon");			//Título de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);	//Cierre del programa cuando se cierre la ventana.
        setBounds(100, 100, 400, 250);		//Posición (x, y) y tamaño ( x · y px)
        contentPane = new JPanel();			//Crea el panel principal
        contentPane.setLayout(null);			//Desactiva los Layout automáticos, dejándolo solo con posiciones absolutas.
        setContentPane(contentPane);		//Panel como contenido de la ventana

        JLabel lbl = new JLabel("Usuario SQL:");		//Etiqueta de texto, que contiene literalmente "Usuario SQL:"
        lbl.setBounds(50, 50, 100, 20);			
        contentPane.add(lbl);							//Añade la etiqueta (texto) al panel

        txtUsuario = new JTextField();			//Campo de texto donde escribe el usuario
        txtUsuario.setBounds(150, 50, 150, 25);		
        contentPane.add(txtUsuario);				//Lo añade al panel

        JButton btnConectar = new JButton("Conectar");		//Botón Conectar (entre paréntesis el texto con el que aparece)
        btnConectar.setBounds(130, 120, 120, 30);			
        btnConectar.addActionListener(e -> {				//Acción al hacer clic:
            String user = txtUsuario.getText();							//Lee texto del campo
            
            Métodos db = new Métodos();								//Crea instancia para conectar con la base de datos.
            db.conectar(user); 													//Llama al método conectar, y al usuario que se ha introducido.

            if (db.conexion != null) {						//En caso de que se realice la conexión, abre la siguiente página (manteniendo el usuario) y cierrra la actual.
                
                new pagina_2(user).setVisible(true);			
                dispose();													
            } else {			//En caso de que no se realice la conexión, salta el mensaje de error
                JOptionPane.showMessageDialog(this, "Error: No se pudo conectar a la DB");
            }
        });
        contentPane.add(btnConectar);			//Añade el botón a la ventana.
    }
}