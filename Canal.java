public class Canal {
private int numero;
private String NOME;


public Canal(int numero, String nome){
 this.numero = numero;
 this.NOME = nome;
}


public int getNumero(){
return numero;
}


public String getNome(){
  return NOME;
}

//@Override
public String toString(){
 return numero + " - " + NOME;
}
}