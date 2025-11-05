package com.example.Minimenu;

import com.example.Minimenu.Utils.Menu;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
@Controller()
@RequestMapping("/suma")
public class SumaController {
  @GetMapping()
  @ResponseBody
  public String suma() {
    int a = 5, b = 10;
    String html = """
        <html>
        <head>
            <meta charset="UTF-8">
            <title>Suma</title>
            <style>
                body {
                    margin: 0;
                    font-family: Arial, sans-serif;
                    background-color: #f4f6f8;
                }

                /* Contenedor principal ajustado al menú lateral */
                .content {
                    margin-left: 250px; /* espacio para el menú lateral */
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
                    max-width: 500px;
                    margin: 50px auto;
                    text-align: center;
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
                    <h1>Suma</h1>
                    <p>La suma de <strong>%d + %d</strong> es: <strong>%d</strong></p>
                </div>
            </div>
        </body>
    </html>
    """;
    return String.format(html, Menu.getMenu(), a, b, (a + b));
  }
}
