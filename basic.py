
with open("sample2.txt","w") as f1:
    f1.write("hello devil")
with open("sample2.txt","r") as f1:
    data=f1.read()
    a=input("enter the message to replace: ")
    newdata=data.replace("devil",a)
with open("sample2.txt","r") as f1:
    
    print(newdata)