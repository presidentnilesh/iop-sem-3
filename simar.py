print("Simar")
with open("file1.txt", "r") as f1, open("file2.txt", "w") as f2:
   lines = f1.readlines()
 
   for i in range(len(lines)):
       if i % 2 == 0:
           f2.write(lines[i])
 
print("File copied successfully.")