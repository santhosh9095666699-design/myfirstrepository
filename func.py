class atm:
    balance=3000

    def withdrawsimuntaneouly(self,amt1,amt2):
       if atm.balance>=amt1:
           atm.balance=atm.balance-amt1
           print("amt1 is debited")
       else:
           print("insufficient balance")
       if atm.balance>=amt2:
           atm.balance=atm.balance-amt2
           print("amt2 is debited")
       else:
           print("insufficient balance")
a=atm()
a.withdrawsimuntaneouly(2000,1500)                   

        
              


        