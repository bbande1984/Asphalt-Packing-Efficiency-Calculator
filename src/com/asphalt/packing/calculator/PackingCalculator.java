package com.asphalt.packing.calculator;

import com.asphalt.packing.model.Particle;
import com.asphalt.packing.model.CalculationResults;
import com.asphalt.packing.util.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Motor de cálculos - Implementa TODAS las ecuaciones de Sudduth (2025)
 */
public class PackingCalculator {
    
    /**
     * Calcula todos los resultados para una distribución de partículas
     */
    public static CalculationResults calculateAll(List<Particle> particles, double phiM) {
        if (particles == null || particles.isEmpty()) {
            return null;
        }
        
        CalculationResults results = new CalculationResults();
        results.setPhiM(phiM);
        
        // Ordenar partículas por diámetro (mayor a menor)
        List<Particle> sortedParticles = new ArrayList<>(particles);
        Collections.sort(sortedParticles);
        
        // Calcular masa total
        double totalMass = 0.0;
        for (Particle p : sortedParticles) {
            totalMass += p.getMass();
        }
        
        // Calcular fracciones volumétricas actuales
        for (Particle p : sortedParticles) {
            p.setVolumeFraction(p.getMass() / totalMass);
        }
        
        // Calcular D1 y D5
        double D1 = calculateD1(sortedParticles);
        double D5 = calculateD5(sortedParticles);
        
        results.setD1(D1);
        results.setD5(D5);
        results.setD5_D1_ratio(D5 / D1);
        
        // Calcular Dmax, Dmin, R
        double Dmax = sortedParticles.get(0).getDiameter();
        double Dmin = sortedParticles.get(sortedParticles.size() - 1).getDiameter();
        double R = Dmax / Dmin;
        
        results.setDmax(Dmax);
        results.setDmin(Dmin);
        results.setR(R);
        
        // Ecuación 18: Eficiencia de empaquetamiento
        double efficiency = calculatePackingEfficiency(D5, D1, R);
        results.setPackingEfficiency(efficiency);
        
        // Ecuación 13: φnult
        int n = sortedParticles.size();
        double phiNult = calculateUltimatePacking(n, phiM);
        results.setPhiNult(phiNult);
        
        // Ecuación 5: φn
        double phiN = calculateMaximumPacking(phiNult, phiM, D5, D1);
        results.setPhiN(phiN);
        
        // Ecuación 9: Distribución óptima
        calculateOptimalDistribution(sortedParticles);
        
        // Calcular fracciones acumuladas
        calculateAccumulatedFractions(sortedParticles);
        
        results.setParticles(sortedParticles);
        
        return results;
    }
    
    /**
     * Ecuación 7: D1 = Σ(fi·Di)
     */
    public static double calculateD1(List<Particle> particles) {
        double sum = 0.0;
        for (Particle p : particles) {
            sum += p.getVolumeFraction() * p.getDiameter();
        }
        return sum;
    }
    
    /**
     * Ecuación 6: D5 = Σ(fi·Di^5) / Σ(fi·Di^4)
     */
    public static double calculateD5(List<Particle> particles) {
        double numerator = 0.0;
        double denominator = 0.0;
        
        for (Particle p : particles) {
            double d = p.getDiameter();
            double f = p.getVolumeFraction();
            numerator += f * Math.pow(d, 5);
            denominator += f * Math.pow(d, 4);
        }
        
        return denominator != 0 ? numerator / denominator : 0;
    }
    
    /**
     * Ecuación 18: Eficiencia = 100 × [(D5/D1 - 1) / R]
     */
    public static double calculatePackingEfficiency(double D5, double D1, double R) {
        if (D1 == 0 || R == 0) return 0;
        return 100.0 * ((D5 / D1 - 1.0) / R);
    }
    
    /**
     * Ecuación 13: φnult = 1 - (1 - φm)^n
     */
    public static double calculateUltimatePacking(int n, double phiM) {
        return 1.0 - Math.pow(1.0 - phiM, n);
    }
    
    /**
     * Ecuación 5: φn = φnult - (φnult - φm) × α × e^(1-(D5/D1))
     */
    public static double calculateMaximumPacking(double phiNult, double phiM, 
                                                 double D5, double D1) {
        if (D1 == 0) return phiM;
        
        double ratio = 1.0 - (D5 / D1);
        double term = (phiNult - phiM) * Constants.ALPHA * Math.exp(ratio);
        return phiNult - term;
    }
    
    /**
     * Ecuación 9: fi_max = √Di / Σ(√Di)
     */
    public static void calculateOptimalDistribution(List<Particle> particles) {
        double sumSqrtD = 0.0;
        for (Particle p : particles) {
            sumSqrtD += Math.sqrt(p.getDiameter());
        }
        
        for (Particle p : particles) {
            double optimalF = Math.sqrt(p.getDiameter()) / sumSqrtD;
            p.setOptimalVolumeFraction(optimalF);
        }
    }
    
    /**
     * Calcular fracciones acumuladas
     */
    public static void calculateAccumulatedFractions(List<Particle> particles) {
        double accumulated = 0.0;
        for (Particle p : particles) {
            accumulated += p.getOptimalVolumeFraction();
            p.setAccumulatedFraction(accumulated);
        }
    }
    
    /**
     * Generar gradación con Z constante
     */
    public static List<Particle> generateConstantZGradation(double Dmin, double Dmax, 
                                                            double Z, double phiM) {
        List<Particle> particles = new ArrayList<>();
        int id = 1;
        double currentD = Dmin;
        
        while (currentD <= Dmax) {
            particles.add(new Particle(id++, currentD, 100.0));
            currentD *= Z;
        }
        
        calculateOptimalDistribution(particles);
        
        double totalMass = 10000.0;
        for (Particle p : particles) {
            p.setMass(p.getOptimalVolumeFraction() * totalMass);
            p.setVolumeFraction(p.getOptimalVolumeFraction());
        }
        
        return particles;
    }
    
    /**
     * Ecuación D-10: Z óptimo = (1/(1-φm))^2
     */
    public static double calculateOptimalZ(double phiM) {
        return Math.pow(1.0 / (1.0 - phiM), 2.0);
    }
}
