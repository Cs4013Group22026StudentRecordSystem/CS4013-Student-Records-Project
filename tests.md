CS4013 Student Project Test Plan
Testing the CLI:
T1:
Test Student 
- choose S)
- enter valid student id 
Expected result: Student transcript of that student 
Actual result: The student's transcript is displayed using generateTranscript(). The user is returned to the main menu.

T2:
Test Student  - invalid id
- choose S
- enter invalid student id 
Expected result: error and returned
Actual result: Student not found. is displayed. The user is returned to the main menu.

T3:
Test Faculty 
-	Choose F
-	Enter valid facultyId, studentId and grade
Expected result: student’s result is set
Actual result: The student's grade is updated and written to the CSV file.



T4:
Test Faculty - invalid grade 
-	Choose F
-	Enter valid facultyId, studentId 
-	Enter invalid grade
Expected result: returns error and adds nothing into student result
Actual result: Input grade error is displayed. No grade is recorded and the user is returned to the main menu.

T5:
Test Faculty - invalid studentId
-	Choose F
-	Enter valid facultyId 
-	Enter invalid studentId
Expected result: returns error 
Actual result: Student not found. is displayed. The user is returned to the main menu.

T6:
Test Faculty - invalid facultyId
-	Choose F
-	Enter invalid facultyId
Expected result: returns error 
Actual result: FacultyID not found. is displayed. The user is returned to the main menu.

T7:
Test Department - add Student
-	Chosse D, then S
-	Enter valid student name and id
Expected result: student name + id added into student arraylist/CSV
Actual result: The student is added to the students ArrayList. The student is saved to CSV.

T8:
Test Department - add Programme
-	Chosse D, then P
-	Enter valid programme code and name
Expected result: programme code and name added into programme arraylist/CSV
Actual result: The programme is added to the programmes ArrayList. The programme is saved to CSV.

T9:
Test Department - add Module
-	Chosse D, then M
-	Enter valid module code and name
Expected result: module code and name added into module arraylist/CSV
Actual result: The module is added to the modules ArrayList. The module is saved to CSV.

T10:
Test Department - Register student
-	Chosse D, then RS
-	Enter valid student id and programme code
Expected result: The student is successfully registered on the selected programme.
Actual result: The student's programme is assigned through registerStudent() and registerOnProgram(). The updated student information is saved to the CSV file.

T11:
Test Department - Register student
-	Chosse D, then RS
-   Enter valid studerntId
-	Enter invalid programme code 
Expected result: An error message is displayed and the student's programme remains unchanged.
Actual result: "Programme not found." is displayed and the user is returned to the Department menu.

T12:
Test Department - Register student
-	Chosse D, then RS
-	Enter invalid student id
Expected result: An error message is displayed and no student is registered.
Actual result: Student not found. is displayed. The user is returned to the department menu without being asked for a programme code.
