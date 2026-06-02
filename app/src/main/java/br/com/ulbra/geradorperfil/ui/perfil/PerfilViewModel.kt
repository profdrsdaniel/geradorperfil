package br.com.ulbra.geradorperfil.ui.perfil

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PerfilViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(GerarPerfilUiState())
    val uiState: StateFlow<GerarPerfilUiState> = _uiState.asStateFlow()

    fun onNameChange(value: String) = _uiState.update { it.copy(nome = value) }
    fun onProfissaoChange(value: String) = _uiState.update { it.copy(profissao = value) }

    fun gerarPerfil() {
        if (_uiState.value.nome.isBlank() || _uiState.value.profissao.isBlank()) return

        viewModelScope.launch {
            _uiState.update { it.copy(carregando = true) }
            delay(4000)

            val novoPerfil = Perfil(
                id = System.currentTimeMillis().toInt(),
                nome = _uiState.value.nome,
                profissao = _uiState.value.profissao,
                fotoUrl = "https://i.pravatar.cc/150?u=${_uiState.value.nome}${_uiState.value.perfis.size}"
            )

            _uiState.update {
                it.copy(
                    carregando = false,
                    nome = "",       // limpa o campo após gerar
                    profissao = "", // limpa o campo após gerar
                    perfis = listOf(novoPerfil) + it.perfis // mais recente no topo
                )
            }
        }
    }
}