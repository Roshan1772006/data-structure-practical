library_data = {
    "M1": ["Python", "Java", "DSA"],
    "M2": ["DSA", "Java"],
    "M3": ["C++"],
    "M4": ["Python", "DSA", "C++", "Java"],
    "M5": []
}

# 1. Average
total = sum(len(b) for b in library_data.values())
avg = total / len(library_data)
print("Average:", avg)

# 2. Book counts
count = {}
for books in library_data.values():
    for book in books:
        count[book] = count.get(book, 0) + 1

# Print book-wise counts
for book, c in count.items():
    print(book, "->", c)

# Most & least
most = max(count, key=count.get)
least = min(count, key=count.get)
print("Most borrowed:", most, count[most])
print("Least borrowed:", least, count[least])

# 3. Members with 0 books
zero = sum(1 for b in library_data.values() if len(b) == 0)
print("Members with 0 books:", zero)

# 4. Mode
print("Mode:", most)