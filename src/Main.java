//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    expressaoRegularDeAssinaturaDeFuncoes ER = new expressaoRegularDeAssinaturaDeFuncoes();
    //1- Assinatura de funcao
    ER.confere(ER.AssinaturaFuncao,"calcularMedia(int a, int b)");
    //2- Parametros de funcao
    ER.confere(ER.ParametrosFuncao,"int a, int b");
    //3- Condicional
    ER.confere(ER.If,"if(a > b)");
    //4- Expressao Matematica
    ER.confere(ER.ExpressaoMatematica,"-4 + beta * media[1].x * soma(a,b)/4 * vetor[5].idade");
    //5 -Expressao Email
    ER.confere(ER.Email,"eduardo@icloud.com");
    //6- Expressao palavras que comecar e terminam com a.
    ER.confere(ER.comecaETerminaComA, "annveuna");
}
