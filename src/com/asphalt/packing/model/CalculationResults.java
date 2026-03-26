package com.asphalt.packing.model;

import java.util.List;

/**
 * Almacena todos los resultados de los cálculos de empaquetamiento
 */
public class CalculationResults {
    
    private List<Particle> particles;
    
    // Promedios de diámetro
    private double D1;  // Número promedio (Ecuación 7)
    private double D5;  // Momento 5 (Ecuación 6)
    
    // Relaciones
    private double D5_D1_ratio;
    private double R;   // Dmax/Dmin
    private double Dmax;
    private double Dmin;
    
    // Eficiencia
    private double packingEfficiency;  // Ecuación 18
    
    // Fracciones de empaquetamiento
    private double phiN;     // Fracción máxima (Ecuación 5)
    private double phiNult;  // Fracción ultimate (Ecuación 13)
    private double phiM;     // Fracción monodispersa
    
    // Número de partículas
    private int numberOfParticles;
    
    // Constructor vacío
    public CalculationResults() {
    }
    
    // Getters y Setters
    public List<Particle> getParticles() {
        return particles;
    }
    
    public void setParticles(List<Particle> particles) {
        this.particles = particles;
        this.numberOfParticles = particles != null ? particles.size() : 0;
    }
    
    public double getD1() {
        return D1;
    }
    
    public void setD1(double D1) {
        this.D1 = D1;
    }
    
    public double getD5() {
        return D5;
    }
    
    public void setD5(double D5) {
        this.D5 = D5;
    }
    
    public double getD5_D1_ratio() {
        return D5_D1_ratio;
    }
    
    public void setD5_D1_ratio(double D5_D1_ratio) {
        this.D5_D1_ratio = D5_D1_ratio;
    }
    
    public double getR() {
        return R;
    }
    
    public void setR(double R) {
        this.R = R;
    }
    
    public double getDmax() {
        return Dmax;
    }
    
    public void setDmax(double Dmax) {
        this.Dmax = Dmax;
    }
    
    public double getDmin() {
        return Dmin;
    }
    
    public void setDmin(double Dmin) {
        this.Dmin = Dmin;
    }
    
    public double getPackingEfficiency() {
        return packingEfficiency;
    }
    
    public void setPackingEfficiency(double packingEfficiency) {
        this.packingEfficiency = packingEfficiency;
    }
    
    public double getPhiN() {
        return phiN;
    }
    
    public void setPhiN(double phiN) {
        this.phiN = phiN;
    }
    
    public double getPhiNult() {
        return phiNult;
    }
    
    public void setPhiNult(double phiNult) {
        this.phiNult = phiNult;
    }
    
    public double getPhiM() {
        return phiM;
    }
    
    public void setPhiM(double phiM) {
        this.phiM = phiM;
    }
    
    public int getNumberOfParticles() {
        return numberOfParticles;
    }
    
    public void setNumberOfParticles(int numberOfParticles) {
        this.numberOfParticles = numberOfParticles;
    }
    
    @Override
    public String toString() {
        return String.format(
            "Results[Efficiency=%.2f%%, D5/D1=%.3f, φn=%.4f, n=%d particles]",
            packingEfficiency, D5_D1_ratio, phiN, numberOfParticles
        );
    }
}
