class Node:
    def __init__(self, value, left=None, right=None):
        self.value = value
        self.left = left
        self.right = right


def preorder(root):
    if root is None:
        return []
    return [root.value] + preorder(root.left) + preorder(root.right)


def inorder(root):
    if root is None:
        return []
    return inorder(root.left) + [root.value] + inorder(root.right)


def postorder(root):
    if root is None:
        return []
    return postorder(root.left) + postorder(root.right) + [root.value]


def insert(root, value):
    if root is None:
        return Node(value)
    if value < root.value:
        root.left = insert(root.left, value)
    elif value > root.value:
        root.right = insert(root.right, value)
    return root


def build_bst(values):
    root = None
    # iniikot ang bawat value sa listahan upang ipasok sa bst at awtomatikong hindi isama ang nauulit
    for v in values:
        root = insert(root, v)
    return root


def count_nodes(root):
    if root is None:
        return 0
    return 1 + count_nodes(root.left) + count_nodes(root.right)


def count_leaves(root):
    if root is None:
        return 0
    if root.left is None and root.right is None:
        return 1
    return count_leaves(root.left) + count_leaves(root.right)


def height(root):
    if root is None:
        return 0
    left_h = height(root.left)
    right_h = height(root.right)
    if left_h > right_h:
        return 1 + left_h
    return 1 + right_h


def search(root, key):
    if root is None:
        return None
    if key == root.value:
        return root
    if key < root.value:
        return search(root.left, key)
    return search(root.right, key)


def sum_nodes(root):
    if root is None:
        return 0
    return root.value + sum_nodes(root.left) + sum_nodes(root.right)


def mirror_copy(root):
    if root is None:
        return None
    new_node = Node(root.value)
    new_node.left = mirror_copy(root.right)
    new_node.right = mirror_copy(root.left)
    return new_node


def read_values():
    while True:
        line = input("Enter integers separated by space (blank for empty): ").strip()
        if line == "":
            return []
        parts = line.split()
        if len(parts) > 100:
            print("Maximum of 100 values allowed. Try again.")
            continue
        valid = True
        nums = []
        # sinusuri ang bawat token kung buong numero upang matiyak na walang invalid input
        for p in parts:
            try:
                nums.append(int(p))
            except ValueError:
                valid = False
                break
        if valid:
            return nums
        print("Invalid input. Enter integers only.")


def run_program_1():
    root = Node(10)
    root.left = Node(5)
    root.right = Node(15)
    root.left.left = Node(2)
    root.left.right = Node(7)
    root.right.left = Node(12)
    root.right.right = Node(20)

    print("Preorder:", preorder(root))
    print("Inorder:", inorder(root))
    print("Postorder:", postorder(root))


def run_program_2():
    values = [50, 30, 70, 20, 40, 60, 80, 30]
    root = build_bst(values)

    print("Insertion list:", values)
    print("Preorder:", preorder(root))
    print("Inorder:", inorder(root))
    print("Postorder:", postorder(root))


def run_program_3():
    values = read_values()
    root = build_bst(values)

    print("Preorder:", preorder(root))
    print("Inorder:", inorder(root))
    print("Postorder:", postorder(root))
    print("Unique nodes:", count_nodes(root))
    print("Leaf nodes:", count_leaves(root))
    print("Height:", height(root))


def run_program_4():
    values = [50, 30, 70, 20, 40, 60, 80, 35, 45]
    root = build_bst(values)

    print("Full tree preorder:", preorder(root))
    print("Full tree inorder:", inorder(root))
    print("Full tree postorder:", postorder(root))

    while True:
        raw_key = input("Enter search key: ").strip()
        try:
            key = int(raw_key)
            break
        except ValueError:
            print("Invalid key. Enter an integer.")

    found = search(root, key)
    if found is None:
        print("Value not found")
    else:
        print("Subtree preorder:", preorder(found))
        print("Subtree inorder:", inorder(found))
        print("Subtree postorder:", postorder(found))
        print("Subtree node count:", count_nodes(found))
        print("Subtree sum:", sum_nodes(found))


def run_program_5():
    values = [40, 20, 60, 10, 30, 50, 70, 20]
    orig = build_bst(values)
    mir = mirror_copy(orig)

    orig_in = inorder(orig)
    mir_in = inorder(mir)

    print("Original preorder:", preorder(orig))
    print("Original inorder:", orig_in)
    print("Original postorder:", postorder(orig))
    print("Mirrored preorder:", preorder(mir))
    print("Mirrored inorder:", mir_in)
    print("Mirrored postorder:", postorder(mir))
    print("Mirrored inorder equals reversed original inorder:", mir_in == list(reversed(orig_in)))
    print("Different root object:", orig is not mir)


def main():
    # pinapanatiling bukas ang menu hanggang piliin ng user ang 0 para lumabas
    while True:
        print("\n1 Traverse Given Binary Tree")
        print("2 Build and Traverse BST")
        print("3 Analyze User Entered Search Tree")
        print("4 Search and Traverse Subtree")
        print("5 Mirror Tree and Compare Traversals")
        print("0 Exit")

        choice = input("Choose program: ").strip()
        if choice == "1":
            run_program_1()
        elif choice == "2":
            run_program_2()
        elif choice == "3":
            run_program_3()
        elif choice == "4":
            run_program_4()
        elif choice == "5":
            run_program_5()
        elif choice == "0":
            break
        else:
            print("Invalid choice.")


if __name__ == "__main__":
    main()
