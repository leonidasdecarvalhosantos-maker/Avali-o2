

void main() {
    int quantidade = 0;
        double soma = 0;
            double temperatura = Double.parseDouble(IO.readln("Digite uma temperatura ou 999 para encerrar: "));
                double tempmedia = 0;

                    while (temperatura != 999) {

                            soma = temperatura + soma;
                                    quantidade = quantidade + 1;

                                            IO.println("A temperatura atual é: " + temperatura +
                                                    " °C, a soma das temperaturas é igual a " + soma +
                                                            " e houve " + quantidade + " leituras.");

                                                                    temperatura = Double.parseDouble(IO.readln("Digite a temperatura atual ou 999 para encerrar: "));
                                                                        }

                                                                            if (quantidade > 0) {

                                                                                    tempmedia = soma / quantidade;

                                                                                            IO.println("A temperatura média é: " + tempmedia + " °C");

                                                                                                    if (tempmedia < 18)
                                                                                                                IO.println("Temperatura Baixa: Ligar Aquecimento");

                                                                                                                        else if (tempmedia <= 28)
                                                                                                                                    IO.println("Temperatura Ideal");

                                                                                                                                            else
                                                                                                                                                        IO.println("Temperatura Alta: Ligar Ventilação");

                                                                                                                                                            } else {
                                                                                                                                                                    IO.println("Nenhuma leitura foi registrada!");
                                                                                                                                                                        }
                                                                                                                                                                        }
                                                                                                                                                                        