package com.example.Minimenu;

import com.example.Minimenu.Utils.Menu;
import java.util.Random;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller()
@RequestMapping("/password")
public class PasswordController {
  @GetMapping()
  @ResponseBody
  public String generatePassword() {
    String password = generarContrasenaAleatoria(12);
    String html = """
    <html>
        <head>
            <meta charset="UTF-8">
            <title>Generador de Contraseñas</title>
            <style>
                body {
                    margin: 0;
                    font-family: Arial, sans-serif;
                    background-color: #f4f6f8;
                }

                /* Ajuste del contenido principal */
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
                    text-align: center;
                }

                .card {
                    background-color: #fff;
                    padding: 30px;
                    border-radius: 10px;
                    box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
                    max-width: 500px;
                    margin: 50px auto;
                    text-align: center;
                }

                strong {
                    color: #1abc9c;
                    font-size: 1.3em;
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
                    <h1>Generador de Contraseñas</h1>
                    <p>Tu contraseña aleatoria es:</p>
                    <p><strong>%s</strong></p>
                    <a href="/password" class="btn-volver"> Generar otra</a>
                </div>
            </div>
        </body>
    </html>
    """;

    return String.format(html, Menu.getMenu(), password);
  }

  private String generarContrasenaAleatoria(int longitud) {
    String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()";
    Random random = new Random();
    StringBuilder password = new StringBuilder();
    for (int i = 0; i < longitud; i++) {
      password.append(caracteres.charAt(random.nextInt(caracteres.length())));
    }
    return password.toString();
  }
}
