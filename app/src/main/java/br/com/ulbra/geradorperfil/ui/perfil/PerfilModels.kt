package br.com.ulbra.geradorperfil.ui.perfil

data class Perfil(
    val id: Int,
    val nome: String,
    val profissao: String,
    val fotoUrl: String
)

data class GerarPerfilUiState(
    val nome: String = "",
    val profissao: String = "",
    val carregando: Boolean = false,
    val perfis: List<Perfil> = emptyList()
)
