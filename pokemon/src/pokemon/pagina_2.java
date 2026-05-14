package pokemon;

//Librerías
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class pagina_2 extends JFrame {		//Declara que pagina_2 es una ventana

    private static final long serialVersionUID = 1L;		//Identificador para la serialización de la ventana
    private JPanel contentPane;		
    private String usuarioSesion;		//Guarda el nombre de usuario de la sesión.

    public pagina_2(String usuario) {		//Constructor que recibe el nombre de usuario de la pagina anterior.
    	
        this.usuarioSesion = usuario;		//Guarda el usuario como atributo interno.
        
        setTitle("Menú Principal - Pokémon");		//Título de ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);		
        setBounds(100, 100, 450, 450); //Posición y tamaño. Se ha aumentado un poco la altura de la preestablecida.
        contentPane = new JPanel();	
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));		//Bordes
        setContentPane(contentPane);		
        contentPane.setLayout(null);			
        
        JLabel lblTitulo = new JLabel("PANEL DE CONTROL");		//Título del panel, etiqueta de texto
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);		//Alineamiento centrado
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));				//Tipografía
        lblTitulo.setBounds(110, 20, 230, 30);												//Posición y tamaño
        contentPane.add(lblTitulo);															//Añade la etiqueta al panel

        JLabel lblBienvenida = new JLabel("Bienvenido, entrenador: " + usuarioSesion);	//Texto inicial
        lblBienvenida.setForeground(new Color(0, 102, 204));
        lblBienvenida.setHorizontalAlignment(SwingConstants.CENTER);
        lblBienvenida.setFont(new Font("Tahoma", Font.ITALIC, 14));
        lblBienvenida.setBounds(50, 60, 350, 25);
        contentPane.add(lblBienvenida);

        // --- BOTÓN 1: BUSCAR --- (Pagina 3)
        JButton btnBuscar = new JButton("Buscar Pokémon");
        btnBuscar.setBounds(120, 110, 200, 45);
        btnBuscar.addActionListener(e -> {
            new pagina_3(usuarioSesion).setVisible(true);
            dispose();
        });
        contentPane.add(btnBuscar);

        // --- BOTÓN 2: MODIFICAR / ELIMINAR (Página 4) ---
        JButton btnGestionar = new JButton("Modificar / Eliminar");
        btnGestionar.setBounds(120, 175, 200, 45);
        btnGestionar.addActionListener(e -> {
            new pagina_4(usuarioSesion).setVisible(true);
            dispose();
        });
        contentPane.add(btnGestionar);

        // --- BOTÓN 3: CREAR NUEVO (Página 6) ---
        JButton btnCrear = new JButton("Crear Pokémon");
        btnCrear.setBounds(120, 240, 200, 45);
        btnCrear.addActionListener(e -> {
            new pagina_6(usuarioSesion).setVisible(true);
            dispose();
        });
        contentPane.add(btnCrear);

        // --- BOTÓN SALIR ---
        JButton btnVolver = new JButton("← Cerrar Sesión");
        btnVolver.setForeground(new Color(153, 0, 0));
        btnVolver.setBounds(10, 370, 140, 30);
        btnVolver.addActionListener(e -> {
            new pagina_1().setVisible(true);
            dispose();
        });
        contentPane.add(btnVolver);
    }
}