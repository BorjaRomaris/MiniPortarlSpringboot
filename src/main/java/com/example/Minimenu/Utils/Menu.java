package com.example.Minimenu.Utils;

public class Menu {

  public static String getMenu() {

      return """
        <style>
            nav {
                background-color: #2c3e50;
                width: 220px;
                height: 100vh;
                position: fixed;
                top: 0;
                left: 0;
                padding: 20px;
                box-sizing: border-box;
            }

            nav h3 {
                color: #ecf0f1;
                text-align: center;
                margin-bottom: 20px;
                border-bottom: 2px solid #1abc9c;
                padding-bottom: 10px;
            }

            nav ul {
                list-style: none;
                padding: 0;
                margin: 0;
                display: block; /* fuerza disposición vertical */
            }

            nav ul li {
                display: block; /* cada elemento ocupa toda la línea */
                margin-bottom: 10px; /* separación entre elementos */
            }

            nav ul li a {
                display: block; /* cada enlace en su propia línea */
                background-color: #34495e;
                color: #ecf0f1;
                text-decoration: none;
                padding: 10px 15px;
                border-radius: 5px;
                transition: background-color 0.3s ease, padding-left 0.3s ease;
            }

            nav ul li a:hover {
                background-color: #1abc9c;
                padding-left: 25px;
            }
        </style>

        <nav>
            <h3>Menú Principal</h3>
            <ul>
                <li><a href="/">Home</a></li>
                <li><a href="/form">Formulario</a></li>
                <li><a href="/password">Generador de Contraseñas</a></li>
                <li><a href="/hora">Ver Hora</a></li>
                <li><a href="/suma">Suma</a></li>
            </ul>
        </nav>
        """;
    }

  }

