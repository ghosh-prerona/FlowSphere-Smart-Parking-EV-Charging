package flowsphere;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

public class FlowSphereApp extends JFrame {
    private final ConcurrencyEngine engine = new ConcurrencyEngine();
    private final LiveQueueTableModel tableModel = new LiveQueueTableModel();
    private final ResourceAnimatorPanel animatorPanel = new ResourceAnimatorPanel();
    private final JTextArea logArea = new JTextArea();
    private final JLabel counterLabel = new JLabel("Processed: 0");

    public FlowSphereApp() {
        setTitle("FlowSphere Command Dashboard - Smart Parking & EV Charging (Roll 22)");
        setSize(1000, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        JButton startBtn = new JButton("Start Engine");
        JButton stopBtn = new JButton("Stop Engine");
        JComboBox<String> strategyCombo = new JComboBox<>(new String[]{"FCFS", "Priority with Aging", "EDF"});
        JCheckBox bufferToggle = new JCheckBox("Use BlockingQueue Mode");
        toolbar.add(startBtn); toolbar.add(stopBtn); toolbar.add(new JLabel("| Strategy:"));
        toolbar.add(strategyCombo); toolbar.add(bufferToggle); toolbar.add(counterLabel);
        add(toolbar, BorderLayout.NORTH);

        JTable table = new JTable(tableModel);
        table.setRowHeight(24);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object v, boolean s, boolean f, int r, int c) {
                Component comp = super.getTableCellRendererComponent(t, v, s, f, r, c);
                if (!s) {
                    int priority = (int) t.getModel().getValueAt(r, 2);
                    comp.setBackground(priority >= 4 ? new Color(254, 226, 226) : Color.WHITE);
                }
                return comp;
            }
        });

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setTopComponent(new JScrollPane(table));
        splitPane.setBottomComponent(animatorPanel);
        splitPane.setDividerLocation(280);
        add(splitPane, BorderLayout.CENTER);

        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        JScrollPane logScroll = new JScrollPane(logArea);
        logScroll.setPreferredSize(new Dimension(1000, 180));
        add(logScroll, BorderLayout.SOUTH);

        startBtn.addActionListener(e -> engine.startEngine(3));
        stopBtn.addActionListener(e -> engine.stopEngine());
        strategyCombo.addActionListener(e -> {
            String selected = (String) strategyCombo.getSelectedItem();
            if ("FCFS".equals(selected)) engine.setStrategy(new FCFSStrategy());
            else if ("Priority with Aging".equals(selected)) engine.setStrategy(new PriorityWithAgingStrategy());
            else if ("EDF".equals(selected)) engine.setStrategy(new EDFStrategy());
        });
        bufferToggle.addActionListener(e -> engine.getBuffer().setMode(bufferToggle.isSelected()));

        EventBus.getInstance().register(event -> SwingUtilities.invokeLater(() -> {
            logArea.append(event.toString() + "\n");
            logArea.setCaretPosition(logArea.getDocument().getLength());
        }));

        javax.swing.Timer timer = new javax.swing.Timer(500, e -> {
            tableModel.update(engine.getBuffer().getSnapshot());
            animatorPanel.setUtilisation(Math.min(3, engine.getBuffer().size()), 5);
            counterLabel.setText("Processed (Atomic): " + engine.getAtomicCounter().get() + " | Unsafe: " + engine.getUnsafeCounter());
        });
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FlowSphereApp().setVisible(true));
    }
}
