package com.example.Minimenu;

import com.example.Minimenu.Utils.Menu;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.NoHandlerFoundException;
@ControllerAdvice
public class GlobalExceptionController {
    @ExceptionHandler(NoHandlerFoundException.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String HandleNotFound(NoHandlerFoundException ex) {
      return"""
    <html>
        <head>
            <meta charset="UTF-8">
            <title>404 - No encontrado</title>
            <style>
                body {
                    margin: 0;
                    font-family: Arial, sans-serif;
                    background-color: #f4f6f8;
                }

                .content {
                    margin-left: 250px; /* espacio para menú lateral */
                    padding: 40px;
                }

                h2 {
                    color: #e74c3c;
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
                    box-shadow: 0 2px 10px rgba(0,0,0,0.1);
                    max-width: 500px;
                    margin: 50px auto;
                    text-align: center;
                }

                .btn-home {
                    display: inline-block;
                    background-color: #1abc9c;
                    color: #fff;
                    padding: 10px 20px;
                    text-decoration: none;
                    border-radius: 5px;
                    margin-top: 20px;
                    transition: background-color 0.3s ease;
                }

                .btn-home:hover {
                    background-color: #16a085;
                }
            </style>
        </head>
        <body>
        %s
            <div class="content">
                <div class="card">
                    <h2>404 - No encontrado</h2>
                    <p>La ruta solicitada no existe</p>
                    <a href="/" class="btn-home"> Ir al inicio</a>
                </div>
            </div>
        </body>
    </html>
    """.formatted(Menu.getMenu());
    }

    @ExceptionHandler(Exception.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handlerException(Exception ex){
      return  """
    <html>
        <head>
            <meta charset="UTF-8">
            <title>Error Interno</title>
            <style>
                body {
                    margin: 0;
                    font-family: Arial, sans-serif;
                    background-color: #f4f6f8;
                }

                .content {
                    margin-left: 250px; /* espacio para menú lateral */
                    padding: 40px;
                }

                h2 {
                    color: #e74c3c;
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
                    box-shadow: 0 2px 10px rgba(0,0,0,0.1);
                    max-width: 500px;
                    margin: 50px auto;
                    text-align: center;
                }

                .btn-back {
                    display: inline-block;
                    background-color: #1abc9c;
                    color: #fff;
                    padding: 10px 20px;
                    text-decoration: none;
                    border-radius: 5px;
                    margin-top: 20px;
                    transition: background-color 0.3s ease;
                }

                .btn-back:hover {
                    background-color: #16a085;
                }
            </style>
        </head>
        <body>
            <div class="content">
                <div class="card">
                    <h2>Error Interno</h2>
                    <p>%s</p>
                    <a href="/" class="btn-back"> Volver al inicio</a>
                </div>
            </div>
        </body>
    </html>
    """;

    }

  }

