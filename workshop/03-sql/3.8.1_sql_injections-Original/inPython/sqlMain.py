import sqlite3
from sqlite3 import Error

def create_connection(db_file):
    """ create a database connection to a SQLite database """
    conn = None
    try:
        conn = sqlite3.connect(db_file)
        print(sqlite3.version)
        return conn
    except Error as e:
        print(e)

    return conn



def checkPW(u, p):


#This is the method you need to implement.  
#It has to have the SAME functionality as the exercise in Java.
#The first version has to be vulnerable to SQL injection attacks,
#and the second version must use prepared statements to mitigate 
#that attack.
#
#The parameters are:
#u: username
#p: password
#
#Return value:
#True if the login attempt was successful.
#False otherwise.

  print("Done")

if __name__ == '__main__':

    while 1:
       username = input("\n username: ")
       if username == "exit":
          quit()
       password = input("\n password: ")

       loginSuccess = False

       try:
          loginSuccess = checkPW(username, password)
       except:
          print("Something went wrong")

       if (loginSuccess):
           print("Login Successful! Welcome ",  username)
       else:
           print("Login Failure.")

