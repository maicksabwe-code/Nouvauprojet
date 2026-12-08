package com.example.nouvauprojet
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items


data class StudentGrade(
    val studentName: String,
    val subject: String,
    val grade: Double
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                StudentScreen()
            }
        }
    }
}

@Composable
fun StudentScreen() {
    var studentName by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("") }

    val students = remember {
        mutableStateListOf<StudentGrade>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Student Grade Management",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = studentName,
            onValueChange = { studentName = it },
            label = { Text("Student name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = subject,
            onValueChange = { subject = it },
            label = { Text("Subject") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = grade,
            onValueChange = { grade = it },
            label = { Text("Grade") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val gradeValue = grade.toDoubleOrNull()

                if (
                    studentName.isNotBlank() &&
                    subject.isNotBlank() &&
                    gradeValue != null
                ) {
                    students.add(
                        StudentGrade(
                            studentName = studentName,
                            subject = subject,
                            grade = gradeValue
                        )
                    )

                    studentName = ""
                    subject = ""
                    grade = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Student")
        }

        HorizontalDivider()

        Text(
            text = "Student Records",
            style = MaterialTheme.typography.titleLarge
        )

        zyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(students.size) { index ->
                val student = students[index]

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("Name: ${student.studentName}")
                        Text("Subject: ${student.subject}")
                        Text("Grade: ${student.grade}")
                    }
                }
            }
        }
    }
}
