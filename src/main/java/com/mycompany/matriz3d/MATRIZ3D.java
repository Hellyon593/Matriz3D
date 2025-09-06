/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.matriz3d;

/**
 *
 * @author SERVER
 */
public class MATRIZ3D {

    public static void main(String[] args) {
        
        String [] ciudades ={"Quito", "Guayaquil","Cuenca"};
        String [] dias ={"Lunes", "Martes","Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
        String [] semanas= {"Semana 1", "Semana 2"};
        
        double [][][] temperaturas={
        
        // Quito (2 semanas x 7 dias)
            {
                {22.3, 25.3, 24.6, 23.2, 25.7, 23.3, 24.4},//semana 1
                {25.5, 30.4, 28.8, 27.1, 29.6, 26.6, 25.8}// semana 2
                        
            },
        // Guayaquil (2 semanas x 7 dias)
            {
                {28.3, 30.3, 29.6, 33.2, 34.7, 33.3, 30.4},//semana 1
                {28.5, 26.4, 27.8, 31.1, 30.6, 29.6, 31.8}//semana 2
                
            },              
        // Cuenca (2 semanas x 7 dias)
            {
                {25.3, 27.3, 29.6, 28.2, 30.7, 33.3, 27.4},// semana 1
                {24.5, 26.4, 22.8, 26.1, 25.6, 29.6, 31.8}// semana 2
                
            }   
        
        };
        
        System.out.println("Matriz de 3 dimenciones");
        for (int c=0; c<ciudades.length; c++){
            System.out.println("Ciudad:"+ciudades[c]);
               for (int s=0; s<semanas.length; s++){
                   System.out.println(" "+semanas[s]+":");
                   for (int d=0; d<dias.length; d++){
                   System.out.println(" "+dias[d]+":"+ temperaturas[c][s][d]);
              
                   }
                   double sumaSemana = 0;
                for (int d = 0; d < dias.length; d++) 
                    sumaSemana += temperaturas[c][s][d]; 
                
                //promedio semanal
                double promedioSemana = sumaSemana / dias.length; 
                System.out.println("  " + semanas[s] + " - Promedio: " + promedioSemana);               
               }
        }

    }
}
