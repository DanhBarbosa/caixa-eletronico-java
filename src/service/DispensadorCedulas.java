package service;

import exception.CedulasIndisponiveisException;
import model.Nota;

import java.util.EnumMap;
import java.util.Map;
import java.util.TreeMap;

public class DispensadorCedulas {

    private final Map<Nota, Integer> estoque = new EnumMap<>(Nota.class);

    public void abastecer(Nota nota, int quantidade) {
        estoque.merge(nota, quantidade, Integer::sum);
    }

    public int menorCedulaDisponivel() {
        return estoque.entrySet().stream()
                .filter(e -> e.getValue() > 0)
                .mapToInt(e -> e.getKey().getValor())
                .min()
                .orElse(Integer.MAX_VALUE);
    }

    public Map<Nota, Integer> calcularDispensa(double valor) throws CedulasIndisponiveisException {
        int valorRestante = (int) Math.round(valor);
        Map<Nota, Integer> notasParaEntregar = new TreeMap<>(
                (n1, n2) -> Integer.compare(n2.getValor(), n1.getValor()));

        Nota[] notasOrdenadas = Nota.values();

        for (Nota nota : notasOrdenadas) {
            int disponiveis = estoque.getOrDefault(nota, 0);
            int necessarias = Math.min(disponiveis, valorRestante / nota.getValor());

            if (necessarias > 0) {
                notasParaEntregar.put(nota, necessarias);
                valorRestante -= necessarias * nota.getValor();
            }
        }

        if (valorRestante != 0) {
            throw new CedulasIndisponiveisException(
                    "O caixa eletrônico não possui cédulas suficientes para entregar exatamente o valor solicitado.");
        }

        return notasParaEntregar;
    }

    public void confirmarDispensa(Map<Nota, Integer> notas) {
        notas.forEach((nota, quantidade) -> estoque.merge(nota, -quantidade, Integer::sum));
    }
}