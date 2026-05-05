package com.example.springcrud.repository;

import com.example.springcrud.model.Student;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryStudentRepository implements StudentRepository {

    private final ConcurrentHashMap<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public List<Student> findAll() {
        return students.values().stream()
                .sorted(Comparator.comparingLong(Student::getId))
                .map(this::cloneStudent)
                .toList();
    }

    @Override
    public Optional<Student> findById(Long id) {
        Student student = students.get(id);
        return Optional.ofNullable(student).map(this::cloneStudent);
    }

    @Override
    public Student save(Student student) {
        Student copy = cloneStudent(student);
        if (copy.getId() == null) {
            copy.setId(idGenerator.incrementAndGet());
        }
        students.put(copy.getId(), cloneStudent(copy));
        return cloneStudent(copy);
    }

    @Override
    public void deleteById(Long id) {
        students.remove(id);
    }

    private Student cloneStudent(Student source) {
        return new Student(source.getId(), source.getName(), source.getEmail(), source.getCourse());
    }
}
