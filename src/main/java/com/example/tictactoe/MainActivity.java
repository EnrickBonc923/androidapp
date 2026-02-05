package com.example.tictactoe;

import android.os.Bundle;
import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button[] buttons = new Button[9];
    TextView txtStatus;
    Button btnReset;

    boolean player0 = true;
    int moveCount = 0;
    boolean gameOver = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtStatus = findViewById(R.id.txtStatus);
        btnReset = findViewById(R.id.btnReset);

        for (int i = 0; i < 9; i++) {
            int id = getResources().getIdentifier("btn" + i, "id", getPackageName());
            buttons[i] = findViewById(id);
            int finalI = i;
            buttons[i].setOnClickListener(v -> handleMove(finalI));
        }

        btnReset.setOnClickListener(v -> resetGame());
    }

    private void handleMove(int index) {
        if (gameOver || !buttons[index].getText().toString().isEmpty()) return;

        if (player0) {
            buttons[index].setText("0");
            buttons[index].setBackgroundTintList(getColorStateList(R.color.purple_500));
            txtStatus.setText("Player X's Turn");
        } else {
            buttons[index].setText("X");
            buttons[index].setBackgroundTintList(getColorStateList(R.color.blue));
            txtStatus.setText("Player O's Turn");
        }

        moveCount++;

        if (checkWinner()) {
            txtStatus.setText("Player " + (player0 ? "0" : "X") + " Won!");
            gameOver = true;
        } else if (moveCount == 9) {
            txtStatus.setText("Draw! Try Again");
            gameOver = true;
        }

        player0 = !player0;
    }

        private boolean checkWinner() {
            int[][] wins = {
                    {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
                    {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
                    {0, 4, 8}, {2, 4, 6}
            };

            for (int[] win : wins) {
                String a = buttons[win[0]].getText().toString();
                String b = buttons[win[1]].getText().toString();
                String c = buttons[win[2]].getText().toString();

                if (!a.isEmpty() && a.equals(b) && a.equals(c)) {
                    return true;
                }
            }
            return false;
        }

        private void resetGame () {
            for (Button btn : buttons) {
                btn.setText("");
                btn.setBackgroundTintList(getColorStateList(R.color.gray));
            }
            player0 = true;
            moveCount = 0;
            gameOver = false;
            txtStatus.setText("Player 0's Turn");
        }
    }