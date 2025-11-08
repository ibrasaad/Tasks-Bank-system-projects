package com.example.tasksproject.controller;

import com.example.tasksproject.apiresponse.APIResponse;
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
    public APIResponse addTask(@RequestBody Task task ) {
        tasksarr.add(task);
        return new APIResponse("add successfully");
    }
    @PutMapping("/update/{index}")
    public APIResponse updateTask(@PathVariable int index, @RequestBody Task task) {
        tasksarr.set(index,task);
        return new APIResponse("update successfully");
    }
@DeleteMapping("/deletetask/{index}")
    public APIResponse deleteTask(@PathVariable int index){
        tasksarr.remove(index);
        return new APIResponse("delete successfully");
    }
    @PutMapping("/changestatus/{index}")
    public APIResponse changetaskstatus(@PathVariable int index ,@RequestBody Task task){

        for(Task t :tasksarr){
            if(index == t.getId()) {
                if (task.getStatus().equalsIgnoreCase("done") || task.getStatus().equalsIgnoreCase("not done")) {
                    t.setStatus(task.getStatus());
                    return new APIResponse("status change succfully");
                }
            }
        }
        return new APIResponse("must be done or not done");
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
