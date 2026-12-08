# EasyFin Android

**EasyFin** is a mobile application for remote banking customer service. This system enables customers to access information about banking products (loans, deposits, cards), make payments, and more. Using RBSS, customers can replenish e-wallet accounts, make payments with arbitrary details, transfer funds between deposits and bank cards, transfer funds to customers of the Bank and other banks, exchange currency, and issue new banking products.

## Table of Contents 📖
- [Links](#Links)
- [Initial project setup](#initial-project-setup)
- [Technologies](#technologies)
- [Project status](#project-status)
- [Documentation](#documentation)

## Links

- [Project Map](https://wiki.andersenlab.com/display/RML/EasyFin)
- [Vision and scope document](https://wiki.andersenlab.com/display/RML/Vision+and+Scope)
- [Android Documentation](https://wiki.andersenlab.com/display/RML/Android)

## Initial project setup

To start the project, you need to generate an SSH key.

GitLab uses the SSH protocol to securely communicate with Git. Using SSH keys for authentication means you don't have to enter a username and password each time.

1. Generate an SSH key and add it to your GitLab account.
2. Clone the project by replacing `git@gitlab.com` with the URL of our GitLab project.

## Technologies

- Kotlin
- Dagger 2
- Clean Architecture
- MVI
- View Model
- Kotlin Coroutines
- Flow
- Retrofit2
- Coin
- Room
- SharedPreferences
- Compose
- XML
- ViewBinding

## Project status

Project initialization stage

## Documentation

### Conventions
[Git Convention](https://wiki.andersenlab.com/display/RML/Git+Flow)

### Code-Review Process
We use labels to automate the code-review process.

1. Cross-review - This is the initial state, indicating that at least one colleague needs to approve your merge request. This is the default state set by the GitLab blueprint.
2. Lead-review - This state follows the cross-review. It indicates that someone has approved your merge request. You must manually replace the previous label with this one.
3. Changes requested - This state is used when someone has reviewed and rejected your merge request for some reason. It should be used together with the Cross-review or Lead-review labels.
4. Please, check one more time - This state is used when the author of the merge request has fixed or commented on all notes related to their merge request. It should be used together with the Cross-review or Lead-review labels.
5. Approved - The lead should apply this label when they have approved the merge request. It signifies that the merge request is allowed to be merged into development.
6. On Hold - This indicates that the merge request is currently in a frozen state.
7. Approved by QA - This is not in use right now as QA checks are performed on assemblies after merging into development.
