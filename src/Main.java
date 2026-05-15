package com.tictactoe;

import java.util.Scanner;

public class Main {

    // Двуизмерен масив 3x3, който представлява игралното поле
    private char[][] board;

    // Променлива, която пази кой е текущият играч ('X' или 'O')
    private char currentPlayer;

    // Конструктор на класа Main
    public Main() {

        // Инициализиране на празна дъска
        board = new char[][]{
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };

        // Играта започва с играч X
        currentPlayer = 'X';
    }

    // Главен метод - входна точка на програмата
    public static void main(String[] args) {

        // Създаване на нова игра
        Main game = new Main();

        // Стартиране на играта
        game.start();
    }

    // Основен метод, който управлява играта
    public void start() {

        // Scanner за четене на вход от клавиатурата
        Scanner scanner = new Scanner(System.in);

        // Променлива, която следи дали играта продължава
        boolean gameRunning = true;

        // Главен цикъл на играта
        while (gameRunning) {

            // Показва текущото състояние на дъската
            printBoard();

            // Показва кой играч е на ход
            System.out.println("Играч " + currentPlayer +
                    ", въведи ред (0-2) и колона (0-2): ");

            // Четене на ред и колона от потребителя
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            // Проверка дали ходът е валиден
            if (isValidMove(row, col)) {

                // Поставя символа на текущия играч
                board[row][col] = currentPlayer;

                // Проверка дали текущият играч е спечелил
                if (checkWin()) {

                    // Показва финалното състояние на дъската
                    printBoard();

                    // Съобщение за победа
                    System.out.println("Играч " + currentPlayer + " печели!");

                    // Спира играта
                    gameRunning = false;

                    // Проверка дали дъската е пълна
                } else if (isBoardFull()) {

                    // Показва финалната дъска
                    printBoard();

                    // Съобщение за равенство
                    System.out.println("Равенство!");

                    // Спира играта
                    gameRunning = false;

                } else {

                    // Смяна на играча
                    switchPlayer();
                }

            } else {

                // Ако ходът не е валиден
                System.out.println("Невалиден ход, опитай пак.");
            }
        }

        // Затваряне на Scanner
        scanner.close();
    }

    // Метод за отпечатване на игралното поле
    private void printBoard() {

        System.out.println("-------------");

        // Обхождане на редовете
        for (int i = 0; i < 3; i++) {

            System.out.print("| ");

            // Обхождане на колоните
            for (int j = 0; j < 3; j++) {

                // Печат на стойността в клетката
                System.out.print(board[i][j] + " | ");
            }

            System.out.println();
            System.out.println("-------------");
        }
    }

    // Проверява дали даден ход е валиден
    private boolean isValidMove(int row, int col) {

        return row >= 0 && row < 3 &&   // Проверка за валиден ред
                col >= 0 && col < 3 &&  // Проверка за валидна колона
                board[row][col] == ' '; // Проверка дали клетката е празна
    }

    // Смяна на текущия играч
    private void switchPlayer() {

        // Ако е X -> става O, иначе става X
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    // Проверява дали текущият играч е спечелил
    private boolean checkWin() {

        // Проверка на редове и колони
        for (int i = 0; i < 3; i++) {

            // Проверка на ред
            if (board[i][0] == currentPlayer &&
                    board[i][1] == currentPlayer &&
                    board[i][2] == currentPlayer)
                return true;

            // Проверка на колона
            if (board[0][i] == currentPlayer &&
                    board[1][i] == currentPlayer &&
                    board[2][i] == currentPlayer)
                return true;
        }

        // Проверка на двата диагонала
        return (board[0][0] == currentPlayer &&
                board[1][1] == currentPlayer &&
                board[2][2] == currentPlayer) ||

                (board[0][2] == currentPlayer &&
                        board[1][1] == currentPlayer &&
                        board[2][0] == currentPlayer);
    }

    // Проверява дали дъската е напълно запълнена
    private boolean isBoardFull() {

        // Обхождане на всеки ред
        for (char[] row : board) {

            // Обхождане на всяка клетка
            for (char cell : row) {

                // Ако има празна клетка -> дъската не е пълна
                if (cell == ' ')
                    return false;
            }
        }

        // Ако няма празни клетки
        return true;
    }
}