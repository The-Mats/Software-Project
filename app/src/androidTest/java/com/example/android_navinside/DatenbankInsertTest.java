package com.example.android_navinside;


import android.annotation.SuppressLint;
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
import com.example.android_navinside.persistence.Converter;
import com.example.android_navinside.persistence.MobileDatabase;


import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.inject.Inject;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;


@RunWith(AndroidJUnit4.class)
public class DatenbankInsertTest {


    private MobileDatabase database;
    private Node waypoint1;
    private Node waypoint10;

    private Node maintenanceObject1;


    @Before
    public void createDb() throws IOException{

        Context context = ApplicationProvider.getApplicationContext();

        database = Room.inMemoryDatabaseBuilder(context, MobileDatabase.class).build();

        List<Node> nodes = new ArrayList<>();
        List<Edge> edges = new ArrayList<>();

        byte[] img = new byte[10];
        Date date = new Date();

        Location location = new Location(1L,"Lms8,24106,Kiel","Cau");
        this.waypoint10 = Node.createWaypoint(20L,"name",img);
        this.waypoint1 = Node.createWaypoint(1L,"Eingang",img);
        Node waypoint2 = Node.createWaypoint(2L,"Flur1",img);
        Node waypoint3 = Node.createWaypoint(3L,"Flur2",img);
        Node waypoint4 = Node.createWaypoint(4L,"Raum4",img);
        Node waypoint5 = Node.createWaypoint(5L,"Raum9",img);
        this.maintenanceObject1 = Node.createMaintenanceObject(6L,"Feuerlöscher123",img, "hallo",date,1L);
        Node maintenanceObject2 = Node.createMaintenanceObject(7L,"Feuerlöscher234",img, "hallo",date,1L);
        Node maintenanceObject3 = Node.createMaintenanceObject(8L,"Feuerlöscher567",img, "hallo",date,1L);
        Node maintenanceObject4 = Node.createMaintenanceObject(9L,"Feuermelder123",img, "hallo",date,1L);
        Node maintenanceObject5 = Node.createMaintenanceObject(10L,"Feuermelder234",img, "hallo",date,1L);

        nodes.add(this.waypoint1);
        nodes.add(waypoint2);
        nodes.add(waypoint3);
        nodes.add(waypoint4);
        nodes.add(this.maintenanceObject1);
        nodes.add(maintenanceObject2);
        nodes.add(maintenanceObject3);
        nodes.add(maintenanceObject4);

        Task task = new Task(1L,date,"FeuerLöscher und FeuerMelder Warten",1L,1L);
        Job job = new Job(1L,date,1L);

        Edge edge1 = new Edge(1L,"gehe zum Feuerlöscher gerade aus",img,1L,1L,5L);
        Edge edge2 = new Edge(2L,"gehe zum flur1 gerade aus",img,1L,5L,2L);
        Edge edge3 = new Edge(3L,"gehe zum Feuerlöscher gerade aus",img,1L,2L,6L);
        Edge edge4 = new Edge(4L,"gehe zum flur2 gerade aus",img,1L,6L,3L);
        Edge edge5 = new Edge(5L,"gehe zum Feuerlöscher gerade aus",img,1L,3L,7L);
        Edge edge6 = new Edge(6L,"gehe zum Raum4 gerade aus",img,1L,7L,4L);
        Edge edge7 = new Edge(7L,"gehe zum Feuermelder gerade aus",img,1L,4L,8L);
        Edge edge8 = new Edge(8L,"gehe zum Raum9 gerade aus",img,1L,8L,5L);
        Edge edge9 = new Edge(9L,"gehe zum feuermelder gerade aus",img,1L,5L,9L);
        Edge edge10 = new Edge(10L,"gehe zum feuermelder gerade aus",img,1L,9L,10L);

        edges.add(edge1);
        edges.add(edge2);
        edges.add(edge3);
        edges.add(edge4);
        edges.add(edge5);
        edges.add(edge6);
        edges.add(edge7);
        edges.add(edge8);
        edges.add(edge9);


        Completable c0 = database.getLocationDao().insertLocation(location);
        Completable c1 = database.getNodeDao().insertNodes(nodes);
        Completable c2 = database.getNodeDao().insertNode(waypoint5);
        Completable c3 = database.getNodeDao().insertNode(maintenanceObject5);
        Completable c4 = database.getTaskDao().insertTask(task);
        Completable c5 = database.getJobDao().insertJob(job);

        Completable c6 = database.getEdgeDao().insertEdges(edges);
        Completable c7 = database.getEdgeDao().insertEdge(edge10);
        Completable c = Completable.mergeArray(c0,c1,c2,c3,c4,c5,c6,c7);
        c.subscribe(
                () -> {
                    Log.d("Test2", "Suc");
                },
                throwable -> {
                    Assert.fail("Fehler beim Erstellen der Datenbank" +throwable.getMessage());

                }
        );

    }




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
    public void insertNode() throws IOException{
        Completable c = database.getNodeDao().insertNode(this.waypoint10);

        c.subscribe(
                () -> {

                },
                throwable -> {
                    Assert.fail("Fehler beim hinzufügen einer Node"+ throwable.getMessage());
                }
        );

    }


    //Schlägt noch nicht fehl ...
    @Test
    public void deleteNode() throws IOException {
        Completable c = database.getNodeDao().deleteOneNode(this.waypoint10);

        c.subscribe(
                () -> {
                    // Die Operation wurde erfolgreich abgeschlossen
                    // Sie können optional weitere Prüfungen durchführen, um sicherzustellen, dass das Node-Objekt tatsächlich gelöscht wurde
                },
                throwable -> {
                    // Die Operation ist fehlgeschlagen
                    // Führen Sie den folgenden Code aus, um den Test als fehlgeschlagen zu markieren
                    Assert.fail("Fehler beim Löschen der Node: " + throwable.getMessage());
                }
        );
    }









    @After
    public void tearDown() throws IOException{


    }

}
