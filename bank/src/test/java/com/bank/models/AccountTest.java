package com.bank.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.bank.exceptions.InsufficientBalanceException;

/**
 * Esta classe demonstra como testar as regras de negócio de uma Conta Bancária.
 * O JUnit 5 é o padrão da indústria para garantir que o código funcione
 * conforme o esperado.
 */
public class AccountTest {

    private User user;
    private CurrentAccount account;

    // A anotação @BeforeEach faz com que este método rode ANTES de cada teste.
    // Isso garante que cada teste comece com um cenário "limpo".
    @BeforeEach
    void setUp() {
        // Arrange (Organizar): Preparamos os dados necessários para o teste.
        user = new Person("Vitor", "Vier", "vitor@example.com", "123", "12345", "Rua X", "123.456.789-00");
        account = new CurrentAccount("001", BigDecimal.valueOf(1000), user, BigDecimal.valueOf(500));
    }

    @Test
    @DisplayName("Deve aumentar o saldo quando um depósito válido é feito")
    void shouldIncreaseBalance_WhenValidDepositIsMade() {
        // Act (Agir): Executamos a ação que queremos testar.
        BigDecimal depositAmount = BigDecimal.valueOf(500);
        account.deposit(depositAmount);

        // Assert (Garantir/Validar): Verificamos se o resultado é o esperado.
        // O saldo inicial era 1000, somando 500, deve ser 1500.
        assertEquals(BigDecimal.valueOf(1500), account.getBalance(), "O saldo deve ser 1500 após o depósito");
    }

    @Test
    @DisplayName("Deve diminuir o saldo quando um saque válido é feito")
    void shouldDecreaseBalance_WhenValidWithdrawalIsMade() throws InsufficientBalanceException {
        // Arrange
        BigDecimal withdrawAmount = BigDecimal.valueOf(300);

        // Act
        account.withdraw(withdrawAmount);

        // Assert
        // 1000 - 300 = 700
        assertEquals(BigDecimal.valueOf(700), account.getBalance(), "O saldo deve ser 700 após o saque");
    }

    @Test
    @DisplayName("Deve lançar InsufficientBalanceException quando o saldo é insuficiente")
    void shouldThrowException_WhenBalanceIsInsufficient() {
        // Arrange: Tentando sacar mais do que o saldo (1000)
        BigDecimal insaneAmount = BigDecimal.valueOf(2000);

        // Act & Assert (Agir e Garantir):
        // No JUnit, usamos assertThrows para garantir que uma exceção específica
        // ocorra.
        assertThrows(InsufficientBalanceException.class, () -> {
            account.withdraw(insaneAmount);
        }, "Deve lançar exceção ao tentar sacar valor maior que o saldo");
    }

    @Test
    @DisplayName("Deve transferir valores corretamente entre duas contas")
    void shouldTransferCorrectAmount_BetweenAccounts() {
        // Arrange (Organizar as duas contas)
        User user2 = new Person("John", "Doe", "john@example.com", "123", "54321", "Rua Y", "987.654.321-00");
        CurrentAccount destinationAccount = new CurrentAccount("002", BigDecimal.valueOf(100), user2,
                BigDecimal.valueOf(500));
        BigDecimal transferAmount = BigDecimal.valueOf(400);

        // Act (Transferir da conta principal para a conta de destino)
        account.transfer(account, destinationAccount, transferAmount);

        // Assert (Validar ambos os saldos)
        // Conta de origem: 1000 - 400 = 600
        assertEquals(BigDecimal.valueOf(600), account.getBalance(), "Saldo da origem deve ser 600");
        // Conta de destino: 100 + 400 = 500
        assertEquals(BigDecimal.valueOf(500), destinationAccount.getBalance(), "Saldo do destino deve ser 500");
    }
}
