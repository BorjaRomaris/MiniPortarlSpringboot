package com.example.Minimenu;

import com.example.Minimenu.Utils.Menu;
import com.example.Minimenu.Utils.ObtenerHora;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
@Controller
@RequestMapping("/hora")
public class HoraController {
  @GetMapping()
  @ResponseBody
  public String getTime() {
    return String.format("""
       <html>
               <head>
                   <meta charset="UTF-8">
                   <title>Hora Actual</title>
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
                           <h1>Hora Actual</h1>
                           <p>La hora actual del servidor es: <strong>%s</strong></p>
                           <a href="/" class="btn-volver"> Volver al menú</a>
                       </div>
                   </div>
               </body>
           </html>
           """, Menu.getMenu(), ObtenerHora.getHoraFormateada());
  }
}
