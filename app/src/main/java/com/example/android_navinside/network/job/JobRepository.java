package com.example.android_navinside.network.job;

import androidx.room.Transaction;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.network.interaction.JobWrapper;
import com.example.android_navinside.persistence.MobileDatabase;

import java.util.Date;
import java.util.List;

import javax.inject.Inject;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import okhttp3.MultipartBody;
import retrofit2.Call;
import retrofit2.http.Multipart;

public class JobRepository {

    private final JobService jobService;
    private final MobileDatabase mobileDatabase;

    @Inject
    public JobRepository(JobService jobService, MobileDatabase mobileDatabase) {
        this.jobService = jobService;
        this.mobileDatabase = mobileDatabase;
    }
    //network
    public Call<List<JobWrapper>> getJobsByUser(long assignedToUserId) { return jobService.getJobsByUser(assignedToUserId); }
    public Call<JobWrapper> getJobById(long id) { return jobService.getJobById(id); }
    public Call<JobWrapper> updateJob(JobWrapper jobwrapper) { return jobService.updateJob(jobwrapper); }
    public Call<List<JobWrapper>> updateJobs(List<JobWrapper> jobs) { return jobService.updateJobs(jobs); }

    //Database operations
    // For locations
    public Single<Location> findOneLocationByIdFromDatabase(long id){
        return this.mobileDatabase.getLocationDao().findOneLocationById(id);
    }

    // For Jobs
    public Single<List<Job>> findAllJobsFromDatabase(){
        return this.mobileDatabase.getJobDao().findAllJobs();
    }
    public Single<Job> findJobByIdFromDatabase(long id){
        return this.mobileDatabase.getJobDao().findOneJobById(id);
    }

    public Completable updateJobInDatabase(Job job){
        job.setNeedsSyncUpdate(true);
        return this.mobileDatabase.getJobDao().updateJob(job);
    }

    // For Tasks
    public Single<Task> findOneTaskByIdFromDatabase(long id){
        return this.mobileDatabase.getTaskDao().findOneTaskById(id);
    }

    public Completable updateTaskInDatabase(Task task){
        Completable c1 = this.mobileDatabase.getJobDao().updateNeedsSyncUpdateByTaskId(task.getId(), true);
        Completable c2 = this.mobileDatabase.getTaskDao().updateTask(task);
        return Completable.mergeArray(c1,c2);
    }

    public Single<Task> findOneTaskByJobIdFromDatabase(long id){
        return this.mobileDatabase.getTaskDao().findOneTaskByJobId(id);
    }

    public Completable updateNeedsSyncUpdateByTaskIdInDatabase(Long id, boolean val){
        return this.mobileDatabase.getJobDao().updateNeedsSyncUpdateByTaskId(id,val);
    }

    // For Joblog
    public Completable insertJobLogIntoDatabase(JobLog joblog){
        Completable c1 = this.mobileDatabase.getJobDao().updateNeedsSyncUpdateByJobLogId(joblog.getId(), true);
        Completable c2 = this.mobileDatabase.getJobLogDao().insertJobLog(joblog);
        return Completable.mergeArray(c1,c2);
    }

    public Completable updateJobLogInDatabase(JobLog joblog){
        Completable c1 = this.mobileDatabase.getJobDao().updateNeedsSyncUpdateByJobLogId(joblog.getId(), true);
        Completable c2 = this.mobileDatabase.getJobLogDao().updateJobLog(joblog);
        return Completable.mergeArray(c1,c2);
    }
    public Single<JobLog> findOneJobLogByMaintenanceObjectIdAndJobIdFromDatabase(long maintenanceObjectId, long jobId){
        return this.mobileDatabase.getJobLogDao().findOneJobLogByMaintenanceObjectIdAndJobId(maintenanceObjectId, jobId);
    }

    public Single<List<JobLog>> findAllJobLogsByJobIdFromDatabase(long id){
        return this.mobileDatabase.getJobLogDao().findAllJobLogsByJobId(id);
    }

    public Single<JobLog> findOneJobLogByIdFromDatabase(long id){
        return this.mobileDatabase.getJobLogDao().findOneJobLogById(id);
    }

    // For edges

    // needSyncUpdate must be set manually
    public long insertEdgeReturnLong(Edge edge){
        return this.mobileDatabase.getEdgeDao().insertEdgeReturnLong(edge);
    }

    public Single<Edge> findEdgeByFromNodeIdFromDatabase(Long fromNodeId, Long taskId){
        return this.mobileDatabase.getEdgeDao().findEdgeByFromNodeId(fromNodeId, taskId);
    }
    public Single<Edge> findStartEdgeByJobIdFromDatabase(Long jobId){
        return this.mobileDatabase.getEdgeDao().findStartEdgeByJobId(jobId);
    }

    public Single<Edge> findEdgeByToNodeIdFromDatabase(Long toNodeId, Long taskId){
        return this.mobileDatabase.getEdgeDao().findEdgeByToNodeId(toNodeId, taskId);
    }

    public Completable insertEdgeIntoDatabase(Edge edge){
        Completable c1 = this.mobileDatabase.getJobDao().updateNeedsSyncUpdateByTaskId(edge.getTaskId(), true);
        Completable c2 = this.mobileDatabase.getEdgeDao().insertEdge(edge);
        return Completable.mergeArray(c1,c2);
    }

    public Completable updateEdgeInDatabase(Edge edge){
        Completable c1 = this.mobileDatabase.getJobDao().updateNeedsSyncUpdateByTaskId(edge.getTaskId(), true);
        Completable c2 = this.mobileDatabase.getEdgeDao().updateEdge(edge);
        return Completable.mergeArray(c1,c2);
    }


    public Completable deleteEdgeInDatabase(Edge edge){
        Completable c1 = this.mobileDatabase.getJobDao().updateNeedsSyncUpdateByTaskId(edge.getTaskId(), true);
        Completable c2 = this.mobileDatabase.getEdgeDao().deleteOneEdge(edge);
        return Completable.mergeArray(c1,c2);
    }

    public Completable deleteEdgeByIdInDatabase(Long edgeId, Long jobId){
            Completable c1 = this.mobileDatabase.getJobDao().updateNeedsSyncUpdate(jobId, true);
            Completable c2 = this.mobileDatabase.getEdgeDao().deleteEdgeById(edgeId);
            return Completable.mergeArray(c1,c2);
    }

    public Single<List<Long>> findAllJobsThatNeedsSyncFromDatabase(){
        return this.mobileDatabase.getJobDao().findAllJobsThatNeedsSync();
    }

    public Completable deleteNodeForTaskFromDatabase(Long taskId, Long nodeId){
        return this.mobileDatabase.getTaskNodeCrossRefDao().deleteNodeForTask(taskId,nodeId);
    }
    
    public Long findFirstNodeIdByJobIdFromDatabase(Long value) {
        //TODO Wir haben nur die JobId und benötigen von einem Job den Startknoten
        return (long) 0;
    }

   public Single<List<Edge>> findAllEdgesByTaskIdFromDatabase(Long taskId){
            return this.mobileDatabase.getEdgeDao().findAllEdgesByTaskId(taskId);
        }


   public void deleteWholeDatabase(){
       this.mobileDatabase.clearAllTables();

   }
}
