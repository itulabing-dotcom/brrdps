
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

/**
 *
 * @author Angeline Tulabing
 */
public interface ResidentsDAO {
    public boolean addResident(Residents newResident);
    public List<Residents> getAllResidents();
    public List<Residents> searchResidents(String keyword);
    public boolean updateResident(String residentId, Residents updatedResident);
    public boolean deleteResident(String residentId);
}
