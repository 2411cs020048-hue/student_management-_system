@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService Service;

    publ[ic class StudentController(StudentService service){
        this.service = service;
    }
    @postmapping
    public Student saveStudent(@RequestBody Student student){
        return service.saveStudent(student);

    }
    @GetMapping
    public List<Student> getAllStudents(){
        return service.getALLStudent();

    }
    @GetMapping("/{id}")
    public Student getStudent(@Pathvariable Long id,@RequestBody Student student){
        return service.updateStudent(id, student0);
    }
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id){
        service.deleteStudent(id);
        return "Student deleted sucessfully";
    }
}