public class Car implements Comparable<Car> {
    private static int idCounter = 1;
    private int id;
    private int timeCreated;
    private int timeExited;
    private boolean isArterial;
    private boolean turningFromSide;
    private Integer nextDestination;
    private int enteringAt;
    private int intersectionEntered;
    private int intersectionExited;
    private boolean originallyTurningFromSide;
    private int turnLeftAt;

    public Car(int timeCreated, int enteringAt, boolean turningFromSide, int turnLeftAt) {
        this.id = idCounter++;
        this.timeCreated = timeCreated;
        this.isArterial = enteringAt == 0;
        this.turningFromSide = turningFromSide;
        this.originallyTurningFromSide = turningFromSide;
        this.timeExited = -1;
        this.enteringAt = enteringAt;
        this.intersectionEntered = enteringAt == 0 ? 1 : enteringAt;
        this.turnLeftAt = turnLeftAt;
    }

    public void markArterial() {
        this.isArterial = true;
    }

    public int getTurningLeftAt() {
        return this.turnLeftAt;
    }

    public int getEnteringAt() {
        return enteringAt;
    }

    public int getIntersectionEntered() {
        return intersectionEntered;
    }

    public int getIntersectionExited() {
        return intersectionExited;
    }

    public void setIntersectionExited(int intersection) {
        this.intersectionExited = intersection;
    }

    public boolean getOriginallyTurningFromSide() {
        return originallyTurningFromSide;
    }

    public void setTimeExited(int time) {
        this.timeExited = time;
    }

    public void setNextDestination(int next) {
        this.nextDestination = next;
    }

    public int getNextDestination() {
        return nextDestination;
    }

    public int getTurnLeftAt() {
        return turnLeftAt;
    }

    public int getId() {
        return id;
    }

    public int getTimeCreated() {
        return timeCreated;
    }

    public int getTimeExited() {
        return timeExited;
    }

    public boolean getIsArterial() {
        return isArterial;
    }

    public boolean getTurningFromSide() {
        return turningFromSide;
    }

    public void stopTurningFromSide() {
        turningFromSide = false;
    }

    public int compareTo(Car other) {
        return this.timeCreated - other.timeCreated;
    }

    public String toString() {
        return String.format("Car[id=%d, timeCreated=%d]", this.id, this.timeCreated);
    }
}
