# Alfinete

Protótipo de app de celular que liga costureiras e clientes em todo o Brasil. A costureira guarda os dados e as medidas de cada cliente, a agenda de entregas e os orçamentos peça a peça, com fotos. A cliente encontra costureiras por localização, especialidade e estrelas, e avalia o serviço de 1 a 5 estrelas.

Este repositório é um **protótipo navegável** para testes com pessoas, não o app final. Não há servidor: tudo roda no navegador (ou no celular) com dados fictícios.

## Links

| O quê | Onde |
| --- | --- |
| Protótipo publicado (abre no celular) | https://claude.ai/artifact/VUsseto3tU46sjx5Ehppas |
| Documento de definições (versão viva) | https://claude.ai/artifact/3RytwsdQrd8VMDyTvFTwfq |
| Definições exportadas em Markdown | [docs/definicoes-do-app.md](docs/definicoes-do-app.md) |
| APK Android (v0.29) | [apk/Alfinete-prototipo.apk](apk/Alfinete-prototipo.apk) |

## Estrutura

```
prototipo/prototipo-alfinete.html   Protótipo completo em um único arquivo HTML
apk/Alfinete-prototipo.apk          APK pronto para instalar (pacote br.app.alfinete.prototipo)
android/                            Fonte do APK: WebView que abre o HTML embutido
  AndroidManifest.xml, res/, src/
  build.sh                          Script que gera o APK
docs/definicoes-do-app.md           Decisões do app (exportado do documento de definições)
docs/paletas-e-nomes.html           Paletas e nomes avaliados na escolha da marca
```

## Como usar o protótipo

- **No navegador:** abra `prototipo/prototipo-alfinete.html` (ou o link publicado). Ele foi feito para tela de celular.
- **Perfis:** dá para trocar entre cliente e costureira no topo da tela. Acrescentar `#costureira` na URL abre direto no perfil costureira.
- **Dados:** ficam no `localStorage` do navegador (chave `alfinete-v2`). Cada pessoa começa com os mesmos dados fictícios e o que ela faz fica só no aparelho dela.
- **Notificações:** são simuladas dentro do app.

## APK Android

O APK é um WebView com o HTML do protótipo embutido em `assets/index.html`. Ele pode ser enviado pelo WhatsApp e instalado fora da Play Store (o Android pede para permitir "fontes desconhecidas").

### Como gerar o APK

Requisitos no Ubuntu/Debian (não precisa do Android Studio):

```bash
sudo apt install openjdk-17-jdk-headless aapt dalvik-exchange apksigner zipalign android-sdk-platform-23
```

Depois, com a chave de assinatura em mãos:

```bash
ALF_KEYSTORE=/caminho/para/k.jks ALF_KS_PASS='senha-da-chave' ./android/build.sh
```

O script copia `prototipo/prototipo-alfinete.html` para dentro do APK, compila o Java, assina e grava o resultado em `apk/Alfinete-prototipo.apk`. O alias da chave é `alf` (mude com `ALF_KEY_ALIAS`).

**Sempre que o HTML mudar, gere o APK de novo** e aumente `android:versionCode` e `android:versionName` no `android/AndroidManifest.xml`, para o celular aceitar a atualização por cima da versão instalada.

### Chave de assinatura (fica fora do repositório)

A chave `k.jks` e a senha dela **não estão no repositório**, de propósito: quem tiver a chave pode publicar versões que o Android aceita como atualização do app. O `.gitignore` bloqueia arquivos `*.jks` e `*.keystore`.

A chave está guardada na pasta de arquivos do projeto no Claude (`costurapp/apk/fonte/k.jks`). Guarde também uma cópia em lugar seguro (por exemplo, um gerenciador de senhas). Use **sempre a mesma chave**: um APK assinado com outra chave não atualiza o app instalado, e a pessoa precisa desinstalar antes, perdendo os dados de teste.

## Decisões principais

Os detalhes estão em [docs/definicoes-do-app.md](docs/definicoes-do-app.md). Resumo:

- **Mercado:** marketplace nacional, com várias costureiras e vários clientes. A cliente escolhe a costureira.
- **Modelo:** a cliente usa de graça; só a costureira paga, por assinatura.
- **Plataforma:** somente celular.
- **Medidas:** ficha com as medidas padrão de costura, tiradas pela costureira. O app pergunta de tempos em tempos à cliente se as medidas mudaram e, se sim, alerta a costureira para conferir no próximo atendimento.
- **Orçamento:** em 4 etapas (cliente, peças e serviços, data de entrega, revisar e enviar pelo WhatsApp). Cada peça pode ter vários serviços e uma foto. Não precisa de aprovação da cliente.
- **Serviços:** catálogo com preço padrão editável; serviço não listado pode ser digitado no próprio orçamento.
- **Data de entrega:** sugere o dia com menos entregas entre 8 dias úteis a partir do 3º dia útil; a costureira pode escolher qualquer dia útil a partir do próximo. Fins de semana e feriados nacionais (mais Carnaval e Corpus Christi) ficam bloqueados.
- **Andamento:** cada peça é finalizada uma a uma, com aviso à cliente; quando todas ficam prontas, a cliente recebe notificação e uma mensagem em destaque. Há uma tela de entregas do dia.
- **Avaliação:** de 1 a 5 estrelas, feita pela cliente ao concluir o serviço.
- **Contato:** sem chat no app; botão de WhatsApp com link direto.
- **Marca:** nome **Alfinete**, paleta **Linho e sálvia**.

| Cor | Código | Uso |
| --- | --- | --- |
| Linho | `#EDE4D3` | Fundo |
| Musgo | `#4E6650` | Cor principal |
| Sálvia | `#8FA58A` | Apoio |
| Rosa-chá | `#D7A39A` | Estrelas e WhatsApp |
| Grafite | `#2E3330` | Texto |

Sobre a marca: há registros "Alfinete" no INPI nas classes 25, 26 e 29, mas nenhum foi encontrado nas classes 09 e 42 (software e tecnologia). Antes de lançar, vale confirmar com um advogado de marcas e pedir registro nessas classes.

## Suposições ainda a validar

Usadas no protótipo, mas ainda não decididas:

- A pergunta "suas medidas mudaram?" aparece a cada 30 dias.
- Assinatura da costureira de R$ 29,90 por mês, com 30 dias grátis.
- Etapas do pedido: orçado, em costura, pronto e entregue.
- Localização por cidade e bairro, sem GPS.
- Uma única ficha de medidas por cliente.
- Primeiro contato com uma costureira nova pelo WhatsApp; a costureira cadastra a cliente.
- Especialidades da busca: ajustes e consertos, vestidos de festa, noivas, sob medida, alfaiataria, moda praia, infantil e uniformes.
- Feriados estaduais e municipais ainda não entram no bloqueio de datas.
- "Dia menos cheio" conta entregas marcadas, não peças.
- Serviço digitado no orçamento vale só para aquele orçamento.
