import java.io.FileWriter;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random numeroAleatorio = new Random();

        int quantidade = 0;
        int minimo = 0;
        int maximo = 0;

        while (true) {
            System.out.print("Quantos números você quer gerar? ");
            quantidade = sc.nextInt();
            if (quantidade <= 0) {
                System.out.println("A quantidade deve ser maior que zero. Tente novamente.");
            } else {
                break;
            }
        }

        while (true) {
            System.out.print("Digite o valor mínimo: ");
            minimo = sc.nextInt();
            System.out.print("Digite o valor máximo: ");
            maximo = sc.nextInt();

            if (maximo < minimo) {
                System.out.println("O valor máximo deve ser maior ou igual ao mínimo. Tente novamente.");
            } else {
                break;
            }
        }

        String caminho = "grafico.html";
        String html = "<html>\n<head>\n"
                + "<script type=\"text/javascript\" src=\"https://www.gstatic.com/charts/loader.js\"></script>\n"
                + "<script type=\"text/javascript\">\n"
                + "  google.charts.load('current', {'packages':['corechart']});\n"
                + "  google.charts.setOnLoadCallback(drawChart);\n\n"
                + "  function drawChart() {\n"
                + "    var data = google.visualization.arrayToDataTable([\n"
                + "      ['X', 'Valor'],\n";

        for (int i = 1; i <= quantidade; i++) {
            int numero = numeroAleatorio.nextInt(maximo - minimo + 1) + minimo;
            html += "[" + i + ", " + numero + "]";
            if (i < quantidade) {
                html += ",";
            }
            html += "\n";
        }
        html += "    ]);\n\n"
                + "    var options = {\n"
                + "      title: 'Gráfico de Números Aleatórios',\n"
                + "      curveType: 'function',\n"
                + "      legend: { position: 'bottom' }\n"
                + "    };\n\n"
                + "    var chart = new google.visualization.LineChart(document.getElementById('curve_chart'));\n"
                + "    chart.draw(data, options);\n"
                + "  }\n"
                + "</script>\n"
                + "</head>\n"
                + "<body>\n"
                + "  <div id=\"curve_chart\" style=\"width: 900px; height: 500px\"></div>\n"
                + "</body>\n</html>";

        try {
            FileWriter writer = new FileWriter(caminho);
            writer.write(html);
            writer.close();
            System.out.println("Arquivo criado com sucesso! Verifique o arquivo " + caminho);
        } catch (Exception e) {
            System.out.println("Erro ao criar o arquivo! " + e.getMessage());
        }
    }
}
