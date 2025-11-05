package com.example.Minimenu;

import com.example.Minimenu.Utils.Menu;
import com.example.Minimenu.Utils.ObtenerHora;
import java.time.ZonedDateTime;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/")
public class HomeController {


  @GetMapping
  @ResponseBody
  public String home() {
    return """
    <html>
        <head>
            <meta charset="UTF-8">
            <title>Mini Portal</title>
            <style>
                body {
                    margin: 0;
                    font-family: Arial, sans-serif;
                    background-color: #f4f6f8;
                }
                .content {
                    margin-left: 250px;
                    padding: 40px;
                }

                h1 {
                    color: #2c3e50;
                    text-align: center;
                    margin-bottom: 20px;
                }

                p {
                    font-size: 1.1em;
                    color: #333;
                    text-align: center;
                }

                .card {
                    background-color: #fff;
                    padding: 30px;
                    border-radius: 10px;
                    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
                    max-width: 600px;
                    margin: 50px auto;
                    text-align: center;
                }
            </style>
        </head>
        <body>
            %s
            <div class="content">
                <div class="card">
                    <h1>Bienvenido al Mini Portal</h1>
                    <p>Selecciona una opción del menú para continuar.</p>
                </div>
            </div>
        </body>
    </html>
    """.formatted(Menu.getMenu());
  }

  @GetMapping("/form")
  @ResponseBody
  public String showForm() {
    return """
        <html>
            <head>
                <meta charset="UTF-8">
                <title>Formulario</title>
                <style>
                    body {
                        font-family: Arial, sans-serif;
                        background-color: #f4f6f8;
                        margin: 0;
                        padding: 0;
                    }

                    nav {
                        background-color: #2c3e50;
                        padding: 15px;
                    }

                    nav h3 {
                        color: #ecf0f1;
                        margin: 0 0 10px 0;
                    }

                    nav ul {
                        list-style: none;
                        padding: 0;
                        margin: 0;
                        display: flex;
                        gap: 15px;
                    }

                    nav ul li {
                        display: inline;
                    }

                    nav a {
                        color: #ecf0f1;
                        text-decoration: none;
                        font-weight: bold;
                        transition: color 0.3s ease;
                    }

                    nav a:hover {
                        color: #1abc9c;
                    }

                    .container {
                        max-width: 500px;
                        background: white;
                        margin: 50px auto;
                        padding: 30px;
                        border-radius: 10px;
                        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
                    }

                    h1 {
                        text-align: center;
                        color: #2c3e50;
                    }

                    form {
                        display: flex;
                        flex-direction: column;
                    }

                    label {
                        font-weight: bold;
                        margin-top: 10px;
                    }

                    input {
                        padding: 8px;
                        margin-top: 5px;
                        border: 1px solid #ccc;
                        border-radius: 5px;
                        font-size: 1em;
                    }

                    button {
                        background-color: #1abc9c;
                        color: white;
                        border: none;
                        border-radius: 5px;
                        padding: 10px;
                        font-size: 1em;
                        margin-top: 20px;
                        cursor: pointer;
                        transition: background-color 0.3s ease;
                    }

                    button:hover {
                        background-color: #16a085;
                    }
                </style>
            </head>
            <body>
                %s
                <div class="container">
                    <h1>Formulario</h1>
                    <form action="/saludo" method="post">
                        <label for="name">Nombre:</label>
                        <input type="text" id="name" name="name" required>

                        <label for="email">Email:</label>
                        <input type="email" id="email" name="email" required>

                        <button type="submit">Enviar</button>
                    </form>
                </div>
            </body>
        </html>
    """.formatted(Menu.getMenu());
  }

  @PostMapping("/saludo")
  @ResponseBody
  public String saludo(@RequestParam String name, @RequestParam String email) {
    String saludo = getSaludoSegunHora();
    String horaActual = ObtenerHora.getHoraFormateada();

    return String.format("""
        <html>
            <head>
                <meta charset="UTF-8">
                <title>Saludo</title>
                <style>
                    body {
                        margin: 0;
                        font-family: Arial, sans-serif;
                        background-color: #f4f6f8;
                    }

                    /* Ajuste para el contenido */
                    .content {
                        margin-left: 250px;
                        padding: 40px;
                    }

                    h1 {
                        color: #2c3e50;
                        text-align: center;
                    }

                    p {
                        font-size: 1.1em;
                        color: #333;
                        margin: 10px 0;
                        text-align: center;
                    }

                    .card {
                        background-color: #fff;
                        padding: 30px;
                        border-radius: 10px;
                        box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
                        max-width: 500px;
                        margin: 50px auto;
                    }

                    .btn-volver {
                        display: inline-block;
                        background-color: #1abc9c;
                        color: #fff;
                        padding: 10px 20px;
                        text-decoration: none;
                        border-radius: 5px;
                        margin-top: 20px;
                        transition: background-color 0.3s ease;
                    }

                    .btn-volver:hover {
                        background-color: #16a085;
                    }
                </style>
            </head>
            <body>
                %s
                <div class="content">
                    <div class="card">
                        <h1>Saludo</h1>
                        <p><strong>Hola, %s!</strong></p>
                        <p>Email: %s</p>
                        <p>Hora local: %s</p>
                        <p>%s</p>
                        <div style="text-align:center;">
                            <a href="/form" class="btn-volver">⬅ Volver al formulario</a>
                        </div>
                    </div>
                </div>
            </body>
        </html>
        """, Menu.getMenu(), name, email, horaActual, saludo);
  }





  private String getSaludoSegunHora() {
    int hora = ZonedDateTime.now().getHour();
    if (hora >= 6 && hora < 12) {
      return "¡Buenos días!";
    } else if (hora >= 12 && hora < 18) {
      return "¡Buenas tardes!";
    } else {
      return "¡Buenas noches!";
    }
  }

}
