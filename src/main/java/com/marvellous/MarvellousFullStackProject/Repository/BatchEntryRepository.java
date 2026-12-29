package com.marvellous.MarvellousFullStackProject.Repository;

import com.marvellous.MarvellousFullStackProject.Entity.BatchEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BatchEntryRepository extends MongoRepository<BatchEntry, ObjectId>
{
     // Nothing
}
