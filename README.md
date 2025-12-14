# White Label App 🚗🚴
## Sobre o Projeto

White Label App é uma aplicação modular e escalável que utiliza o conceito de Product Flavors para suportar múltiplas variações do aplicativo a partir de uma única base de código. O projeto oferece suporte para:

- **Produtos**: Bike e Car
- **Perfis**: Client (usuário comum) e Admin (administrador)

Isso resulta em 4 combinações principais:
- BikeClient
- BikeAdmin
- CarClient
- CarAdmin

## Stack

### Linguagens e Ferramentas
- **Kotlin**
- **Android API 21+**
- **Android 11**
- **Gradle**
- **Backend & Cloud (Firebase)**
    - Cloud Firestore
    - Cloud Storage
    - Google Services
- **Dependency Injection (Dagger Hilt)**
- **Image Loading (Glide)**

## Estrutura do Projeto

```
MyWhiteLabelApp/
├── app/
│   ├── src/
│   │   ├── main/               # Código compartilhado
│   │   ├── bike/               # Código específico do produto Bike
│   │   ├── car/                # Código específico do produto Car
│   │   ├── client/             # Código específico do perfil Client
│   │   ├── admin/              # Código específico do perfil Admin
│   │   ├── bikeClient/         # Merge: Bike + Client
│   │   ├── bikeAdmin/          # Merge: Bike + Admin
│   │   ├── carClient/          # Merge: Car + Client
│   │   ├── carAdmin/           # Merge: Car + Admin
│   │   ├── androidTest/        # Testes instrumentados
│   │   └── test/               # Testes unitários
│   ├── build.gradle.kts        # Configuração do app
│   └── google-services.json    # Credenciais Firebase
├── gradle/
│   └── libs.versions.toml      # Catálogo de versões
├── build.gradle.kts            # Configuração raiz
├── gradle.properties           # Propriedades Gradle
└── settings.gradle.kts         # Configuração de projetos
```

## Configuração do Projeto

### Product Flavors

O projeto utiliza **2 dimensões de Flavor**:

1. **Dimensão "product"**: Define o tipo de serviço
    - `bike` - Aplicativo de Bikes
    - `car` - Aplicativo de Carros

2. **Dimensão "side"**: Define o perfil de usuário
    - `client` - Perfil de usuário final
    - `admin` - Perfil de administrador

### Features por Flavor

Cada flavor pode ter:
- Código fonte específico
- Recursos (layouts, strings, etc) customizados
- Ícones e branding próprios
- Endpoints de API diferentes (via buildConfig)

## Como Começar

### Pré-requisitos
- Android Studio (Bumblebee ou superior)
- Java 8+
- SDK Android 30
- Gradle 4.2.2+

### Instalação

1. **Clone o repositório**
   ```bash
   git clone https://github.com/seu-usuario/MyWhiteLabelApp.git
   cd MyWhiteLabelApp
   ```

2. **Configure o Firebase**
    - Coloque o arquivo `google-services.json` na pasta `app/`
    - Este arquivo é obtido do Firebase Console

3. **Sincronize o Gradle**
   ```bash
   ./gradlew clean build
   ```

4. **Execute no emulador ou dispositivo**
    - Selecione a variante desejada em Build > Select Build Variant
    - Execute a aplicação (Run)

## Build & Deploy

### Variantes de Build Disponíveis

Para compilar uma variante específica:

```bash
# Debug
./gradlew assembleCarClientDebug
./gradlew assembleBikeAdminDebug

# Release
./gradlew assembleCarClientRelease
./gradlew assembleBikeAdminRelease
```

### Propriedades de Build

Cada variante possui propriedades customizadas via `buildConfigField`:
- `FIREBASE_FLAVOR_COLLECTION` - Coleção Firebase específica do produto

## Recursos Úteis

- [Documentação Android](https://developer.android.com/)
- [Kotlin Docs](https://kotlinlang.org/docs/home.html)
- [Dagger Hilt](https://developer.android.com/training/dependency-injection/hilt-android)
- [Firebase Docs](https://firebase.google.com/docs)
- [Product Flavors](https://developer.android.com/studio/build/build-variants)
