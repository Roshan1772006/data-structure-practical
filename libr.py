library = {
    "M1": ["Python", "Java", "DSA"],
    "M2": ["DSA", "Java"],
    "M3": ["C++"],
    "M4": ["Python", "DSA", "C++", "Java"],
    "M5": []
}

total = sum(len(b)for b in library.values())
avg = total / len(library)
print(avg)

count = {}
for books in library.values():
    for book in books:
        count[book]= count.get(book,0) + 1

for book,c in count.items():
    print(book, '->',c)

most = max (count, key = count.get)
least = min(count,key=count.get)
print(most,count[most])
print(least,count[least])

zero = sum(1 for b in library.values() if len(b) == 0)
print("Members with 0 books:", zero)

print('most', most)


