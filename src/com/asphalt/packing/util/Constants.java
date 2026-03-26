package com.asphalt.packing.util;

/**
 * Constantes utilizadas en los cálculos de empaquetamiento
 * Basado en Sudduth (2025)
 */
public class Constants {
    
    // Constantes de empaquetamiento (Loose y Dense Random Packing)
    public static final double PHI_M_LOOSE = 0.589;  // Loose random packing
    public static final double PHI_M_DENSE = 0.639;  // Dense random packing
    
    // Constante de distribución de partículas (Ecuación 5)
    public static final double ALPHA = 0.268;
    
    // Ratios Z recomendados
    public static final double Z_RECOMMENDED = 2.0;    // Furnas
    public static final double Z_SQRT2 = 1.41421356;   // √2
    public static final double Z_MCGEARY_MIN = 5.92;   // Teórico mínimo
    public static final double Z_MCGEARY_OPT = 7.0;    // McGeary experimental
    public static final double Z_MCGEARY_MAX = 7.67;   // Teórico máximo
    
    // Exponentes para Fuller-Thompson
    public static final double N_FULLER = 0.45;
    public static final double N_KAEUFFER = 0.5;
    
    // Límites de diámetros comunes (mm)
    public static final double D_MIN_DEFAULT = 0.075;   // Tamiz 200
    public static final double D_MAX_DEFAULT = 25.0;    // 1 pulgada
    
    // Precisión de cálculos
    public static final int DECIMAL_PLACES = 4;
    
    private Constants() {
        // Prevenir instanciación
    }
}
