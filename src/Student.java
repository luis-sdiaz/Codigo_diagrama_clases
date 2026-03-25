public class Student extends Person {
    private String program;
    private int year;
    private double fee;

    public Student(String name, String address, String program, int year, double fee){
        super(name, address);
        this.program = program;
        this.year = year;
        this.fee = fee;
    }
    public String getProgram(){ // esta linea declara el metodo getprogram que sirve para obtener o devolver el programa
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    @Override
    public String toString()
    {
        return "Estudiante: "+this.getName()+ "\n"+
                "Direccion: "+this.getAddress()+ "\n"+
                "Programa: "+this.program+ "\n"+
                "Año: "+this.year+ "\n"+
                "Cuota : "+this.fee;
    }
}
