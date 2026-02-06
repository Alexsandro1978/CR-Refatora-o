
import com.mycompany.crrefatoracao.DTO.requisicao.cadastroDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


public class CadastroTeste {
    
    @Test
    @DisplayName("Deve garantir que os dados de cadastro e sócios foram atribuídos corretamente")
    void deveValidarAtribuicaoDosDados() {

        cadastroDTO dto = new cadastroDTO();
        String cnpjValido = "29432654000100";
        String cpfSocio = "47535804000";

        dto.setNomeEmpresa("Empresa Teste");
        dto.setCnpj(cnpjValido);
        dto.setSocio1("Ana Silva");
        dto.setCnpj1(cpfSocio);

        assertThat(dto.getNomeEmpresa()).isEqualTo("Empresa Teste");
        assertThat(dto.getCnpj()).isEqualTo(cnpjValido);
        assertThat(dto.getCnpj1()).hasSize(11);
        assertThat(dto.getCnpj()).hasSize(14); 
    }
    
    @Test
    @DisplayName("Deve falhar se o CNPJ tiver tamanho errado")
    void deveValidarTamanhoDoCnpj() {
        cadastroDTO dto = new cadastroDTO();
        dto.setCnpj("123");
        assertThat(dto.getCnpj()).hasSize(14);
    }

    @Test
    @DisplayName("Deve passar se o CNPJ tiver tamanho correto")
    void deveValidarTamanhoDoCnpjCorreto() {
        cadastroDTO dto = new cadastroDTO();
        dto.setCnpj("12345678910121");
        assertThat(dto.getCnpj()).hasSize(14);
    }

    @Test
    @DisplayName("Deve retornar nulo para campos não inicializados")
    void deveTestarCamposNulos() {
        cadastroDTO dto = new cadastroDTO();
        assertThat(dto.getEmail()).isNull();
    }

    
}
