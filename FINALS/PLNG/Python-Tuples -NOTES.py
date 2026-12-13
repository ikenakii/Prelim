def get_results(scores):
    total = sum(scores)
    average = total / len(scores)
    return total, average


def demo_1_accessing():
    student = (2026001, "Amina", "BSCS")
    print("Student ID:", student[0])
    print("Name:", student[1])
    print("Course:", student[2])
    print("Last item:", student[-1])


def demo_2_immutability():
    student = (2026001, "Amina", "BSCS")
    print("Original tuple:", student)
    try:
        student[1] = "Sara"
    except TypeError as err:
        print("Cannot modify tuple item:", err)


def demo_3_reassign_and_mutable():
    student = (2026001, "Amina", "BSCS")
    student = (2026001, "Sara", "BSCS")
    print("New tuple assigned:", student)

    record = ("Amina", [85, 90])
    record[1].append(95)
    print("Tuple with updated list:", record)


def demo_4_different_types():
    student = (2026001, "Amina", 89.5, True)
    print("Mixed types tuple:", student)


def demo_5_duplicates():
    scores = (85, 90, 85, 95)
    print("Scores:", scores)
    print("Number of 85s:", scores.count(85))


def demo_6_one_item_and_empty():
    first = (10)
    second = (10,)
    empty = ()
    print("Type of (10):", type(first))
    print("Type of (10,):", type(second))
    print("Empty tuple:", empty)


def demo_7_looping():
    subjects = ("Python", "Java", "Database")
    # iniikot ng for loop ang bawat subject sa tuple at ipinapakita ito isa-isa
    for subject in subjects:
        print(subject)


def demo_8_unpacking():
    student = (2026001, "Amina", "BSCS")
    student_id, name, course = student
    print(student_id)
    print(name)
    print(course)


def demo_9_slicing():
    numbers = (10, 20, 30, 40, 50)
    print(numbers[1:4])
    print(numbers[:3])
    print(numbers[2:])


def demo_10_length_membership_index():
    numbers = (10, 20, 10)
    print(len(numbers))
    print(20 in numbers)
    print(numbers.index(20))


def demo_11_student_average():
    student = ("Amina", 85, 90, 95)
    name = student[0]
    scores = student[1:]
    average = sum(scores) / len(scores)
    print("Student:", name)
    print("Scores:", scores)
    print(f"Average: {average:.2f}")


def demo_12_tuple_vs_list():
    point = (5, 8)
    scores = [80, 85, 90]
    scores[0] = 95
    scores.append(100)
    print("Tuple point:", point)
    print("List scores:", scores)


def demo_13_return_multiple():
    total, average = get_results((80, 90, 100))
    print("Total:", total)
    print("Average:", average)


def main():
    # pinapanatiling tumatakbo ang menu hanggang pindutin ng user ang 0 para lumabas
    while True:
        print("\n1 Accessing items by position")
        print("2 Understanding immutability")
        print("3 Assigning a new tuple and mutable inside tuple")
        print("4 Storing different data types")
        print("5 Allowing duplicate values")
        print("6 Creating a tuple with one item and empty tuple")
        print("7 Looping through a tuple")
        print("8 Unpacking a tuple")
        print("9 Selecting items with slicing")
        print("10 Checking length membership and position")
        print("11 Calculating a student average")
        print("12 Choosing a tuple or a list")
        print("13 Returning several values from a function")
        print("0 Exit")

        choice = input("Choose topic: ").strip()
        if choice == "1":
            demo_1_accessing()
        elif choice == "2":
            demo_2_immutability()
        elif choice == "3":
            demo_3_reassign_and_mutable()
        elif choice == "4":
            demo_4_different_types()
        elif choice == "5":
            demo_5_duplicates()
        elif choice == "6":
            demo_6_one_item_and_empty()
        elif choice == "7":
            demo_7_looping()
        elif choice == "8":
            demo_8_unpacking()
        elif choice == "9":
            demo_9_slicing()
        elif choice == "10":
            demo_10_length_membership_index()
        elif choice == "11":
            demo_11_student_average()
        elif choice == "12":
            demo_12_tuple_vs_list()
        elif choice == "13":
            demo_13_return_multiple()
        elif choice == "0":
            break
        else:
            print("Invalid choice")


if __name__ == "__main__":
    main()
