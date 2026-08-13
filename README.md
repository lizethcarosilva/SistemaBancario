#Lógica en JAVA de Sistema Bancario

*Se crea la clase padre ´CuentaBancaria´.
*Se crea la clase hija ´CuentaAhorros´.
*Se crea la clase hija ´CuentaCorriente´.
*Se crea la clase hija ´CuentaInversión´.

##¿Por qué fue necesario usar CuentaBancaria como tipo de variable en lugar de cada tipo específico? ¿Qué ventaja concreta te dio?


 Se utiliza CuentaBancaria como tipo de variable porque las cuentas hijas comparten los métodos definidos en la clase padre. Gracias al polimorfismo, podemos trabajar con CuentaAhorros, CuentaCorriente y CuentaInversion de una misma manera, sin que Main tenga que conocer el tipo específico de cada cuenta.
 La ventaja concreta es que si en el futuro se agrega una nueva clase de cuenta que herede de CuentaBancaria, podemos utilizarla sin tener que cambiar la lógica principal de Main.
