interface BasePizza {
    String getDescription();
    double getCost();
}

// ---------------- Base Pizza ----------------
class Margherita implements BasePizza {

    public String getDescription() {
        return "Margherita Pizza";
    }

    public double getCost() {
        return 200.0;
    }
}

// ---------------- Decorator ----------------
abstract class ToppingDecorator implements BasePizza {

    protected BasePizza pizza;

    public ToppingDecorator(BasePizza pizza) {
        this.pizza = pizza;
    }
}

// ---------------- Toppings ----------------
class Cheese extends ToppingDecorator {

    public Cheese(BasePizza pizza) {
        super(pizza);
    }

    public String getDescription() {
        return pizza.getDescription() + " + Cheese";
    }

    public double getCost() {
        return pizza.getCost() + 30;
    }
}

class Butter extends ToppingDecorator {

    public Butter(BasePizza pizza) {
        super(pizza);
    }

    public String getDescription() {
        return pizza.getDescription() + " + Butter";
    }

    public double getCost() {
        return pizza.getCost() + 20;
    }
}


public class Decorator {
    public static void main(String[] args) {

        BasePizza pizza = new Margherita();   // base
        pizza = new Cheese(pizza);            // add cheese
        // pizza = new Butter(pizza);            // add butter
   
        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());


        BasePizza bpizza = new Margherita();   // base
        bpizza = new Butter(bpizza); 

        
        System.out.println(bpizza.getDescription());
        System.out.println(bpizza.getCost());

    }
}
