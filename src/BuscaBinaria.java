public class BuscaBinaria {
    public static int buscaBinaria(Integer[] vetor, Integer valorBusca){
        int ini = 0;
        int fim = vetor.length;
        while(fim >= ini){
            int meio = (ini + fim) / 2;
            if(valorBusca == vetor[meio]){
                return meio;
            }else if(valorBusca > vetor[meio]){
                ini = meio++;
            }else{
                ini = meio--;
            }
        }
        return -1;
    }
    //public static int buscaBinariaS(){

    //}

    public static void main(String[] args){
        Integer [] nums = {0,1,2,3,4,5,6,7,8,9,10};
        String[] nomes = {"ADAMASTOR", "ALEXANDRE","ANA","CARLOS","DANIEL","MARIA"};

        System.out.println("Posição do 77 " + buscaBinaria(nums,77));
        System.out.println("Posição do 57 " + buscaBinaria(nums,57));
        //System.out.println("Posição de ALEXANDRE " + buscaBinariaS(nomes,"ALEXANDRE"));
        //System.out.println("Posição do João "+ buscaBinariaS(nomes,"JOAO"));
    }
}