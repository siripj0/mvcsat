package Model;

public class Contestant {

    private String id;
    private String name;
    private String performance;
    private String status;

    public Contestant(String id, String name, String performance, String status) {
        this.id = id;
        this.name = name;
        this.performance = performance;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPerformance() {
        return performance;
    }

    public String getStatus() {
        return status;
    }
}