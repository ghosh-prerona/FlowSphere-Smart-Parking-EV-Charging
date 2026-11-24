package flowsphere;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class LiveQueueTableModel extends AbstractTableModel {
    private final String[] columns = {"Request ID", "Vehicle Type", "Priority", "Deadline (s)", "Est. Service (ms)"};
    private List<Request> data = new ArrayList<>();
    public void update(List<Request> newData) { this.data = new ArrayList<>(newData); fireTableDataChanged(); }
    @Override public int getRowCount() { return data.size(); }
    @Override public int getColumnCount() { return columns.length; }
    @Override public String getColumnName(int col) { return columns[col]; }
    @Override public Object getValueAt(int row, int col) {
        if (row < 0 || row >= data.size()) return "";
        Request r = data.get(row);
        switch (col) {
            case 0: return r.getRequestId();
            case 1: return r.getVehicleType();
            case 2: return r.getPriority();
            case 3: return r.getDeadlineSeconds();
            case 4: return r.estimateServiceTime();
            default: return "";
        }
    }
}
