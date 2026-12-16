# Countries MVC

CRUD de países en Java Swing con MongoDB Atlas. El proyecto sigue el diagrama entregado con `Main`, `CountryController`, `CountryView`, `CountryDAO` y `Country`.

## Ejecutar

Requiere Java 17 o posterior y un usuario de MongoDB Atlas con acceso de lectura y escritura a la colección `countries`. La IP del equipo debe tener acceso al clúster. Configura `MONGODB_URI` en el entorno. Si la variable ya existe, ejecuta desde esta carpeta:

```powershell
java -jar .\countries-mvc-1.0.0.jar
```

El JAR usa los controladores de la carpeta `lib`. La base predeterminada es `countries_db`. Puedes elegir otra con `MONGODB_DATABASE`.

En NetBeans, abre la carpeta `71_100ExecutableCode` como proyecto Maven y pulsa **F6**. El archivo `nbactions.xml` configura `ec.edu.espe.util.Main` como punto de entrada.

Para editar la interfaz, abre `CountryView.java` y selecciona la pestaña **Design**. NetBeans guarda el diseño en `CountryView.form` y actualiza el bloque generado `initComponents`. El CRUD y la validación de las entradas se gestionan en `CountryController`.

Para recompilar fuera de NetBeans, ejecuta `mvn package`. El JAR queda en `target`. Para ejecutarlo directamente desde allí, coloca una copia de `lib` en `target`.

## Usar la ventana

1. Ingresa el nombre, el ISO de tres letras, la población, el área y el PIB. Usa punto para decimales. Pulsa **Crear**.
2. Pulsa **Recargar** para leer todos los países. Selecciona una fila para editarla o busca por el ID de MongoDB.
3. Cambia los datos y pulsa **Actualizar**. El modelo vuelve a calcular la densidad y el PIB por habitante.
4. Pulsa **Eliminar**, ingresa un umbral entero positivo y confirma. Se permite el borrado cuando el total de países es menor que ese umbral.
5. Pulsa **Limpiar** para volver al formulario de creación.

La colección guarda los datos ingresados, la población por km², el PIB por habitante y la categoría de densidad. La categoría es baja por debajo de 50, media a partir de 50 y alta a partir de 200 habitantes por km². MongoDB usa un índice único para el ISO.

## Verificación

Se compiló con Maven y se probó en Atlas la creación, la búsqueda por ID, el listado, el índice único, la actualización con recálculo y el borrado. El registro mostrado en las capturas se creó para la prueba y se eliminó después. El JAR y los archivos de código fuente se incluyen en esta carpeta.

