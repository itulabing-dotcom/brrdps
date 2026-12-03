
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

/**
 *
 * @author Angeline Tulabing
 */
public interface RequestsDAO {
    public boolean addRequest(Requests newRequest);
    public List<Requests> getAllRequests();
    public List<Requests> searchRequests(String keyword);
    public boolean updateRequest(String requestId, Requests updatedRequest);
    public boolean deleteRequest(String requestId);
}
