package com.asphalt.packing.ui;

import com.asphalt.packing.model.CalculationResults;
import com.asphalt.packing.model.Particle;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Collections;
import java.util.List;

/**
 * Panel que muestra los resultados de los cálculos
 */
public class ResultsPanel extends JPanel {
    
    private JLabel efficiencyLabel;
    private JLabel d5Label;
    private JLabel d1Label;
    private JLabel ratioLabel;
    private JLabel rLabel;
    private JLabel phiNLabel;
    private JLabel phiNultLabel;
    private JLabel nParticlesLabel;
    
    private JTable optimalTable;
    private DefaultTableModel optimalTableModel;
    
    public ResultsPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initComponents();
    }
    
    private void initComponents() {
        // Panel principal dividido en izquierda y derecha
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(450);
        
        // Panel izquierdo - Resultados principales
        JPanel leftPanel = createMainResultsPanel();
        splitPane.setLeftComponent(leftPanel);
        
        // Panel derecho - Distribución óptima
        JPanel rightPanel = createOptimalDistributionPanel();
        splitPane.setRightComponent(rightPanel);
        
        add(splitPane, BorderLayout.CENTER);
        
        // Panel inferior - Información adicional
        JPanel infoPanel = createInfoPanel();
        add(infoPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createMainResultsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(41, 128, 185), 2),
            "Resultados Principales",
            0, 0, new Font("Arial", Font.BOLD, 14)));
        
        JPanel resultsGrid = new JPanel(new GridLayout(8, 1, 5, 10));
        resultsGrid.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Eficiencia de empaquetamiento (destacado)
        JPanel efficiencyPanel = new JPanel(new BorderLayout());
        efficiencyPanel.setBackground(new Color(52, 152, 219));
        efficiencyPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel effTitle = new JLabel("Eficiencia de Empaquetamiento");
        effTitle.setFont(new Font("Arial", Font.BOLD, 14));
        effTitle.setForeground(Color.WHITE);
        
        efficiencyLabel = new JLabel("-- %");
        efficiencyLabel.setFont(new Font("Arial", Font.BOLD, 36));
        efficiencyLabel.setForeground(Color.WHITE);
        efficiencyLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        efficiencyPanel.add(effTitle, BorderLayout.NORTH);
        efficiencyPanel.add(efficiencyLabel, BorderLayout.CENTER);
        
        resultsGrid.add(efficiencyPanel);
        
        // Promedios de diámetro
        resultsGrid.add(createResultRow("D₅ (Momento 5):", d5Label = new JLabel("--")));
        resultsGrid.add(createResultRow("D₁ (Número Promedio):", d1Label = new JLabel("--")));
        resultsGrid.add(createResultRow("Ratio D₅/D₁:", ratioLabel = new JLabel("--")));
        resultsGrid.add(createResultRow("R = Dₘₐₓ/Dₘᵢₙ:", rLabel = new JLabel("--")));
        
        // Fracciones de empaquetamiento
        resultsGrid.add(createResultRow("φₙ - Fracción Máxima:", phiNLabel = new JLabel("--")));
        resultsGrid.add(createResultRow("φₙᵤₗₜ - Fracción Ultimate:", phiNultLabel = new JLabel("--")));
        resultsGrid.add(createResultRow("Número de Partículas:", nParticlesLabel = new JLabel("--")));
        
        panel.add(resultsGrid, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createResultRow(String label, JLabel valueLabel) {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBackground(new Color(236, 240, 241));
        panel.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        
        JLabel lblText = new JLabel(label);
        lblText.setFont(new Font("Arial", Font.PLAIN, 13));
        lblText.setForeground(new Color(52, 73, 94));
        
        valueLabel.setFont(new Font("Arial", Font.BOLD, 15));
        valueLabel.setForeground(new Color(41, 128, 185));
        valueLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        
        panel.add(lblText, BorderLayout.WEST);
        panel.add(valueLabel, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel createOptimalDistributionPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(46, 204, 113), 2),
            "Distribución Óptima de Volumen",
            0, 0, new Font("Arial", Font.BOLD, 14)));
        
        String[] columnNames = {"Diámetro\n(mm)", "√D", "f óptimo\n(%)", "f actual\n(%)", "Diferencia"};
        optimalTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        optimalTable = new JTable(optimalTableModel);
        optimalTable.setFont(new Font("Arial", Font.PLAIN, 12));
        optimalTable.setRowHeight(28);
        optimalTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 11));
        optimalTable.getTableHeader().setBackground(new Color(46, 204, 113));
        optimalTable.getTableHeader().setForeground(Color.WHITE);
        
        // Colores alternados
        optimalTable.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected) {
                    if (row % 2 == 0) {
                        c.setBackground(Color.WHITE);
                    } else {
                        c.setBackground(new Color(236, 240, 241));
                    }
                }
                
                // Colorear diferencia
                if (column == 4 && value != null) {
                    String val = value.toString();
                    if (val.contains("✓")) {
                        c.setForeground(new Color(46, 204, 113));
                    } else if (val.contains("⚠")) {
                        c.setForeground(new Color(230, 126, 34));
                    }
                } else {
                    c.setForeground(Color.BLACK);
                }
                
                setHorizontalAlignment(SwingConstants.CENTER);
                return c;
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(optimalTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Leyenda
        JPanel legendPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        legendPanel.add(new JLabel("✓ Diferencia < 2%"));
        legendPanel.add(new JLabel("  "));
        legendPanel.add(new JLabel("⚠ Diferencia ≥ 2%"));
        panel.add(legendPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Ecuaciones Utilizadas"));
        panel.setBackground(new Color(255, 248, 220));
        
        JTextArea infoArea = new JTextArea(4, 40);
        infoArea.setEditable(false);
        infoArea.setBackground(new Color(255, 248, 220));
        infoArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        infoArea.setText(
            "• Ecuación 18: Eficiencia = 100 × [(D₅/D₁ - 1) / R]\n" +
            "• Ecuación 13: φₙᵤₗₜ = 1 - (1 - φₘ)ⁿ\n" +
            "• Ecuación 5:  φₙ = φₙᵤₗₜ - (φₙᵤₗₜ - φₘ) × α × exp(1-(D₅/D₁))\n" +
            "• Ecuación 9:  fᵢ_ₒₚₜ = √Dᵢ / Σ(√Dᵢ)  -  Distribución óptima proporcional a √D"
        );
        
        panel.add(infoArea, BorderLayout.CENTER);
        
        return panel;
    }
    
    public void displayResults(CalculationResults results) {
        if (results == null) {
            clearResults();
            return;
        }
        
        // Actualizar labels principales
        efficiencyLabel.setText(String.format("%.2f %%", results.getPackingEfficiency()));
        d5Label.setText(String.format("%.4f mm", results.getD5()));
        d1Label.setText(String.format("%.4f mm", results.getD1()));
        ratioLabel.setText(String.format("%.4f", results.getD5_D1_ratio()));
        rLabel.setText(String.format("%.2f", results.getR()));
        phiNLabel.setText(String.format("%.4f", results.getPhiN()));
        phiNultLabel.setText(String.format("%.4f", results.getPhiNult()));
        nParticlesLabel.setText(String.valueOf(results.getNumberOfParticles()));
        
        // Color según eficiencia
        double efficiency = results.getPackingEfficiency();
        if (efficiency >= 70) {
            efficiencyLabel.setForeground(new Color(46, 204, 113)); // Verde
        } else if (efficiency >= 50) {
            efficiencyLabel.setForeground(new Color(241, 196, 15)); // Amarillo
        } else {
            efficiencyLabel.setForeground(new Color(231, 76, 60)); // Rojo
        }
        
        // Actualizar tabla de distribución óptima
        updateOptimalTable(results.getParticles());
    }
    
    private void updateOptimalTable(List<Particle> particles) {
        optimalTableModel.setRowCount(0);
        
        if (particles == null || particles.isEmpty()) {
            return;
        }
        
        List<Particle> sortedParticles = new java.util.ArrayList<>(particles);
        Collections.sort(sortedParticles);
        
        for (Particle p : sortedParticles) {
            double optimalPercent = p.getOptimalVolumeFractionPercent();
            double actualPercent = p.getVolumeFractionPercent();
            double diff = Math.abs(optimalPercent - actualPercent);
            
            String diffStr;
            if (diff < 2.0) {
                diffStr = String.format("✓ %.2f%%", diff);
            } else {
                diffStr = String.format("⚠ %.2f%%", diff);
            }
            
            optimalTableModel.addRow(new Object[]{
                String.format("%.3f", p.getDiameter()),
                String.format("%.3f", p.getSqrtDiameter()),
                String.format("%.2f", optimalPercent),
                String.format("%.2f", actualPercent),
                diffStr
            });
        }
    }
    
    private void clearResults() {
        efficiencyLabel.setText("-- %");
        d5Label.setText("--");
        d1Label.setText("--");
        ratioLabel.setText("--");
        rLabel.setText("--");
        phiNLabel.setText("--");
        phiNultLabel.setText("--");
        nParticlesLabel.setText("--");
        optimalTableModel.setRowCount(0);
    }
}