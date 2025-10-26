package com.pavan.projectCRUD.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pavan.projectCRUD.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{

	List<Task> findAllByUsersId(long userid);
}
