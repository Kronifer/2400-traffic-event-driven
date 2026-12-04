import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java Main [Path to Cars File] [Path to Intersection file]");
            System.exit(1);
        }
        PriorityQueue<Car> cars = readCarsFromFile(args[0]);
        int carCount = cars.size();

        ArrayList<Intersection> intersections = readIntersectionsFromFile(args[1]);

        int carsPassed = 0;
        int currentTick = 0;

        ArrayList<Car> finishedCars = new ArrayList<>();

        while (carsPassed != carCount) {
            for (int i = 0; i < intersections.size(); i++) {
                Intersection in = intersections.get(i);
                Car c = in.tick();
                if (c != null) {
                    if (c.getNextDestination() != -1 && c.getNextDestination() > intersections.size()) {
                        c.setNextDestination(-1);
                        c.setTimeExited(currentTick);
                        c.setIntersectionExited(in.getId());
                    }
                    if (c.getNextDestination() == -1) {
                        if (c.getEnteringAt() != 0 && !c.getOriginallyTurningFromSide()) {
                            c.setIntersectionExited(c.getIntersectionEntered());
                        } else if (c.getIntersectionExited() == 0) {
                            c.setIntersectionExited(in.getId());
                        }
                        carsPassed++;
                        System.out.printf("t=%d: %s from %d to Exited (time in simulation: %d)\n", currentTick, c,
                                in.getId(), c.getTimeExited() - c.getTimeCreated());
                        finishedCars.add(c);
                    } else {
                        System.out.printf("t=%d: %s from %d %s to %d Arterial\n", currentTick, c, in.getId(),
                                c.getTurningFromSide() ? "Side" : "Arterial", in.getId() + 1);
                        c.stopTurningFromSide();
                        c.markArterial();
                        intersections.get(in.getId()).addCarAfterTick(c);
                    }
                }
            }

            while (true) {
                if (!cars.isEmpty() && cars.peek().getTimeCreated() == currentTick) {
                    System.out.printf("t=%d: %s added to Intersection %s %s\n", currentTick, cars.peek(),
                            cars.peek().getEnteringAt() != 0 ? Integer.toString(cars.peek().getEnteringAt()) : "1",
                            cars.peek().getIsArterial() ? "Arterial" : "Side");
                    if (cars.peek().getEnteringAt() == 0) {
                        intersections.get(0).addCarToQueue(cars.poll());
                    } else {
                        intersections.get(cars.peek().getEnteringAt() - 1).addCarToQueue(cars.poll());
                    }
                } else {
                    break;
                }
            }
            currentTick++;
        }

        // Write finished cars to a timestamped CSV file
        File outputDirectory = new File("../outputs");
        if (!outputDirectory.exists()) {
            outputDirectory.mkdirs();
        }

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        try (PrintWriter writer = new PrintWriter(new File(outputDirectory, "finishedCars_" + timestamp + ".csv"))) {
            for (Car car : finishedCars) {
                writer.printf("%d,%d,%d,%d,%d%n",
                        car.getId(),
                        car.getIntersectionEntered(),
                        car.getTimeCreated(),
                        car.getIntersectionExited(),
                        car.getTimeExited());
            }
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: UNABLE TO CREATE OUTPUT FILE.");
            System.exit(1);
        }
    }

    private static ArrayList<Intersection> readIntersectionsFromFile(String filename) {
        ArrayList<Intersection> intersections = new ArrayList<>();
        int currentIntersectionNumber = 1;
        try (Scanner s = new Scanner(new File(filename))) {
            while (s.hasNextLine()) {
                String[] parts = s.nextLine().split(",");
                intersections.add(new Intersection(currentIntersectionNumber++, Integer.parseInt(parts[0]),
                        Integer.parseInt(parts[1])));
            }
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: INTERSECTION FILE NOT FOUND.");
            System.exit(1);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ERROR: MALFORMED INTERSECTION FILE.");
            System.exit(1);
        } catch (NumberFormatException e) {
            System.out.println("ERROR: MALFORMED INTERSECTION FILE.");
            System.exit(1);
        }
        return intersections;
    }

    private static PriorityQueue<Car> readCarsFromFile(String filename) {
        PriorityQueue<Car> q = new PriorityQueue<>();
        try (Scanner s = new Scanner(new File(filename))) {
            while (s.hasNextLine()) {
                String[] parts = s.nextLine().split(",");
                q.add(new Car(
                        Integer.parseInt(parts[0]),
                        Integer.parseInt(parts[1]),
                        Integer.parseInt(parts[2]) == 1,
                        Integer.parseInt(parts[3])));
            }
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: CAR FILE NOT FOUND.");
            System.exit(1);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ERROR: MALFORMED CAR FILE. (" + e.getMessage() + ")");
            System.exit(1);
        } catch (NumberFormatException e) {
            System.out.println("ERROR: MALFORMED CAR FILE.");
            System.exit(1);
        }
        return q;
    }
}
