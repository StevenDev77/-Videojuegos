package com.example.tictactoejava;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.io.IOException;

/**
 * Pantalla principal del juego Tic-Tac-Toe (UnbeatableAI con Minimax).
 *
 * Equivale a frmTicTacToe.cs del proyecto Tic-Tac-Toe-Version-MiniMax. Se
 * conservan los nombres de los campos (buttons, board, aiController,
 * isHumanTurn, isGameOver) y de los métodos (InitializeGame, ResetBoard,
 * OnButtonClick, AIMove, MakeMove, CheckGameEnd, CheckWin, IsBoardFull,
 * btnNew_Click, btnExit_Click). El tablero char[3,3] de C# se representa como
 * char[3][3].
 */
public class MainActivity extends Activity {

    private Button[] buttons = new Button[9];
    private char[][] board = new char[3][3];
    private UnbeatableAIController aiController;
    private boolean isHumanTurn = true;
    private boolean isGameOver = false;

    private TextView lblInformation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InitializeComponent();
        aiController = new UnbeatableAIController();
        InitializeGame();
    }

    /**
     * Construye la interfaz: título, etiqueta de estado, tablero 3x3 y botones
     * de Nuevo/Salir.
     */
    private void InitializeComponent() {
        int padding = dp(20);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(padding, padding, padding, padding);
        root.setBackgroundColor(Color.rgb(253, 242, 248));

        TextView title = new TextView(this);
        title.setText(R.string.game_title);
        title.setTextColor(Color.rgb(157, 23, 77));
        title.setTextSize(27);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView subtitle = new TextView(this);
        subtitle.setText(R.string.game_subtitle);
        subtitle.setTextColor(Color.rgb(157, 85, 118));
        subtitle.setTextSize(14);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subtitleParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        subtitleParams.bottomMargin = dp(4);
        root.addView(subtitle, subtitleParams);

        ImageView pocoyo = new ImageView(this);
        pocoyo.setContentDescription(getString(R.string.character_description));
        pocoyo.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        loadPocoyoGif(pocoyo);
        root.addView(pocoyo, new LinearLayout.LayoutParams(dp(128), dp(128)));

        lblInformation = new TextView(this);
        lblInformation.setText("Turno de X");
        lblInformation.setTextColor(Color.rgb(157, 23, 77));
        lblInformation.setTextSize(15);
        lblInformation.setGravity(Gravity.CENTER);
        lblInformation.setBackground(roundedBackground(Color.rgb(252, 231, 243), dp(20),
                Color.rgb(249, 168, 212)));
        LinearLayout.LayoutParams informationParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(44));
        informationParams.topMargin = dp(4);
        informationParams.bottomMargin = dp(8);
        root.addView(lblInformation, informationParams);

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(3);
        grid.setRowCount(3);
        root.addView(grid, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        for (int i = 0; i < 9; i++) {
            Button cell = new Button(this);
            cell.setTextSize(40);
            cell.setTextColor(Color.rgb(219, 39, 119));
            cell.setAllCaps(false);
            cell.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
            cell.setBackground(roundedBackground(Color.WHITE, dp(16),
                    Color.rgb(249, 168, 212)));
            cell.setElevation(dp(2));

            GridLayout.LayoutParams params = new GridLayout.LayoutParams(
                    GridLayout.spec(i / 3, 1, 1f),
                    GridLayout.spec(i % 3, 1, 1f));
            params.width = 0;
            params.height = 0;
            params.setMargins(dp(5), dp(5), dp(5), dp(5));
            grid.addView(cell, params);
            buttons[i] = cell;
        }

        LinearLayout options = new LinearLayout(this);
        options.setOrientation(LinearLayout.HORIZONTAL);
        options.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams optionsParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        optionsParams.topMargin = dp(8);
        root.addView(options, optionsParams);

        Button btnNew = new Button(this);
        btnNew.setText("Nuevo");
        btnNew.setAllCaps(false);
        styleActionButton(btnNew, Color.rgb(219, 39, 119), Color.WHITE);
        LinearLayout.LayoutParams newParams = new LinearLayout.LayoutParams(
                0, dp(64), 1f);
        newParams.setMargins(0, 0, dp(6), 0);
        btnNew.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { btnNew_Click(v); }
        });
        options.addView(btnNew, newParams);

        Button btnExit = new Button(this);
        btnExit.setText("Salir");
        btnExit.setAllCaps(false);
        styleActionButton(btnExit, Color.rgb(252, 231, 243), Color.rgb(157, 23, 77));
        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { btnExit_Click(v); }
        });
        LinearLayout.LayoutParams exitParams = new LinearLayout.LayoutParams(
                0, dp(64), 1f);
        exitParams.setMargins(dp(6), 0, 0, 0);
        options.addView(btnExit, exitParams);

        setContentView(root);
        applyNavigationBarInset(root, padding);
    }

    /**
     * Asigna los 9 botones al arreglo, registra el evento de clic y reinicia
     * el tablero.
     */
    private void InitializeGame() {
        for (int i = 0; i < 9; i++) {
            final int index = i;
            buttons[i].setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) { OnButtonClick(index); }
            });
        }

        ResetBoard();
    }

    /**
     * Limpia el tablero lógico y visual, y restaura los turnos.
     */
    private void ResetBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }

        for (Button btn : buttons) {
            if (btn != null) {
                btn.setText("");
                btn.setEnabled(true);
            }
        }

        isHumanTurn = true;
        isGameOver = false;
        lblInformation.setText("Turno de X");
    }

    /**
     * Atiende el clic de una casilla: jugada humana, comprobación de fin y
     * respuesta de la IA.
     */
    private void OnButtonClick(int index) {
        if (isGameOver || !isHumanTurn) return;

        int row = index / 3;
        int col = index % 3;

        if (board[row][col] == ' ') {
            MakeMove(index, 'X');

            if (CheckGameEnd()) return;

            isHumanTurn = false;
            AIMove();
        }
    }

    /**
     * Pide a la IA su mejor jugada y la aplica.
     */
    private void AIMove() {
        if (isGameOver) return;

        int bestMove = aiController.GetBestMove(board);
        if (bestMove != -1) {
            MakeMove(bestMove, 'O');
            CheckGameEnd();
        }

        isHumanTurn = true;
    }

    /**
     * Coloca la ficha en el tablero lógico y en el botón correspondiente.
     */
    private void MakeMove(int index, char player) {
        int row = index / 3;
        int col = index % 3;

        board[row][col] = player;
        buttons[index].setText(String.valueOf(player));
        buttons[index].setEnabled(false);
    }

    /**
     * Comprueba el final de la partida y muestra el resultado.
     */
    private boolean CheckGameEnd() {
        if (CheckWin('X')) {
            showResult("¡Ganaste!");
            isGameOver = true;
            return true;
        }

        if (CheckWin('O')) {
            showResult("¡Ganó la IA!");
            isGameOver = true;
            return true;
        }

        if (IsBoardFull()) {
            showResult("¡Empate!");
            isGameOver = true;
            return true;
        }

        return false;
    }

    private void showResult(String message) {
        lblInformation.setText(message);
        new android.app.AlertDialog.Builder(this)
                .setTitle("Resultado")
                .setMessage(message)
                .setPositiveButton("Aceptar", null)
                .show();
    }

    /**
     * Comprueba si el jugador indicado tiene tres en línea.
     */
    private boolean CheckWin(char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) return true;
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) return true;
        }

        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) return true;
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) return true;

        return false;
    }

    /**
     * Indica si el tablero está lleno.
     */
    private boolean IsBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') return false;
            }
        }
        return true;
    }

    private void loadPocoyoGif(ImageView imageView) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            try {
                ImageDecoder.Source source = ImageDecoder.createSource(
                        getResources(), R.drawable.pocoyo_bailando);
                Drawable drawable = ImageDecoder.decodeDrawable(source);
                imageView.setImageDrawable(drawable);
                if (drawable instanceof AnimatedImageDrawable) {
                    AnimatedImageDrawable animation = (AnimatedImageDrawable) drawable;
                    animation.setRepeatCount(AnimatedImageDrawable.REPEAT_INFINITE);
                    animation.start();
                }
                return;
            } catch (IOException e) {
                imageView.setImageResource(R.drawable.pocoyo_bailando);
            }
        } else {
            imageView.setImageResource(R.drawable.pocoyo_bailando);
        }
    }

    private GradientDrawable roundedBackground(int color, int radius, int strokeColor) {
        GradientDrawable background = new GradientDrawable();
        background.setColor(color);
        background.setCornerRadius(radius);
        background.setStroke(dp(1), strokeColor);
        return background;
    }

    private void styleActionButton(Button button, int backgroundColor, int textColor) {
        button.setTextColor(textColor);
        button.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        button.setBackground(roundedBackground(backgroundColor, dp(16), backgroundColor));
        button.setElevation(dp(2));
    }

    private void applyNavigationBarInset(View root, int padding) {
        root.setOnApplyWindowInsetsListener((view, insets) -> {
            int bottomInset = Build.VERSION.SDK_INT >= Build.VERSION_CODES.R
                    ? insets.getInsets(WindowInsets.Type.navigationBars()).bottom
                    : insets.getSystemWindowInsetBottom();
            view.setPadding(padding, padding, padding, padding + bottomInset);
            return insets;
        });
        root.requestApplyInsets();
    }

    private void btnNew_Click(View view) {
        ResetBoard();
    }

    private void btnExit_Click(View view) {
        finish();
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
