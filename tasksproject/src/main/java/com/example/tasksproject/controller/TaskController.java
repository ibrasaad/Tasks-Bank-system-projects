package com.example.tasksproject.controller;

import com.example.tasksproject.moudle.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    ArrayList<Task> tasksarr = new ArrayList<>();

    @GetMapping("/gettasks")
    public ArrayList <Task> gettasks(){

        return tasksarr;
    }
    @PostMapping("/addtask")
    public String addTask(@RequestBody Task task ) {
        tasksarr.add(task);
        return "add successfully";
    }
    @PutMapping("/update/{index}")
    public String updateTask(@PathVariable int index, @RequestBody Task task) {
        tasksarr.set(index,task);
        return "update successfully";
    }
@DeleteMapping("/deletetask/{index}")
    public String deleteTask(@PathVariable int index){
        tasksarr.remove(index);
        return "delete successfully";
    }
    @PutMapping("/changestatus/{index}")
    public String changetaskstatus(@PathVariable int index ,@RequestBody Task task){

        for(Task t :tasksarr){
            if(index == t.getId()) {
                if (task.getStatus().equalsIgnoreCase("done") || task.getStatus().equalsIgnoreCase("not done")) {
                    t.setStatus(task.getStatus());
                    return "status change succfully";
                }
            }
        }
        return "must be done or not done";
    }
    @GetMapping ("/searchbytitle/{title}")
    public Task searchbytitle(@PathVariable String title) {
        for (Task t: tasksarr){
            if (t.getTitle().equalsIgnoreCase(title)){
                return t;
            }
        }
        return null;
    }





}
