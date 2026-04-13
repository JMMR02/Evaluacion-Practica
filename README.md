# Sistema de Matrículas con Docker

## Descripción

Este proyecto es una aplicación web para gestionar cursos, estudiantes y matrículas.

Incluye:

* Frontend Angular
* Backend Spring Boot
* Base de datos PostgreSQL
* API Gateway simulado con Nginx
* Comunicación asíncrona simulada
* Despliegue con Docker Compose

---

## Requisitos

* Docker
* Docker Compose

---

## Ejecución del proyecto

1. Clonar el repositorio:

```bash
git clone https://github.com/JMMR02/Evaluacion-Practica
cd Evaluacion-Practica
```

2. Ejecutar el sistema:

```bash
docker compose up --build
```

3. Abrir en el navegador:

```
http://localhost:4200
```

---

## Estructura del proyecto

* `frontend` → Angular + Nginx (API Gateway)
* `matriculas` → Backend Spring Boot
* `postgres` → Base de datos PostgreSQL

---

## Arquitectura

El sistema implementa una arquitectura distribuida simulada:

* API Gateway mediante Nginx, centralizando las peticiones del frontend
* Comunicación asíncrona mediante eventos internos en Spring Boot
* Base de datos distribuida simulada mediante separación lógica por módulos
* Contenerización completa utilizando Docker Compose

---

## Ejecución y logs del sistema

Al ejecutar el proyecto con Docker Compose, se levantan los siguientes servicios:

* Frontend (Angular + Nginx)
* Backend (Spring Boot)
* Base de datos (PostgreSQL)

En la consola se pueden observar logs que evidencian:

* Inicialización del servidor Spring Boot
* Recepción de peticiones HTTP
* Funcionamiento del API Gateway (Nginx)
* Actividad de la base de datos PostgreSQL

Estos logs confirman que el sistema se encuentra en ejecución y que los componentes se comunican correctamente.

---

## Comunicación asíncrona

El sistema implementa un mecanismo de comunicación asíncrona simulada:

1. Se registra una matrícula.
2. Se guarda en la base de datos.
3. Se dispara un evento interno.
4. Un listener procesa la información de forma asíncrona.
5. Se genera una notificación en consola.

Esto permite simular el comportamiento desacoplado de sistemas distribuidos reales.

---

## Evidencias

* Registro de cursos
* Registro de estudiantes
* Registro de matrículas
* Logs de ejecución en consola
* Notificación asíncrona tras registrar una matrícula

---

## Autor

Proyecto académico - Aplicaciones Distribuidas
**Jorge Miguel Martínez Rosero**
Cuarto Nivel
