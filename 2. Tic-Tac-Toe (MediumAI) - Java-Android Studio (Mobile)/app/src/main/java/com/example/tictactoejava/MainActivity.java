package com.example.tictactoejava;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.ImageDecoder;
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

import java.util.ArrayList;
import java.io.IOException;
import java.util.List;

/**
 * Pantalla principal del juego Tic-Tac-Toe (nivel medio).
 *
 * Equivale a frmTicTacToe.cs del proyecto WinForms. Se conservan los nombres
 * de los campos (ListButtons, MediumAI, ControlPlayer, btnTicTacToe1..9,
 * btnNew, btnExit) y de los manejadores de eventos. La interfaz se construye
 * por código porque el proyecto Android no incluye un archivo de layout.
 */
public class MainActivity extends Activity {

    private List<Button> ListButtons = new ArrayList<Button>();
    private MediumAIController MediumAI = new MediumAIController();
    private static boolean ControlPlayer;

    private Button btnNew;
    private Button btnExit;
    private Button btnTicTacToe1;
    private Button btnTicTacToe2;
    private Button btnTicTacToe3;
    private Button btnTicTacToe4;
    private Button btnTicTacToe5;
    private Button btnTicTacToe6;
    private Button btnTicTacToe7;
    private Button btnTicTacToe8;
    private Button btnTicTacToe9;

    private ViewGroup grbTicTacToe;
    private TextView lblInformation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InitializeComponent();
        InsertDataList();
        frmTicTacToe_Load();
    }

    /**
     * Construye la interfaz: título, etiqueta de estado, tablero 3x3 y botones
     * de Nuevo/Salir. Cada casilla guarda su índice en el tag (0 a 8).
     */
    private void InitializeComponent() {
        int padding = dp(20);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(padding, padding, padding, padding);
        root.setBackgroundColor(Color.rgb(236, 253, 245));

        TextView title = new TextView(this);
        title.setText(R.string.game_title);
        title.setTextColor(Color.rgb(20, 83, 45));
        title.setTextSize(27);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView subtitle = new TextView(this);
        subtitle.setText(R.string.game_subtitle);
        subtitle.setTextColor(Color.rgb(85, 119, 106));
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
        lblInformation.setTextColor(Color.rgb(20, 83, 45));
        lblInformation.setTextSize(15);
        lblInformation.setGravity(Gravity.CENTER);
        lblInformation.setBackground(roundedBackground(Color.rgb(220, 252, 231), dp(20),
                Color.rgb(183, 228, 199)));
        LinearLayout.LayoutParams informationParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(44));
        informationParams.topMargin = dp(4);
        informationParams.bottomMargin = dp(8);
        root.addView(lblInformation, informationParams);

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(3);
        grid.setRowCount(3);
        grbTicTacToe = grid;
        root.addView(grid, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        btnTicTacToe1 = createCell(0);
        btnTicTacToe2 = createCell(1);
        btnTicTacToe3 = createCell(2);
        btnTicTacToe4 = createCell(3);
        btnTicTacToe5 = createCell(4);
        btnTicTacToe6 = createCell(5);
        btnTicTacToe7 = createCell(6);
        btnTicTacToe8 = createCell(7);
        btnTicTacToe9 = createCell(8);

        LinearLayout options = new LinearLayout(this);
        options.setOrientation(LinearLayout.HORIZONTAL);
        options.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams optionsParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        optionsParams.topMargin = dp(8);
        root.addView(options, optionsParams);

        btnNew = new Button(this);
        btnNew.setText("Nuevo");
        btnNew.setAllCaps(false);
        styleActionButton(btnNew, Color.rgb(4, 120, 87), Color.WHITE);
        LinearLayout.LayoutParams newParams = new LinearLayout.LayoutParams(
                0, dp(64), 1f);
        newParams.setMargins(0, 0, dp(6), 0);
        options.addView(btnNew, newParams);

        btnExit = new Button(this);
        btnExit.setText("Salir");
        btnExit.setAllCaps(false);
        styleActionButton(btnExit, Color.rgb(209, 250, 229), Color.rgb(20, 83, 45));
        LinearLayout.LayoutParams exitParams = new LinearLayout.LayoutParams(
                0, dp(64), 1f);
        exitParams.setMargins(dp(6), 0, 0, 0);
        options.addView(btnExit, exitParams);

        btnTicTacToe1.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { btnTicTacToe1_Click(v); }
        });
        btnTicTacToe2.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { btnTicTacToe2_Click(v); }
        });
        btnTicTacToe3.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { btnTicTacToe3_Click(v); }
        });
        btnTicTacToe4.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { btnTicTacToe4_Click(v); }
        });
        btnTicTacToe5.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { btnTicTacToe5_Click(v); }
        });
        btnTicTacToe6.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { btnTicTacToe6_Click(v); }
        });
        btnTicTacToe7.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { btnTicTacToe7_Click(v); }
        });
        btnTicTacToe8.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { btnTicTacToe8_Click(v); }
        });
        btnTicTacToe9.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { btnTicTacToe9_Click(v); }
        });

        btnNew.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { btnNew_Click(v); }
        });
        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { btnExit_Click(v); }
        });

        setContentView(root);
        applyNavigationBarInset(root, padding);
    }

    private Button createCell(final int index) {
        Button cell = new Button(this);
        cell.setTextSize(40);
        cell.setTextColor(Color.rgb(4, 120, 87));
        cell.setAllCaps(false);
        cell.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        cell.setBackground(roundedBackground(Color.WHITE, dp(16),
                Color.rgb(183, 228, 199)));
        cell.setElevation(dp(2));
        cell.setTag(String.valueOf(index));

        GridLayout.LayoutParams params = new GridLayout.LayoutParams(
                GridLayout.spec(index / 3, 1, 1f),
                GridLayout.spec(index % 3, 1, 1f));
        params.width = 0;
        params.height = 0;
        params.setMargins(dp(5), dp(5), dp(5), dp(5));
        ((GridLayout) grbTicTacToe).addView(cell, params);
        return cell;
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

    private void InsertDataList() {
        ListButtons.add(btnTicTacToe1); // nodo 0
        ListButtons.add(btnTicTacToe2); // nodo 1
        ListButtons.add(btnTicTacToe3); // nodo 2
        ListButtons.add(btnTicTacToe4); // nodo 3
        ListButtons.add(btnTicTacToe5); // nodo 4
        ListButtons.add(btnTicTacToe6); // nodo 5
        ListButtons.add(btnTicTacToe7); // nodo 6
        ListButtons.add(btnTicTacToe8); // nodo 7
        ListButtons.add(btnTicTacToe9); // nodo 8
    }

    private void InitializeGame() {
        MediumAI.InitializeGameData();
        MediumAI.InitializeControls(ListButtons, grbTicTacToe);
        lblInformation.setText("Turno de X");
    }

    private void frmTicTacToe_Load() {
        InitializeGame();
    }

    private void playCell(Button button, View view) {
        ControlPlayer = MediumAI.PlayUser(button, ListButtons, grbTicTacToe);
        if (ControlPlayer == true) {
            MediumAI.PlayNPC(ListButtons, grbTicTacToe);
            if (MediumAI.getGameControl() == GameState.Active) {
                lblInformation.setText("Turno de X");
            }
        }
    }

    private void btnTicTacToe1_Click(View view) { playCell(btnTicTacToe1, view); }
    private void btnTicTacToe2_Click(View view) { playCell(btnTicTacToe2, view); }
    private void btnTicTacToe3_Click(View view) { playCell(btnTicTacToe3, view); }
    private void btnTicTacToe4_Click(View view) { playCell(btnTicTacToe4, view); }
    private void btnTicTacToe5_Click(View view) { playCell(btnTicTacToe5, view); }
    private void btnTicTacToe6_Click(View view) { playCell(btnTicTacToe6, view); }
    private void btnTicTacToe7_Click(View view) { playCell(btnTicTacToe7, view); }
    private void btnTicTacToe8_Click(View view) { playCell(btnTicTacToe8, view); }
    private void btnTicTacToe9_Click(View view) { playCell(btnTicTacToe9, view); }

    private void btnNew_Click(View view) {
        InitializeGame();
    }

    private void btnExit_Click(View view) {
        finish();
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
