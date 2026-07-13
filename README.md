# Post App - MVVM & Retrofit 🚀

Este é um projeto Android moderno desenvolvido para demonstrar o consumo de APIs REST utilizando as melhores práticas de arquitetura e bibliotecas do ecossistema Android atual.

## 📸 Screenshots

Aqui estão as telas principais do aplicativo:

| Tela Inicial | Feed de Postagens |
|:---:|:---:|
| ![Tela Inicial](https://github.com/user-attachments/assets/757a3e74-2795-46f3-a1f9-86927906969b) | ![Feed de Postagens](https://github.com/user-attachments/assets/1997d91e-362c-473d-82d2-8f553974f179) |

> **Nota:** Se você está editando este arquivo no GitHub, você pode simplesmente arrastar as suas capturas de tela para as células da tabela acima para atualizar os links.

---

## 🛠 Tecnologias e Bibliotecas

- **Kotlin**: Linguagem de programação moderna e segura.
- **MVVM (Model-View-ViewModel)**: Padrão de arquitetura para separação de responsabilidades e facilidade de testes.
- **Retrofit & Gson**: Cliente HTTP para consumo de APIs e conversão automática de JSON para objetos.
- **Coroutines**: Gerenciamento de tarefas assíncronas para manter a interface fluida.
- **LiveData & Lifecycle**: Componentes para gerenciamento de estado da UI reativos e cientes do ciclo de vida.
- **RecyclerView**: Exibição eficiente de listas de dados.
- **Material Design 3**: Utilização de componentes visuais modernos como `MaterialCardView`.

---

## 🏗 Estrutura do Projeto

O projeto está organizado seguindo a separação de camadas:

- `model`: Contém as classes de dados e modelos de resposta da API.
- `network`: Configuração do Retrofit e definições dos endpoints (DummyJSON).
- `repository`: Intermediário que gerencia a fonte de dados.
- `viewmodel`: Contém a lógica de negócio da UI e gerencia o estado dos dados.
- `adapter`: Gerencia a exibição dos itens na lista.

---

## 🌐 API Utilizada

O projeto utiliza a API pública [DummyJSON](https://dummyjson.com/) para simular postagens reais, garantindo um ambiente de teste estável e rápido.

---

## 📝 Como executar o projeto

1. Clone este repositório.
2. Abra no Android Studio (versão Ladybug ou superior recomendada).
3. Sincronize o Gradle.
4. Execute o app em um emulador ou dispositivo físico.

---

Desenvolvido por **Batista** como parte de estudos em desenvolvimento Android.
