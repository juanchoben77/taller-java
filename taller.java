
public class taller {
    public static void main(String[] args) {

       double d1 = 42.0;
       double d2 = 58.5;
       double d3 = 37.2;
       double t1 = 0.9;
       double t2 = 1.4;
       double t3 = 0.8;
       double l1 = 5.1;
       double l2 = 6.9;
       double l3 = 4.3;
       double preciolitro = 1.35;
       double masacargakg = 1200;
       double largo = 2.0;
       double ancho = 1.2;
       double alto = 1.1;
       double p1 = 2.5;
       double p2 = 3.0;
       double p3 = 2.0;
       double deprecporkm = 0.08;
       double volCamionM3 = 10.0;
       double fco2 = 2.68;
       double galporlitro = 0.264172;
       var vmin = 30;
       var vmax = 90;
       var va = 40;
       var vb =80;
       var ca = 0.05;
       var cb = 0.09;
       double a = -0.0008;
       double b =0.08;
       double c = 4.0;

       // 2 velocidad y rendimiento
       double v1 = d1/t1;
       double v2 = d2/t2;
       double v3 = d3/t3;

       System.out.println("v1="+v1);

       System.out.println(v2);

       System.out.println(v3);

       double vprom = (d1 * v1 + d2 * v2 + d3 * v3 )/( d1 + d2 + d3);

       System.out.println("vprom ="+ vprom);

       double kml1 = d1/l1;
       double kml2 = d2/l2;
       double kml3 = d3/l3;

       System.out.println(kml1);
       System.out.println(kml2);
       System.out.println(kml3);

       double kmltotal = (d1 + d2 + d3) / (l1 + l2 + l3);

       System.out.println(kmltotal);


       // 3 costos directos
       double costocomb = (l1 + l2 + l3)* preciolitro;
       System.out.println("costocomb = "+costocomb);

       double deprec = ( d1 + d2 + d3)* deprecporkm;
       System.out.println("deprec ="+deprec);

       double peajes =  p1 + p2 + p3;
       System.out.println("peajes ="+peajes);

       double costodirecto = costocomb + deprec + peajes;
       System.out.println("costodirecto ="+costodirecto);

       double costoporkm = costodirecto/ d1 + d2 +d3;
       System.out.println(costoporkm);


       // 4 volumen,densidad y ocupacion
       double volumenM3 =(largo * ancho * alto);
       System.out.println("volumenM3 ="+ volumenM3);

       double densidad = masacargakg / volumenM3;
       System.out.println("densidad ="+ densidad);

       double ocupacion = volumenM3/volCamionM3;
       System.out.println(ocupacion);


       //5  emiciones de co2
       double co2total = (l1 + l2 + l3 )* (fco2);
       System.out.println(co2total);

       double co2porkm = co2total / (d1 + d2 + d3);
       System.out.println("co2porkm ="+co2porkm);


       // 6  converciones y normalizacion
       double vmsprom = vprom * 1000 / 3600;
       System.out.println(vmsprom);

       double galTot = ( l1 + l2 + l3 )* galporlitro;
       System.out.println(galTot);

       double vnorm = (vprom - vmin ) / (vmax -vmin);
       System.out.println(vnorm);


       //7 promedio y dispercion
       double vmedia = (v1 + v2 + v3) / (3);
       System.out.println(vmedia);

       double elevado1 =(v1 - vmedia) * (v1 - vmedia);
       double elevado2 =(v2 - vmedia) * (v2 - vmedia);
       double elevado3 =(v3 - vmedia) * (v3 - vmedia);
       double sigma = Math.sqrt((elevado1 + elevado2 + elevado3)/3);
       System.out.println("sigma ="+ sigma);

       double vpond_t =( t1 * v1 + t2 * v2 + t3 * v3 )/(t1 + t2 + t3);
       System.out.println(vpond_t);

       // 8 interpolacion lineal

      double resultado = ca + (cb - ca) * (vprom - va)/(vb -va);
      System.out.println("c(vprom)="+ resultado);

      double cVprom = 0.0545;
      double costoMant = cVprom *(d1 + d2 + d3);
      System.out.println("costoMant ="+ costoMant);

      //9 modelo polinimico de rendimiento

        double v = vprom;
        double kmlV = a * Math.pow(v,2) + b * v + c;
        double kmlmodelo = kmlV;
        System.out.println("kmlmodelo ="+ kmlmodelo);
        double litrosmodelo = ( d1 + d2 + d3) / kmlmodelo;
        System.out.println("litrosmodelo ="+ litrosmodelo);


        // 10 indice de eficiencia

        double w1 = 0.25;
        double w2 = 0.25;
        double w3 = 0.25;
        double w4 = 0.25;
        double score = w1 * 1/costoporkm + w2 * kmltotal + w3 * 1/co2porkm + w4 * (1/1+sigma);
        System.out.println("score ="+ score);

    }


}

