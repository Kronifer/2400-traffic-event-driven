import random

cars = []

for i in range(200):
    if random.random() <= 0.3: # 30 percent chance for car on arterial
        newcar = [i,0,0] 
        if random.random() <= 0.25: # 1 in 4 chance for arterial to turn
            newcar.append(random.randint(1,4))
        else:
            newcar.append(-1)
        cars.append(newcar)
    for j in range(1,5):
        if random.random() > 0.8:
            continue
        newcar = [i,j]
        if random.random() <= 0.3: # 30% chance to enter arterial
            newcar.append(1)
            if random.random() <= 0.25: # 25% chance of right turning to left turn early
                newcar.append(random.randint(j+1,5))
            else:
                newcar.append(-1)
        else:
            newcar.append(0)
            newcar.append(-1)
        cars.append(newcar)
print(cars)
final_content = ""
for i in range(len(cars)):
    if i != len(cars)-1:
        final_content += ",".join([str(j) for j in cars[i]]) + "\n"
    else:
        final_content += ",".join([str(j) for j in cars[i]])

with open("../inputs/cars_random_heavy_side.txt", "w") as f:
    f.write(final_content)