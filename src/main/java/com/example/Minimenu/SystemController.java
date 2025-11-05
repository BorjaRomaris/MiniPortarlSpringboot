package com.example.Minimenu;

import com.example.Minimenu.Utils.Menu;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
@Controller
@RequestMapping("/system")
public class SystemController {
  @Value("${app.name: Aplicación sin nombre}")
  private String appName;

 @GetMapping()
 @ResponseBody
  public String getSystemInfo() {


    String javaVersion = System.getProperty("java.version");

    String os = System.getProperty("os.name");

   String html =
       """
       <html>
           <head>
               <meta charset="UTF-8">
               <title>Información del Sistema</title>
               <style>
                   body {
                       margin: 0;
                       font-family: Arial, sans-serif;
                       background-color: #f4f6f8;
                   }
   
                   /
                   .content {
                       margin-left: 250px; 
                       padding: 40px;
                   }
   
                   h2 {
                       color: #2c3e50;
                       text-align: center;
                   }
   
                   .card {
                       background-color: #fff;
                       padding: 30px;
                       border-radius: 10px;
                       box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
                       max-width: 500px;
                       margin: 50px auto;
                       text-align: left;
                       line-height: 1.6;
                   }
   
                   p {
                       font-size: 1.1em;
                       color: #333;
                       margin: 10px 0;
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
                       <h2>Información del sistema</h2>
                       <p>App: %s</p>
                       <p>Java: %s</p>
                       <p>OS: %s</p>
                       <a href="/" class="btn-volver"> Volver al menú</a>
                   </div>
               </div>
           </body>
       </html>
       """;


   return String.format(Menu.getMenu(),html, appName,javaVersion,os);
  }
}
