package com.example.rota_drive.data

/**
 * Níveis de Risco para Subidas
 */
enum class NivelRisco {
    SEVERO,    // 🔴 Vermelho - Subidas Acentuadas
    MODERADO,  // 🟡 Amarelo - Subidas Moderadas
    LEVE       // 🟢 Verde - Área Plana/Tranquila
}

/**
 * Classe de dados para Bairro
 */
data class BairroRisco(
    val nome: String,
    val nivelRisco: NivelRisco,
    val observacao: String? = null
)

/**
 * Classe de dados para Cidade
 */
data class CidadeRisco(
    val nome: String,
    val estado: String = "RS",
    val bairros: List<BairroRisco>
)

/**
 * MAPEAMENTO COMPLETO - Região Metropolitana de Porto Alegre
 * Baseado em pesquisas realizadas sobre topografia e morros
 */
object RiscoData {

    val cidades: List<CidadeRisco> = listOf(
        // ... (Sua lista completa de cidades e bairros aqui)
        CidadeRisco(
            nome = "Porto Alegre",
            estado = "RS",
            bairros = listOf(
                BairroRisco("Agronomia", NivelRisco.SEVERO, "Terreno íngreme com histórico de escorregamentos"),
                BairroRisco("São José", NivelRisco.SEVERO, "Inclui Morro da Cruz"),
                BairroRisco("Morro Santa Teresa", NivelRisco.SEVERO, "148m de altitude"),
                BairroRisco("Morro Santana", NivelRisco.SEVERO, "311m - ponto mais alto de Porto Alegre"),
                BairroRisco("Aberta dos Morros", NivelRisco.SEVERO, "Morro da Tapera 250m"),
                BairroRisco("Petrópolis", NivelRisco.SEVERO, "Rua 24 de Outubro - antiga Caminho dos Moinhos"),
                BairroRisco("Moinhos de Vento", NivelRisco.SEVERO, "Rua Felipe Camarão e Mostardeiro"),
                BairroRisco("Bela Vista", NivelRisco.SEVERO, "Região de morros"),
                BairroRisco("Mont'Serrat", NivelRisco.SEVERO, "Área elevada"),
                BairroRisco("Três Figueiras", NivelRisco.SEVERO, "Áreas de morros"),
                BairroRisco("Partenon", NivelRisco.SEVERO, "Faz divisa com Agronomia"),
                BairroRisco("Jardim Carvalho", NivelRisco.SEVERO, "Limítrofe com Agronomia"),
                BairroRisco("Vila João Pessoa", NivelRisco.SEVERO, "Região de São José"),
                BairroRisco("Lomba do Pinheiro", NivelRisco.SEVERO, "Região com morros"),
                BairroRisco("Tristeza", NivelRisco.MODERADO, "Próximo ao Morro do Osso 143m"),
                BairroRisco("Ipanema", NivelRisco.MODERADO, "Próximo ao Morro do Osso"),
                BairroRisco("Camaquã", NivelRisco.MODERADO, "Próximo ao Morro do Osso"),
                BairroRisco("Cavalhada", NivelRisco.MODERADO, "Próximo ao Morro do Osso"),
                BairroRisco("Rio Branco", NivelRisco.MODERADO, "Algumas ruas com declividade"),
                BairroRisco("Auxiliadora", NivelRisco.MODERADO, "Próximo à Rua 24 de Outubro"),
                BairroRisco("Belém Novo", NivelRisco.MODERADO, "Área sul com morros"),
                BairroRisco("Belém Velho", NivelRisco.MODERADO, "Área sul com morros"),
                BairroRisco("Santo Antonio", NivelRisco.MODERADO, "Região elevada"),
                BairroRisco("Aparício Borges", NivelRisco.MODERADO, "Mesma região de São José")
            )
        ),
        CidadeRisco(
            nome = "Sapucaia do Sul",
            estado = "RS",
            bairros = listOf(
                BairroRisco("Vila Vargas", NivelRisco.SEVERO, "Bairro mais populoso - 40 mil hab. - Ex: Rua Minas Gerais"),
                BairroRisco("Vargas", NivelRisco.SEVERO, "Mesmo que Vila Vargas"),
                BairroRisco("Lomba da Palmeira", NivelRisco.SEVERO, "Terrenos em aclive com vista - 69 logradouros"),
                BairroRisco("Costa do Morro", NivelRisco.SEVERO, "Nome indica proximidade com morros"),
                BairroRisco("Horto Florestal", NivelRisco.SEVERO, "Área próxima aos morros"),
                BairroRisco("Ipiranga", NivelRisco.SEVERO, "Maior bairro 40% da cidade - parte tem morros"),
                BairroRisco("Paraíso", NivelRisco.SEVERO, "Limítrofe às áreas de morro"),
                BairroRisco("Morro Sapucaia", NivelRisco.SEVERO, "295m de altitude"),
                BairroRisco("Morro das Cabras", NivelRisco.SEVERO, "Região de morro"),
                BairroRisco("Morro do Paula", NivelRisco.SEVERO, "Região de morro")
            )
        ),
        CidadeRisco(
            nome = "Sapiranga",
            estado = "RS",
            bairros = listOf(
                BairroRisco("Morro Ferrabraz", NivelRisco.SEVERO, "779m de altitude - estrada íngreme com curvas fechadas"),
                BairroRisco("Região Norte", NivelRisco.SEVERO, "Próximo ao Morro Ferrabraz"),
                BairroRisco("Área do Morro", NivelRisco.SEVERO, "Entorno do Morro Ferrabraz")
            )
        ),
        CidadeRisco(
            nome = "Novo Hamburgo",
            estado = "RS",
            bairros = listOf(
                BairroRisco("Lomba Grande", NivelRisco.SEVERO, "Zona rural - início da Serra do Mar - 118 ruas - cheio de aclives e declives"),
                BairroRisco("Morro dos Bois", NivelRisco.SEVERO, "Localidade em Lomba Grande"),
                BairroRisco("Morro Taimbé", NivelRisco.SEVERO, "Localidade em Lomba Grande"),
                BairroRisco("Serra Morretes", NivelRisco.SEVERO, "Localidade em Lomba Grande"),
                BairroRisco("Morro São Borja", NivelRisco.SEVERO, "Localidade em Lomba Grande"),
                BairroRisco("Morro Santa Tecla", NivelRisco.SEVERO, "Localidade em Lomba Grande"),
                BairroRisco("Morro das Pedras", NivelRisco.SEVERO, "Localidade em Lomba Grande"),
                BairroRisco("Morro Boa Vista", NivelRisco.SEVERO, "Localidade em Lomba Grande")
            )
        ),
        CidadeRisco(
            nome = "São Leopoldo",
            estado = "RS",
            bairros = listOf(
                BairroRisco("Feitoria", NivelRisco.MODERADO, "Av. Feitoria 6km com altos e baixos"),
                BairroRisco("Madezzatti", NivelRisco.MODERADO, "Subdivisão de Feitoria"),
                BairroRisco("Loteamento do Vale", NivelRisco.MODERADO, "Subdivisão de Feitoria"),
                BairroRisco("Jardim Harmonia", NivelRisco.MODERADO, "Subdivisão de Feitoria"),
                BairroRisco("Feitoria Nova", NivelRisco.MODERADO, "Subdivisão de Feitoria"),
                BairroRisco("Jardim dos Sonhos", NivelRisco.MODERADO, "Subdivisão de Feitoria"),
                BairroRisco("Cohab Feitoria", NivelRisco.MODERADO, "Subdivisão de Feitoria"),
                BairroRisco("Alto Feitoria", NivelRisco.MODERADO, "Subdivisão de Feitoria"),
                BairroRisco("Seller", NivelRisco.MODERADO, "Alto Feitoria/Seller")
            )
        ),
        CidadeRisco(
            nome = "Taquara",
            estado = "RS",
            bairros = listOf(
                BairroRisco("Centro", NivelRisco.MODERADO, "Encosta inferior da Serra - 193m altitude média"),
                BairroRisco("Áreas Próximas à Serra", NivelRisco.MODERADO, "Transição para Serra Gaúcha"),
                BairroRisco("Região da Serra", NivelRisco.MODERADO, "Ponto de ligação com Serra Gaúcha")
            )
        )
    )

    /**
     * NOVA FUNÇÃO DE VERIFICAÇÃO
     * Verifica se uma string de destino (ex: "Rua X, Agronomia, Porto Alegre")
     * corresponde a algum Bairro de Risco mapeado.
     */
    fun verificarRisco(destino: String): BairroRisco? {
        val destinoNormalizado = destino.lowercase().trim()
        for (cidade in cidades) {
            val bairroEncontrado = cidade.bairros.find { bairro ->
                destinoNormalizado.contains(bairro.nome.lowercase())
            }
            if (bairroEncontrado != null) {
                return bairroEncontrado
            }
        }
        return null
    }

    // Suas funções utilitárias foram mantidas
    fun buscarBairro(nomeCidade: String, nomeBairro: String): BairroRisco? {
        val cidade = cidades.find { 
            it.nome.equals(nomeCidade, ignoreCase = true) 
        } ?: return null
        return cidade.bairros.find { 
            it.nome.equals(nomeBairro, ignoreCase = true) 
        }
    }

    fun buscarBairrosPorCidade(nomeCidade: String): List<BairroRisco> {
        return cidades.find { 
            it.nome.equals(nomeCidade, ignoreCase = true) 
        }?.bairros ?: emptyList()
    }

    fun cidadeMapeada(nomeCidade: String): Boolean {
        return cidades.any { 
            it.nome.equals(nomeCidade, ignoreCase = true) 
        }
    }

    fun getCidadesMapeadas(): List<String> {
        return cidades.map { it.nome }
    }

    fun getEstatisticas(): String {
        val totalCidades = cidades.size
        val totalBairros = cidades.sumOf { it.bairros.size }
        val bairrosSeveros = cidades.sumOf { cidade -> 
            cidade.bairros.count { it.nivelRisco == NivelRisco.SEVERO } 
        }
        val bairrosModerados = cidades.sumOf { cidade -> 
            cidade.bairros.count { it.nivelRisco == NivelRisco.MODERADO } 
        }
        
        return """
            📊 ESTATÍSTICAS DO MAPEAMENTO:
            
            🏙️ Cidades mapeadas: $totalCidades
            📍 Bairros/áreas mapeadas: $totalBairros
            
            🔴 Áreas SEVERAS: $bairrosSeveros
            🟡 Áreas MODERADAS: $bairrosModerados
            
            Cidades: ${getCidadesMapeadas().joinToString(", ")}
        """.trimIndent()
    }
}
