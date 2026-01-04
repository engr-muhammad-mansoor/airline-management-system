package sample.my_project_uvt;

public class passengers {

    int ID;
    String NAME, EMAIL, FLIGHT_ID,PHONE;

    public passengers(int ID, String NAME, String EMAIL, String FLIGHT_ID, String PHONE) {
        this.ID = ID;
        this.NAME = NAME;
        this.EMAIL = EMAIL;
        this.FLIGHT_ID = FLIGHT_ID;
        this.PHONE = PHONE;
    }


    public int getID() {return ID;}

    public String getNAME() {return NAME;}

    public String getEMAIL() {return EMAIL;}

    public String getFLIGHT_ID() {return FLIGHT_ID;}

    public String getPHONE() {return PHONE;}

    public void setID(int ID) {
        this.ID = ID;
    }

    public void setNAME(String NAME) {
        this.NAME = NAME;
    }

    public void setEMAIL(String EMAIL) {
        this.EMAIL = EMAIL;
    }

    public void setFLIGHT_ID(String FLIGHT_ID) {
        this.FLIGHT_ID = FLIGHT_ID;
    }

    public void setPHONE(String PHONE) {
        this.PHONE = PHONE;
    }
}


