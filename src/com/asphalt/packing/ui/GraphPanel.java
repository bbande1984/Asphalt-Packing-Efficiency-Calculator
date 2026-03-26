package com.asphalt.packing.ui;

import com.asphalt.packing.model.CalculationResults;
import com.asphalt.packing.model.Particle;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;
import javax.swing.*;
import java.awt.*;
import java.util.Collections;
import java.util.List;

/**
 * Panel con gráficos usando JFreeChart
 */
public class GraphPanel extends JPanel {
    
    private ChartPanel accumulatedChartPanel;
    private ChartPanel volumeChartPanel;
    
    public GraphPanel() {
        setLayout(new GridLayout(2, 1, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        initComponents();
    }
    
    private void initComponents() {
        // Gráfico 1: Fracción Acumulada vs √Diámetro
        accumulatedChartPanel = createAccumulatedChart();
        add(accumulatedChartPanel);
        
        // Gráfico 2: Fracción de Volumen vs √Diámetro
        volumeChartPanel = createVolumeChart();
        add(volumeChartPanel);
    }
    
    private ChartPanel createAccumulatedChart() {
        XYSeries series = new XYSeries("Fracción Acumulada");
        
        XYSeriesCollection dataset = new XYSeriesCollection(series);
        
        JFreeChart chart = ChartFactory.createXYLineChart(
            "Fracción Acumulada vs √Diámetro (Análisis Goode & Lufsey)",
            "√D (mm^0.5)",
            "Fracción Acumulada (%)",
            dataset,
            PlotOrientation.VERTICAL,
            true,
            true,
            false
        );
        
        customizeChart(chart, new Color(52, 152, 219));
        
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(800, 400));
        
        return chartPanel;
    }
    
    private ChartPanel createVolumeChart() {
        XYSeries optimalSeries = new XYSeries("f óptimo");
        XYSeries actualSeries = new XYSeries("f actual");
        
        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(optimalSeries);
        dataset.addSeries(actualSeries);
        
        JFreeChart chart = ChartFactory.createXYLineChart(
            "Fracción de Volumen Individual vs √Diámetro",
            "√D (mm^0.5)",
            "Fracción de Volumen (%)",
            dataset,
            PlotOrientation.VERTICAL,
            true,
            true,
            false
        );
        
        XYPlot plot = chart.getXYPlot();
        XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();
        
        // Serie óptima - verde con formas
        renderer.setSeriesPaint(0, new Color(46, 204, 113));
        renderer.setSeriesShapesVisible(0, true);
        renderer.setSeriesLinesVisible(0, false);
        renderer.setSeriesShape(0, new java.awt.geom.Ellipse2D.Double(-4, -4, 8, 8));
        
        // Serie actual - naranja con formas
        renderer.setSeriesPaint(1, new Color(230, 126, 34));
        renderer.setSeriesShapesVisible(1, true);
        renderer.setSeriesLinesVisible(1, false);
        renderer.setSeriesShape(1, new java.awt.geom.Rectangle2D.Double(-4, -4, 8, 8));
        
        plot.setRenderer(renderer);
        
        customizeChart(chart, new Color(46, 204, 113));
        
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(800, 400));
        
        return chartPanel;
    }
    
    private void customizeChart(JFreeChart chart, Color color) {
        chart.setBackgroundPaint(Color.WHITE);
        
        XYPlot plot = chart.getXYPlot();
        plot.setBackgroundPaint(new Color(236, 240, 241));
        plot.setDomainGridlinePaint(Color.WHITE);
        plot.setRangeGridlinePaint(Color.WHITE);
        plot.setOutlineStroke(new BasicStroke(2.0f));
        
        // Títulos con fuente más grande
        chart.getTitle().setFont(new Font("Arial", Font.BOLD, 16));
        
        // Ejes
        plot.getDomainAxis().setLabelFont(new Font("Arial", Font.BOLD, 13));
        plot.getRangeAxis().setLabelFont(new Font("Arial", Font.BOLD, 13));
        plot.getDomainAxis().setTickLabelFont(new Font("Arial", Font.PLAIN, 11));
        plot.getRangeAxis().setTickLabelFont(new Font("Arial", Font.PLAIN, 11));
    }
    
    public void updateCharts(CalculationResults results) {
        if (results == null || results.getParticles() == null) {
            return;
        }
        
        List<Particle> particles = results.getParticles();
        List<Particle> sortedParticles = new java.util.ArrayList<>(particles);
        Collections.sort(sortedParticles);
        
        // Actualizar gráfico de fracción acumulada
        updateAccumulatedChart(sortedParticles);
        
        // Actualizar gráfico de fracciones de volumen
        updateVolumeChart(sortedParticles);
    }
    
    private void updateAccumulatedChart(List<Particle> particles) {
        XYSeries series = new XYSeries("Fracción Acumulada");
        
        for (Particle p : particles) {
            double sqrtD = p.getSqrtDiameter();
            double accumulated = p.getAccumulatedFractionPercent();
            series.add(sqrtD, accumulated);
        }
        
        XYSeriesCollection dataset = new XYSeriesCollection(series);
        
        JFreeChart chart = accumulatedChartPanel.getChart();
        XYPlot plot = chart.getXYPlot();
        plot.setDataset(dataset);
        
        // Configurar renderer para línea con puntos
        XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();
        renderer.setSeriesPaint(0, new Color(52, 152, 219));
        renderer.setSeriesStroke(0, new BasicStroke(3.0f));
        renderer.setSeriesShapesVisible(0, true);
        renderer.setSeriesShape(0, new java.awt.geom.Ellipse2D.Double(-5, -5, 10, 10));
        
        plot.setRenderer(renderer);
    }
    
    private void updateVolumeChart(List<Particle> particles) {
        XYSeries optimalSeries = new XYSeries("f óptimo");
        XYSeries actualSeries = new XYSeries("f actual");
        
        for (Particle p : particles) {
            double sqrtD = p.getSqrtDiameter();
            optimalSeries.add(sqrtD, p.getOptimalVolumeFractionPercent());
            actualSeries.add(sqrtD, p.getVolumeFractionPercent());
        }
        
        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(optimalSeries);
        dataset.addSeries(actualSeries);
        
        JFreeChart chart = volumeChartPanel.getChart();
        XYPlot plot = chart.getXYPlot();
        plot.setDataset(dataset);
    }
}
