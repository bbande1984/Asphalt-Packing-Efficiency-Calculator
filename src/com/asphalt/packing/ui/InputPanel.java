package com.asphalt.packing.ui;

import com.asphalt.packing.model.Particle;
import com.asphalt.packing.calculator.PackingCalculator;
import com.asphalt.packing.util.Constants;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Panel de entrada de datos con tabla editable
 */
public class InputPanel extends JPanel {
    
    private MainFrame mainFrame;
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> phiMComboBox;
    private JComboBox<String> zComboBox;
    
    public InputPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initComponents();
    }
    
    private void initComponents() {
        // Panel superior con controles
        JPanel topPanel = createTopPanel();
        add(topPanel, BorderLayout.NORTH);
        
        // Tabla
        JPanel tablePanel = createTablePanel();
        add(tablePanel, BorderLayout.CENTER);
        
        // Panel de botones
        JPanel buttonPanel = createButtonPanel();
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Parámetros"));
        
        // Panel φm
        JPanel phiMPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        phiMPanel.add(new JLabel("φₘ - Fracción Monodispersa:"));
        
        phiMComboBox = new JComboBox<>(new String[]{
            "0.589 - Loose Random Packing",
            "0.639 - Dense Random Packing"
        });
        phiMComboBox.addActionListener(e -> updatePhiM());
        phiMPanel.add(phiMComboBox);
        
        // Panel Z
        JPanel zPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        zPanel.add(new JLabel("Generar Gradación Z Constante:"));
        
        zComboBox = new JComboBox<>(new String[]{
            "Z = 2.0 (Recomendado)",
            "Z = √2 ≈ 1.414",
            "Z = 4.0",
            "Z = 7.0 (McGeary Óptimo)"
        });
        zPanel.add(zComboBox);
        
        JButton generateButton = new JButton("Generar");
        generateButton.addActionListener(e -> generateConstantZGradation());
        zPanel.add(generateButton);
        
        panel.add(phiMPanel);
        panel.add(zPanel);
        
        return panel;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Distribución de Partículas"));
        
        String[] columnNames = {"#", "Diámetro (mm)", "Masa (g)", "% Masa", "√D"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 1 || column == 2; // Solo editable diámetro y masa
            }
        };
        
        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        updateTable();
        
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        
        JButton addButton = new JButton("➕ Agregar Partícula");
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);
        addButton.addActionListener(e -> addParticle());
        
        JButton removeButton = new JButton("➖ Eliminar Seleccionada");
        removeButton.setBackground(new Color(231, 76, 60));
        removeButton.setForeground(Color.WHITE);
        removeButton.addActionListener(e -> removeParticle());
        
        JButton saveButton = new JButton("💾 Guardar Cambios");
        saveButton.setBackground(new Color(52, 152, 219));
        saveButton.setForeground(Color.WHITE);
        saveButton.addActionListener(e -> saveChanges());
        
        panel.add(addButton);
        panel.add(removeButton);
        panel.add(saveButton);
        
        return panel;
    }
    
    public void updateTable() {
        tableModel.setRowCount(0);
        
        List<Particle> particles = new ArrayList<>(mainFrame.getParticles());
        Collections.sort(particles);
        
        double totalMass = particles.stream().mapToDouble(Particle::getMass).sum();
        
        int rowNum = 1;
        for (Particle p : particles) {
            double percent = (p.getMass() / totalMass) * 100.0;
            double sqrtD = Math.sqrt(p.getDiameter());
            
            tableModel.addRow(new Object[]{
                rowNum++,
                String.format("%.3f", p.getDiameter()),
                String.format("%.1f", p.getMass()),
                String.format("%.2f%%", percent),
                String.format("%.3f", sqrtD)
            });
        }
    }
    
    private void updatePhiM() {
        int index = phiMComboBox.getSelectedIndex();
        double phiM = (index == 0) ? Constants.PHI_M_LOOSE : Constants.PHI_M_DENSE;
        mainFrame.setPhiM(phiM);
    }
    
    private void generateConstantZGradation() {
        int index = zComboBox.getSelectedIndex();
        double z;
        
        switch (index) {
            case 0: z = 2.0; break;
            case 1: z = Constants.Z_SQRT2; break;
            case 2: z = 4.0; break;
            case 3: z = 7.0; break;
            default: z = 2.0;
        }
        
        List<Particle> newParticles = PackingCalculator.generateConstantZGradation(
            Constants.D_MIN_DEFAULT, 
            Constants.D_MAX_DEFAULT, 
            z, 
            mainFrame.getPhiM()
        );
        
        mainFrame.setParticles(newParticles);
        updateTable();
        
        JOptionPane.showMessageDialog(this, 
            "Gradación generada con Z = " + String.format("%.3f", z) + "\n" +
            "Número de partículas: " + newParticles.size(),
            "Gradación Generada",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void addParticle() {
        String diameterStr = JOptionPane.showInputDialog(this, 
            "Ingrese el diámetro (mm):", "1.0");
        
        if (diameterStr != null && !diameterStr.trim().isEmpty()) {
            try {
                double diameter = Double.parseDouble(diameterStr);
                
                String massStr = JOptionPane.showInputDialog(this, 
                    "Ingrese la masa (g):", "100");
                
                if (massStr != null && !massStr.trim().isEmpty()) {
                    double mass = Double.parseDouble(massStr);
                    
                    List<Particle> particles = mainFrame.getParticles();
                    int newId = particles.stream().mapToInt(Particle::getId).max().orElse(0) + 1;
                    
                    particles.add(new Particle(newId, diameter, mass));
                    updateTable();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, 
                    "Error: Ingrese valores numéricos válidos",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void removeParticle() {
        int selectedRow = table.getSelectedRow();
        
        if (selectedRow >= 0) {
            List<Particle> particles = mainFrame.getParticles();
            
            if (particles.size() <= 2) {
                JOptionPane.showMessageDialog(this, 
                    "Debe mantener al menos 2 partículas",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            List<Particle> sortedParticles = new ArrayList<>(particles);
            Collections.sort(sortedParticles);
            
            particles.remove(sortedParticles.get(selectedRow));
            updateTable();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Seleccione una fila para eliminar",
                "Advertencia",
                JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void saveChanges() {
        try {
            List<Particle> particles = mainFrame.getParticles();
            List<Particle> sortedParticles = new ArrayList<>(particles);
            Collections.sort(sortedParticles);
            
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                String diameterStr = tableModel.getValueAt(i, 1).toString();
                String massStr = tableModel.getValueAt(i, 2).toString();
                
                double diameter = Double.parseDouble(diameterStr);
                double mass = Double.parseDouble(massStr);
                
                sortedParticles.get(i).setDiameter(diameter);
                sortedParticles.get(i).setMass(mass);
            }
            
            updateTable();
            
            JOptionPane.showMessageDialog(this, 
                "Cambios guardados exitosamente",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Error: Valores numéricos inválidos",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
