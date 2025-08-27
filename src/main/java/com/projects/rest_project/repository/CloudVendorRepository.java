package com.projects.rest_project.repository;

import com.projects.rest_project.model.CloudVendor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CloudVendorRepository extends JpaRepository<CloudVendor, String> {
    // This interface will automatically provide CRUD operations for CloudVendor entities
    // No additional methods are needed unless custom queries are required
}
