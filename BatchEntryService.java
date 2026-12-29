package com.marvellous.MarvellousFullStackProject.Service;


import com.marvellous.MarvellousFullStackProject.Entity.BatchEntry;
import com.marvellous.MarvellousFullStackProject.Repository.BatchEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;
import java.util.Optional;

@Component
public class BatchEntryService
{
  @Autowired
    private BatchEntryRepository batchEntryRepository;

  // C=> create => POST
    //U => update => Put
  public void saveEntry(BatchEntry batchEntry)
  {
      batchEntryRepository.save(batchEntry);
  }

  // R=> Read // GetAll
     public List<BatchEntry> getAll()
     {
         return batchEntryRepository.findAll();
     }

    // R=> Read // GetAll
     public Optional<BatchEntry> findById(ObjectId id)
     {
        return batchEntryRepository.findById(id);
     }
     // D=> Delete => delete
     public void deleteById(ObjectId id)
     {
         batchEntryRepository.deleteById(id);
     }

}
