# Ejercicio 4.2.7 - Sistema de Suscripción a Canales de Video Streaming
## Contexto del Problema
- Una plataforma de contenidos multimedia permite a los usuarios suscribirse a canales de creadores independientes. Cuando un creador sube un nuevo video, solo los usuarios que forman parte de la lista de seguidores de ese canal específico deben recibir una alerta emergente.
## Objetivo
- Implementar un Observer que gestione suscripciones filtradas y selectivas bajo un entorno de múltiples canales independientes.
### Requisitos funcionales:
* Permitir que los usuarios se suscriban o cancelen su suscripción a canales de video particulares.
* Publicar un nuevo contenido especificando el identificador del canal y asegurar que solo los usuarios registrados en dicho canal reciban la alerta.
### Restricciones técnicas:
* El sistema de canales debe actuar como un gestor de eventos indexados por identificador de emisor.
* Los clientes observadores deben implementar una interfaz unificada que reciba los metadatos del video publicado.
# Salida por Consola
<img width="874" height="397" alt="image" src="https://github.com/user-attachments/assets/52bf5358-936c-452b-ab7c-9ab17d72f96d" />
