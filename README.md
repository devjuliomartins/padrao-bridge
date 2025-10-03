# Padrão Bridge

O **padrão Bridge** é um padrão de projeto **estrutural** que **separa a abstração da implementação**, permitindo que elas evoluam **independentemente**.  
Ele é útil quando o sistema precisa **combinar diferentes abstrações e implementações** sem criar uma hierarquia de classes complexa.

No exemplo deste projeto, a abstração é representada pela classe `Cargo`, e a implementação é representada pelas classes de **escolaridade** (`EnsinoMedio`, `Graduacao`, `Mestrado`, `Doutorado`). Cada tipo de cargo (`Estagiario`, `Pleno`, `Senior`) pode trabalhar com qualquer nível de escolaridade, sem que seja necessário criar uma classe para cada combinação possível.

## Quando usar Bridge
- Para **separar abstração e implementação** e permitir que evoluam de forma independente.  
- Para evitar **heranças múltiplas complexas** que combinam várias funcionalidades.  
- Quando o sistema possui **várias variações de abstração e implementação** que podem ser combinadas de forma flexível.  

## Como usar este projeto
- Clone o repositório:
  ```bash
  git clone https://github.com/devjuliomartins/padrao-bridge.git
