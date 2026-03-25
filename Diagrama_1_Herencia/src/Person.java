public class Person {
    // Atributos
    private String name;
    private String address;

    // Constructor
    public Person(String name, String address){
        this.name = name;
        this.address = address;
    }
    //Metodos publico llamado getName que devolvera el nombre de la persona
    public String getName(){
        return name;
    }
    public String getAddress(){
        return address;
    }
    public void setAddress(String address){
        this.address = address;
    }
    @Override

    public String toString(){
        return "Nombre: " +this.name+ "\n" +
                "Dirección: "+this.address;
    }




}
