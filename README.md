# COMP 2400 Assignment - Traffic Simulation

## Implementation Details

### Languages Used
* Java - For the actual simulation code
* Python - to generate data files
* PowerShell - simple runner script for the program

### Paradigms Used
* Object-Oriented - to cleanly divide responsibility and store data
* Event-Driven - the actual simulation - events run once per tick (adding cars to intersections, processing light state, processing intersection queues)

### Platform Used
I used Windows to test everything, specifically with PowerShell. The program itself will work on any Operating System and any shell, but the script to easily run the data files against intersections will only work with PowerShell (so only on Windows or Linux (for some reason, PowerShell runs on Linux))

### Parts Completed
The simulation is fully complete, according to the assignment spec. Events are processed once per tick, the lights change state, cars can pass through the intersection and leave the simulation when appropriate.

### One More Variable
I have chosen to implement turning. Cars can turn as follows:

* From a side street to the main arterial
* From the arterial to a side street (thereby leaving the arterial early)

These are not exclusive! A car can, for example, enter from side street 2, turn onto the arterial, and turn off at side street 4.

## Running the Program

### Compiling the Program (from the root of the project)
```sh
cd src
javac *.java
```

### Running the Program (from the root of the project)
```sh
cd src
java Main [path to cars file] [path to intersection file]
```
All data files are in the `inputs/` folder.

Or, if you're on Windows:
```sh
cd utils
.\runCarsOnIntersections.ps1 -CarFilePath [path to cars file]
```

### Generating new Car Data Files (if you want!)
There are 3 options for this: a rush hour file, a side-street heavy file, or a purely random file.
```sh
cd utils
python [applicable script].py
```
This will create a new file in the `inputs/` folder.

## Data Files Specification

### Input Specification

#### Intersections
Intersections are formatted as `arterial_time,side_time`. An example file would look like this:
```
20,10
30,20
40,30
```

#### Cars
Cars are more complicated. Each row is formatted as follows:
```
time_entered,queue_entered{0 for arterial, 1-n for a side street},turns_onto_arterial{1 if yes, 0 for no (always no for cars starting on arterial)},turns_left_at{1-5 if turning left, -1 otherwise}
```
An example data file will look like:
```
0,2,1,-1
0,4,1,-1
1,0,0,-1
1,1,1,2
3,0,0,3
4,2,1,-1
4,4,0,-1
5,0,0,-1
5,3,0,-1
6,0,0,3
6,1,0,-1
7,0,0,-1
7,3,1,-1
8,0,0,-1
8,2,0,-1
9,1,0,-1
```

### Output Specification

After running, a file will appear in the `outputs/` directory, called `finishedCars_yyyyMMdd__HHmmss.csv`, according to the current time at completion. Some files in the `outputs/` directory have been renamed for convenience, to denote the runs used in the analysis portion of the assignment.
The format per row is as follows:
```
car_id,intersection_entered{or 0 for the arterial},time_entered,intersection_exited,time_exited
```
An example output file will look like:
```
1,1,0,2,2
3,4,0,5,2
8,4,1,5,3
12,4,2,5,4
17,4,3,5,5
4,0,1,5,6
5,1,1,5,7
13,0,3,5,8
6,2,1,5,9
10,2,2,5,10
36,0,9,3,12
```

### Analysis File
Analysis is in the ANALYSIS.html file. The file was generated using RStudio.
