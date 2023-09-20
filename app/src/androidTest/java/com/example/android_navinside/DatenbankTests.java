package com.example.android_navinside;


import static org.junit.Assert.assertFalse;

import android.content.Context;
import android.util.Log;

import androidx.room.Room;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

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
import org.junit.runner.RunWith;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import io.reactivex.observers.TestObserver;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;


@RunWith(AndroidJUnit4.class)
public class DatenbankTests {

    // accessible objects
    private MobileDatabase database;
    private Node waypoint1;
    private Node waypoint10;
    private Node waypoint11;
    private Edge edge1;
    private Location location2;
    private Job job2;
    private JobLog joblog2;
    private Task task3;
    private TaskNodeCrossRef taskNodeCrossRef1;
    private Node maintenanceObject1;


    // Update objects
    private Node waypointupdate;
    private Node maintenanceObjectUpdate;
    private Edge edgeupdate;
    private Location locationupdate;
    private Job jobUpdate;
    private Task taskUpdate;


    @Before
    public void createDb() throws IOException{

        Context context = ApplicationProvider.getApplicationContext();

        database = Room.inMemoryDatabaseBuilder(context, MobileDatabase.class).build();

        List<Node> nodes = new ArrayList<>();
        List<Edge> edges = new ArrayList<>();

        byte[] img = new byte[10];
        Date date = new Date();

        Location location = new Location(1L,"Lms8,24106,Kiel","Cau");
        this.location2 = new Location(3L, "HHP,Lübeck", "Hauptgebäude");
        this.locationupdate = new Location(1L, "Lms12,sadk,kiel", "CAUU");
        // Nicht hinzugefügte waypoints
        this.waypoint10 = Node.createWaypoint(20L,"name",img,1L);
        this.waypoint11 = Node.createWaypoint(21L,"name",img,1L);

        //Hinzugefügte Waypoints
        this.waypoint1 = Node.createWaypoint(1L,"Eingang",img,1L);
        this.waypointupdate = Node.createWaypoint(1L,"Ausgang",img,1L);
        Node waypoint2 = Node.createWaypoint(2L,"Flur1",img,1L);
        Node waypoint3 = Node.createWaypoint(3L,"Flur2",img,1L);
        Node waypoint4 = Node.createWaypoint(4L,"Raum4",img,1L);
        Node waypoint5 = Node.createWaypoint(5L,"Raum9",img,1L);

        this.maintenanceObjectUpdate = Node.createMaintenanceObject(6L,"Feuermelder",img, "tschüss",date,1L);
        this.maintenanceObject1 = Node.createMaintenanceObject(6L,"Feuerlöscher123",img, "hallo",date,1L);
        Node maintenanceObject2 = Node.createMaintenanceObject(7L,"Feuerlöscher234",img, "hallo",date,1L);
        Node maintenanceObject3 = Node.createMaintenanceObject(8L,"Feuerlöscher567",img, "hallo",date,1L);
        Node maintenanceObject4 = Node.createMaintenanceObject(9L,"Feuermelder123",img, "hallo",date,1L);
        Node maintenanceObject5 = Node.createMaintenanceObject(10L,"Feuermelder234",img, "hallo",date,1L);

        // zusammenhängende Routenführung
        Task task = new Task(1L,date,"FeuerLöscher und FeuerMelder Warten",1L,1L);
        Task task2 = new Task(2L,date, "Seifenspender warten", 1L, 2L);
        this.task3 = new Task(3L,date, "Seifenspender warten", 3L, 3L);
        this.taskUpdate = new Task(1L,date,"heute frei ,acem",1L,2L);

        this.job2 = new Job(2L,date,3L);
        Job job = new Job(1L,date,1L);
        this.jobUpdate = new Job(1L,date,2L);


        this.edgeupdate = new Edge(1L,"gehe auf los",img,1L,2L,5L);
        this.edge1 =  new Edge(1L,"gehe zum Feuerlöscher gerade aus",img,1L,1L,5L);
        Edge edge2 = new Edge(2L,"gehe zum flur1 gerade aus",img,1L,5L,2L);
        Edge edge3 = new Edge(3L,"gehe zum Feuerlöscher gerade aus",img,1L,2L,6L);
        Edge edge4 = new Edge(4L,"gehe zum flur2 gerade aus",img,1L,6L,3L);
        Edge edge5 = new Edge(5L,"gehe zum Feuerlöscher gerade aus",img,1L,3L,7L);
        Edge edge6 = new Edge(6L,"gehe zum Raum4 gerade aus",img,1L,7L,4L);
        Edge edge7 = new Edge(7L,"gehe zum Feuermelder gerade aus",img,1L,4L,8L);
        Edge edge8 = new Edge(8L,"gehe zum Raum9 gerade aus",img,1L,8L,5L);
        Edge edge9 = new Edge(9L,"gehe zum feuermelder gerade aus",img,1L,5L,9L);
        Edge edge10 = new Edge(10L,"gehe zum feuermelder gerade aus",img,1L,9L,10L);

        this.joblog2 = new JobLog(1L,date,6L,1L);



        this.taskNodeCrossRef1 = new TaskNodeCrossRef(1L,1L);

        nodes.add(this.waypoint1);
        nodes.add(waypoint2);
        nodes.add(waypoint3);
        nodes.add(waypoint4);
        nodes.add(this.maintenanceObject1);
        nodes.add(maintenanceObject2);
        nodes.add(maintenanceObject3);
        nodes.add(maintenanceObject4);

        edges.add(this.edge1);
        edges.add(edge2);
        edges.add(edge3);
        edges.add(edge4);
        edges.add(edge5);
        edges.add(edge6);
        edges.add(edge7);
        edges.add(edge8);
        edges.add(edge9);

        // inserts werden in einer anderen klasse getestet
        // Für jeden Objekt typen gibt es eine klassen atribut, damit aus den Testfunktionen darauf zugegrifen werden kann.
        Completable c0 = database.getLocationDao().insertLocation(location);
        Completable c1 = database.getLocationDao().insertLocation(this.location2);

        Completable c2 = database.getNodeDao().insertNodes(nodes);
        Completable c3 = database.getNodeDao().insertNode(waypoint5);
        Completable c4 = database.getNodeDao().insertNode(maintenanceObject5);

        Completable c5 = database.getTaskDao().insertTask(task);
        Completable c6 = database.getTaskDao().insertTask(task2);
        Completable c7 = database.getTaskDao().insertTask(this.task3);

        Completable c8 = database.getJobDao().insertJob(this.job2);
        Completable c9 = database.getJobDao().insertJob(job);
        Completable c10 = database.getJobDao().insertJob(this.jobUpdate);

        Completable c11 = database.getEdgeDao().insertEdge(this.edge1);
        Completable c12 = database.getEdgeDao().insertEdges(edges);
        Completable c13 = database.getEdgeDao().insertEdge(edge10);

        Completable c14 = database.getJobLogDao().insertJobLog(this.joblog2);

        Completable c15 = database.getTaskNodeCrossRefDao().insertTaskNodeCrossRef(this.taskNodeCrossRef1);

        Completable c = Completable.mergeArray(c0,c1,c2,c3,c4,c5,c6,c7,c8,c9,c10,c11,c12,c13,c14,c15);
        c.subscribe(
                () -> {
                    Log.d("Test2", "Suc");
                },
                throwable -> {
                    Assert.fail("Fehler beim Erstellen der Datenbank" +throwable.getMessage());

                }
        );

    }



    // find Tests
    @Test
    public void findNodeById() throws IOException{
        Single<Node> node = database.getNodeDao().findOneNodeById(this.waypoint1.getId());

        node.subscribe(
                result -> {
                    if (result == null){
                        Assert.fail("Die Node wurde nicht gefunden");
                    }
                },
                throwable -> {
                    Assert.fail("Fehler beim Abrufen des Node-Objekts"+ throwable.getMessage());
                }
        );
    }

    @Test
    public void findEdgeById() throws IOException{
        Single<Edge> edge = database.getEdgeDao().findOneEdgeById(this.edge1.getId());

        edge.subscribe(
                result -> {
                    if (result == null){
                        Assert.fail("Die edge wurde nicht gefunden");
                    }
                },
                throwable -> {
                    Assert.fail("Fehler beim Abrufen der edge"+ throwable.getMessage());
                }
        );
    }

    @Test
    public void findJobById() throws IOException{
        Single<Job> job = database.getJobDao().findOneJobById(this.job2.getId());

        job.subscribe(
                result -> {
                    if (result == null){
                        Assert.fail("Die job wurde nicht gefunden");
                    }
                },
                throwable -> {
                    Assert.fail("Fehler beim Abrufen des jobs"+ throwable.getMessage());
                }
        );
    }

    @Test
    public void findTaskById() throws IOException{
        Single<Task> task = database.getTaskDao().findOneTaskById(this.task3.getId());

        task.subscribe(
                result -> {
                    if (result == null){
                        Assert.fail("Die task wurde nicht gefunden");
                    }
                },
                throwable -> {
                    Assert.fail("Fehler beim Abrufen der task"+ throwable.getMessage());
                }
        );
    }

    @Test
    public void findLocationById() throws IOException{
        Single<Location> location = database.getLocationDao().findOneLocationById(this.location2.getId());

        location.subscribe(
                result -> {
                    if (result == null){
                        Assert.fail("Die location wurde nicht gefunden");
                    }
                },
                throwable -> {
                    Assert.fail("Fehler beim Abrufen der location"+ throwable.getMessage());
                }
        );
    }

    @Test
    public void findJobLogById() throws IOException{
        Single<JobLog> joblog = database.getJobLogDao().findOneJobLogById(this.joblog2.getId());

        joblog.subscribe(
                result -> {
                    if (result == null){
                        Assert.fail("Der joblog wurde nicht gefunden");
                    }
                },
                throwable -> {
                    Assert.fail("Fehler beim Abrufen der joblog"+ throwable.getMessage());
                }
        );
    }

    @Test
    public void findTaskNodeCrossRefById() throws IOException{
        Single<TaskNodeCrossRef> tasknodecrossref = database.getTaskNodeCrossRefDao().findOneTaskNodeCrossRefByTaskIdAndNodeId(this.taskNodeCrossRef1.getTaskId(),this.taskNodeCrossRef1.getNodeId());

        tasknodecrossref.subscribe(
                result -> {
                    if (result == null){
                        Assert.fail("Die tasknodecrossref wurde nicht gefunden");
                    }
                },
                throwable -> {
                    Assert.fail("Fehler beim Abrufen der tasknodecrossref"+ throwable.getMessage());
                }
        );
    }


    // Update Tests
    @Test
    public void  updateLocation() throws IOException {
        int retId = database.getLocationDao().updateLocationReturnInt(this.locationupdate);

        Single<Location> singlelocation = database.getLocationDao().getLocationById(this.locationupdate.getId());


        singlelocation.subscribe(
                locationret -> { // Only check if the waypoint is in the database
                    if (this.locationupdate.equals(locationret)) {

                        // success
                    } else {
                        Assert.fail("Updating location failed ");
                    }
                },
                throwable -> {
                    // the operation failed
                    Assert.fail("Error while trying to find a location: " + throwable.getMessage());
                });
    }



    @Test
    public void  updateWaypoint() throws IOException {

        int retId = database.getNodeDao().updateNodeReturnInt(this.waypointupdate);
        Single<Node> singleWaypoint = database.getNodeDao().findOneWaypointById(this.waypointupdate.getId());


        singleWaypoint.subscribe(
                waypointret -> { // Only check if the waypoint is in the database
                    if (this.waypointupdate.equalsWaypoint(waypointret)) {

                        // success
                    } else {
                        Assert.fail("Updating Waypoint failed ");
                    }
                },
                throwable -> {
                    // the operation failed
                    Assert.fail("Error while trying to find a waypoint: " + throwable.getMessage());
                });

    }

    @Test
    public void  updateMaintenanceObject() throws IOException {

        int retId = database.getNodeDao().updateNodeReturnInt(this.maintenanceObjectUpdate);
        Single<Node> singleMaintenanceObject = database.getNodeDao().findOneMaintenanceObjectById(this.maintenanceObjectUpdate.getId());


        singleMaintenanceObject.subscribe(
                retMaintenanceObject -> { // Only check if the waypoint is in the database
                    if (this.maintenanceObjectUpdate.equalsMaintenanceObject(retMaintenanceObject)) {

                        // success
                    } else {
                        Assert.fail("Updating MaintenanceObject failed ");
                    }
                },
                throwable -> {
                    // the operation failed
                    Assert.fail("Error while trying to find a MaintenanceObject: " + throwable.getMessage());
                });

    }

    @Test
    public void  updatEdge() throws IOException {

        Completable c = database.getEdgeDao().updateEdge(this.edgeupdate);
        Single<Edge> singleEdge = database.getEdgeDao().findOneEdgeById(this.edgeupdate.getId());


        c.subscribe(
                () -> {
                    singleEdge.subscribe(
                            retEdge -> { // Only check if the waypoint is in the database
                                if (this.edgeupdate.equals(retEdge)) {
                                    // success
                                } else {
                                    Assert.fail("Updating Edge failed ");
                                }
                            },
                            throwable -> {
                                // the operation failed
                                Assert.fail("Error while trying to find a Edge: " + throwable.getMessage());
                            });

                },
                throwable -> {
                    // Die Operation ist fehlgeschlagen
                    Assert.fail("Fehler beim Hinzufügen einer Edge: " + throwable.getMessage());
                }
        );

    }

    @Test
    public void  updateJob() throws IOException {

        Completable c = database.getJobDao().updateJob(this.jobUpdate);
        Log.d("die jobUpdateId", this.jobUpdate.getId().toString());
        Single<Job> singleJob = database.getJobDao().findOneJobById(this.jobUpdate.getId());

        c.subscribe(
                ()-> {
                    singleJob.subscribe(
                            retJob -> { // Only check if the waypoint is in the database
                                if (this.jobUpdate.equals(retJob)) {

                                    // success
                                } else {
                                    Assert.fail("Updating Job failed ");
                                }
                            },
                            throwable -> {
                                // the operation failed
                                Assert.fail("Error while trying to find a Job: " + throwable.getMessage());
                            });
                    },throwable -> {
                    Assert.fail("Fehler beim Updaten des Jobs " + throwable.getMessage());
                }
        );

    }

    @Test
    public void updateTask() throws IOException {

        Completable c = database.getTaskDao().updateTask(this.taskUpdate);
        Single<Task> singleTask = database.getTaskDao().findOneTaskById(this.taskUpdate.getId());

        c.subscribe(
                ()-> {
                    singleTask.subscribe(
                            retTask -> { // Only check if the waypoint is in the database
                                if (this.taskUpdate.equals(retTask)) {

                                    // success
                                } else {
                                    Assert.fail("Updating Task failed ");
                                }
                            },
                            throwable -> {
                                // the operation failed
                                Assert.fail("Error while trying to find a Task: " + throwable.getMessage());
                            });
                },throwable -> {
                    Assert.fail("Fehler beim Updaten des Task " + throwable.getMessage());
                }
        );
    }





    @After
    public void tearDown() throws IOException{


    }

}
