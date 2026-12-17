package com.example.tictactoekotlin

import android.app.Activity
import android.app.AlertDialog
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.ImageDecoder
import android.graphics.drawable.AnimatedImageDrawable
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsets
import android.widget.Button
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import java.io.IOException

/**
 * Pantalla principal del juego Tic-Tac-Toe (UnbeatableAI con Minimax).
 *
 * Equivale a frmTicTacToe.cs del proyecto Tic-Tac-Toe-Version-MiniMax. Se
 * conservan los nombres de los campos (buttons, board, aiController,
 * isHumanTurn, isGameOver) y de los métodos (InitializeGame, ResetBoard,
 * OnButtonClick, AIMove, MakeMove, CheckGameEnd, CheckWin, IsBoardFull,
 * btnNew_Click, btnExit_Click). El tablero char[3,3] de C# se representa como
 * Array<CharArray>.
 */
class MainActivity : Activity() {

    private val buttons = arrayOfNulls<Button>(9)
    private val board = Array(3) { CharArray(3) { ' ' } }
    private lateinit var aiController: UnbeatableAIController
    private var isHumanTurn = true
    private var isGameOver = false

    private lateinit var lblInformation: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        InitializeComponent()
        aiController = UnbeatableAIController()
        InitializeGame()
    }

    /**
     * Construye la interfaz: título, etiqueta de estado, tablero 3x3 y botones
     * de Nuevo/Salir.
     */
    private fun InitializeComponent() {
        val padding = dp(20)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.gravity = Gravity.CENTER
        root.setPadding(padding, padding, padding, padding)
        root.setBackgroundColor(Color.rgb(236, 254, 255))

        val title = TextView(this)
        title.text = getString(R.string.game_title)
        title.setTextColor(Color.rgb(21, 94, 117))
        title.textSize = 27f
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD)
        title.gravity = Gravity.CENTER
        root.addView(title, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))

        val subtitle = TextView(this)
        subtitle.text = getString(R.string.game_subtitle)
        subtitle.setTextColor(Color.rgb(72, 122, 136))
        subtitle.textSize = 14f
        subtitle.gravity = Gravity.CENTER
        root.addView(subtitle, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))

        val pocoyo = ImageView(this)
        pocoyo.contentDescription = getString(R.string.character_description)
        pocoyo.scaleType = ImageView.ScaleType.CENTER_INSIDE
        loadPocoyoGif(pocoyo)
        root.addView(pocoyo, LinearLayout.LayoutParams(dp(128), dp(128)))

        lblInformation = TextView(this)
        lblInformation.text = "Turno de X"
        lblInformation.setTextColor(Color.rgb(21, 94, 117))
        lblInformation.textSize = 15f
        lblInformation.gravity = Gravity.CENTER
        lblInformation.background = roundedBackground(Color.rgb(207, 250, 254), dp(20),
                Color.rgb(165, 243, 252))
        val informationParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(44))
        informationParams.topMargin = dp(4)
        informationParams.bottomMargin = dp(8)
        root.addView(lblInformation, informationParams)

        val grid = GridLayout(this)
        grid.columnCount = 3
        grid.rowCount = 3
        root.addView(grid, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))

        for (i in 0 until 9) {
            val cell = Button(this)
            cell.textSize = 40f
            cell.setTextColor(Color.rgb(8, 145, 178))
            cell.isAllCaps = false
            cell.setTypeface(Typeface.DEFAULT, Typeface.BOLD)
            cell.background = roundedBackground(Color.WHITE, dp(16), Color.rgb(165, 243, 252))
            cell.elevation = dp(2).toFloat()

            val params = GridLayout.LayoutParams(
                    GridLayout.spec(i / 3, 1, 1f),
                    GridLayout.spec(i % 3, 1, 1f))
            params.width = 0
            params.height = 0
            params.setMargins(dp(5), dp(5), dp(5), dp(5))
            grid.addView(cell, params)
            buttons[i] = cell
        }

        val options = LinearLayout(this)
        options.orientation = LinearLayout.HORIZONTAL
        options.gravity = Gravity.CENTER
        val optionsParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        optionsParams.topMargin = dp(8)
        root.addView(options, optionsParams)

        val btnNew = Button(this)
        btnNew.text = "Nuevo"
        btnNew.isAllCaps = false
        styleActionButton(btnNew, Color.rgb(8, 145, 178), Color.WHITE)
        btnNew.setOnClickListener { btnNew_Click(it) }
        val newParams = LinearLayout.LayoutParams(0, dp(64), 1f)
        newParams.setMargins(0, 0, dp(6), 0)
        options.addView(btnNew, newParams)

        val btnExit = Button(this)
        btnExit.text = "Salir"
        btnExit.isAllCaps = false
        styleActionButton(btnExit, Color.rgb(207, 250, 254), Color.rgb(21, 94, 117))
        btnExit.setOnClickListener { btnExit_Click(it) }
        val exitParams = LinearLayout.LayoutParams(0, dp(64), 1f)
        exitParams.setMargins(dp(6), 0, 0, 0)
        options.addView(btnExit, exitParams)

        setContentView(root)
        applyNavigationBarInset(root, padding)
    }

    private fun loadPocoyoGif(imageView: ImageView) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            try {
                val source = ImageDecoder.createSource(resources, R.drawable.pocoyo_bailando)
                val drawable = ImageDecoder.decodeDrawable(source)
                imageView.setImageDrawable(drawable)
                if (drawable is AnimatedImageDrawable) {
                    drawable.repeatCount = AnimatedImageDrawable.REPEAT_INFINITE
                    drawable.start()
                }
                return
            } catch (e: IOException) {
                imageView.setImageResource(R.drawable.pocoyo_bailando)
            }
        } else {
            imageView.setImageResource(R.drawable.pocoyo_bailando)
        }
    }

    private fun roundedBackground(color: Int, radius: Int, strokeColor: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
            setStroke(dp(1), strokeColor)
        }
    }

    private fun styleActionButton(button: Button, backgroundColor: Int, textColor: Int) {
        button.setTextColor(textColor)
        button.setTypeface(Typeface.DEFAULT, Typeface.BOLD)
        button.background = roundedBackground(backgroundColor, dp(16), backgroundColor)
        button.elevation = dp(2).toFloat()
    }

    private fun applyNavigationBarInset(root: View, padding: Int) {
        root.setOnApplyWindowInsetsListener { view, insets ->
            val bottomInset = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                insets.getInsets(WindowInsets.Type.navigationBars()).bottom
            } else {
                insets.systemWindowInsetBottom
            }
            view.setPadding(padding, padding, padding, padding + bottomInset)
            insets
        }
        root.requestApplyInsets()
    }

    /**
     * Asigna los 9 botones al arreglo, registra el evento de clic y reinicia
     * el tablero.
     */
    private fun InitializeGame() {
        for (i in 0 until 9) {
            val index = i
            buttons[i]!!.setOnClickListener { OnButtonClick(index) }
        }

        ResetBoard()
    }

    /**
     * Limpia el tablero lógico y visual, y restaura los turnos.
     */
    private fun ResetBoard() {
        for (i in 0 until 3) {
            for (j in 0 until 3) {
                board[i][j] = ' '
            }
        }

        for (btn in buttons) {
            if (btn != null) {
                btn.text = ""
                btn.isEnabled = true
            }
        }

        isHumanTurn = true
        isGameOver = false
        lblInformation.text = "Turno de X"
    }

    /**
     * Atiende el clic de una casilla: jugada humana, comprobación de fin y
     * respuesta de la IA.
     */
    private fun OnButtonClick(index: Int) {
        if (isGameOver || !isHumanTurn) return

        val row = index / 3
        val col = index % 3

        if (board[row][col] == ' ') {
            MakeMove(index, 'X')

            if (CheckGameEnd()) return

            isHumanTurn = false
            AIMove()
        }
    }

    /**
     * Pide a la IA su mejor jugada y la aplica.
     */
    private fun AIMove() {
        if (isGameOver) return

        val bestMove = aiController.GetBestMove(board)
        if (bestMove != -1) {
            MakeMove(bestMove, 'O')
            CheckGameEnd()
        }

        isHumanTurn = true
    }

    /**
     * Coloca la ficha en el tablero lógico y en el botón correspondiente.
     */
    private fun MakeMove(index: Int, player: Char) {
        val row = index / 3
        val col = index % 3

        board[row][col] = player
        buttons[index]!!.text = player.toString()
        buttons[index]!!.isEnabled = false
    }

    /**
     * Comprueba el final de la partida y muestra el resultado.
     */
    private fun CheckGameEnd(): Boolean {
        if (CheckWin('X')) {
            showResult("¡Ganaste!")
            isGameOver = true
            return true
        }

        if (CheckWin('O')) {
            showResult("¡Ganó la IA!")
            isGameOver = true
            return true
        }

        if (IsBoardFull()) {
            showResult("¡Empate!")
            isGameOver = true
            return true
        }

        return false
    }

    private fun showResult(message: String) {
        lblInformation.text = message
        AlertDialog.Builder(this)
                .setTitle("Resultado")
                .setMessage(message)
                .setPositiveButton("Aceptar", null)
                .show()
    }

    /**
     * Comprueba si el jugador indicado tiene tres en línea.
     */
    private fun CheckWin(player: Char): Boolean {
        for (i in 0 until 3) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) return true
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) return true
        }

        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) return true
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) return true

        return false
    }

    /**
     * Indica si el tablero está lleno.
     */
    private fun IsBoardFull(): Boolean {
        for (i in 0 until 3) {
            for (j in 0 until 3) {
                if (board[i][j] == ' ') return false
            }
        }
        return true
    }

    private fun btnNew_Click(view: View) {
        ResetBoard()
    }

    private fun btnExit_Click(view: View) {
        finish()
    }

    private fun dp(value: Int): Int =
            Math.round(value * resources.displayMetrics.density)
}
