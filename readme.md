## Descripción
Sistema de ventas simple desarrollado con Hibernate que implementa consultas personalizadas utilizando HQL y DTOs para la proyección de reportes.

##  Tecnologías utilizadas
- Java
- Hibernate (JPA)
- HQL (Hibernate Query Language)
- JUnit
- MySQL

##  Conceptos aplicados
- DTO Projection para consultas personalizadas
- Consultas agregadas (SUM, GROUP BY)
- Patrón DAO para acceso a datos
- Manejo de relaciones (@OneToMany, @ManyToOne)

## 📊 Ejemplos de consultas realizadas
- Productos con mayores ingresos entre dos fechas
- Productos más vendidos entre dos fechas
- Ventas por día y entre rangos de fechas
- Total generado entre fechas

## ⚙️ Configuración

El proyecto utiliza MySQL.

1. Copiar el archivo:
   ```bash
   hibernate.properties.example → hibernate.properties