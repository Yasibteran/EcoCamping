
```mermaid
erDiagram
    CLIENTE ||--o{ ARRIENDO : realiza

    CLIENTE {
        VARCHAR codigo PK
        VARCHAR nombre_completo
        VARCHAR telefono
    }

    ARRIENDO {
        VARCHAR codigo PK
        VARCHAR marca
        VARCHAR modelo
        INT cantidad_dias
        VARCHAR estado
        VARCHAR codigo_cliente FK
        VARCHAR tipo_arriendo
        INT capacidad_personas
        BOOLEAN impermeable
        INT temperatura_minima
        VARCHAR material
    }
```

Relacion 1:N: un cliente puede tener varios arriendos.
Cada arriendo pertenece a un cliente.