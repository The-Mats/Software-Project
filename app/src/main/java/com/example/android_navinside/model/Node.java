package com.example.android_navinside.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
import java.util.Date;


@Entity(tableName = "node", foreignKeys = {
        @ForeignKey(entity = Location.class,
                parentColumns = "id",
                childColumns = "locationId",
                onDelete = ForeignKey.CASCADE) })
public class Node implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private Long id;
    @NonNull
    private String name;

    private byte[] image;

    private boolean isMaintenanceObject = false;

    private boolean isNewNode = false;

    private String description;

    // Only attributes for MaintenanceObjects Null for Waypoints

    private String qrURL;

    private Date lastCompleted;

    private Long locationId;

    public Node(){}

    // Constructor for a Waypoint that already exists in the database
    @Ignore
    private Node(Long id, String name, byte[] image, Long locationId){
        this.id = id;
        this.name = name;
        this.image = image;
        this.locationId = locationId;
        this.isMaintenanceObject = false;
        this.isNewNode = false;
    }

    // Constructor for a Waypoint that doesn't already exists in the database
    @Ignore
    private Node(String name, byte[] image, Long locationId){
        this.name = name;
        this.image = image;
        this.locationId = locationId;
        this.isMaintenanceObject = false;
        this.isNewNode = true;
    }

    // Constructor for a MaintenanceObject that already exists in the database
    @Ignore
    private Node(Long id, String name, byte[] image, String qrURL, Date lastCompleted, Long locationId){
        this.id = id;
        this.name = name;
        this.image = image;
        this.qrURL = qrURL;
        this.lastCompleted = lastCompleted;
        this.locationId = locationId;
        this.isMaintenanceObject = true;
        this.isNewNode = false;
    }

    // Constructor for a MaintenanceObject that doesn't already exists in the database
    @Ignore
    private Node(String name, byte[] image, String qrURL, Date lastCompleted, Long locationId){
        this.name = name;
        this.image = image;
        this.qrURL = qrURL;
        this.lastCompleted = lastCompleted;
        this.locationId = locationId;
        this.isMaintenanceObject = true;
        this.isNewNode = true;
    }

    public boolean equalsWaypoint(@Nullable Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null || getClass() != obj.getClass()){
            return false;
        }
        Node waypoint = (Node) obj;
        return this.id == waypoint.getId() && this.name.equals(waypoint.getName()) && this.locationId == waypoint.getLocationId();
    }

    public boolean equalsMaintenanceObject(@Nullable Object obj){
        if (this == obj){
            return true;
        }
        if (obj == null || getClass() != obj.getClass()){
            return false;
        }
        Node mO = (Node) obj;
        return this.id == mO.getId() && this.name.equals(mO.getName()) && this.locationId == mO.getLocationId() && this.qrURL.equals(mO.getQrURL()) && this.lastCompleted.equals(mO.getLastCompleted()) && this.locationId == mO.getLocationId();
    }

    public static Node createWaypoint(Long id, String name, byte[] image, Long locationId){
        return new Node(id,name,image, locationId);
    }

    public static Node createNewWaypoint(String name, byte[] image, Long locationId){
        return  new Node(name, image, locationId);
    }

    public static Node createMaintenanceObject(Long id, String name, byte[] image, String qrURL, Date lastCompleted, Long locationId){
        return new Node(id,name,image,qrURL,lastCompleted,locationId);
    }

    public static Node createNewMaintenanceObject(String name, byte[] image, String qrURL, Date lastCompleted, Long locationId){
        return new Node(name,image,qrURL,lastCompleted,locationId);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public byte[] getImage() {
        return image;
    }


    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    // GET und SET for maintananceObject

    public String getQrURL() {
        return qrURL;
    }

    public void setQrURL(String qrURL) {
        this.qrURL = qrURL;
    }

    public Date getLastCompleted() {
        return lastCompleted;
    }

    public void setLastCompleted(Date lastCompleted) {
        this.lastCompleted = lastCompleted;
    }

    public Long getLocationId() {
        return locationId;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }

    public Boolean getMaintenanceObject() {
        return isMaintenanceObject;
    }

    public boolean isNewNode() {
        return isNewNode;
    }

    public void setNewNode(boolean newNode) {
        isNewNode = newNode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setMaintenanceObject(Boolean maintenanceObject) {
        isMaintenanceObject = maintenanceObject;
    }

}
