Library_data = {
    "Member1":{"python","Java","DSA"},
    "Member2":{"DSA","Java"},
    "Member3":{"C++"}, # type: ignore
    "Member4":{"python","Java","DSA","C++"},
    "Member5":{}
}


total_books = 0
for books in Library_data.values():
    total_books += len(books)
average = total_books/ len(Library_data)
print("Average number of books borrowed per member : " , average)


book_count = {}
for books in Library_data.values():
    for book in books:
        if book in book_count:
            book_count[book]+=1
        else:
            book_count[book]=1
print("\nBook borrow counts:")
for book,count in book_count.items():
    print(f"{book}:{count}times")


most_borrowed = max(book_count,key=book_count.get)
least_borrowed = min(book_count,key=book_count.get)
print("Most Borrowed book:", most_borrowed,"(",book_count[most_borrowed],"times)") 
print("least Borrowed book:", least_borrowed,"(",book_count[least_borrowed],"times)") 

zero_borrow_members = 0
for books in Library_data.values():
    if len(books) == 0:
        zero_borrow_members += 1


print("Number of member who borrowed 0 books:",zero_borrow_members)
print("Most frequently borrowed book: ", most_borrowed)