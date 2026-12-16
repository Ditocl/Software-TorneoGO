# TorneoGO

TorneoGO es un programa para organizar torneos deportivos. Lo usan los organizadores para llevar el registro de sus torneos en un solo lugar, sin depender de planillas ni cuadernos.

La idea nació de un problema común: cuando una institución organiza varios torneos a la vez, es fácil perder el orden de las fechas, los costos y el estado de cada uno. TorneoGO reúne toda esa información en una sola pantalla.

## ¿Qué se puede hacer?

* Iniciar sesión con tu correo y contraseña.
* Ver la lista de tus torneos, separados por tipo.
* Crear torneos nuevos.
* Modificar los datos de un torneo.
* Eliminar torneos.
* Buscar un torneo escribiendo su nombre.
* Ver cuánto costaría aproximadamente cada torneo.

Cada organizador ve solo sus propios torneos. Así, por ejemplo, la sede de Viña no ve ni puede modificar los torneos de la sede de Valparaíso.

## Tipos de torneo

**liga:** un torneo largo, que se juega por fechas durante varias semanas. Se indica cuántas fechas tendrá (de 1 a 38) y cuántos árbitros habrá en cada una (de 1 a 5).

**relámpago:** un torneo corto e intenso, que normalmente se juega en un solo día. Se indica cuántas canchas se usarán (de 1 a 10) y por cuántas horas cada una (de 1 a 12).

## Datos de cada torneo

Todos los torneos, sean liga o relámpago, tienen:

* **nombre:** hasta 20 letras.
* **fecha de inicio:** solo se pueden elegir fechas de hoy en adelante.
* **categoría:** juvenil, adulto o senior.
* **estado:** indica en qué etapa está el torneo.

|estado|qué significa|
|-|-|
|planificado|el torneo está en preparación.|
|inscripciones abiertas|los equipos ya se pueden inscribir.|
|en curso|el torneo ya empezó.|
|finalizado|el torneo terminó.|

## ¿Cómo se calcula el costo?

El programa calcula automáticamente un costo aproximado:

* **liga:** cada árbitro cuesta $25.000 por fecha.
* **relámpago:** cada cancha cuesta $30.000 por hora.

Algunos ejemplos:

* una liga de 10 fechas con 3 árbitros cuesta $750.000.
* un relámpago con 4 canchas durante 2 horas cuesta $240.000.

## Cómo se usa

**crear un torneo**

1. Elegir si es liga o relámpago.
2. Escribir el nombre y elegir la fecha, el estado y la categoría.
3. Completar los datos propios del tipo elegido: fechas y árbitros para una liga, o canchas y horas para un relámpago.
4. Presionar "agregar torneo".

**modificar un torneo**

1. Seleccionar el torneo en la lista.
2. Presionar "editar". Sus datos aparecen en el formulario.
3. Cambiar lo necesario y presionar "editar torneo". Si te arrepientes, presiona "cancelar".

Al modificar un torneo no se puede cambiar su tipo: una liga sigue siendo liga.

**eliminar un torneo**

Seleccionarlo en la lista y presionar "borrar".

**buscar un torneo**

Escribir parte del nombre en el buscador. La lista se filtra a medida que escribes, sin importar mayúsculas o minúsculas.

## Mensajes que pueden aparecer

Si falta un dato o alguno no es válido, el programa avisa con un mensaje en rojo y no guarda nada hasta que se corrija. Por ejemplo:

* "elige un tipo de torneo"
* "escribe un nombre"
* "el nombre tiene más de 20 caracteres"
* "las jornadas deben estar entre 1 y 38"

## ¿Qué se necesita para usarlo?

* Un computador con Java instalado.
* MySQL, que es donde se guardan los torneos. Se puede instalar fácilmente con XAMPP.
* IntelliJ IDEA, para abrir y ejecutar el proyecto.

## ¿Cómo empezar?

1. Encender MySQL (por ejemplo, desde el panel de XAMPP).
2. Cargar en MySQL el archivo de la carpeta base\_datos. Esto crea la base de datos con algunos torneos de ejemplo.
3. Abrir el proyecto en IntelliJ IDEA y ejecutarlo.
4. Iniciar sesión con uno de los usuarios de prueba.

## Usuarios de prueba

|organizador|correo|contraseña|
|-|-|-|
|sede Viña|vina@duocuc.cl|torneos|
|sede Valparaíso|valparaiso@duocuc.cl|torneos|

Cada usuario ya tiene dos torneos de ejemplo: una liga y un relámpago.

## Integrantes

* Camilo Reveco
* Joel Ponce

