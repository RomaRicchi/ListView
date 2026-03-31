# Proyecto Listado de Propiedades - MVVM (Estudiante)

Este proyecto implementa una lista de propiedades usando la arquitectura MVVM (Model-View-ViewModel) en Java, siguiendo buenas practicas y un estilo de codigo simple y ordenado.

## Flujo MVVM Implementado

1. **Activity (Vista):**
   - Es la encargada de mostrar la informacion al usuario.
   - No tiene logica de negocio.
   - Utiliza **ViewBinding** para acceder a las vistas del XML.
   - Observa el `EstadoUI` y los `Eventos` del ViewModel.
   - Cuando ocurre una accion (como un click), le avisa al ViewModel.

2. **ViewModel (Logica):**
   - Maneja la logica de la aplicacion y los datos.
   - No conoce nada de la Activity ni del Context de Android.
   - Expone los datos a traves de `LiveData`.
   - Utiliza una clase `EstadoUI` para comunicar si esta cargando, si hubo un error o si los datos estan listos (Exito).
   - Utiliza un `Evento` wrapper para mensajes que solo deben mostrarse una vez (como Toasts).

3. **Model (Datos):**
   - La clase `Propiedad` representa el objeto de datos.
   - En este ejemplo, el ViewModel genera datos de prueba simulando una carga de red.

## Reglas de Oro Seguidas:
- Nombres en español para claridad.
- Sin logica en la Activity.
- Sin Context en el ViewModel.
- Uso de ViewBinding.
- Estados claros (Cargando, Error, Exito).



