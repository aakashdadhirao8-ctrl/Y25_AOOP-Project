import java.lang.annotation.*;
import java.util.*;

@DomainService class MaintenanceService {
    private final AlertPort alerts;
    MaintenanceService(AlertPort a){alerts=a;}
    void request(Equipment e){e.maintenance();alerts.send("Maintenance");}
}
