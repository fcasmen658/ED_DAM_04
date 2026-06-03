import java.awt.BorderLayout;
import org.eclipse.swt.SWT;
import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Text;
import javax.swing.JOptionPane;

/**
 * Calculadora gráfica implementada con SWT (Standard Widget Toolkit).
 * <p>
 * Permite realizar las operaciones aritméticas básicas: suma, resta,
 * multiplicación y división sobre números enteros de hasta {@value #MAX_DIGITS} dígitos.
 * </p>
 *
 * @author ED_DAM_04
 * @version 1.0
 */
public class Calculadora {

    /** Número máximo de dígitos que puede mostrar la pantalla. */
    final int MAX_DIGITS = 5;

    /** Modo en el que el usuario está introduciendo un número. */
    final int MODE_ENTRADA = 0;

    /** Modo en el que se muestra un resultado de una operación. */
    final int MODE_RESULTADO = 1;

    /** Modo actual de la calculadora ({@link #MODE_ENTRADA} o {@link #MODE_RESULTADO}). */
    int modo;

    /** Último dígito introducido por el usuario. */
    int digito;

    /** Primer operando de la operación aritmética. */
    int valor1;

    /** Segundo operando de la operación aritmética. */
    int valor2;

    /** Símbolo de la operación pendiente de ejecutar ({@code "+"}, {@code "-"}, {@code "*"}, {@code "/"} o {@code "null"}). */
    String operacion;

    /**
     * Indica si el campo de texto debe reiniciarse antes de añadir el próximo dígito.
     * Se activa tras mostrar un resultado o al seleccionar un operador.
     */
    boolean inicializa_resultado;

    /** Campo de texto SWT que muestra el número actual o el resultado de la operación. */
    private static Text texto_resultado;

    /**
     * Construye una nueva instancia de {@code Calculadora}.
     * <p>
     * Inicializa el estado interno de la calculadora y, opcionalmente,
     * muestra la interfaz gráfica SWT.
     * </p>
     *
     * @param gui {@code true} para mostrar la ventana gráfica; {@code false} para uso sin interfaz.
     */
    public Calculadora(boolean gui) {

        //Inicialización de las variables.
        inicializa();

        if (gui==true) dibujaCalculadora();

    }

    /**
     * Construye y muestra la ventana principal de la calculadora con todos sus botones.
     * <p>
     * Crea los botones numéricos (0-9), los botones de operación (+, -, *, /),
     * el botón de igual (=) y el campo de texto de resultado, y abre el bucle
     * de eventos SWT.
     * </p>
     */
    private void dibujaCalculadora() {

        Display display = Display.getDefault();
        Shell shlCalculadora = new Shell();
        shlCalculadora.setSize(259, 250);
        shlCalculadora.setText("Calculadora");

        //------------------------------------------------ -
        //Números
        //------------------------------------------------ -

        //botón con el número 0
        Button button_0 = new Button(shlCalculadora, SWT.NONE);
        button_0.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                anadeNuevoDigito(0);
            }
        });
        button_0.setText("0");
        button_0.setBounds(23, 163, 40, 33);

        //botón con el número 1
        Button button_1 = new Button(shlCalculadora, SWT.NONE);
        button_1.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                anadeNuevoDigito(1);
            }
        });
        button_1.setText("1");
        button_1.setBounds(23, 124, 40, 33);

        //botón con el número 2
        Button button_2 = new Button(shlCalculadora, SWT.NONE);
        button_2.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                anadeNuevoDigito(2);
            }
        });
        button_2.setText("2");
        button_2.setBounds(69, 124, 40, 33);

        //botón con el número 3
        Button button_3 = new Button(shlCalculadora, SWT.NONE);
        button_3.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                anadeNuevoDigito(3);
            }
        });
        button_3.setText("3");
        button_3.setBounds(115, 124, 40, 33);

        //botón con el número 4
        Button button_4 = new Button(shlCalculadora, SWT.NONE);
        button_4.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                anadeNuevoDigito(4);
            }
        });
        button_4.setText("4");
        button_4.setBounds(23, 85, 40, 33);

        //botón con el número 5
        Button button_5 = new Button(shlCalculadora, SWT.NONE);
        button_5.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                anadeNuevoDigito(5);
            }
        });
        button_5.setText("5");
        button_5.setBounds(69, 85, 40, 33);

        //botón con el número 6
        Button button_6 = new Button(shlCalculadora, SWT.NONE);
        button_6.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                anadeNuevoDigito(6);
            }
        });
        button_6.setText("6");
        button_6.setBounds(115, 85, 40, 33);

        //botón con el número 7
        Button button_7 = new Button(shlCalculadora, SWT.NONE);
        button_7.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                anadeNuevoDigito(7);
            }
        });
        button_7.setText("7");
        button_7.setBounds(23, 46, 40, 33);

        //botón con el número 8
        Button button_8 = new Button(shlCalculadora, SWT.NONE);
        button_8.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                anadeNuevoDigito(8);
            }
        });
        button_8.setBounds(69, 46, 40, 33);
        button_8.setText("8");

        //botón con el número 9
        Button button_9 = new Button(shlCalculadora, SWT.NONE);
        button_9.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                anadeNuevoDigito(9);
            }
        });
        button_9.setText("9");
        button_9.setBounds(115, 46, 40, 33);

        //------------------------------------------------ -
        //Operaciones
        //------------------------------------------------ -

        //botón con la operacion de división
        Button button_12 = new Button(shlCalculadora, SWT.NONE);
        button_12.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                ejecutarOperador("/");
            }
        });
        button_12.setText("/");
        button_12.setBounds(178, 46, 40, 33);

        //botón con la operacion de multiplicación
        Button button_13 = new Button(shlCalculadora, SWT.NONE);
        button_13.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                ejecutarOperador("*");
            }
        });
        button_13.setText("*");
        button_13.setBounds(178, 85, 40, 33);

        //botón con la operacion de suma
        Button button_14 = new Button(shlCalculadora, SWT.NONE);
        button_14.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                ejecutarOperador("+");
            }
        });
        button_14.setText("+");
        button_14.setBounds(178, 124, 40, 33);

        //botón con la operacion de resto
        Button button_15 = new Button(shlCalculadora, SWT.NONE);
        button_15.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                ejecutarOperador("-");
            }
        });
        button_15.setText("-");
        button_15.setBounds(178, 163, 40, 33);

        //botón con la operacion de igual
        Button button_11 = new Button(shlCalculadora, SWT.NONE);
        button_11.addSelectionListener(new SelectionAdapter() {
            @Override
            public void widgetSelected(SelectionEvent e) {
                ejecutarIgual();
            }
        });
        button_11.setText("=");
        button_11.setBounds(69, 163, 86, 33);

        //Texto donde se visualiza el resultado
        texto_resultado = new Text(shlCalculadora, SWT.BORDER);
        texto_resultado.setText("0");
        texto_resultado.setBounds(22, 19, 196, 21);

        shlCalculadora.open();
        shlCalculadora.layout();
        while (!shlCalculadora.isDisposed()) {
            if (!display.readAndDispatch()) {
                display.sleep();
            }
        }
    }

    /**
     * Reinicia la calculadora a su estado inicial.
     * <p>
     * Establece {@link #operacion} a {@code "null"}, ambos operandos a {@code 0},
     * el modo a {@link #MODE_ENTRADA} y activa la bandera {@link #inicializa_resultado}.
     * </p>
     */
    public void inicializa() {
        operacion = "null";
        valor1 = 0;
        valor2 = 0;
        modo = MODE_ENTRADA;
        inicializa_resultado = true;
    }

    /**
     * Devuelve el contenido actual del campo de texto de resultado como cadena.
     *
     * @return texto mostrado en la pantalla de la calculadora.
     */
    public String getResultadoString() {
        return texto_resultado.getText();
    }

    /**
     * Establece el texto mostrado en la pantalla de la calculadora.
     *
     * @param s cadena que se mostrará en el campo de resultado.
     */
    public void setResultadoString(String s) {
        texto_resultado.setText(s);
    }

    /**
     * Devuelve el valor numérico entero mostrado actualmente en la pantalla.
     *
     * @return valor entero del texto de resultado.
     * @throws NumberFormatException si el texto de la pantalla no es un número entero válido.
     */
    public int getResultadoInt() {
        String resultado = texto_resultado.getText();
        return Integer.parseInt(resultado);
    }

    /**
     * Añade un nuevo dígito al número que se está introduciendo.
     * <p>
     * Si la bandera {@link #inicializa_resultado} está activa, limpia la pantalla antes
     * de añadir el dígito. No se permite superar {@link #MAX_DIGITS} dígitos.
     * Los ceros a la izquierda se eliminan automáticamente.
     * </p>
     *
     * @param digito dígito a añadir (0-9).
     */
    public void anadeNuevoDigito(int digito) {
        if (inicializa_resultado)
            setResultadoString("");

        String inputString = getResultadoString();

        if (inputString.indexOf("0") == 0){
            inputString = inputString.substring(1);
        }

        if ((!inputString.equals("0") || digito > 0) && inputString.length() < MAX_DIGITS){
            setResultadoString(inputString + digito);
        }

        modo = MODE_ENTRADA;
        inicializa_resultado = false;
    }

    /**
     * Registra un operador aritmético y, si ya había una operación pendiente,
     * la ejecuta encadenando el resultado como primer operando.
     * <p>
     * Si no hay operación anterior ({@code operacion.equals("null")}), simplemente
     * almacena el valor actual como {@link #valor1}. De lo contrario, calcula el
     * resultado parcial y lo usa como nuevo {@link #valor1}.
     * </p>
     *
     * @param new_operacion símbolo del operador seleccionado ({@code "+"}, {@code "-"},
     *                      {@code "*"} o {@code "/"}).
     */
    public void ejecutarOperador(String new_operacion) {

        int resultado;

        if (operacion.equals("null"))
        {
            resultado = getResultadoInt();
            valor1 = resultado;
        }

        else
        {
            valor2 = getResultadoInt();
            resultado = ejecutarOperacion();
            muestraResultado(resultado);
            valor1 = resultado;
        }

        inicializa_resultado = true;
        operacion = new_operacion;
    }

    /**
     * Ejecuta la operación pendiente con el segundo operando actual y muestra el resultado.
     * <p>
     * Toma {@link #valor2} del campo de texto, calcula la operación con
     * {@link #ejecutarOperacion()} y llama a {@link #muestraResultado(int)}.
     * Tras mostrar el resultado, reinicia {@link #operacion} a {@code "null"}.
     * </p>
     */
    public void ejecutarIgual(){
        int resultado = 0;

        valor2 = getResultadoInt();
        resultado = ejecutarOperacion();
        muestraResultado(resultado);

        operacion = "null";
    }

    /**
     * Calcula el resultado de la operación almacenada en {@link #operacion}
     * utilizando {@link #valor1} y {@link #valor2}.
     * <p>
     * En caso de división por cero, muestra un diálogo de error, reinicia el estado
     * interno y devuelve {@code 0}.
     * </p>
     *
     * @return resultado entero de la operación aritmética, o {@code 0} si ocurre
     *         una división por cero o la operación no es reconocida.
     */
    public int ejecutarOperacion() {
        int resultado = 0;

        if (operacion.equals("/"))
        {

            if (valor2 == 0)
            {
                JOptionPane.showMessageDialog(null, "No se puede dividir por cero", "Error", JOptionPane.ERROR_MESSAGE);
                operacion = "null";
                valor1 = 0;
                modo = MODE_ENTRADA;
                inicializa_resultado = true;
            }
            else
                resultado = valor1 / valor2;
        }

        if (operacion.equals("*"))
            resultado = valor1 * valor2;

        if (operacion.equals("-"))
            resultado = valor1 - valor2;

        if (operacion.equals("+"))
            resultado = valor1 + valor2;

        return resultado;
    }

    /**
     * Muestra el resultado en la pantalla y actualiza el estado de la calculadora.
     * <p>
     * Convierte {@code resultado} a cadena, lo establece en {@link #texto_resultado},
     * almacena el valor en {@link #valor1}, cambia el modo a {@link #MODE_RESULTADO}
     * y activa {@link #inicializa_resultado} para que el próximo dígito limpie la pantalla.
     * </p>
     *
     * @param resultado valor entero que se mostrará como resultado de la operación.
     */
    public void muestraResultado(int resultado) {
        setResultadoString(Integer.toString(resultado));
        valor1 = resultado;
        modo = MODE_RESULTADO;
        inicializa_resultado = true;
    }

    /**
     * Punto de entrada principal de la aplicación.
     * <p>
     * Crea una instancia de {@code Calculadora} con la interfaz gráfica activada.
     * </p>
     *
     * @param args argumentos de la línea de comandos (no se utilizan).
     */
    public static void main(String args[]) {
        Calculadora calculadora = new Calculadora(true);
    }

}
