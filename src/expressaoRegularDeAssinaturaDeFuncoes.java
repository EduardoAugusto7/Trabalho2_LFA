public class expressaoRegularDeAssinaturaDeFuncoes {
    public String Letra = "[A-Za-z]";
    public String Letras = Letra + "*";
    public String Espaco = "\\s";
    public String Espacos = Espaco + "*";
    public String Numero = "[0-9]";
    public String Numeros = Numero + "*";

    //1-Assinatura de funcao
    public String Tipo = "(int|double|string|char|boolean|float)";
    public String NomeVariavel = Letra + "(" + Letras + "|" + Numeros + ")*";
    public String Parametro = Tipo + Espacos + NomeVariavel;
    public String Parametros = Parametro + "(," + Espacos + Parametro + ")*";
    public String NomeFuncao = Letra + "(" + Letras + "|" + Numeros + ")*";
    public String AssinaturaFuncao = NomeFuncao + "\\(" + Parametros + "\\)";

    //2- Parametros de funcao
    public String ParametrosFuncao = Parametro + "(," + Espacos + Parametro + ")*";

    //3- Condicional
    public String Operadores = "(==|!=|<=|>=|<|>)";
    public String Manipuladores =  "(\\+|\\-|\\*|/)";
    public String Expressao = NomeVariavel +  "(" + Espacos + Manipuladores + Espacos + NomeVariavel + ")*";
    public String Condicao = Expressao + Espacos + Operadores + Espacos + Expressao;
    public String If = "if\\(" + Condicao + "\\)";

    //4- Expressao Matematica
    public String Vetor = NomeVariavel + "\\[" + Numeros + "\\]";
    public String Atributo = "(" + NomeVariavel + "|" + Vetor + ")\\." + NomeVariavel;
    public String ChamadaFuncao = NomeFuncao + "\\((" + NomeVariavel + "|" + Numeros + ")(," + Espacos + "(" + NomeVariavel + "|" + Numeros + "))*\\)";
    public String NumeroNegativos = "\\-?" + Numeros;
    public String Valor = "(" + NumeroNegativos + "|" + NomeVariavel + "|" + Vetor + "|" + Atributo + "|" + ChamadaFuncao + ")";
    public String ExpressaoMatematica = Valor + "(" + Espacos + Manipuladores + Espacos + Valor + ")*";

    //5- Expressao Email
    public String TiposDeEmail = "(gmail\\.com|hotmail\\.com|icloud\\.com)";
    public String Email = Letra + "(" + Letras + "|" + Numeros + "|" + Letras + Numeros + "|" + Numeros + Letras + ")" + "@" + TiposDeEmail;

    //6- Expressao palavra que comeca e termina com A
    public String comecaETerminaComA = "a" + Letras + "a";

    public void confere(String expressaoRegulares, String sentenca) {
        if (sentenca.matches(expressaoRegulares)) {
            System.out.println("Sentença aceita");
        } else {
            System.out.println("Sentença rejeitada");
        }
    }

}
