package v4;

public class Package {

    private int location;
    private int destination;
    private int status; // 0 - not picked up  ;  1 - picked up  ;  2 - delivered
    private int importance; // higher - more important

    public Package() {
        this.location = -1;
        this.destination = -1;
        this.status = 0;
        this.importance = 1;
    }

    public Package(int location, int destination, int status, int importance) {
        this.location = location;
        this.destination = destination;
        this.status = status;
        this.importance = importance;
    }


    public int getDestination() {
        return destination;
    }

    public void setDestination(int destination) {
        this.destination = destination;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }


    public int getLocation() {
        return location;
    }

    public void setLocation(int location) {
        this.location = location;
    }

    public int getImportance() {
        return importance;
    }

    public void setImportance(int importance) {
        this.importance = importance;
    }
}
