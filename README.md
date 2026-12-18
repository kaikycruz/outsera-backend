# API de intervalos do Golden Raspberry Awards

API REST que lê lista de indicados e vencedotes da categoria de Pior Filme e retorna os produtos com o menor e o maior intervalo entre dois prêmios consecutivos.


## Tecnologias e ferramentas utilizadas
- Java 21
- Spring Boot 4.0.10
- Spring Web e Spring Data JPA
- Banco H2
- Lombok
- Maven
- JUnit 5 e MockMvc


## Pré-requisitos para rodar
- JDK 21 instalado na máquina
**Não é preciso instalar banco de dados


## Como rodar o projeto
1. Clone o repositório e entre na pasta
   - git clone https://github.com/kaikycruz/outsera-backend.git
   - cd outsera-backend
2. Rode o comando
   - .\mvnw spring-boot:run  (Windows)
3. Ao ver a mensagem 'Started FullStackTestBackApplication' você poderá acessar a API em 'http://localhost:8080'
Para parar a aplicação utilize Ctrl + C -> Deseja finalizar o arquivo em lotes (S/N)? s


## Como rodar os testes
- .\mvnw test (Windows)
Ao final da compilação deve aparecer 'Build Success'


## Endpoint e retorno
GET /producers/award-intervals
  - curl http://localhost:8080/producers/award-intervals

Resposta esperada 
 - 200 OK
 - Json {
          "min": [
                        {
                            "producer": "Joel Silver",
                            "interval": 1,
                            "previousWin": 1990,
                            "followingWin": 1991
                        }
                    ],
                    "max": [
                        {
                            "producer": "Matthew Vaughn",
                            "interval": 13,
                            "previousWin": 2002,
                            "followingWin": 2015
                        }
                    ]
        }
