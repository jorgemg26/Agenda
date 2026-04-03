// Declaración del paquete donde se encuentra esta clase
package com.digitechfp.dam.pmpdp.p004.agenda.crud;

// Importación de Bundle, usado para pasar datos entre activities y guardar estado
import android.os.Bundle;
// Importación de View, clase base de todos los componentes visuales
import android.view.View;
// Importación del widget Button
import android.widget.Button;
// Importación del widget EditText (campo de texto editable)
import android.widget.EditText;
// Importación de Toast, usado para mostrar mensajes breves en pantalla
import android.widget.Toast;

// Importación de AppCompatActivity, clase base para activities con compatibilidad
import androidx.appcompat.app.AppCompatActivity;
// Importación del LinearLayoutManager, gestor de diseño lineal para RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager;
// Importación del RecyclerView, lista eficiente y flexible
import androidx.recyclerview.widget.RecyclerView;

// Importación del adapter personalizado para tareas
import com.digitechfp.dam.pmpdp.p004.agenda.crud.adapters.TareaAdapter;
// Importación del helper de base de datos para gestionar operaciones SQLite
import com.digitechfp.dam.pmpdp.p004.agenda.crud.model.repository.TareaDatabaseHelper;
// Importación de la clase modelo Tarea
import com.digitechfp.dam.pmpdp.p004.agenda.crud.model.domain.Tarea;
import com.digitechfp.dam.pmpdp.p004.agenda.crud.model.service.TareaService;

// Importación de SimpleDateFormat para formatear fechas
import java.text.SimpleDateFormat;
// Importación de Date para trabajar con fechas
import java.util.Date;
// Importación de List, interfaz para listas
import java.util.List;
// Importación de Locale para configuración regional (idioma, formato)
import java.util.Locale;

// Declaración de la clase MainActivity que hereda de AppCompatActivity
// Implementa la interfaz OnTareaListener para recibir eventos del adapter
public class MainActivity extends AppCompatActivity implements TareaAdapter.OnTareaListener {

    // Declaración del EditText para ingresar el nombre de la tarea
    private EditText etNombreTarea;
    // Declaración del Button para guardar la tarea
    private Button btnGuardar;
    // Declaración del RecyclerView para mostrar la lista de tareas
    private RecyclerView recyclerView;

    // Declaración del helper de base de datos
    private TareaDatabaseHelper dbHelper;
    // Declaración del adapter para conectar datos con RecyclerView
    private TareaAdapter adapter;
    // Declaración de la lista que contendrá todas las tareas
    private List<Tarea> listaTareas;

    // Anotación Override indica que sobrescribe un método de la clase padre
    @Override
    // Método onCreate: se ejecuta cuando se crea la activity (punto de entrada)
    // savedInstanceState: contiene el estado guardado de la activity si fue destruida
    protected void onCreate(Bundle savedInstanceState) {
        // Llama al onCreate de la clase padre (AppCompatActivity)
        super.onCreate(savedInstanceState);
        // Establece el layout XML que define la interfaz de esta activity
        setContentView(R.layout.activity_main);

        // Inicializa las vistas (busca los widgets en el layout)
        initViews();
        // Inicializa la base de datos
        initDatabase();
        // Configura el RecyclerView (layout manager)
        setupRecyclerView();
        // Configura los listeners de eventos (clicks en botones)
        setupListeners();
        // Carga las tareas desde la base de datos y las muestra
        cargarTareas();
    }

    // Método privado para inicializar las referencias a las vistas del layout
    private void initViews() {
        // Busca el EditText en el layout usando su ID y lo asigna a la variable
        etNombreTarea = findViewById(R.id.etNombreTarea);
        // Busca el Button en el layout usando su ID y lo asigna a la variable
        btnGuardar = findViewById(R.id.btnGuardar);
        // Busca el RecyclerView en el layout usando su ID y lo asigna a la variable
        recyclerView = findViewById(R.id.recyclerView);
    }

    // Método privado para inicializar el helper de base de datos
    private void initDatabase() {
        // Crea una instancia del helper pasando el contexto (this = MainActivity)
        dbHelper = new TareaDatabaseHelper(this);
    }

    // Método privado para configurar el RecyclerView
    private void setupRecyclerView() {
        // Establece un LinearLayoutManager al RecyclerView
        // Esto hace que los items se muestren en una lista vertical
        // this = contexto de la activity
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    // Método privado para configurar los listeners (eventos de click)
    private void setupListeners() {
        // Configura el listener del botón guardar usando una expresión lambda
        // v es la vista que fue clickeada (el botón)
        // Cuando se haga click, se ejecutará el método guardarTarea()
        btnGuardar.setOnClickListener(v -> guardarTarea());
    }

    // Método privado que maneja la lógica de guardar una nueva tarea
    private void guardarTarea() {
        // Obtiene el texto del EditText, lo convierte a String y elimina espacios
        // trim() elimina espacios en blanco al inicio y final
        String nombreTarea = etNombreTarea.getText().toString().trim();



        // Verifica si el nombre de la tarea está vacío
        if (nombreTarea.isEmpty()) {
            // Muestra un mensaje Toast (notificación breve) indicando el error
            // this: contexto
            // mensaje a mostrar
            // LENGTH_SHORT: duración corta del mensaje
            Toast.makeText(this, "Por favor, ingresa el nombre de la tarea",
                    Toast.LENGTH_SHORT).show();
            // Sale del método, no continúa ejecutando
            return;
        }

        // Obtiene la fecha y hora actual formateada como String
        String fechaHora = obtenerFechaHoraActual();
        // Crea un nuevo objeto Tarea con el nombre y la fecha/hora
        Tarea tarea = new Tarea(nombreTarea, fechaHora);


        try {

            new TareaService().validar(tarea);


            // Inserta la tarea en la base de datos
            // Retorna el ID de la fila insertada (>0 si fue exitoso, -1 si falló)
            long id = dbHelper.insertarTarea(tarea);

            // Verifica si la inserción fue exitosa (id mayor que 0)
            if (id > 0) {
                // Muestra mensaje de éxito
                Toast.makeText(this, "Tarea guardada con éxito", Toast.LENGTH_SHORT).show();
                // Limpia el EditText estableciendo un string vacío
                etNombreTarea.setText("");
                // Recarga todas las tareas para actualizar la lista visual
                cargarTareas();
            } else {
                // Muestra mensaje de error si la inserción falló
                Toast.makeText(this, "Error al guardar la tarea", Toast.LENGTH_SHORT).show();
            }



        } catch (Exception e) {
            //throw new RuntimeException(e);
            Toast.makeText(this, e.getMessage(),
                    Toast.LENGTH_SHORT).show();
        }

    }

    // Método privado para cargar y mostrar todas las tareas
    private void cargarTareas() {
        // Obtiene todas las tareas de la base de datos
        listaTareas = dbHelper.obtenerTodasLasTareas();
        // Crea un nuevo adapter con la lista de tareas y el listener (this)
        // this implementa OnTareaListener, por eso se pasa como segundo parámetro
        adapter = new TareaAdapter(listaTareas, this);
        // Establece el adapter al RecyclerView para que muestre los datos
        recyclerView.setAdapter(adapter);
    }

    // Método privado que retorna la fecha y hora actual como String formateado
    private String obtenerFechaHoraActual() {
        // Crea un formateador de fechas con el patrón especificado
        // "dd/MM/yyyy HH:mm:ss" = día/mes/año hora:minuto:segundo
        // Locale.getDefault() usa la configuración regional del dispositivo
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss",
                Locale.getDefault());
        // Formatea la fecha actual (new Date()) según el patrón y la retorna
        return sdf.format(new Date());
    }

    // Anotación Override: sobrescribe método de la interfaz OnTareaListener
    @Override
    // Método llamado desde el adapter cuando se hace click en eliminar
    // id: el ID de la tarea en la base de datos
    // position: la posición del item en el RecyclerView
    public void onEliminarTarea(int id, int position) {
        // Elimina la tarea de la base de datos usando su ID
        // Retorna el número de filas eliminadas (>0 si fue exitoso)
        int rowsDeleted = dbHelper.eliminarTarea(id);

        // Verifica si se eliminó al menos una fila
        if (rowsDeleted > 0) {
            // Elimina el item del adapter en la posición especificada
            // Esto actualiza visualmente el RecyclerView
            adapter.eliminarItem(position);
            // Muestra mensaje de confirmación
            Toast.makeText(this, "Tarea eliminada", Toast.LENGTH_SHORT).show();
        } else {
            // Muestra mensaje de error si no se pudo eliminar
            Toast.makeText(this, "Error al eliminar la tarea", Toast.LENGTH_SHORT).show();
        }
    }

    // Anotación Override: sobrescribe método del ciclo de vida de Activity
    @Override
    // Método onDestroy: se ejecuta cuando la activity está siendo destruida
    protected void onDestroy() {
        // Llama al onDestroy de la clase padre
        super.onDestroy();
        // Verifica que el helper de base de datos no sea null
        if (dbHelper != null) {
            // Cierra la conexión a la base de datos para liberar recursos
            // Es importante cerrar la BD para evitar fugas de memoria
            dbHelper.close();
        }
    }
}