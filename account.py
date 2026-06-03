class person1:
    

    def withdraw(self, amount):
        if amount <= self.balance:
            self.balance -= amount
            print("withdrawn amount is", amount)
        else:
            print("insufficient funds")
class person2(person1):
    def __init__(self,  balance):
        
        self.balance = balance
    def withdraw(self, amount):
        amt=int(input("enter the amount to be withdrawn"))
        super().withdraw(amt)
        if amount <= self.balance:
            self.balance -= amount
            print("withdrawn amount is", amount)
        else:
            print("insufficient funds")
p2 = person2("Alice", 3000) 
p2.withdraw(2000)               