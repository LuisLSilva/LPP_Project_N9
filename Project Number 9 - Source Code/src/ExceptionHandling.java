/*
 * Exception handling examples
 */



//Para class IndexisEven ser uma excepção é necessário que descenda da class Exception, como todas as expeções existentes na biblioteca do java.
class IndexIsEven extends Exception {
    public IndexIsEven(String message) {
        super(message);
    }
}


public class ExceptionHandling {

    // Method for examples 3, 4, 5 e 6
    static void method( int []v, int i  ) throws IndexOutOfBoundsException,
            ArithmeticException {
        try{
            if( i % 2 == 0 && i != 0 ){
                throw new IndexOutOfBoundsException( "Even index" );
            }
            if( i == 0 ){
                throw new ArithmeticException( "Index 0" );
            }

            System.out.println( "(Method) v[" + i + "] = " + v[i] );
            System.out.println( "(Method) no exception thrown");
        }
        catch( IndexOutOfBoundsException e ){
            System.out.println( "Exception catched by method(): " + e.getMessage() );
        }
    }

    public static void main(String[] args) {

        int []vector = { 1,2,3,4,5,6 };

        //Exemplo 1 - Descrição:
        /*O loop for itera sobre os valores de i de -5 a 9.
        Dentro do loop, há um bloco try-catch-finally, onde cada iteração do loop tenta acessar o elemento i de um vetor chamado vector.
        Se o valor de i for par (ou seja, i % 2 == 0), uma exceção personalizada chamada IndexIsEven é lançada. Caso contrário, tenta-se acessar o elemento i do vetor.
        Dentro do bloco try, se uma exceção ArrayIndexOutOfBoundsException for lançada, isso significa que i está fora dos limites do vetor.
        Se uma exceção IndexIsEven for lançada, significa que i é par.
        No bloco catch, as exceções são tratadas individualmente. Se ocorrer uma ArrayIndexOutOfBoundsException, é escrito uma mensagem informando o erro. Se ocorrer uma IndexIsEven, é escrito uma mensagem informando que o índice é par.
        No bloco finally, independentemente de ocorrer uma exceção ou não, é escrito uma mensagem informando o valor atual de i.
        */

        // EXAMPLE 1
        System.out.println( "\n**** EXAMPLE 1");

        for( int i=-5; i<10; i++ ){
            try{
                if( i % 2 == 0 ){
                    throw new IndexIsEven( "" + i );
                }
                System.out.println( "(Loop 1) vector[" + i + "] = " + vector[i] );
                System.out.println( "(Loop 1) No exception throwned!");
            }
            catch( ArrayIndexOutOfBoundsException e ){
                System.out.println( "(Loop 1) ArrayIndexOutOfBounds: " + e.getMessage() );
            }
            catch( IndexIsEven e ){
                System.out.println( "(Loop 1) IndexIsEven: " + e.getMessage() );
            }
            finally{
                System.out.println( "(Loop 1) Finally: i = " + i );
            }
        }

        //Exemplo 2 - Descrição:
        /*O loop for itera sobre os valores de i de 0 a 4.
        Dentro do loop, há um bloco try-catch, onde cada iteração tenta acessar o elemento i do vetor vector e realizar uma operação de divisão.
        Se i for igual a 3, uma exceção ArrayIndexOutOfBoundsException é lançada. Caso contrário, tenta-se realizar a operação de divisão vector[i] / i.
        Se ocorrer uma exceção ArrayIndexOutOfBoundsException durante a tentativa de acesso ao elemento i, é capturada no primeiro bloco catch e é impressa uma mensagem informando o erro.
        Se ocorrer uma exceção ArithmeticException durante a tentativa de divisão vector[i] / i, é capturada no segundo bloco catch e é escrita uma mensagem informando o erro.
        Se nenhuma exceção ocorrer durante a execução do bloco try, uma mensagem informando que nenhuma exceção foi lançada é escrita.
        */

        // EXAMPLE 2
        System.out.println( "\n**** EXAMPLE 2");

        for( int i=0; i<5; i++ ){
            try{
                if( i == 3 ){
                    throw new ArrayIndexOutOfBoundsException( "I do not like number 3!");
                }
                System.out.println( "(Loop 2) i = " + i + ",  = " + vector[i]/i );
                System.out.println( "(Loop 2) No exception throwned!");
            }
            catch( ArrayIndexOutOfBoundsException e ){
                System.out.println( "(Ciclo 2) ArrayIndexOutOfBoundsException: " + e.getMessage() );
            }
            catch( ArithmeticException e ){
                System.out.println( "(Loop 2) ArithmeticException: " + e.getMessage() );
            }
        }

        /*
        Em seguida, o código executa quatro exemplos (3, 4, 5 e 6) chamando o método method com diferentes valores de i e capturando as excepções lançadas.

        No exemplo 3, o método é chamado com i = -5, tenta-se imprimir o valor do vector no indice -5, e causa uma excepção, pois o indice -5 não existe,
        logo a excepção é apanhada dentro do método porque tem um catch correspondente à excepção IndexOutOfBoundsException, e é escrito uma mensagem informando o erro.

        No exemplo 4, o método é chamado com i = 0, o nosso código causa a excepção e a excepção é apanhada fora do método,como pois não tem o catch correspondente é atirada para fora do método
        com instrucção throws, e é apanhada no main(), com o seu devido catch ArithmeticException.

        No exemplo 5, o método é chamado com i = 3, no qual não existe qualquer excepção para o indice = 3.

        No exemplo 6, o método é chamado com i = 4, o nosso fluxo de código causa a excepção IndexOutOfBoundsException ou seja a excepção é apanhada dentro do método porque
        tem um catch correspondente à excepção ArrayIndexOutOfBoundsException, como o exemplo 3. A diferença é que no exemplo 3 foi antecipado a possibilidade de uma runtime excepçtion ao aceder
        a uma posição inexestente de um vector, e no exemplo 6, o programador é que forçou a excepção.

        Além disso, um bloco finally é utilizado para imprimir os elementos do vetor vector após o tratamento das excepções, independentemente de ocorrerem ou não excepções.
        */

        // EXAMPLE 3, 4, 5, 6
        System.out.println( "\n**** EXAMPLE 3");

        try{
            method( vector, -5 );
        }
        catch( ArrayIndexOutOfBoundsException e ){
            System.out.println("ArrayIndexOutOfBoundsException throwned by method() and catched in main(): "
                    + e.getMessage() );
        }
        catch( ArithmeticException e ){
            System.out.println("ArithmeticException throwned by method() and catched in main(): "
                    + e.getMessage() );
        }

        System.out.println( "\n**** EXAMPLE 4");

        try{
            method( vector, 0 );
        }
        catch( ArrayIndexOutOfBoundsException e ){
            System.out.println("ArrayIndexOutOfBoundsException throwned by method() and catched in main(): "
                    + e.getMessage() );
        }
        catch( ArithmeticException e ){
            System.out.println("ArithmeticException throwned by method() and catched in main(): "
                    + e.getMessage() );
        }

        System.out.println( "\n**** EXAMPLE 5");

        try{
            method( vector, 3 );
        }
        catch( ArrayIndexOutOfBoundsException e ){
            System.out.println("ArrayIndexOutOfBoundsException throwned by method() and catched in main(): "
                    + e.getMessage() );
        }
        catch( ArithmeticException e ){
            System.out.println("ArithmeticException throwned by method() and catched in main(): "
                    + e.getMessage() );
        }

        System.out.println( "\n**** EXAMPLE 6");

        try{
            method( vector, 4 );
        }
        catch( ArrayIndexOutOfBoundsException e ){
            System.out.println("ArrayIndexOutOfBoundsException throwned by method() and catched in main(): "
                    + e.getMessage() );
        }
        catch( ArithmeticException e ){
            System.out.println("ArithmeticException throwned by method() and catched in main(): "
                    + e.getMessage() );
        }
        finally{
            System.out.println( "\nFinally:");
            for( int x : vector )
                System.out.println( x );
        }
    }
}

