# Instrucciones para Mover el Backend

## 📁 Ubicación Actual
```
C:\workspace\Prueba 2 Fullstack-2\backend-spring\
```

## 🎯 Ubicación Recomendada (Nueva)
```
C:\workspace\techstore-backend\
```

## 📋 Pasos para Mover

### 1. Crear Nueva Carpeta

Abre PowerShell o CMD y ejecuta:

```powershell
# Crear la nueva carpeta
mkdir C:\workspace\techstore-backend
```

### 2. Copiar Archivos

**Opción A: Desde PowerShell**
```powershell
# Desde la raíz del proyecto actual
Copy-Item -Path "backend-spring\*" -Destination "C:\workspace\techstore-backend\" -Recurse -Force
```

**Opción B: Manualmente**
1. Abre el explorador de archivos
2. Navega a: `C:\workspace\Prueba 2 Fullstack-2\backend-spring`
3. Selecciona todos los archivos (Ctrl+A)
4. Copia (Ctrl+C)
5. Navega a: `C:\workspace\techstore-backend`
6. Pega (Ctrl+V)

### 3. Verificar Archivos Copiados

Asegúrate de que estos archivos estén en la nueva ubicación:

- ✅ `pom.xml`
- ✅ `.gitignore`
- ✅ `README.md`
- ✅ `QUICK_START.md`
- ✅ Carpeta `src/` completa

### 4. Probar el Backend en la Nueva Ubicación

```powershell
cd C:\workspace\techstore-backend
mvn clean install
mvn spring-boot:run
```

### 5. Verificar que Funciona

1. Abre: http://localhost:8080/api/v1/productos
2. Deberías ver una lista de productos (JSON)
3. Abre: http://localhost:8080/swagger-ui.html
4. Deberías ver la documentación de Swagger

## ✅ Checklist

- [ ] Nueva carpeta creada
- [ ] Todos los archivos copiados
- [ ] Backend compila sin errores
- [ ] Backend se ejecuta correctamente
- [ ] API responde en http://localhost:8080
- [ ] Swagger está disponible

## 🔄 Actualizar Frontend (Si es Necesario)

El frontend NO necesita cambios si el backend sigue corriendo en `localhost:8080`.

Solo verifica que tu `.env` tenga:
```env
REACT_APP_API_URL=http://localhost:8080/api/v1
```

## 🗑️ Limpiar (Opcional)

Una vez verificado que el backend funciona en la nueva ubicación, puedes:

1. Eliminar la carpeta `backend-spring` del proyecto original
2. O mantenerla como backup

## 📝 Notas

- El backend es completamente independiente
- No necesita estar en la misma carpeta que el frontend
- Solo necesitan poder comunicarse vía HTTP
- La URL del backend se configura en el frontend mediante `.env`

---

**¡Listo!** Tu backend ahora está en una carpeta separada e independiente.


