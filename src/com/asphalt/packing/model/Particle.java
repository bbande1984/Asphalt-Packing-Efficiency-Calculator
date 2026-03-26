package com.asphalt.packing.model;

/**
 * Representa una partícula o fracción de tamiz en la distribución granulométrica
 */
public class Particle implements Comparable<Particle> {
    
    private int id;
    private double diameter;              // Di (mm)
    private double mass;                  // Masa (g)
    private double volumeFraction;        // fi calculado actual
    private double optimalVolumeFraction; // fi óptimo (Ecuación 9)
    private double accumulatedFraction;   // Fracción acumulada
    
    public Particle(int id, double diameter, double mass) {
        this.id = id;
        this.diameter = diameter;
        this.mass = mass;
        this.volumeFraction = 0.0;
        this.optimalVolumeFraction = 0.0;
        this.accumulatedFraction = 0.0;
    }
    
    // Getters y Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public double getDiameter() {
        return diameter;
    }
    
    public void setDiameter(double diameter) {
        this.diameter = diameter;
    }
    
    public double getMass() {
        return mass;
    }
    
    public void setMass(double mass) {
        this.mass = mass;
    }
    
    public double getVolumeFraction() {
        return volumeFraction;
    }
    
    public void setVolumeFraction(double volumeFraction) {
        this.volumeFraction = volumeFraction;
    }
    
    public double getOptimalVolumeFraction() {
        return optimalVolumeFraction;
    }
    
    public void setOptimalVolumeFraction(double optimalVolumeFraction) {
        this.optimalVolumeFraction = optimalVolumeFraction;
    }
    
    public double getAccumulatedFraction() {
        return accumulatedFraction;
    }
    
    public void setAccumulatedFraction(double accumulatedFraction) {
        this.accumulatedFraction = accumulatedFraction;
    }
    
    public double getSqrtDiameter() {
        return Math.sqrt(diameter);
    }
    
    public double getVolumeFractionPercent() {
        return volumeFraction * 100.0;
    }
    
    public double getOptimalVolumeFractionPercent() {
        return optimalVolumeFraction * 100.0;
    }
    
    public double getAccumulatedFractionPercent() {
        return accumulatedFraction * 100.0;
    }
    
    @Override
    public int compareTo(Particle other) {
        // Ordenar de mayor a menor diámetro
        return Double.compare(other.diameter, this.diameter);
    }
    
    @Override
    public String toString() {
        return String.format("Particle[id=%d, D=%.3f mm, mass=%.1f g]", 
                           id, diameter, mass);
    }
}

