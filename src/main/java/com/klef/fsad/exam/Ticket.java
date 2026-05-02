package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "ticket")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ticket_id")
    private int id;

    @Column(name = "ticket_name", nullable = false, length = 100)
    private String name;

    @Column(name = "ticket_date")
    @Temporal(TemporalType.DATE)
    private Date date;

    @Column(name = "ticket_status", length = 50)
    private String status;

    @Column(name = "ticket_description", length = 255)
    private String description;

    @Column(name = "ticket_priority", length = 20)
    private String priority;

    @Column(name = "assigned_to", length = 100)
    private String assignedTo;

    // Default Constructor
    public Ticket() {
    }

    // Parameterized Constructor
    public Ticket(String name, Date date, String status, String description,
                  String priority, String assignedTo) {
        this.name        = name;
        this.date        = date;
        this.status      = status;
        this.description = description;
        this.priority    = priority;
        this.assignedTo  = assignedTo;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }

    @Override
    public String toString() {
        return "Ticket{" +
               "id=" + id +
               ", name='" + name + '\'' +
               ", date=" + date +
               ", status='" + status + '\'' +
               ", description='" + description + '\'' +
               ", priority='" + priority + '\'' +
               ", assignedTo='" + assignedTo + '\'' +
               '}';
    }
}
