package com.example.android_navinside;

import android.content.Context;
import android.util.Log;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;

import com.example.android_navinside.model.Edge;
import com.example.android_navinside.model.Job;
import com.example.android_navinside.model.JobLog;
import com.example.android_navinside.model.Location;
import com.example.android_navinside.model.Node;
import com.example.android_navinside.model.Task;
import com.example.android_navinside.model.TaskNodeCrossRef;
import com.example.android_navinside.persistence.MobileDatabase;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.util.Date;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;

public class DatenbankInsertTests {

    private MobileDatabase database;
    private Node waypoint;
    private Node maintenanceObject;
    private Location location;
    private Edge edge;
    private Task task;
    private Job job;
    private JobLog jobLog;


    @Before
    public void createDb() throws IOException {
        Context context = ApplicationProvider.getApplicationContext();

        byte[] img = new byte[10];
        Date date = new Date();

        this.location = new Location(1L, "Lms8,24106,Kiel", "Cau");

        this.waypoint = Node.createWaypoint(2L, "name", img, 1L);
        this.maintenanceObject = Node.createMaintenanceObject(1L, "name", img, "url ", date, 1L);

        this.job = new Job(1L, date, 1L);
        this.task = new Task(1L, date, "FeuerLöscher und FeuerMelder Warten", 1L, 1L);

        this.edge = new Edge(1L, "gehe zum Feuerlöscher gerade aus", img, 1L, 1L, 2L);
        this.jobLog = new JobLog(1L, date, 1L, 1L);


        database = Room.inMemoryDatabaseBuilder(context, MobileDatabase.class).build();

    }

    @After
    public void tearDown() throws IOException {


    }

    @Test
    public void insertLocation() throws IOException {
        Completable c = database.getLocationDao().insertLocation(this.location);

        c.subscribe(
                () -> {
                    Single<Location> locSingle = database.getLocationDao().findOneLocationById(this.location.getId());
                    locSingle.subscribe(loc2 -> {if(this.location.equals(loc2)){
                        // success
                    }else{
                                Assert.fail("Location objects not equals");
                    }
                            },
                            throwable -> {Assert.fail("Error while trying to find a location: " + throwable.getMessage());});
                },
                throwable -> {
                    // the operation failed
                    Assert.fail("Error while trying to insert a location: " + throwable.getMessage());
                }
        );
    }

    @Test
    public void  insertWaypoint() throws IOException {
        Completable c1 = database.getLocationDao().insertLocation(this.location);
        Completable c2 = database.getNodeDao().insertNode(this.waypoint);
        Log.d("Test123", ""+ this.waypoint.getId());

        Completable c = Completable.mergeArray(c1,c2);

        c.subscribe(
                () -> { // Only check if the waypoint is in the database
                    Single<Node> nodeSingle = database.getNodeDao().findOneNodeById(this.waypoint.getId());
                    nodeSingle.subscribe(waypoint2->{if(this.waypoint.equalsWaypoint(waypoint2)){
                                // success
                            }else{
                                Assert.fail("Waypoint was not equals");
                            }},
                            throwable -> {
                                Assert.fail("Error while trying to find a Waypoint: " + throwable.getMessage());});
                },
                throwable -> {
                    // the operation failed
                    Assert.fail("Error while trying to insert a Location and Waypoint: " + throwable.getMessage());
                }
        );

    }
    @Test
    public void  insertMaintenanceObject() throws IOException {
        Completable c1 = database.getLocationDao().insertLocation(this.location);
        Completable c2 = database.getNodeDao().insertNode(this.maintenanceObject);

        Completable c = Completable.mergeArray(c1,c2);

        c.subscribe(
                () -> {// Only check if the maintenance object is in the database
                    Single<Node> nodeSingle = database.getNodeDao().findOneNodeById(this.maintenanceObject.getId());
                    nodeSingle.subscribe(maintenanceObject2->{if(this.maintenanceObject.equalsMaintenanceObject(maintenanceObject2)){
                                // success
                            }else{
                                Assert.fail("MaintenanceObject was not equals");
                            }
                            },
                            throwable -> {Assert.fail("Error while trying to find a MaintenanceObject: " + throwable.getMessage());});
                },
                throwable -> {
                    // the operation failed
                    Assert.fail("Error while trying to insert a Location and MaintenanceObject: " + throwable.getMessage());
                }
        );

    }
    @Test
    public void  insertTask() throws IOException {
        Completable c1 = database.getLocationDao().insertLocation(this.location);
        Completable c2 = database.getNodeDao().insertNode(this.maintenanceObject);
        Completable c3 = database.getTaskDao().insertTask(this.task);
        Completable c = Completable.mergeArray(c1,c2,c3);

        c.subscribe(
                () -> {// Only check if the task is in the database
                    Single<Task> taskSingle = database.getTaskDao().findOneTaskById(this.task.getId());
                    taskSingle.subscribe(task2 -> {if(this.task.equals(task2)){
                                // success
                            }else{
                                Assert.fail("Task was not equals");
                            }
                        },
                            throwable -> {Assert.fail("Error while trying to find a task: " + throwable.getMessage());});
                },
                throwable -> {
                    // the operation failed
                    Assert.fail("Error while trying to insert a Location and MaintenanceObject and Task : " + throwable.getMessage());
                }
        );

    }

    @Test
    public void  insertJob() throws IOException {
        Completable c1 = database.getLocationDao().insertLocation(this.location);
        Completable c2 = database.getNodeDao().insertNode(this.maintenanceObject);
        Completable c3 = database.getTaskDao().insertTask(this.task);
        Completable c4 = database.getJobDao().insertJob(this.job);

        Completable c = Completable.mergeArray(c1,c2,c3,c4);

        c.subscribe(
                () -> {// Only check if the Job is in the database
                    Single<Job> jobSingle = database.getJobDao().findOneJobById(this.job.getId());
                    jobSingle.subscribe(job2 -> {
                        if (this.job.equals(job2)) {
                            // success
                        }else{
                            Assert.fail("Job was not equals");
                        }
                    },throwable -> {Assert.fail("Error while trying to find a Job: " + throwable.getMessage());});
                },
                throwable -> {
                    // the operation failed
                    Assert.fail("Error while trying to insert a Location and MaintenanceObject and Task and Job: " + throwable.getMessage());
                }
        );

    }

    @Test
    public void  insertEdge() throws IOException {
        Completable c1 = database.getLocationDao().insertLocation(this.location);
        Completable c2 = database.getNodeDao().insertNode(this.maintenanceObject);
        Completable c3 = database.getNodeDao().insertNode(this.waypoint);
        Completable c4 = database.getTaskDao().insertTask(this.task);
        Completable c5 = database.getEdgeDao().insertEdge(this.edge);


        Completable c = Completable.mergeArray(c1,c2,c3,c4,c5);

        c.subscribe(
                () -> {// Only check if the Edge is in the database
                    Single<Edge> edgeSingle = database.getEdgeDao().findOneEdgeById(this.edge.getId());
                    edgeSingle.subscribe(edge2 -> {if(this.edge.equals(edge2)){
                                // success
                            }else{
                                Assert.fail("Edge was not equals");
                            }
                            },
                    throwable -> {Assert.fail("Error while trying to find a Edge: " + throwable.getMessage());}
                    );
                },
                throwable -> {
                    // the operation failed
                    Assert.fail("Error while trying to insert a Location and MaintenanceObject and Waypoint and Task and Edge: " + throwable.getMessage());
                }
        );

    }
    @Test
    public void  insertJobLog() throws IOException {
        Completable c1 = database.getLocationDao().insertLocation(this.location);
        Completable c2 = database.getNodeDao().insertNode(this.maintenanceObject);
        Completable c3 = database.getTaskDao().insertTask(this.task);
        Completable c4 = database.getJobDao().insertJob(this.job);
        Completable c5 = database.getJobLogDao().insertJobLog(this.jobLog);

        Completable c = Completable.mergeArray(c1,c2,c3,c4,c5);

        c.subscribe(
                () -> {// Only check if the JobLog is in the database
                    Single<JobLog> jobLogSingle = database.getJobLogDao().findOneJobLogById(this.jobLog.getId());
                    jobLogSingle.subscribe(jobLog2 -> {if(this.jobLog.equals(jobLog2)){
                                // Success
                            }else{
                                Assert.fail("JobLog was not equals");
                            }
                            },
                            throwable -> {Assert.fail("Error while trying to find a JobLog: " + throwable.getMessage());});
                },
                throwable -> {
                    // the operation failed
                    Assert.fail("Error while trying to insert a Location and MaintenanceObject and Task and Job and JobLog: " + throwable.getMessage());
                }
        );
    }

    public void insertTaskNodeCrossRef() throws IOException {
        TaskNodeCrossRef tNCR = new TaskNodeCrossRef(this.task.getId(), this.maintenanceObject.getId());
        Completable c1 = database.getLocationDao().insertLocation(this.location);
        Completable c2 = database.getNodeDao().insertNode(this.maintenanceObject);
        Completable c3 = database.getTaskDao().insertTask(this.task);
        Completable c4 = database.getTaskNodeCrossRefDao().insertTaskNodeCrossRef(tNCR);
        Completable c = Completable.mergeArray(c1,c2,c3,c4);

        c.subscribe(
                () -> {// Only check if the TaskNodeCrossRef is in the database
                    Single<TaskNodeCrossRef> taskNodeCrossRefSingle = database.getTaskNodeCrossRefDao().findOneTaskNodeCrossRefByTaskIdAndNodeId(this.task.getId(), this.maintenanceObject.getId());
                    taskNodeCrossRefSingle.subscribe(tNCR2 -> {if(tNCR.equals(tNCR2)){
                                // Success
                            }else{
                                Assert.fail("TaskNodeCrossRef was not equals");
                            }
                            },
                            throwable -> {Assert.fail("Error while trying to find a TaskNodeCrossRef: " + throwable.getMessage());});
                },
                throwable -> {
                    // the operation failed
                    Assert.fail("Error while trying to insert a Location and MaintenanceObject and Task and TaskNodeCrossRef: " + throwable.getMessage());
                }
        );
    }
}
