public class Avion implements TranporteMercancias, Conduncir {
    @Override
    public void TransporteMercancias() {
        System.out.println("Hola soy un avion y puedo transportar mercancias");
    }

    @Override
    public void Conducion() {
        System.out.println("Hola soy un avion y puedo transportar personas");
    }
    
}
