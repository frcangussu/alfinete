# Alfinete: definições do app

13/12/2026 · Fernando

## Resumo

O Alfinete é um app de celular que liga costureiras e clientes em todo o Brasil. Para a costureira, ele guarda os dados e as medidas de cada cliente, a agenda de entregas e os orçamentos peça a peça, com fotos. Para a cliente, ele ajuda a encontrar uma costureira e a avaliá-la. Já existe um protótipo navegável para testar com outras pessoas (veja a última seção). As decisões abaixo foram registradas em 13/12/2026.

## Público e modelo de negócio

O Alfinete é um marketplace nacional, grátis para clientes e pago pelas costureiras com uma assinatura.

| Item | Definição |
| --- | --- |
| Alcance | Brasil inteiro |
| Quem usa | Várias costureiras e vários clientes; a cliente escolhe a costureira |
| Perfis no app | Cliente e costureira |
| Quem paga | Só a costureira, por assinatura |
| Cliente | Usa de graça |
| Plataforma | Somente celular |

## Cadastro e acesso

O cadastro pede só nome e celular, para clientes e para costureiras. O celular é confirmado com um código de 6 dígitos enviado por SMS (verificação em duas etapas).

| Situação | O que o app pede | Código por SMS |
| --- | --- | --- |
| Costureira cria a conta | Nome e celular | Sim |
| Cliente cria a própria conta (cadastro ativo) | Nome e celular | Sim |
| Costureira cadastra uma cliente (cadastro passivo) | Nome e celular da cliente | Não |
| Cliente cadastrada pela costureira instala o app | Nome e celular; o app avisa que já existe um cadastro e oferece ligar os dois | Sim, para ligar o cadastro |
| Entrar numa conta que já existe | Celular | Sim |
| Trocar o celular da própria conta | Novo celular | Sim, sempre |

- Toda troca de celular exige o código de novo.
- A costureira só troca o celular de uma cliente que ainda não usa o app. Depois que a cliente liga o cadastro, só ela troca o próprio celular.
- Se a costureira cadastra um celular que já tem conta de cliente, o app só acrescenta a cliente à lista dela.
- Ao terminar o cadastro de uma cliente nova, o app oferece enviar um convite pelo WhatsApp pedindo que ela instale o Alfinete para acompanhar o serviço, com a mensagem pronta e o link da loja. A ficha da cliente mostra se o convite foi enviado e permite reenviar.
- As medidas não fazem parte do cadastro: a costureira preenche depois, na ficha da cliente.


### Endereço e localização da costureira

- O cadastro inicial da costureira pede só nome e celular. Enquanto faltar o endereço do ateliê, a localização ou os dois, o ícone Perfil fica com uma bolinha laranja.
- Ao abrir o Perfil, o app pede para completar o cadastro: rua e número, bairro, cidade e estado, e a localização do ateliê.
- O Perfil da costureira mostra o celular e uma lista de botões (Endereço e localização, Avaliações e especialidades, Saiba como o cliente te vê, Serviços e preços padrão, Assinatura); cada botão abre a sua própria tela, deslizando para a esquerda, com Voltar para retornar ao Perfil. O aviso "Complete seu cadastro" aparece sempre no topo enquanto faltar algum dado.
- Meus Resultados (no Perfil): total recebido desde o início no Alfinete, gráfico de barras dos últimos 12 meses e um cartão por mês. Fechado, o cartão mostra o mês e o valor; ao tocar, expande aos poucos com peças, clientes atendidas, sacolas entregues e os valores médios por cliente, por peça e por sacola. Só um cartão fica aberto por vez. Uma segunda aba, Top 10 clientes, lista as 10 clientes que mais gastaram desde o início, da que mais gastou para a que menos gastou, com o valor, as sacolas e as peças de cada uma.
- A localização vem do GPS do celular, com o botão "Usar minha localização atual". Ela é opcional, porque a costureira pode não estar no ateliê naquele momento. Dá para registrar depois.

## Funcionalidades definidas

Cada funcionalidade abaixo foi decidida e já pode ser testada no protótipo.

| Funcionalidade | Como funciona | Quem usa |
| --- | --- | --- |
| Ficha da cliente | Dados de contato e medidas padrão de costura (busto, cintura, quadril, ombro, braço, entrepernas, comprimento da calça e outras) | Costureira |
| Medidas | Quem tira as medidas é a costureira; a cliente só as consulta | Costureira e cliente |
| Conferência das medidas | De tempos em tempos o app pergunta à cliente se as medidas mudaram. Se ela disser que sim, a costureira recebe um alerta para conferir no próximo atendimento | Cliente e costureira |
| Agenda de entregas | Tela com as entregas do dia, as peças prontas e o valor a receber, com os atrasos em destaque | Costureira |
| Orçamento | Em etapas: cliente, peças e serviços, data de entrega e envio pelo WhatsApp. Cada peça pode ter vários serviços. Não precisa da aprovação da cliente | Costureira |
| Fotos | Foto de cada peça do orçamento | Costureira |
| Avaliação | De 1 a 5 estrelas, feita pela cliente quando o serviço termina | Cliente |
| Foto do perfil | A cliente pode pôr uma foto em Minha conta. A costureira vê essa foto ao lado do nome da cliente (entregas, clientes e sacola); sem foto, aparece a peça ou as iniciais | Cliente |
| Busca de costureiras | Por localização, especialidade e número de estrelas | Cliente |
| Contato | Botão de WhatsApp com link direto, para a cliente e a costureira começarem a conversa | Cliente e costureira |

## Sacola

Cada orçamento é ligado a uma sacola: o pacote de peças que a cliente entrega, com todos os serviços de cada peça. A sacola é o que a cliente acompanha até a entrega.

| Campo da sacola | O que guarda |
| --- | --- |
| Número | Sequencial por costureira, por exemplo Sacola 0012 |
| Código do link | 6 letras e números, usado no link de acompanhamento |
| Cliente e costureira | Quem entregou e quem faz o serviço |
| Peças | Tipo da peça, foto e situação (em costura ou finalizada) |
| Serviços de cada peça | Nome do serviço e valor |
| Orçamento | Total e data de envio pelo WhatsApp |
| Entrega | Data marcada |
| Situação | Orçada, em costura, pronta ou entregue |

### Tipo da peça

- A costureira escolhe o tipo numa lista: vestido, calça, saia, camisa, blazer, blusa e "Outros".
- Em "Outros", ela digita o tipo, por exemplo macacão. Esse tipo passa a aparecer na lista nas próximas sacolas, mas só para a costureira que digitou.

### Link de acompanhamento

- A mensagem do orçamento enviada pelo WhatsApp leva, além do texto, um link para a tela de acompanhamento da sacola.
- Se a cliente tem o app, o link abre direto essa sacola.
- Se não tem, o link leva à loja de aplicativos do celular: Google Play no Android e App Store no iPhone. Depois de instalar e entrar com o celular, a sacola já aparece.
- A costureira pode copiar ou reenviar o link na tela da sacola.

## Orçamento, entrega e avisos

O orçamento tem quatro etapas, e a data de entrega é escolhida na penúltima, antes do envio à cliente.

1. **Cliente:** a costureira escolhe uma cliente cadastrada ou cadastra uma nova.
2. **Peças e serviços:** cada peça (vestido, calça, saia etc.) pode ter um ou mais serviços, por exemplo barra, troca de forro e ajuste de cintura. Cada peça pode ter uma foto. Se o tipo não está na lista, a costureira escolhe "Outros" e digita. Ao adicionar a próxima peça, a anterior vira um resumo em texto, com um ícone de lápis (reabre os campos para alterar) e um de lixeira (exclui a peça).
3. **Data de entrega:** o app sugere uma data e a costureira pode trocar por outra.
4. **Revisar e enviar:** o app mostra o texto que a cliente vai receber, com o link de acompanhamento da sacola, e a costureira envia pelo WhatsApp. Também dá para salvar sem enviar.

### Serviços e preços padrão

- O app já vem com serviços comuns: barra, barra italiana, ajuste de cintura, ajuste lateral, ajuste de mangas, troca de forro, troca de zíper, troca de botões, pences, encurtar alças, prova extra e peça sob medida.
- A costureira cadastra o valor padrão de cada serviço, e também pode incluir, renomear ou remover serviços.
- No orçamento, ao escolher o serviço, o valor padrão aparece já preenchido e pode ser alterado ali mesmo.
- Se o serviço não estiver na lista, a costureira digita o nome dele no próprio orçamento.

### Regras da data de entrega

- A data sugerida tem prazo mínimo de 3 dias úteis.
- O app sugere o dia menos cheio, ou seja, com menos entregas já marcadas, entre os 8 primeiros dias úteis a partir desse prazo. No empate, vale o dia mais próximo.
- A costureira pode escolher qualquer outra data, desde que seja dia útil a partir do próximo dia útil. Exemplo: se hoje é sexta-feira, dia 10, a primeira data possível é segunda-feira, dia 13.
- Sábados, domingos e feriados nacionais ficam bloqueados. Os feriados são calculados todo ano, inclusive os de data móvel.
- A mesma regra vale quando a costureira muda a data de um pedido já salvo.

### Peças finalizadas e avisos à cliente

- A costureira marca cada peça como finalizada, uma a uma. Se a cliente usa o app (celular confirmado com código), recebe um aviso a cada peça.
- Quando todas as peças ficam prontas, o pedido passa para Pronto sozinho.
  - Cliente com o app confirmado: recebe uma notificação automática no celular e, ao abrir o app, vê uma mensagem central em destaque.
  - Cliente sem o app (cadastrada pela costureira e ainda sem confirmar o celular): não recebe notificação. O app mostra à costureira a opção de avisar pelo WhatsApp, com a mensagem pronta e o link da sacola. A opção fica também na tela da sacola, que registra a data do aviso.
- Depois da entrega, a costureira marca o pedido como entregue e a cliente pode avaliar.
- Na tela da sacola, o título da lista de peças mostra a etapa atual, com um ícone na cor da etapa: vermelho para "Em Atraso", amarelo para entrega hoje, azul para em costura antes do dia da entrega e verde para pronta ou entregue. O mesmo selo aparece nas listas de sacolas.

### Agenda do dia

A costureira tem uma tela com as entregas do dia. Ela mostra quantas entregas há, quantas peças estão prontas e o valor a receber. Cada entrega tem atalho para o WhatsApp da cliente e para marcar como entregue. Dá para passar de um dia útil para outro. No dia de hoje, a lista vem por urgência: primeiro as atrasadas, depois as de entrega hoje e por fim as prontas. Nos outros dias, as atrasadas aparecem logo abaixo.

## O que fica fora

- Chat dentro do app: as conversas acontecem pelo WhatsApp.
- Aprovação do orçamento pela cliente.
- Versão para computador ou tablet: o app é só para celular.

## Nome e marca

O nome escolhido é **Alfinete**, decidido em 13/12/2026, com risco médio de conflito de marca. A regra era um nome curto, de no máximo 8 letras.

- No INPI há marcas "Alfinete" em vigor nas classes 25 (roupas), 26 (aviamentos) e 29.
- Não foi encontrado registro nas classes 09 (software) e 42 (serviços de tecnologia), que são as do app.
- Não há app com esse nome na Google Play no Brasil. A App Store não foi consultada.
- Antes de lançar, vale pedir a um advogado de marcas a confirmação do risco e o pedido de registro nas classes 09 e 42.

A busca foi feita em 13/12/2026, com termo exato, no pePI do INPI e na Google Play. Ela não substitui uma análise jurídica.

## Paleta de cores: Linho e sálvia

A paleta escolhida é a "Linho e sálvia": fundo claro de linho, verde musgo como cor principal e rosa-chá só para destaques.

| Cor | Nome | Código | Onde usar |
| --- | --- | --- | --- |
|  | Linho | #EDE4D3 | Fundo das telas |
|  | Musgo | #4E6650 | Cor principal: topo, botões e marca |
|  | Sálvia | #8FA58A | Apoio: avatares, barras de progresso e detalhes |
|  | Rosa-chá | #D7A39A | Destaque: estrelas e botão do WhatsApp |
|  | Grafite | #2E3330 | Texto |

## Protótipo e suposições a validar

O protótipo navegável está em [Alfinete protótipo](https://claude.ai/artifact/VUsseto3tU46sjx5Ehppas). Ele abre no celular, permite trocar entre os perfis cliente e costureira no topo da tela e usa dados fictícios. O que cada pessoa faz fica salvo só no navegador ou no celular dela. Também há uma versão para Android, um arquivo APK que pode ser enviado pelo WhatsApp e instalado fora da Play Store. No protótipo, a notificação no celular é simulada dentro do app, nenhum SMS é enviado e o código de confirmação é sempre 123456.

As suposições abaixo foram usadas no protótipo e ainda precisam ser decididas pelos sócios:

- [ ] A pergunta "suas medidas mudaram?" aparece para a cliente a cada 30 dias.
- [ ] A assinatura da costureira custa R$ 29,90 por mês, com 30 dias grátis.
- [ ] O pedido passa por quatro etapas: orçado, em costura, pronto e entregue.
- [ ] A localização usa cidade e bairro, sem GPS.
- [ ] Cada cliente tem uma única ficha de medidas, tirada pela costureira que a atende.
- [ ] A cliente combina o serviço pelo WhatsApp, e a costureira a adiciona pelo celular.
- [ ] Especialidades usadas na busca: ajustes e consertos, vestidos de festa, noivas, roupas sob medida, alfaiataria, moda praia, infantil e uniformes.
- [ ] Feriados bloqueados: os nacionais (inclusive Sexta-feira Santa e Consciência Negra), mais Carnaval e Corpus Christi, que são pontos facultativos. Feriados estaduais e municipais ainda não entram.
- [ ] O "dia menos cheio" é medido pelo número de entregas marcadas no dia, não pelo número de peças.
- [ ] A costureira nunca entrega em sábado, domingo ou feriado.
- [ ] Um serviço novo digitado no orçamento vale só para aquele orçamento e não entra na lista de preços padrão.
- [ ] O código de confirmação tem 6 dígitos e chega por SMS.
- [ ] Ao ligar o cadastro feito pela costureira, vale o nome que a cliente digitou.
- [ ] Cada celular tem no máximo uma conta de cliente e uma de costureira.
- [ ] Cada orçamento tem exatamente uma sacola, e cada sacola tem um único orçamento.
- [ ] O número da sacola é sequencial por costureira.
- [ ] Endereço do link de acompanhamento: domínio próprio do Alfinete, ainda a definir. No protótipo o link aponta para a página do protótipo.
