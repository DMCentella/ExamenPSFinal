# language: es

@perfil
Característica: Perfil y cierre de sesión

  Escenario: Cerrar sesión correctamente
    Dado que Jaime inició sesión con el usuario "jaime"
    Cuando abre el perfil desde el menú
    Y cierra sesión
    Entonces debería regresar a la pantalla de login

  Escenario: El botón atrás no permite regresar al dashboard después de cerrar sesión
    Dado que Jaime inició sesión con el usuario "jaime"
    Cuando abre el perfil desde el menú
    Y cierra sesión
    Y presiona el botón atrás del sistema
    Entonces no debería volver al dashboard