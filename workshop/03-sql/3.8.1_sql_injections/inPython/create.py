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


def create_table(conn, create_table_sql):
    """ create a table from the create_table_sql statement
    :param conn: Connection object
    :param create_table_sql: a CREATE TABLE statement
    :return:
    """
    try:
        c = conn.cursor()
        c.execute(create_table_sql)
    except Error as e:
        print(e)

def create_user(conn, user):
    """
    Create a new user into the projects table
    :param conn:
    :param user:
    :return: user id
    """
    sql = ''' INSERT INTO users(login, password)
              VALUES(?,?) '''
    cur = conn.cursor()
    cur.execute(sql, user)
    return cur.lastrowid


def select_all_users(conn):
    """
    Query all rows in the users table
    :param conn: the Connection object
    :return:
    """
    cur = conn.cursor()
    cur.execute("SELECT * FROM users")

    rows = cur.fetchall()

    for row in rows:
        print(row)


if __name__ == '__main__':
    conn = create_connection(r"/home/user/Desktop/EXERCISES/3.8.1_sql_injections/inPython/mydb/pythonsqlite.db")

    sql_create_users_table = """ CREATE TABLE IF NOT EXISTS users (
                                        login text PRIMARY KEY,
                                        password text NOT NULL
                                    ); """

    if conn is not None:
        # create projects table
        create_table(conn, sql_create_users_table)
    else:
        print("Error! cannot create the database connection.")

    with conn:
        user1 = ('some_guy', 'his_password');
        user2 = ('elisa', 'asile')

        create_user(conn, user1)
        create_user(conn, user2)
        """
        print("Query all users")
        select_all_users(conn)
        """
        print("done!")


