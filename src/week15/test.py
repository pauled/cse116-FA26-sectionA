class Person:
    def __init__(self, name, age):
        self.name = name
        self.age = age
    def ageYear(self):
        self.age+=1
    def __str__(self):
        out=self.name+" age: "+str(self.age)
        return out
class College:
    def __init__(self,name):
        self.nameC=name
class Student(Person,College):
    def __init__(self,name,age,gpa,college):
        self.gpa=gpa
        Person.__init__(self,name,age)
        College.__init__(self,college)
    def __str__(self):
        out=Person.__str__(self)
        out+=" gpa: "+str(self.gpa)+" college: "+self.nameC
        return out

p1 = Person("Emil", 36)

print(p1.name)
print(p1.age)
p1.ageYear()
print(p1.age)
print(p1)
s1=Student("Bob",22,3.0,"UB")
print(s1)