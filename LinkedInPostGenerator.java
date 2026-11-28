import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class LinkedInPostGenerator {

    public record Pilar(int numero, String titulo, String conceito, String pratica) {}

    public static void main(String[] args) throws Exception {
        List<Pilar> pilares = List.of(
            new Pilar(1, "Qualidade e Viés de Dados",
                "Modelos aprendem padrões estatísticos; bases enviesadas geram erros.",
                "Em rotinas fiscais e tributárias, a curadoria de dados não é opcional."),
            new Pilar(2, "Alucinações e Privacidade",
                "LLMs podem gerar desinformação com alta confiança e expor dados sensíveis.",
                "Governança, arquitetura segura e validação de saída são indispensáveis."),
            new Pilar(3, "Custo Computacional e Energia",
                "Treinar modelos massivos exige infraestrutura pesada (GPUs/TPUs) e alto consumo energético.",
                "Nem todo problema corporativo exige o maior modelo do mercado."),
            new Pilar(4, "Eficiência e Arquitetura",
                "Uso de modelos compactos e otimizados (quantização e destilação) com menor custo.",
                "Integração de IA leve a backends robustos em Java e Spring Boot.")
        );

        StringBuilder sb = new StringBuilder(
            "Utilizar Inteligência Artificial nas áreas Contábil, Fiscal e de Desenvolvimento exige mais do que escrever bons prompts - exige entender riscos, governança e limites técnicos.\n\n" +
            "Nos meus estudos sobre Grandes Modelos de Linguagem (LLMs), consolidei 4 pilares fundamentais:\n\n"
        );

        for (Pilar p : pilares) {
            sb.append(p.numero()).append(". ").append(p.titulo()).append(": ")
              .append(p.conceito()).append(" ").append(p.pratica()).append("\n");
        }

        sb.append("\nDominar a tecnologia significa extrair produtividade com segurança da informação e viabilidade técnica.\n\n")
          .append("Na sua área de atuação, qual desses desafios mais preocupa hoje?\n\n")
          .append("#InteligenciaArtificial #LLM #Java #SpringBoot #ContabilidadeDigital #GestaoFiscal #GovernancaDeDados\n");

        Files.writeString(Path.of("post_linkedin.txt"), sb.toString(), StandardCharsets.UTF_8);
        System.out.println(sb);
        System.out.println("--- ARQUIVO post_linkedin.txt GERADO COM SUCESSO! ---");
    }
}