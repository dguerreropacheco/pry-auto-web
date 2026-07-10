Feature: Agregar producto al carrito

  @AgregarProductoCarrito @FlujoPrueba
  Scenario Outline: Agregar un producto al carrito
    Given el usuario esta en la pagina de inicio
    When se selecciona un producto "<nombreProducto>"
    And se selecciona en agregar al carrito
    Then se agrega el producto al carrito con éxito
    Examples:

      | nombreProducto        |
      | Samsung galaxy s6     |
      | Sony vaio i5          |
