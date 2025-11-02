package com.JobFindingPlatform.Repository;


import com.JobFindingPlatform.Entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminRepository extends JpaRepository<Admin,Long> {
    List<Admin>findByAdminId(Long adminId);
        List<Admin>findByUserId(Long userId);
}
