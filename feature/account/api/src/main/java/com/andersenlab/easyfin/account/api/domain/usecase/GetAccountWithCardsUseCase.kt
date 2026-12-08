package com.andersenlab.easyfin.account.api.domain.usecase

import com.andersenlab.easyfin.account.api.domain.model.Account
import com.andersenlab.easyfin.account.api.domain.repository.AccountRepository
import com.andersenlab.easyfin.card.api.domain.model.Card
import com.andersenlab.easyfin.card.api.domain.repository.CardRepository
import com.andersenlab.easyfin.core.domain.model.Result
import com.andersenlab.easyfin.core.domain.model.RootError
import com.andersenlab.easyfin.core.domain.repository.LocalUserRepository
import com.andersenlab.easyfin.core.extentions.readFromLocalDataStore
import javax.inject.Inject

class GetAccountWithCardsUseCase @Inject constructor(
    private val accountRepository: AccountRepository,
    private val cardRepository: CardRepository,
    private val localUserRepository: LocalUserRepository,
) {

    suspend operator fun invoke(): Result<Map<Account, List<Card>>, RootError> {

        val userSub = readFromLocalDataStore(localUserRepository::getUserSub).orEmpty()
        val accountsWithCards = mutableMapOf<Account, List<Card>>()

        val accountsResult = accountRepository.fetchUserAccountsById(userSub)
        val accountProjections = when (accountsResult) {
            is Result.Success -> accountsResult.data
            is Result.Error -> return Result.Error(accountsResult.error)
        }

        for (accountProjection in accountProjections) {
            val accountResult = accountRepository.getAccountDetailsByAccountNumber(accountProjection.accountNumber)
            val account = when (accountResult) {
                is Result.Success -> accountResult.data
                is Result.Error -> return Result.Error(accountResult.error)
            }

            val cardsResult = cardRepository.fetchCardsByAccountNumber(account.accountNumber)
            val cards = when (cardsResult) {
                is Result.Success -> cardsResult.data
                is Result.Error -> return Result.Error(cardsResult.error)
            }

            accountsWithCards[account] = cards
        }

        return Result.Success(accountsWithCards)
    }
}
