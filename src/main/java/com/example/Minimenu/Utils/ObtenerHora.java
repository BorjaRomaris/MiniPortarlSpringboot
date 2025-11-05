package com.example.Minimenu.Utils;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class ObtenerHora {

  public  static  String getHoraFormateada() {
    ZonedDateTime ahora = ZonedDateTime.now();
    String formato = "yyyy-MM-dd HH:mm:ss z";
    DateTimeFormatter formateador = DateTimeFormatter.ofPattern(formato);
    return ahora.format(formateador);
  }
}


