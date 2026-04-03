// Declaración del paquete donde se encuentra esta clase
package com.digitechfp.dam.pmpdp.p004.agenda.crud.adapters;

// Importación de clase para inflar layouts desde XML
import android.view.LayoutInflater;
// Importación de la clase base View
import android.view.View;
// Importación de ViewGroup, contenedor de vistas
import android.view.ViewGroup;
// Importación del botón con imagen
import android.widget.ImageButton;
// Importación del widget de texto
import android.widget.TextView;

// Anotación para indicar que un parámetro/retorno no puede ser null
import androidx.annotation.NonNull;
// Importación del RecyclerView, lista optimizada para mostrar datos
import androidx.recyclerview.widget.RecyclerView;

// Importación del archivo de recursos R (IDs de layouts, vistas, etc.)
import com.digitechfp.dam.pmpdp.p004.agenda.crud.R;
// Importación de la clase modelo Tarea que representa una tarea
import com.digitechfp.dam.pmpdp.p004.agenda.crud.model.domain.Tarea;

// Importación de la interfaz List de Java
import java.util.List;


// Declaración de la clase TareaAdapter que extiende de RecyclerView.Adapter
// El adapter es el puente entre los datos (List<Tarea>) y el RecyclerView
// Se especifica que usará TareaViewHolder como ViewHolder
public class TareaAdapter extends RecyclerView.Adapter<TareaAdapter.TareaViewHolder> {

    // Lista de objetos Tarea que contiene todos los datos a mostrar
    private List<Tarea> listaTareas;
    // Listener/interfaz para manejar eventos de interacción con las tareas
    private OnTareaListener listener;

    // Definición de una interfaz para implementar el patrón Observer
    // Permite comunicar eventos del adapter a quien lo esté usando
    public interface OnTareaListener {
        // Método que se llamará cuando se quiera eliminar una tarea
        // Recibe el ID de la tarea y su posición en la lista
        void onEliminarTarea(int id, int position);
    }

    // Constructor del adapter
    // Recibe la lista de tareas y el listener para eventos
    public TareaAdapter(List<Tarea> listaTareas, OnTareaListener listener) {
        // Asigna la lista de tareas al atributo de la clase
        this.listaTareas = listaTareas;
        // Asigna el listener al atributo de la clase
        this.listener = listener;
    }

    // Anotación que indica que el retorno no puede ser null
    @NonNull
    // Anotación Override indica que sobrescribe un método de la clase padre
    @Override
    // Método que crea nuevas instancias de ViewHolder cuando el RecyclerView las necesita
    // Se llama cuando se necesita crear una nueva vista (no hay vistas recicladas disponibles)
    public TareaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Infla (convierte XML a objeto View) el layout item_tarea.xml
        // LayoutInflater.from obtiene el inflater del contexto del parent
        // parent es el RecyclerView que contendrá esta vista
        // false indica que no se debe adjuntar al parent automáticamente
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tarea, parent, false);
        // Crea y retorna un nuevo ViewHolder con la vista inflada
        return new TareaViewHolder(view);
    }

    // Anotación Override para sobrescribir método de la clase padre
    @Override
    // Método llamado para mostrar datos en una posición específica
    // Se llama cada vez que un item se vuelve visible en pantalla
    // holder: el ViewHolder a rellenar con datos
    // position: la posición del item en la lista
    public void onBindViewHolder(@NonNull TareaViewHolder holder, int position) {
        // Obtiene el objeto Tarea de la lista en la posición especificada
        Tarea tarea = listaTareas.get(position);
        // Establece el nombre de la tarea en el TextView correspondiente
        holder.tvNombreTarea.setText(tarea.getNombreTarea());
        // Establece la fecha y hora en el TextView correspondiente
        holder.tvFechaHora.setText(tarea.getFechaHora());
        // Establece el ID con formato "ID: X" en el TextView correspondiente
        holder.tvId.setText("ID: " + tarea.getId());

        // Configura el listener del botón eliminar usando una lambda
        // v es la vista (el botón) que fue clickeado
        holder.btnEliminar.setOnClickListener(v -> {
            // Verifica que el listener no sea null (evita NullPointerException)
            if (listener != null) {
                // Llama al método onEliminarTarea del listener
                // Pasa el ID de la tarea y la posición actual del adapter
                // getAdapterPosition() obtiene la posición actualizada por si cambió
                listener.onEliminarTarea(tarea.getId(), holder.getAdapterPosition());
            }
        });
    }

    // Anotación Override para sobrescribir método de la clase padre
    @Override
    // Método que retorna el número total de items en la lista
    // El RecyclerView usa esto para saber cuántos items debe mostrar
    public int getItemCount() {
        // Retorna el tamaño de la lista de tareas
        return listaTareas.size();
    }

    // Método público para eliminar un item de la lista
    // Se llama externamente cuando se confirma la eliminación
    public void eliminarItem(int position) {
        // Elimina el elemento de la lista en la posición especificada
        listaTareas.remove(position);
        // Notifica al RecyclerView que un item fue eliminado en esa posición
        // Esto activa las animaciones de eliminación
        notifyItemRemoved(position);
    }

    // Clase interna estática que representa el ViewHolder
    // static: no necesita referencia a la clase externa
    // Extiende de RecyclerView.ViewHolder
    public static class TareaViewHolder extends RecyclerView.ViewHolder {
        // TextView para mostrar el ID de la tarea
        TextView tvId;
        // TextView para mostrar el nombre de la tarea
        TextView tvNombreTarea;
        // TextView para mostrar la fecha y hora
        TextView tvFechaHora;
        // ImageButton para el botón de eliminar
        ImageButton btnEliminar;

        // Constructor del ViewHolder
        // Recibe la vista completa del item (inflada en onCreateViewHolder)
        public TareaViewHolder(@NonNull View itemView) {
            // Llama al constructor de la clase padre (RecyclerView.ViewHolder)
            super(itemView);
            // Busca y asigna el TextView del ID usando su ID de recurso
            tvId = itemView.findViewById(R.id.tvId);
            // Busca y asigna el TextView del nombre de tarea
            tvNombreTarea = itemView.findViewById(R.id.tvNombreTarea);
            // Busca y asigna el TextView de fecha y hora
            tvFechaHora = itemView.findViewById(R.id.tvFechaHora);
            // Busca y asigna el ImageButton de eliminar
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}