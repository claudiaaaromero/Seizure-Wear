package Q.Seizure.Wear.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime; 

@Entity
public class EventoCrisis{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 
    
    private LocalDateTime fechaHora;
    private int duracion; 
    private String gravedad; 
    
    public EventoCrisis() {}
    
    public Long getId() { return id; }
    public void setId(Long id) {this.id = id; }
    
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora;}
    
    public int getDuracion() { return duracion; }  
    public void setDuracion(int duracion) { this.duracion = duracion; }

    public String getGravedad() { return gravedad; }
    public void setGravedad(String gravedad) { this.gravedad = gravedad; }

}