public class Car {
    private String regNmbr;

    public Car() {
        regNmbr = "ABC123";

    }

    public void setRegNmbr(String regNmbr) {
        if(regNmbr.length() != 6)
            System.out.println("Wrong formating, registration number can only be six characters");
        else
            this.regNmbr = regNmbr;
    }


    public String getRegNmbr() {
        return regNmbr;
    }
}
