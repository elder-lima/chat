<h1>💬Chat em Tempo Real com Spring Boot + WebSocket (STOMP)</h1>

Este projeto é uma aplicação de chat em tempo real utilizando Spring Boot, WebSocket, STOMP e um frontend simples em HTML + JavaScript.

A aplicação permite que múltiplos usuários se conectem a salas (rooms) e troquem mensagens instantaneamente, demonstrando o uso de comunicação bidirecional entre cliente e servidor.

## 🚀 Tecnologias utilizadas</h3>
* Java + Spring Boot
* WebSocket
* STOMP (Simple Text Oriented Messaging Protocol)
* SockJS (fallback para WebSocket)
* HTML, CSS e JavaScript (frontend simples)

## ⚙️ Como funciona

A aplicação segue o padrão publish/subscribe (pub/sub):

1. O cliente se conecta ao servidor via WebSocket (/ws)

2. Envia mensagens para o backend através do endpoint:
   
   /app/chat.send/{room}

4. O servidor processa a mensagem e a publica em:
   
   /topic/chat/{room}
6. Todos os clientes inscritos na mesma sala recebem a mensagem em tempo real.
