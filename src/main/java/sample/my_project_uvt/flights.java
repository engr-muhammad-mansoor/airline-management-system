package sample.my_project_uvt;

public class flights{

    int id;
    String source,destination,takeof,company;


    public flights(int id, String source, String destination, String takeof, String company) {
        this.id = id;
        this.source = source;
        this.destination = destination;
        this.takeof = takeof;
        this.company = company;
    }

    public flights(String s, String source, String berlin, String takeof, String wizzAir) {
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setTakeof(String takeof) {
        this.takeof = takeof;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public int getId() {
        return id;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getTakeof() {
        return takeof;
    }

    public String getCompany() {
        return company;
    }

}
