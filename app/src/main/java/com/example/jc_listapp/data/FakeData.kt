package com.example.jc_listapp.data

fun getCountries() = listOf("Argentina", "México", "Uruguay", "Colombia", "España", "Panamá", "Perú")

fun getFriends() = listOf("Ricardo", "Magdalena", "Arturo","Laura","Claudia", "Fabiola")

fun getAllFoods() = listOf(
    Food(
        name = "Pizza Margarita",
        description = "Pizza clásica italiana con tomate, mozzarella y albahaca fresca.",
        imgUrl = "https://images.unsplash.com/photo-1513104890138-7c749659a591",
        createdBy = "La Trattoria"
    ),
    Food(
        name = "Hamburguesa Completa",
        description = "Hamburguesa con carne, queso cheddar, lechuga, tomate y bacon.",
        imgUrl = "https://images.unsplash.com/photo-1568901346375-23c9450c58cd",
        createdBy = "Burger House"
    ),
    Food(
        name = "Sushi",
        description = "Variedad de rolls de arroz con salmón, palta y queso crema.",
        imgUrl = "https://images.unsplash.com/photo-1579871494447-9811cf80d66c",
        createdBy = "Tokyo Sushi Bar"
    ),
    Food(
        name = "Tacos Mexicanos",
        description = "Tacos rellenos de carne, cebolla, cilantro y salsa picante.",
        imgUrl = "https://images.unsplash.com/photo-1552332386-f8dd00dc2f85",
        createdBy = "El Mariachi"
    ),
    Food(
        name = "Ensalada César",
        description = "Ensalada fresca con pollo, croutons y aderezo César.",
        imgUrl = "https://images.unsplash.com/photo-1546793665-c74683f339c1",
        createdBy = "Green Garden"
    ),
    Food(
        name = "Pasta Carbonara",
        description = "Pasta italiana con salsa cremosa, panceta y queso parmesano.",
        imgUrl = "https://images.unsplash.com/photo-1612874742237-6526221588e3",
        createdBy = "Roma Pasta"
    ),
    Food(
        name = "Empanadas",
        description = "Empanadas horneadas rellenas de carne cortada a cuchillo.",
        imgUrl = "https://images.unsplash.com/photo-1626700051175-6818013e1d4f",
        createdBy = "El Buen Sabor"
    ),
    Food(
        name = "Ramen",
        description = "Sopa japonesa con fideos, huevo, cerdo y caldo saborizado.",
        imgUrl = "https://images.unsplash.com/photo-1557872943-16a5ac26437e",
        createdBy = "Ramen House"
    ),
    Food(
        name = "Helado",
        description = "Helado artesanal de chocolate con trozos de almendra.",
        imgUrl = "https://images.unsplash.com/photo-1497034825429-c343d7c6a68f",
        createdBy = "Dolce Gelato"
    ),
    Food(
        name = "Asado Argentino",
        description = "Corte de carne vacuna cocinado a la parrilla con chimichurri.",
        imgUrl = "https://images.unsplash.com/photo-1529193591184-b1d58069ecdd",
        createdBy = "Parrilla Don Julio"
    )
)