package com.project.Workforce.Management.System.ssfilerepository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.Workforce.Management.System.ssfilentity.UploadFile;
@Repository
public interface fileRepository extends JpaRepository<UploadFile, Long>{

}
