package co.mil.fac.cetad.app.infrastructure.constant;

public interface Messages {

    // Product Service Messages
    String PRODUCT_SERVICE_START_QUERY = "Iniciando consulta de productos";
    String PRODUCT_SERVICE_FOUND_PRODUCTS = "Se encontraron {} productos";
    String PRODUCT_SERVICE_NO_PRODUCTS = "No se encontraron productos en la base de datos";
    String PRODUCT_SERVICE_ERROR_PROCESSING = "Error al procesar los datos de productos";
    String PRODUCT_SERVICE_ERROR_DATA_ACCESS = "Error de acceso a datos al consultar productos: {}";
    String PRODUCT_SERVICE_ERROR_DATABASE = "Error al acceder a la base de datos. Por favor, intente más tarde.";
    String PRODUCT_SERVICE_ERROR_UNEXPECTED = "Error inesperado al consultar productos: {}";
    String PRODUCT_SERVICE_ERROR_UNEXPECTED_MESSAGE = "Error inesperado al procesar la solicitud. Por favor, contacte al administrador.";
    
    // Product CRUD Messages
    String PRODUCT_SERVICE_CREATING = "Creando nuevo producto: {}";
    String PRODUCT_SERVICE_CREATED = "Producto creado exitosamente con ID: {}";
    String PRODUCT_SERVICE_UPDATING = "Actualizando producto con ID: {}";
    String PRODUCT_SERVICE_UPDATED = "Producto actualizado exitosamente con ID: {}";
    String PRODUCT_SERVICE_DELETING = "Eliminando producto con ID: {}";
    String PRODUCT_SERVICE_DELETED = "Producto eliminado exitosamente con ID: {}";
    String PRODUCT_SERVICE_FINDING_BY_ID = "Buscando producto por ID: {}";
    String PRODUCT_SERVICE_FINDING_BY_NAME = "Buscando producto por nombre: {}";
    String PRODUCT_SERVICE_NOT_FOUND_BY_ID = "Producto no encontrado con ID: {}";
    String PRODUCT_SERVICE_NOT_FOUND_BY_NAME = "Producto no encontrado con nombre: {}";
    String PRODUCT_SERVICE_NAME_ALREADY_EXISTS = "Ya existe un producto con el nombre: {}";
    String PRODUCT_SERVICE_ERROR_CREATING = "Error al crear producto: {}";
    String PRODUCT_SERVICE_ERROR_UPDATING = "Error al actualizar producto: {}";
    String PRODUCT_SERVICE_ERROR_DELETING = "Error al eliminar producto: {}";

    // Exception Handler Messages
    String EXCEPTION_HANDLER_NOT_FOUND = "Recurso no encontrado: {}";
    String EXCEPTION_HANDLER_BAD_REQUEST = "Solicitud inválida: {}";
    String EXCEPTION_HANDLER_INVALID_TOKEN = "Token inválido: {}";
    String EXCEPTION_HANDLER_INTERNAL_ERROR = "Error interno del servidor: {}";
    String EXCEPTION_HANDLER_DATA_ACCESS = "Error de acceso a datos: {}";
    String EXCEPTION_HANDLER_DATA_ACCESS_MESSAGE = "Error al acceder a la base de datos. Por favor, intente más tarde.";
    String EXCEPTION_HANDLER_UNEXPECTED = "Error inesperado: {}";
    String EXCEPTION_HANDLER_UNEXPECTED_MESSAGE = "Error inesperado. Por favor, contacte al administrador.";

    // Security Messages
    String SECURITY_UNAUTHORIZED_ERROR = "Unauthorized";
    String SECURITY_FORBIDDEN_ERROR = "Forbidden";
    String SECURITY_UNAUTHORIZED_MESSAGE = "Acceso denegado. Se requiere un token JWT válido.";
    String SECURITY_FORBIDDEN_MESSAGE = "No tiene permisos para acceder a este recurso.";
    String SECURITY_ACCESS_DENIED_NOT_AUTHENTICATED = "Acceso denegado - No autenticado: {}";
    String SECURITY_ACCESS_DENIED_NO_PERMISSIONS = "Acceso denegado - Sin permisos: usuario={}, URI={}";
    String SECURITY_UNAUTHORIZED_ACCESS = "Acceso no autorizado: {}";
}

