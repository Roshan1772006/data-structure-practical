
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
