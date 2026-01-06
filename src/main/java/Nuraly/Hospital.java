package Nuraly;
public  class Hospital{
    private String name;
    private String adress;
    private int number;
    public Hospital(String name,String adress,int number){
        this.name=name;
        this.adress=adress;
        this.number=number;
    }
    public String getName(){
        return name;
    }
    public String getAdress(){
        return adress;
    }
    public int getNumber(){
        return number;
    }
    public String setName(){
        return name;
    }
    public String setAdress(){
        return adress;
    }
    public int setNumber(){
        return number;
    }
    public void displayInfo() {
        System.out.println("Hospitals name: "+name+";"+"adress:"+adress+";"+"number:+77"+number);}
}


