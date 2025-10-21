/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fuentesflores20251020;

/**
 *
 * @author UFG
 */
public class Pila {
    
    private int[] elementos;
    private int cima;
    private int capacidad;
    
    //
    //
    //
    //DENTRO DE ESTE CONSTRUCTOR.
    public Pila(int tamano){
        
        this.capacidad = tamano;
        this.elementos = new int [this.capacidad];
        this.cima = -1;
        
    }
    
    //
    //0 VALORES APILADOS
    public boolean estaVacia(){
        
        if(this.cima == -1){
            //EL VALOR DE LA CIMA ES -1 POR LO TANTO, LA PILA ESTA VACIA
            return true;
        }else{
            //
            //LA PILA SI TIENE AL MENOS UN VALOR O UN ELEMENTO.
            return false;
        }
        
    }
    
    //
    //
    public boolean estaLlena(){
        
        if(this.cima == (this.capacidad - 1) ){
            //
            return true;
        }else{
            //
            return false;
        }
        
    }
    
    
    //
    //
    public int tamano(){
        return this.cima + 1;       
    }
    
    
    //
    //
    //
    public void push(int elemento){
        
        //
        if(estaLlena()){
            System.out.println("la pila esta llena, no puede agregar valor: "+elemento);
            //return;
        }else{
            this.cima++; //
            this.elementos[this.cima] = elemento;
            System.out.println("El valor: "+elemento+" fue agregado a la pila");
        }
        
    }
    
    
    //
    public int pop(){
        
        //
        if (estaVacia()){
            //
            System.out.println("La pila esta vacia, no puede hacer la extraccion de elementos");
            //
            return -1;
        }else{
            //
            //
            int elementoExtraido = this.elementos[this.cima]; //
            this.cima--; //
            return elementoExtraido;
        }
               
    }
    
    
    //
    //
    public int peek(){
        
        //SE VERIFICA SI ESTÁ VACÍA
        if(estaVacia()){
            //SI ESTÁ VACÍA, POR LO TANTO, SE MUESTRA MENSAJE AL USUARIO
            System.out.println("La pila esta vacia");
            //NO SE REALIZA NINGUNA ACCIÓN
            return -1;
        }else{
            //SE DEVUELVE AL USUARIO EL ÚLTIMO ELEMENTO QUE FUE INSERTADO
            //Y QUE ES EL PRÓXIMO ELEMENTO A SER EXTRAÍDO.
            return this.elementos[this.cima];
        }        
    }
    
    
    //MÉTODO PARA IMPRIMIR LOS VALORES QUE POSEE UNA PILA, ES DECIR,
    //IMPRIMIR TODOS LOS VALORES DEL ARREGLO, DESDE EL ÚLTIMO QUE FUE
    //AGREGADO, HASTA EL PRIMERO (EN ESE ORDEN)
    public void mostrar(){
        
        //SE VERIFICA QUE LA PILA NO ESTÉ VACÍA
        if(estaVacia()){
            //SI ESTÁ VACÍA, POR LO TANTO NO SE REALIZA NADA
            System.out.println("La pila esta vacia");           
        }else{
            //SE IMPRIME LA SALIDA AL USUARIO
            System.out.print("Contenido de la pila (desde la cima, hasta la base de la pila)");
            //SE INICIA UNA ESTRUCTURA CON CORCHETE "["
            System.out.print("[");
            //SE DEBE RECORRER EL ARREGLO DE LA PILA PARA PODER IMPRIMIR CADA VALOR
            //EN LA ESTRUCTURA ITERATIVA DE INICIA DESDE EL VALOR DE LA CIMA, ES DECIR
            //DESDE LA ÚLTIMA POSICIÓN AGREGADA AL ARREGLO, MIENTRAS EL VALOR DE "i" SEA
            //MAYOR QUE CERO (ES DECIR QUE AÚN NO HA LLEGADO A LA BASE DE LA PILA), EL VALOR
            //DE "i" ESTARÁ EN DECREMENTO HASTA LLEGAR A CERO
            for(int i = this.cima; i >=0; i--){
                //SE IMPRIME CADA VALOR EN SU POSICIÓN CORRESPONDIENTE DE MANERA CONTINUA (SIN SALTOS DE LINEA)
                System.out.print(this.elementos[i]);
                //SE VERIFICA SI EL VALOR DE "i" ES MAYOR QUE CERO PARA PODER IMPRIMIR UN CARACTER
                if(i > 0){
                    //"i" NO HA LLEGADO A CERO, POR LO TANTO, SE PUEDE IMPRIMIR UNA COMA
                    System.out.print(","); //SE IMPRIME UNA COMA
                }
            }
            //SE CIERRA LA ESTRUCTURA DE CORCHETE PARA LA SALIDA DEL USUARIO FINAL
            System.out.print("]");
        }
        
    }
    
}