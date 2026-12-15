<a id="readme-top"></a>

<br />
<div align="center">
  <a href="https://github.com/viarenasb/FatStoreGym">
    <img src="images/LogotipoFatsToreGymWhiteFont.png" alt="Logo"  height="130">
  </a>

<h3 align="center">FatStoreGym</h3>

  <p align="center">
    Sistema de gestión integral para gimnasio desarrollado en Java.
    <br />
    <a href="https://github.com/viarenasb/FatStoreGym"><strong>Explorar documentación »</strong></a>
    <br />
    <br />
    <a href="https://github.com/viarenasb/FatStoreGym/issues/new?labels=bug">Reportar Bug</a>
    &middot;
    <a href="https://github.com/viarenasb/FatStoreGym/issues/new?labels=enhancement">Solicitar Mejora</a>
  </p>
</div>

<details>
  <summary>Tabla de Contenidos</summary>
  <ol>
    <li>
      <a href="#acerca-del-proyecto">Acerca del Proyecto</a>
      <ul>
        <li><a href="#características-principales">Características principales</a></li>
        <li><a href="#estructura-del-proyecto">Estructura del proyecto</a></li>
        <li><a href="#construido-con">Construido Con</a></li>
      </ul>
    </li>
    <li>
      <a href="#comenzando">Comenzando</a>
      <ul>
        <li><a href="#prerequisitos">Prerrequisitos</a></li>
        <li><a href="#instalación">Instalación</a></li>
      </ul>
    </li>
    <li><a href="#autores-y-contribuidores">Autores y Contribuidores</a></li>
  </ol>
</details>

## Acerca del Proyecto

[![Captura del Proyecto][product-screenshot]](https://github.com/viarenasb/FatStoreGym)

**FatStoreGym** es una aplicación diseñada para optimizar la administración de un gimnasio, permitiendo gestionar de forma centralizada [socios/clientes, membresías, planes de entrenamiento, control de asistencia y ventas].

### Características principales:
* Gestión de clientes y suscripciones.
* Interfaz gráfica estilizada con CSS.
* [Agrega aquí otras funcionalidades clave de tu app, ej. persistencia de datos, reportes, etc.]

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>

### Estructura del proyecto:
```text
FatStoreGym/
├── src/
│   └── main/
│       ├── java/
│       │   ├── cl/
│       │   │   └── fatstoregym/
│       │   │       └── fatstoregym/
│       │   │           ├── conexion/
│       │   │           │   └── ConexionDB
│       │   │           ├── controller/
│       │   │           │   └── MainController
│       │   │           ├── dao/
│       │   │           │   ├── FatStoreGymDAO
│       │   │           │   ├── FatStoreGymMysqlDAO
│       │   │           │   └── PersistenciaException
│       │   │           ├── model/
│       │   │           │   ├── Cliente
│       │   │           │   ├── Entrenable
│       │   │           │   ├── Estado
│       │   │           │   ├── Suscripcion
│       │   │           │   ├── SuscripcionAnual
│       │   │           │   └── SuscripcionMensual
│       │   │           ├── App
│       │   │           └── Launcher
│       │   └── module-info.java
│       └── resources/
│           └── cl/
│               └── fatstoregym/
│                   └── fatstoregym/
│                       ├── styles/
│                       │   └── styles.css
│                       └── view/
│                           └── main-view.fxml
├── .gitignore
├── README.md
└── pom.xml
```

### Construido Con

* [![Java][Java]][Java-url]
* [![CSS][CSS]][CSS-url]
* [![Apache Maven][Maven]][Maven-url]

<p align="right">(<a href="#readme-top">volver arriba</a>)</p>

## Comenzando

Sigue estos pasos para obtener una copia local y ejecutar el proyecto en tu entorno de desarrollo.

### Prerrequisitos

* **Java Development Kit (JDK)** 17 o superior
* **Maven** (si el proyecto utiliza gestión de dependencias)
* Un IDE compatible con Java (IntelliJ IDEA, NetBeans o Eclipse)

### Instalación

1. Clona el repositorio:
   ```sh
   git clone [https://github.com/viarenasb/FatStoreGym.git](https://github.com/viarenasb/FatStoreGym.git)

### Autores y Contribuidores

* **Vicente Arenas** (`@viarenasb`) — Autor / Desarrollador
* **Jose Ramos** (`@`) — Autor / Desarrollador
* **Nicolas Moreno** (`@`) — Autor / Desarrollador


[Java]: https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white
[Java-url]: https://www.java.com/es/
[CSS]: https://img.shields.io/badge/CSS3-1572B6?style=for-the-badge&logo=css3&logoColor=white
[CSS-url]: https://developer.mozilla.org/es/docs/Web/CSS
[Maven]: https://img.shields.io/badge/Apache%20Maven-C71A36?style=for-the-badge&logo=apache%20maven&logoColor=white
[Maven-url]: https://maven.apache.org/