package com.asphalt.packing.ui;

import com.asphalt.packing.model.Particle;
import com.asphalt.packing.model.CalculationResults;
import com.asphalt.packing.calculator.PackingCalculator;
import com.asphalt.packing.util.Constants;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal de la aplicación
 */
public class MainFrame extends JFrame {
    
    private JTabbedPane tabbedPane;
    private InputPanel inputPanel;
    private ResultsPanel resultsPanel;
    private GraphPanel graphPanel;
    
    private List<Particle> particles;
    private CalculationResults results;
    private double phiM;
    
    public MainFrame() {
        particles = createDefaultParticles();
        phiM = Constants.PHI_M_LOOSE;
        
        initComponents();
        setTitle("Calculadora de Eficiencia de Empaquetamiento - Sudduth (2025)");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Calcular resultados iniciales
        calculateResults();
    }
    
    private void initComponents() {
        // Crear panel principal
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Header
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Tabbed Pane
        tabbedPane = new JTabbedPane();
        
        inputPanel = new InputPanel(this);
        resultsPanel = new ResultsPanel();
        graphPanel = new GraphPanel();
        
        tabbedPane.addTab("📊 Entrada de Datos", inputPanel);
        tabbedPane.addTab("🎯 Resultados", resultsPanel);
        tabbedPane.addTab("📈 Gráficos", graphPanel);
        
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        
        // Footer con botones
        JPanel footerPanel = createFooterPanel();
        mainPanel.add(footerPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(41, 128, 185));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel titleLabel = new JLabel("Calculadora de Eficiencia de Empaquetamiento de Partículas");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Basado en Sudduth (2025) - Análisis de Agregados Asfálticos");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(236, 240, 241));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setOpaque(false);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        panel.add(textPanel, BorderLayout.WEST);
        
        return panel;
    }
    
    private JPanel createFooterPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        
        JButton calculateButton = new JButton("🔄 Recalcular");
        calculateButton.setFont(new Font("Arial", Font.BOLD, 14));
        calculateButton.setBackground(new Color(46, 204, 113));
        calculateButton.setForeground(Color.WHITE);
        calculateButton.setFocusPainted(false);
        calculateButton.addActionListener(e -> calculateResults());
        
        JButton exportButton = new JButton("📄 Exportar Excel");
        exportButton.setFont(new Font("Arial", Font.BOLD, 14));
        exportButton.setBackground(new Color(52, 152, 219));
        exportButton.setForeground(Color.WHITE);
        exportButton.setFocusPainted(false);
        exportButton.addActionListener(e -> exportToExcel());
        
        JButton helpButton = new JButton("❓ Ayuda");
        helpButton.setFont(new Font("Arial", Font.BOLD, 14));
        helpButton.addActionListener(e -> showHelp());
        
        panel.add(calculateButton);
        panel.add(exportButton);
        panel.add(helpButton);
        
        return panel;
    }
    
    private List<Particle> createDefaultParticles() {
        List<Particle> defaultParticles = new ArrayList<>();
        defaultParticles.add(new Particle(1, 25.0, 2000));
        defaultParticles.add(new Particle(2, 12.5, 1500));
        defaultParticles.add(new Particle(3, 6.3, 1000));
        defaultParticles.add(new Particle(4, 2.36, 700));
        defaultParticles.add(new Particle(5, 0.6, 400));
        defaultParticles.add(new Particle(6, 0.075, 200));
        return defaultParticles;
    }
    
    public void calculateResults() {
        results = PackingCalculator.calculateAll(particles, phiM);
        
        if (results != null) {
            inputPanel.updateTable();
            resultsPanel.displayResults(results);
            graphPanel.updateCharts(results);
            
            JOptionPane.showMessageDialog(this, 
                "Cálculos completados exitosamente!\n" +
                "Eficiencia: " + String.format("%.2f%%", results.getPackingEfficiency()),
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void exportToExcel() {
        JOptionPane.showMessageDialog(this, 
            "Función de exportación en desarrollo.\n" +
            "Próximamente disponible.",
            "Exportar a Excel",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showHelp() {
        String helpText = 
            "CALCULADORA DE EFICIENCIA DE EMPAQUETAMIENTO\n\n" +
            "Ecuaciones principales:\n" +
            "• Ecuación 18: Eficiencia = 100 × [(D₅/D₁ - 1) / R]\n" +
            "• Ecuación 13: φₙᵤₗₜ = 1 - (1 - φₘ)ⁿ\n" +
            "• Ecuación 5: φₙ con factor α = 0.268\n" +
            "• Ecuación 9: fᵢ = √Dᵢ / Σ√Dᵢ\n\n" +
            "Uso:\n" +
            "1. Ingrese diámetros y masas en la pestaña de entrada\n" +
            "2. Seleccione φₘ (loose o dense)\n" +
            "3. Haga clic en Recalcular\n" +
            "4. Vea resultados y gráficos\n\n" +
            "Referencia: Sudduth, R.D. (2025)";
        
        JOptionPane.showMessageDialog(this, helpText, "Ayuda", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Getters y setters
    public List<Particle> getParticles() {
        return particles;
    }
    
    public void setParticles(List<Particle> particles) {
        this.particles = particles;
    }
    
    public double getPhiM() {
        return phiM;
    }
    
    public void setPhiM(double phiM) {
        this.phiM = phiM;
    }
    
    public CalculationResults getResults() {
        return results;
    }
}