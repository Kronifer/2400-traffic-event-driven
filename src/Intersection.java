import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;

public class Intersection {
    private Queue<Car> arterialQueue;
    private Queue<Car> sideQueue;
    private int arterialDuration;
    private int sideDuration;
    private IntersectionState currentState;
    private int intersectionTimer;
    private int currentTick;
    private int intersectionNumber;
    private ArrayList<Car> carBuffer;

    public Intersection(int id, int arterialT, int sideT) {
        this.arterialQueue = new ArrayDeque<>();
        this.sideQueue = new ArrayDeque<>();
        this.currentState = IntersectionState.ARTERIAL_OPEN;
        this.arterialDuration = arterialT;
        this.sideDuration = sideT;
        this.intersectionNumber = id;
        this.intersectionTimer = 0;
        this.currentTick = 0;
        this.carBuffer = new ArrayList<>();
    }

    public void addCarToQueue(Car c) {
        if (c.getIsArterial()) {
            this.arterialQueue.add(c);
        } else {
            this.sideQueue.add(c);
        }
    }

    public void addCarAfterTick(Car c) {
        this.carBuffer.add(c);
    }

    private void handleIntersectionState() {
        switch (this.currentState) {
            case IntersectionState.ARTERIAL_OPEN:
                if (this.intersectionTimer == this.arterialDuration) {
                    this.intersectionTimer = 0;
                    System.out.printf("t=%d: Intersection %d switched to Side\n", this.currentTick,
                            this.intersectionNumber);
                    this.currentState = IntersectionState.SIDE_OPEN;
                }
                break;
            case IntersectionState.SIDE_OPEN:
                if (this.intersectionTimer == this.sideDuration) {
                    this.intersectionTimer = 0;
                    System.out.printf("t=%d: Intersection %d switched to Arterial\n", this.currentTick,
                            this.intersectionNumber);
                    this.currentState = IntersectionState.ARTERIAL_OPEN;
                }
                break;
        }
    }

    private Car handleIntersectionQueue() {
        switch (this.currentState) {
            case IntersectionState.ARTERIAL_OPEN:
                if (!this.arterialQueue.isEmpty()) {
                    Car arterialCar = this.arterialQueue.peek();
                    if (arterialCar.getTurnLeftAt() == this.intersectionNumber) {
                        arterialCar.setNextDestination(-1);
                        arterialCar.setTimeExited(this.currentTick);
                        arterialCar.setIntersectionExited(this.intersectionNumber);
                        return this.arterialQueue.poll();
                    }
                    arterialCar.setNextDestination(this.intersectionNumber + 1);
                    return this.arterialQueue.poll();
                } else if (!this.sideQueue.isEmpty()) {
                    if (this.sideQueue.peek().getTurningFromSide()) {
                        this.sideQueue.peek().setNextDestination(this.intersectionNumber + 1);
                        return this.sideQueue.poll();
                    }
                }
                break;
            case IntersectionState.SIDE_OPEN:
                if (!this.sideQueue.isEmpty()) {
                    this.sideQueue.peek().setNextDestination(
                            this.sideQueue.peek().getTurningFromSide() ? this.intersectionNumber + 1 : -1);
                    if (!this.sideQueue.peek().getTurningFromSide()) {
                        this.sideQueue.peek().setTimeExited(this.currentTick);
                    }
                    return this.sideQueue.poll();
                }
                break;
        }
        return null;
    }

    public Car tick() {
        this.handleIntersectionState();
        Car c = this.handleIntersectionQueue();
        this.intersectionTimer++;
        this.currentTick++;
        while (!carBuffer.isEmpty()) {
            this.addCarToQueue(carBuffer.remove(0));
        }
        return c;
    }

    public int getId() {
        return intersectionNumber;
    }
}