/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.lvpmgje.grafo_fx;

// Estructuras lineales
import com.lvpmgje.grafo_fx.estructuraslineales.listas.ListaSimple;
import com.lvpmgje.grafo_fx.estructuraslineales.colas.Cola;
import com.lvpmgje.grafo_fx.estructuraslineales.pilas.Pila;

// Estructuras no lineales
import com.lvpmgje.grafo_fx.estructurasnoLineales.arboles.ArbolBinario;
import com.lvpmgje.grafo_fx.estructurasnoLineales.grafos.Grafo;

// Algoritmos
import com.lvpmgje.grafo_fx.algoritmos.ordenamiento.Ordenamiento;
import com.lvpmgje.grafo_fx.algoritmos.busqueda.Busqueda;

// JavaFX
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Pos;
import javafx.geometry.Insets;

import java.util.Arrays;

public class Grafo_FX extends Application {

    private Stage escenario;

    // Estructuras de datos
    private ListaSimple lista = new ListaSimple();
    private Cola cola = new Cola();
    private Pila pila = new Pila();
    private ArbolBinario arbol = new ArbolBinario();
    private Grafo grafo;

    // Algoritmos
    private Ordenamiento ordenamiento = new Ordenamiento();
    private Busqueda busqueda = new Busqueda();

    // Colores de la aplicación
    private final String MORADO = "#80649A";
    private final String TEXTO = "#594B65";
    private final String FONDO = "#FFF9F8";
    private final String LAVANDA = "#EADDF3";

    @Override
    public void start(Stage stage) {

        escenario = stage;
        escenario.setTitle("Estructura y Organización de Datos");

        mostrarInicio();

        escenario.show();
    }

    // =====================================
    // ESTILO GENERAL
    // =====================================

    private VBox crearContenedor(String titulo) {

        Label encabezado = new Label(titulo);

        encabezado.setStyle(
                "-fx-font-size: 23px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #80649A;"
        );

        VBox layout = new VBox(18);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: #FFF9F8;");

        layout.getChildren().add(encabezado);

        return layout;
    }

    // =====================================
    // CREAR BOTONES
    // =====================================

    private Button crearBoton(String texto, Runnable accion) {

        Button boton = new Button(texto);

        boton.setPrefWidth(230);
        boton.setPrefHeight(40);

        boton.setStyle(
                "-fx-background-color: #EADDF3;" +
                "-fx-text-fill: #594B65;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 15;" +
                "-fx-border-color: #F2E6EF;" +
                "-fx-border-radius: 15;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(150,120,160,0.12), 8, 0, 0, 2);"
        );

        boton.setOnAction(e -> accion.run());

        return boton;
    }

    // =====================================
    // CREAR TARJETAS DEL MENU
    // =====================================

    private Button crearTarjeta(
            String texto,
            String color,
            Runnable accion) {

        Button boton = new Button(texto);

        boton.setPrefSize(230, 100);
        boton.setMinSize(210, 95);
        boton.setWrapText(true);
        boton.setAlignment(Pos.CENTER);

        boton.setStyle(
                "-fx-background-color: " + color + ";" +
                "-fx-text-fill: #72577F;" +
                "-fx-font-size: 16px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 22;" +
                "-fx-border-color: #F2E6EF;" +
                "-fx-border-radius: 22;" +
                "-fx-border-width: 1.5;" +
                "-fx-padding: 15;" +
                "-fx-cursor: hand;" +
                "-fx-effect: dropshadow(gaussian, rgba(150,120,160,0.15), 10, 0, 0, 3);"
        );

        boton.setOnAction(e -> accion.run());

        return boton;
    }

    // =====================================
    // CAMBIAR PANTALLA
    // =====================================

    private void cambiarPantalla(Parent layout) {

        estilizarControles(layout);

        Scene escena = new Scene(layout, 900, 600);

        escenario.setScene(escena);
        escenario.show();
    }

    // =====================================
    // ESTILO DE CAMPOS Y RESULTADOS
    // =====================================

    private void estilizarControles(Parent padre) {

        for (Node nodo : padre.getChildrenUnmodifiable()) {

            if (nodo instanceof TextField) {

                nodo.setStyle(
                        "-fx-background-color: white;" +
                        "-fx-border-color: #DCD2E8;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 10;" +
                        "-fx-font-size: 13px;"
                );

            } else if (nodo instanceof TextArea) {

                nodo.setStyle(
                        "-fx-control-inner-background: white;" +
                        "-fx-background-color: white;" +
                        "-fx-border-color: #DCD2E8;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-radius: 10;" +
                        "-fx-font-size: 13px;"
                );

            } else if (nodo instanceof Parent) {

                estilizarControles((Parent) nodo);
            }
        }
    }

    // =====================================
    // MOSTRAR ALERTAS
    // =====================================

    private void mostrarAlerta(String mensaje) {

        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("Información");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);

        alerta.showAndWait();
    }

    // =====================================
    // LEER NUMEROS
    // =====================================

    private Integer leerNumero(TextField campo) {

        try {

            if (campo.getText().trim().isEmpty()) {
                mostrarAlerta("Escribe un número.");
                return null;
            }

            return Integer.parseInt(campo.getText().trim());

        } catch (NumberFormatException e) {

            mostrarAlerta("Ingresa un número entero válido.");
            return null;
        }
    }

    // =====================================
    // MENU PRINCIPAL KAWAII
    // =====================================

    private void mostrarInicio() {

        BorderPane principal = new BorderPane();

        principal.setStyle("-fx-background-color: #FFF9F8;");

        // PANEL LATERAL

        VBox lateral = new VBox(25);

        lateral.setPrefWidth(255);
        lateral.setAlignment(Pos.TOP_CENTER);
        lateral.setPadding(new Insets(40, 18, 30, 18));

        lateral.setStyle(
                "-fx-background-color: #EADDF3;" +
                "-fx-background-radius: 0 28 28 0;"
        );

        Label decoracionSuperior = new Label("✿  ♡  ✧");

        decoracionSuperior.setStyle(
                "-fx-font-size: 22px;" +
                "-fx-text-fill: #A987B7;"
        );

        Label computadora = new Label("💻🎀");

        computadora.setStyle(
                "-fx-font-size: 58px;"
        );

        Label carita = new Label("૮ ˶ᵔ ᵕ ᵔ˶ ა");

        carita.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-text-fill: #9879A9;"
        );

        Label titulo = new Label(
                "Estructura y\norganización\nde datos"
        );

        titulo.setAlignment(Pos.CENTER);

        titulo.setStyle(
                "-fx-font-size: 22px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #795A91;" +
                "-fx-line-spacing: 5px;"
        );

        Label separador = new Label("♡  ───────  ♡");

        separador.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-text-fill: #B99BC8;"
        );

        Button inicio = crearTarjeta(
                "⌂   Inicio",
                "#DCCBEA",
                () -> mostrarInicio()
        );

        inicio.setPrefSize(190, 50);

        Label decoracionInferior = new Label(
                "🌷  ✧  ♡  ✧  🌷"
        );

        decoracionInferior.setStyle(
                "-fx-font-size: 18px;"
        );

        lateral.getChildren().addAll(
                decoracionSuperior,
                computadora,
                carita,
                titulo,
                separador,
                inicio,
                decoracionInferior
        );

        principal.setLeft(lateral);

        // CONTENIDO PRINCIPAL

        VBox contenido = new VBox(15);

        contenido.setAlignment(Pos.TOP_CENTER);
        contenido.setPadding(new Insets(25, 30, 25, 30));

        Label decoracion = new Label(
                "✧･ﾟ: *✧･ﾟ:*  ♡  *:･ﾟ✧*:･ﾟ✧"
        );

        decoracion.setStyle(
                "-fx-font-size: 16px;" +
                "-fx-text-fill: #C09CCB;"
        );

        Label bienvenida = new Label("¡Bienvenida! ♡");

        bienvenida.setStyle(
                "-fx-font-size: 34px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #89699E;"
        );

        Label subtitulo = new Label(
                "Un espacio bonito para aprender y crear"
        );

        subtitulo.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-text-fill: #A18DA7;"
        );

        Label libros = new Label(
                "📚       📖       🧸       📚"
        );

        libros.setStyle(
                "-fx-font-size: 35px;"
        );

        Label mensaje = new Label(
                "¡Explora, aprende y descubre! ✿"
        );

        mensaje.setStyle(
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #A181AE;"
        );

        // TARJETAS DE OPCIONES

        GridPane opciones = new GridPane();

        opciones.setHgap(18);
        opciones.setVgap(18);
        opciones.setAlignment(Pos.CENTER);

        Button lineales = crearTarjeta(
                "🌷  Estructuras lineales",
                "#E8DDF3",
                () -> mostrarLineales()
        );

        Button arboles = crearTarjeta(
                "🌳  Árboles",
                "#DDEFE2",
                () -> mostrarArboles()
        );

        Button grafos = crearTarjeta(
                "🔗  Grafos",
                "#DCEAF5",
                () -> mostrarGrafos()
        );

        Button orden = crearTarjeta(
                "🎀  Ordenamiento",
                "#F5DFE9",
                () -> mostrarOrdenamiento()
        );

        Button busqueda = crearTarjeta(
                "🔎  Búsqueda",
                "#EEE3F0",
                () -> mostrarBusqueda()
        );

        opciones.add(lineales, 0, 0);
        opciones.add(arboles, 1, 0);

        opciones.add(grafos, 0, 1);
        opciones.add(orden, 1, 1);

        opciones.add(busqueda, 0, 2);

        GridPane.setColumnSpan(busqueda, 2);

        busqueda.setPrefSize(478, 85);

        // DECORACION FINAL

        Label finalDecoracion = new Label(
                "♡  Hecho con cariño y muchos algoritmos  ♡"
        );

        finalDecoracion.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-text-fill: #B39AB9;"
        );

        contenido.getChildren().addAll(
                decoracion,
                bienvenida,
                subtitulo,
                libros,
                mensaje,
                opciones,
                finalDecoracion
        );

        principal.setCenter(contenido);

        cambiarPantalla(principal);
    }

    // =====================================
    // ESTRUCTURAS LINEALES
    // =====================================

    private void mostrarLineales() {

        VBox layout = crearContenedor("ESTRUCTURAS LINEALES");

        layout.getChildren().addAll(

                crearBoton("Listas", () -> mostrarListas()),

                crearBoton("Colas", () -> mostrarColas()),

                crearBoton("Pilas", () -> mostrarPilas()),

                crearBoton("Regresar", () -> mostrarInicio())
        );

        cambiarPantalla(layout);
    }

    // =====================================
    // LISTAS
    // =====================================

    private void mostrarListas() {

        VBox layout = crearContenedor("LISTAS SIMPLES");

        TextField entrada = new TextField();
        entrada.setPromptText("Ingresa un número");

        TextArea salida = new TextArea();
        salida.setEditable(false);
        salida.setPrefRowCount(5);

        Button insertar = crearBoton("Insertar", () -> {

            Integer dato = leerNumero(entrada);

            if (dato != null) {

                lista.insertar(dato);

                salida.setText(
                        "Dato insertado correctamente.\n"
                        + lista.obtenerElementos()
                );

                entrada.clear();
            }
        });

        Button buscar = crearBoton("Buscar", () -> {

            Integer dato = leerNumero(entrada);

            if (dato != null) {

                if (lista.buscar(dato)) {

                    salida.setText(
                            "El dato " + dato
                            + " sí existe en la lista."
                    );

                } else {

                    salida.setText(
                            "El dato " + dato
                            + " no existe en la lista."
                    );
                }

                entrada.clear();
            }
        });

        Button eliminar = crearBoton("Eliminar", () -> {

            Integer dato = leerNumero(entrada);

            if (dato != null) {

                if (lista.eliminar(dato)) {

                    salida.setText(
                            "Dato eliminado.\n"
                            + lista.obtenerElementos()
                    );

                } else {

                    salida.setText(
                            "El dato no se encontró en la lista."
                    );
                }

                entrada.clear();
            }
        });

        Button mostrar = crearBoton("Mostrar lista", () -> {

            salida.setText(lista.obtenerElementos());

        });

        layout.getChildren().addAll(
                entrada,
                insertar,
                buscar,
                eliminar,
                mostrar,
                salida,
                crearBoton("Regresar", () -> mostrarLineales())
        );

        cambiarPantalla(layout);
    }

    // =====================================
    // COLAS
    // =====================================

    private void mostrarColas() {

        VBox layout = crearContenedor("COLAS FIFO");

        Label descripcion = new Label(
                "Primero en entrar, primero en salir."
        );

        TextField entrada = new TextField();
        entrada.setPromptText("Ingresa un número");

        TextArea salida = new TextArea();
        salida.setEditable(false);
        salida.setPrefRowCount(5);

        Button encolar = crearBoton("Encolar", () -> {

            Integer dato = leerNumero(entrada);

            if (dato != null) {

                cola.encolar(dato);

                salida.setText(
                        "Dato agregado a la cola.\n"
                        + cola.obtenerElementos()
                );

                entrada.clear();
            }
        });

        Button desencolar = crearBoton("Desencolar", () -> {

            Integer dato = cola.desencolar();

            if (dato == null) {

                salida.setText("La cola está vacía.");

            } else {

                salida.setText(
                        "Dato eliminado: " + dato + "\n"
                        + cola.obtenerElementos()
                );
            }
        });

        Button mostrar = crearBoton("Mostrar cola", () -> {

            salida.setText(cola.obtenerElementos());

        });

        layout.getChildren().addAll(
                descripcion,
                entrada,
                encolar,
                desencolar,
                mostrar,
                salida,
                crearBoton("Regresar", () -> mostrarLineales())
        );

        cambiarPantalla(layout);
    }

    // =====================================
    // PILAS
    // =====================================

    private void mostrarPilas() {

        VBox layout = crearContenedor("PILAS LIFO");

        Label descripcion = new Label(
                "Último en entrar, primero en salir."
        );

        TextField entrada = new TextField();
        entrada.setPromptText("Ingresa un número");

        TextArea salida = new TextArea();
        salida.setEditable(false);
        salida.setPrefRowCount(5);

        Button apilar = crearBoton("Apilar", () -> {

            Integer dato = leerNumero(entrada);

            if (dato != null) {

                pila.apilar(dato);

                salida.setText(
                        "Dato agregado a la pila.\n"
                        + pila.obtenerElementos()
                );

                entrada.clear();
            }
        });

        Button desapilar = crearBoton("Desapilar", () -> {

            Integer dato = pila.desapilar();

            if (dato == null) {

                salida.setText("La pila está vacía.");

            } else {

                salida.setText(
                        "Dato eliminado: " + dato + "\n"
                        + pila.obtenerElementos()
                );
            }
        });

        Button cima = crearBoton("Consultar cima", () -> {

            Integer dato = pila.consultarCima();

            if (dato == null) {

                salida.setText("La pila está vacía.");

            } else {

                salida.setText(
                        "El elemento de la cima es: " + dato
                );
            }
        });

        Button mostrar = crearBoton("Mostrar pila", () -> {

            salida.setText(pila.obtenerElementos());

        });

        layout.getChildren().addAll(
                descripcion,
                entrada,
                apilar,
                desapilar,
                cima,
                mostrar,
                salida,
                crearBoton("Regresar", () -> mostrarLineales())
        );

        cambiarPantalla(layout);
    }

    // =====================================
    // ARBOLES
    // =====================================

    private void mostrarArboles() {

        VBox layout = crearContenedor(
                "ÁRBOL BINARIO DE BÚSQUEDA"
        );

        TextField entrada = new TextField();
        entrada.setPromptText("Ingresa un número");

        TextArea salida = new TextArea();
        salida.setEditable(false);
        salida.setPrefRowCount(8);

        Button insertar = crearBoton("Insertar", () -> {

            Integer dato = leerNumero(entrada);

            if (dato != null) {

                arbol.insertar(dato);

                salida.setText(
                        "Dato insertado correctamente.\n\n"
                        + "Inorden: " + arbol.inorden()
                );

                entrada.clear();
            }
        });

        Button buscar = crearBoton("Buscar", () -> {

            Integer dato = leerNumero(entrada);

            if (dato != null) {

                if (arbol.buscar(dato)) {

                    salida.setText(
                            "El dato " + dato
                            + " sí existe en el árbol."
                    );

                } else {

                    salida.setText(
                            "El dato " + dato
                            + " no existe en el árbol."
                    );
                }

                entrada.clear();
            }
        });

        Button inorden = crearBoton(
                "Recorrido Inorden",
                () -> salida.setText(
                        "RECORRIDO INORDEN:\n" + arbol.inorden()
                )
        );

        Button preorden = crearBoton(
                "Recorrido Preorden",
                () -> salida.setText(
                        "RECORRIDO PREORDEN:\n" + arbol.preorden()
                )
        );

        Button postorden = crearBoton(
                "Recorrido Postorden",
                () -> salida.setText(
                        "RECORRIDO POSTORDEN:\n" + arbol.postorden()
                )
        );

        layout.getChildren().addAll(
                entrada,
                insertar,
                buscar,
                inorden,
                preorden,
                postorden,
                salida,
                crearBoton("Regresar", () -> mostrarInicio())
        );

        cambiarPantalla(layout);
    }

    // =====================================
    // GRAFOS
    // =====================================

    private void mostrarGrafos() {

        VBox layout = crearContenedor("GRAFOS");

        TextField entradaVertices = new TextField();
        entradaVertices.setPromptText("Cantidad de vértices");

        TextField entradaOrigen = new TextField();
        entradaOrigen.setPromptText("Vértice de origen");

        TextField entradaDestino = new TextField();
        entradaDestino.setPromptText("Vértice de destino");

        TextArea salida = new TextArea();
        salida.setEditable(false);
        salida.setPrefRowCount(8);

        Button crear = crearBoton("Crear grafo", () -> {

            Integer cantidad = leerNumero(entradaVertices);

            if (cantidad != null) {

                if (cantidad <= 0) {

                    mostrarAlerta(
                            "La cantidad de vértices debe ser mayor que cero."
                    );

                    return;
                }

                grafo = new Grafo(cantidad);

                salida.setText(
                        "Grafo creado correctamente.\n"
                        + "Cantidad de vértices: " + cantidad
                );

                entradaVertices.clear();
            }
        });

        Button conectar = crearBoton(
                "Agregar conexión",
                () -> {

                    if (grafo == null) {

                        mostrarAlerta(
                                "Primero debes crear un grafo."
                        );

                        return;
                    }

                    Integer origen = leerNumero(entradaOrigen);

                    if (origen == null) return;

                    Integer destino = leerNumero(entradaDestino);

                    if (destino == null) return;

                    if (origen < 0 || origen >= grafo.getVertices()
                            || destino < 0
                            || destino >= grafo.getVertices()) {

                        mostrarAlerta(
                                "Los vértices ingresados no son válidos."
                        );

                        return;
                    }

                    grafo.agregarArista(origen, destino);

                    salida.setText(
                            "Conexión agregada correctamente.\n\n"
                            + grafo.mostrarMatriz()
                    );

                    entradaOrigen.clear();
                    entradaDestino.clear();
                }
        );

        Button mostrar = crearBoton("Mostrar matriz", () -> {

            if (grafo == null) {

                mostrarAlerta(
                        "Primero debes crear un grafo."
                );

                return;
            }

            salida.setText(
                    "MATRIZ DE ADYACENCIA:\n"
                    + grafo.mostrarMatriz()
            );
        });

        layout.getChildren().addAll(
                entradaVertices,
                crear,
                entradaOrigen,
                entradaDestino,
                conectar,
                mostrar,
                salida,
                crearBoton("Regresar", () -> mostrarInicio())
        );

        cambiarPantalla(layout);
    }

    // =====================================
    // ORDENAMIENTO
    // =====================================

    private void mostrarOrdenamiento() {

        VBox layout = crearContenedor(
                "ALGORITMOS DE ORDENAMIENTO"
        );

        TextField entrada = new TextField();
        entrada.setPromptText("Ejemplo: 8, 3, 5, 1, 9");

        TextArea salida = new TextArea();
        salida.setEditable(false);
        salida.setPrefRowCount(8);

        Button burbuja = crearBoton(
                "Ordenamiento Burbuja",
                () -> ordenarNumeros(entrada, salida, 1)
        );

        Button seleccion = crearBoton(
                "Ordenamiento Selección",
                () -> ordenarNumeros(entrada, salida, 2)
        );

        Button insercion = crearBoton(
                "Ordenamiento Inserción",
                () -> ordenarNumeros(entrada, salida, 3)
        );

        layout.getChildren().addAll(
                entrada,
                burbuja,
                seleccion,
                insercion,
                salida,
                crearBoton("Regresar", () -> mostrarInicio())
        );

        cambiarPantalla(layout);
    }

    // =====================================
    // PROCESAR ORDENAMIENTO
    // =====================================

    private void ordenarNumeros(
            TextField entrada,
            TextArea salida,
            int metodo) {

        try {

            String texto = entrada.getText().trim();

            if (texto.isEmpty()) {

                mostrarAlerta(
                        "Ingresa los números que deseas ordenar."
                );

                return;
            }

            String[] partes = texto.split(",");
            int[] numeros = new int[partes.length];

            for (int i = 0; i < partes.length; i++) {

                numeros[i] = Integer.parseInt(
                        partes[i].trim()
                );
            }

            int[] resultado;
            String nombreMetodo;

            switch (metodo) {

                case 1:
                    resultado = ordenamiento.burbuja(numeros);
                    nombreMetodo = "BURBUJA";
                    break;

                case 2:
                    resultado = ordenamiento.seleccion(numeros);
                    nombreMetodo = "SELECCIÓN";
                    break;

                case 3:
                    resultado = ordenamiento.insercion(numeros);
                    nombreMetodo = "INSERCIÓN";
                    break;

                default:
                    return;
            }

            salida.setText(
                    "ARREGLO ORIGINAL:\n"
                    + Arrays.toString(numeros)
                    + "\n\nALGORITMO UTILIZADO:\n"
                    + nombreMetodo
                    + "\n\nRESULTADO ORDENADO:\n"
                    + Arrays.toString(resultado)
            );

        } catch (NumberFormatException e) {

            mostrarAlerta(
                    "Ingresa solamente números separados por comas."
            );
        }
    }

    // =====================================
    // BUSQUEDA
    // =====================================

    private void mostrarBusqueda() {

        VBox layout = crearContenedor(
                "ALGORITMOS DE BÚSQUEDA"
        );

        Label descripcion = new Label(
                "Ingresa números separados por comas "
                + "y el dato que deseas buscar."
        );

        TextField entradaNumeros = new TextField();
        entradaNumeros.setPromptText(
                "Ejemplo: 8, 3, 5, 1, 9"
        );

        TextField entradaBuscar = new TextField();
        entradaBuscar.setPromptText(
                "Número que deseas buscar"
        );

        TextArea salida = new TextArea();
        salida.setEditable(false);
        salida.setPrefRowCount(10);

        Button secuencial = crearBoton(
                "Búsqueda secuencial",
                () -> buscarNumero(
                        entradaNumeros,
                        entradaBuscar,
                        salida,
                        1
                )
        );

        Button binaria = crearBoton(
                "Búsqueda binaria",
                () -> buscarNumero(
                        entradaNumeros,
                        entradaBuscar,
                        salida,
                        2
                )
        );

        layout.getChildren().addAll(
                descripcion,
                entradaNumeros,
                entradaBuscar,
                secuencial,
                binaria,
                salida,
                crearBoton("Regresar", () -> mostrarInicio())
        );

        cambiarPantalla(layout);
    }

    // =====================================
    // PROCESAR BUSQUEDA
    // =====================================

    private void buscarNumero(
            TextField entradaNumeros,
            TextField entradaBuscar,
            TextArea salida,
            int metodo) {

        try {

            String texto = entradaNumeros.getText().trim();

            if (texto.isEmpty()) {

                mostrarAlerta(
                        "Ingresa los números que deseas buscar."
                );

                return;
            }

            String[] partes = texto.split(",");
            int[] numeros = new int[partes.length];

            for (int i = 0; i < partes.length; i++) {

                numeros[i] = Integer.parseInt(
                        partes[i].trim()
                );
            }

            Integer buscado = leerNumero(entradaBuscar);

            if (buscado == null) return;

            int resultado;
            String nombreMetodo;

            if (metodo == 1) {

                resultado = busqueda.busquedaSecuencial(
                        numeros,
                        buscado
                );

                nombreMetodo = "BÚSQUEDA SECUENCIAL";

                salida.setText(
                        "ARREGLO ORIGINAL:\n"
                        + Arrays.toString(numeros)
                        + "\n\nALGORITMO UTILIZADO:\n"
                        + nombreMetodo
                        + "\n\nRESULTADO:\n"
                        + (resultado != -1
                                ? "El número " + buscado
                                + " se encontró en la posición "
                                + resultado + "."
                                : "El número " + buscado
                                + " no se encontró.")
                );

            } else {

                int[] ordenados = Arrays.copyOf(
                        numeros,
                        numeros.length
                );

                Arrays.sort(ordenados);

                resultado = busqueda.busquedaBinaria(
                        numeros,
                        buscado
                );

                nombreMetodo = "BÚSQUEDA BINARIA";

                salida.setText(
                        "ARREGLO ORIGINAL:\n"
                        + Arrays.toString(numeros)
                        + "\n\nARREGLO ORDENADO:\n"
                        + Arrays.toString(ordenados)
                        + "\n\nALGORITMO UTILIZADO:\n"
                        + nombreMetodo
                        + "\n\nRESULTADO:\n"
                        + (resultado != -1
                                ? "El número " + buscado
                                + " se encontró en la posición "
                                + resultado
                                + " del arreglo ordenado."
                                : "El número " + buscado
                                + " no se encontró.")
                );
            }

        } catch (NumberFormatException e) {

            mostrarAlerta(
                    "Ingresa números enteros separados por comas."
            );
        }
    }

    // =====================================
    // METODO PRINCIPAL
    // =====================================

    public static void main(String[] args) {

        launch(args);
    }
}
