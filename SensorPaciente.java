
public class SensorPaciente{
    private int idpaciente;
    private double temperatura;
    private int batimentos;

    public int getidpaciente(){
        return idpaciente;
    }

    public double gettemperatura(){
        return temperatura;
    }

    public int getbatimentos(){
        return batimentos;
    }

    public void setidpaciente(int idp){

    this.idpaciente = idp;

    }
    public void settemperatura(double temp){
        if (temp < 30 || temp > 45){ 
            System.out.println("Temperatura inválida. A temperatura deve estar entre 30°C e 45°C.");
        }else {
            this.temperatura = temp;
        }

    }

    public void setbatimentos(int bat){
        if (bat < 0){ 
            bat = 0;
            this.batimentos = bat;
        }else {
            this.batimentos = bat;
        }
    }
     public void gerarRelatorio(){
        System.out.println("ID do paciente registrado: " + idpaciente);
        System.out.println("Temperatura registrada: " + temperatura);
        System.out.println("Batimentos registrados: " + batimentos);
    }
}