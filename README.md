🚀 DesafioControleFluxo

📚 Projeto desenvolvido para praticar Controle de Fluxo em Java, aplicando validação de regras de negócio, estrutura de repetição e criação de exceção personalizada, utilizando interface gráfica com Swing.

🎯 Objetivo do Projeto

O objetivo do desafio foi criar um sistema capaz de:

🖥️ Receber dois números inteiros através de janelas gráficas

🔢 Calcular a diferença entre esses dois números

🔁 Executar uma repetição baseada nessa diferença

🚨 Lançar uma exceção personalizada caso a regra de negócio não seja respeitada

🖥️ Entrada de Dados com Interface Gráfica

Diferente da abordagem tradicional via terminal, o projeto foi implementado utilizando Swing, mais especificamente caixas de diálogo.

Isso permitiu:

💬 Solicitar os valores por meio de janelas interativas

🎨 Tornar a aplicação mais visual

🔄 Converter os valores digitados (texto) para números inteiros

Essa decisão demonstra conhecimento além do básico, explorando recursos gráficos da linguagem.

⚖️ Regra de Negócio Implementada

A principal regra do sistema é:

O segundo parâmetro deve ser maior que o primeiro.

Se essa condição não for respeitada:

❌ O sistema interrompe o fluxo normal

🚨 Uma exceção personalizada é lançada

📢 A mensagem explicativa é exibida ao usuário

Isso demonstra aplicação correta de validação de dados e controle de execução.

🔁 Lógica da Contagem

Quando os parâmetros são válidos:

📊 É calculada a diferença entre o segundo e o primeiro número.

🔢 Esse resultado define quantas vezes a repetição será executada.

🖨️ O sistema imprime mensagens incrementais no console.

📌 Exemplo prático

Se o usuário informar:

Primeiro número: 12

Segundo número: 30

O sistema:

Calcula a diferença (18)

Executa 18 interações

Exibe mensagens incrementais no console

🛑 Tratamento de Exceção Personalizada

Foi criada uma classe própria para representar a exceção do sistema.

Isso demonstra:

🧱 Organização do projeto

🧠 Separação de responsabilidades

📚 Entendimento sobre exceções checadas

🎯 Aplicação correta de regras de negócio

Ao invés de usar exceções genéricas, foi utilizada uma exceção específica para o contexto do sistema, tornando o código mais profissional.

🧩 Conceitos Aplicados

Este projeto reforçou os seguintes conceitos fundamentais:

✅ Estrutura condicional (validação com if)

✅ Estrutura de repetição (for)

✅ Controle de fluxo

✅ Exceções customizadas

✅ Uso de try/catch

✅ Lançamento de exceções com throw

✅ Propagação com throws

✅ Conversão de dados

✅ Interface gráfica com Swing

🏆 Evolução Demonstrada

Este projeto mostra evolução em relação ao uso básico de terminal, pois:

🔹 Substitui entrada via Scanner por interface gráfica

🔹 Implementa tratamento adequado de erro

🔹 Aplica regra de negócio real

🔹 Estrutura o projeto em múltiplas classes

🔹 Utiliza boas práticas de organização

👨‍💻 Autor

Thales Monteiro
💼 Desenvolvedor Java Jr
🚀 Focado em evoluir continuamente na área de Desenvolvimento de Software
