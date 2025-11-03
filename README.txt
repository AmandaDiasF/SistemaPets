# Sistema de Gerenciamento de Pets

## Descrição do Projeto

Este projeto é um sistema desenvolvido em Java com interface gráfica utilizando Swing, integrado com banco de dados MySQL, que permite o gerenciamento de usuários e seus pets. Cada usuário pode cadastrar seus animais, adicionar informações como nome, tipo (cão, gato, etc.) e registrar a última data de vacinação.

Além disso, o sistema oferece funcionalidades de cadastro e login de usuários, recuperação e alteração de senha. A recuperação de senha é feita através de uma senha temporária gerada pelo sistema, exibida para o usuário caso não seja possível enviar o email de recuperação.

## Funcionalidades Principais

- Cadastro e autenticação de usuários.
- Cadastro, visualização e gerenciamento de pets associados a cada usuário.
- Registro da última data de vacinação do pet.
- Geração de senha temporária para recuperação de senha com mensagem informativa na interface.
- Interface gráfica intuitiva desenvolvida em Java Swing.
- Conexão segura com banco de dados MySQL para armazenamento persistente.

## Tecnologias Utilizadas

- Linguagem Java com Swing para a interface gráfica.
- Banco de dados MySQL.
- JDBC para conexão e manipulação do banco.
- Estrutura modular Java (se estiver usando `module-info.java`).
- Geração e armazenamento de senha temporária para recuperação.

## Como Configurar e Executar

1. Instale o JDK 11 ou superior.
2. Configure seu banco MySQL e execute o script SQL para criar as tabelas e dados iniciais.
3. Configure a conexão com o banco no arquivo `ConexaoBD.java` conforme seu ambiente.
4. Compile o código fonte:
5. Execute a aplicação pela classe principal:
6. Use a interface para interagir com o sistema.

## Observações Importantes

- O sistema de envio de email para recuperação de senha é simulado. A senha temporária é mostrada para o usuário via mensagem na interface.
- É essencial que o usuário altere a senha temporária após o primeiro login.
- Certifique-se que os jars necessários estejam configurados corretamente no classpath ou modulepath, especialmente o conector MySQL.

## Contato

Qualquer dúvida ou sugestão entre em contato pelo email: petsystemaa@gmail.com

---

Este README serve para orientar usuários e desenvolvedores sobre o uso e manutenção do projeto SistemaPets.
