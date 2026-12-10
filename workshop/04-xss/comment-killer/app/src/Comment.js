// MITIGACION (Taller 4 - XSS Comment Killer):
// La version original de esta funcion tomaba el texto de un comentario
// (dato no confiable, escrito por cualquier usuario) y lo ejecutaba con
// eval(), reimplementando a mano la ejecucion de <script> que React evita
// por diseno (JSX escapa el texto antes de insertarlo en el DOM).
// Eso convertia cualquier comentario almacenado en codigo JavaScript
// ejecutado en el navegador de cualquier otro usuario que viera la pagina
// (XSS almacenado).
//
// La correccion es no ejecutar nunca contenido proveniente del usuario.
// Los comentarios ya se muestran de forma segura como texto en
// components/Card.jsx (`{props.comment}`), que React escapa automaticamente.
// Por lo tanto esta funcion ya no necesita hacer nada: se deja como no-op
// para no romper las llamadas existentes en App.js.
export function Parse(comment) {
    void comment;
}
