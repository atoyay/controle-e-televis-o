public class TV {
    private boolean ligada;
    private boolean desligar;
    private int volume;
    private Canal canalAtiCanal;

    public TV(){
        this.ligada = false;
        this.volume =10;
        this.canalAtiCanal = null;
    }

    public void ligar(){
        this.ligada = true;
    }

    public void desligar(){
        this.ligada = false;
    }

    public boolean estaligada(){
        return ligada;
    }

    public int getVolume(){
        return volume;
    }

    public void aumentarVolume(){
        if (ligada && volume < 100){
            volume++;
        } 
    }  
    
    public void diminuirVolume(){
        if (ligada && volume > 0){
            volume--;
        } 
    }
    
    public Canal getCanal(){
        return canalAtiCanal;
    }

    public void mudarCanal(Canal canal){
        if (ligada){
            this.canalAtiCanal = canal;
        } {
            
        }
    }
    }