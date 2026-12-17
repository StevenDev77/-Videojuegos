package com.example.tictactoekotlin

import android.app.Activity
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
 * Pantalla principal del juego Tic-Tac-Toe (nivel UnbeatableAI).
 *
 * Equivale a frmTicTacToe.cs del proyecto WinForms. Se conservan los nombres
 * de los campos (ListButtons, UnbeatableAI, ControlPlayer, btnTicTacToe1..9,
 * btnNew, btnExit) y de los manejadores de eventos. La interfaz se construye
 * por código porque el proyecto Android no incluye un archivo de layout.
 */
class MainActivity : Activity() {

    private val ListButtons: MutableList<Button> = ArrayList<Button>()
    private val UnbeatableAI = UnbeatableAIController()
    private var ControlPlayer: Boolean = false

    private lateinit var btnNew: Button
    private lateinit var btnExit: Button
    private lateinit var btnTicTacToe1: Button
    private lateinit var btnTicTacToe2: Button
    private lateinit var btnTicTacToe3: Button
    private lateinit var btnTicTacToe4: Button
    private lateinit var btnTicTacToe5: Button
    private lateinit var btnTicTacToe6: Button
    private lateinit var btnTicTacToe7: Button
    private lateinit var btnTicTacToe8: Button
    private lateinit var btnTicTacToe9: Button

    private lateinit var grbTicTacToe: ViewGroup
    private lateinit var lblInformation: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        InitializeComponent()
        InsertDataList()
        frmTicTacToe_Load()
    }

    /**
     * Construye la interfaz: título, etiqueta de estado, tablero 3x3 y botones
     * de Nuevo/Salir. Cada casilla guarda su índice en el tag (0 a 8).
     */
    private fun InitializeComponent() {
        val padding = dp(20)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.gravity = Gravity.CENTER
        root.setPadding(padding, padding, padding, padding)
        root.setBackgroundColor(Color.rgb(245, 240, 255))

        val title = TextView(this)
        title.text = getString(R.string.game_title)
        title.setTextColor(Color.rgb(76, 29, 149))
        title.textSize = 27f
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD)
        title.gravity = Gravity.CENTER
        root.addView(title, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))

        val subtitle = TextView(this)
        subtitle.text = getString(R.string.game_subtitle)
        subtitle.setTextColor(Color.rgb(112, 93, 140))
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
        lblInformation.setTextColor(Color.rgb(76, 29, 149))
        lblInformation.textSize = 15f
        lblInformation.gravity = Gravity.CENTER
        lblInformation.background = roundedBackground(Color.rgb(237, 233, 254), dp(20),
                Color.rgb(221, 214, 254))
        val informationParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(44))
        informationParams.topMargin = dp(4)
        informationParams.bottomMargin = dp(8)
        root.addView(lblInformation, informationParams)

        val grid = GridLayout(this)
        grid.columnCount = 3
        grid.rowCount = 3
        grbTicTacToe = grid
        root.addView(grid, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))

        btnTicTacToe1 = createCell(0)
        btnTicTacToe2 = createCell(1)
        btnTicTacToe3 = createCell(2)
        btnTicTacToe4 = createCell(3)
        btnTicTacToe5 = createCell(4)
        btnTicTacToe6 = createCell(5)
        btnTicTacToe7 = createCell(6)
        btnTicTacToe8 = createCell(7)
        btnTicTacToe9 = createCell(8)

        val options = LinearLayout(this)
        options.orientation = LinearLayout.HORIZONTAL
        options.gravity = Gravity.CENTER
        val optionsParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        optionsParams.topMargin = dp(8)
        root.addView(options, optionsParams)

        btnNew = Button(this)
        btnNew.text = "Nuevo"
        btnNew.isAllCaps = false
        styleActionButton(btnNew, Color.rgb(124, 58, 237), Color.WHITE)
        val newParams = LinearLayout.LayoutParams(0, dp(64), 1f)
        newParams.setMargins(0, 0, dp(6), 0)
        options.addView(btnNew, newParams)

        btnExit = Button(this)
        btnExit.text = "Salir"
        btnExit.isAllCaps = false
        styleActionButton(btnExit, Color.rgb(237, 233, 254), Color.rgb(76, 29, 149))
        val exitParams = LinearLayout.LayoutParams(0, dp(64), 1f)
        exitParams.setMargins(dp(6), 0, 0, 0)
        options.addView(btnExit, exitParams)

        btnTicTacToe1.setOnClickListener { btnTicTacToe1_Click(it) }
        btnTicTacToe2.setOnClickListener { btnTicTacToe2_Click(it) }
        btnTicTacToe3.setOnClickListener { btnTicTacToe3_Click(it) }
        btnTicTacToe4.setOnClickListener { btnTicTacToe4_Click(it) }
        btnTicTacToe5.setOnClickListener { btnTicTacToe5_Click(it) }
        btnTicTacToe6.setOnClickListener { btnTicTacToe6_Click(it) }
        btnTicTacToe7.setOnClickListener { btnTicTacToe7_Click(it) }
        btnTicTacToe8.setOnClickListener { btnTicTacToe8_Click(it) }
        btnTicTacToe9.setOnClickListener { btnTicTacToe9_Click(it) }

        btnNew.setOnClickListener { btnNew_Click(it) }
        btnExit.setOnClickListener { btnExit_Click(it) }

        setContentView(root)
        applyNavigationBarInset(root, padding)
    }

    private fun createCell(index: Int): Button {
        val cell = Button(this)
        cell.textSize = 40f
        cell.setTextColor(Color.rgb(124, 58, 237))
        cell.isAllCaps = false
        cell.setTypeface(Typeface.DEFAULT, Typeface.BOLD)
        cell.background = roundedBackground(Color.WHITE, dp(16), Color.rgb(221, 214, 254))
        cell.elevation = dp(2).toFloat()
        cell.tag = index.toString()

        val params = GridLayout.LayoutParams(
                GridLayout.spec(index / 3, 1, 1f),
                GridLayout.spec(index % 3, 1, 1f))
        params.width = 0
        params.height = 0
        params.setMargins(dp(5), dp(5), dp(5), dp(5))
        (grbTicTacToe as GridLayout).addView(cell, params)
        return cell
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

    private fun InsertDataList() {
        ListButtons.add(btnTicTacToe1) // nodo 0
        ListButtons.add(btnTicTacToe2) // nodo 1
        ListButtons.add(btnTicTacToe3) // nodo 2
        ListButtons.add(btnTicTacToe4) // nodo 3
        ListButtons.add(btnTicTacToe5) // nodo 4
        ListButtons.add(btnTicTacToe6) // nodo 5
        ListButtons.add(btnTicTacToe7) // nodo 6
        ListButtons.add(btnTicTacToe8) // nodo 7
        ListButtons.add(btnTicTacToe9) // nodo 8
    }

    private fun InitializeGame() {
        UnbeatableAI.InitializeGameData()
        UnbeatableAI.InitializeControls(ListButtons, grbTicTacToe)
        lblInformation.text = "Turno de X"
    }

    private fun frmTicTacToe_Load() {
        InitializeGame()
    }

    private fun playCell(button: Button, view: View) {
        ControlPlayer = UnbeatableAI.PlayUser(button, ListButtons, grbTicTacToe)
        if (ControlPlayer == true) {
            UnbeatableAI.PlayNPC(ListButtons, grbTicTacToe)
            if (UnbeatableAI.GameControl == GameState.Active) {
                lblInformation.text = "Turno de X"
            }
        }
    }

    private fun btnTicTacToe1_Click(view: View) = playCell(btnTicTacToe1, view)
    private fun btnTicTacToe2_Click(view: View) = playCell(btnTicTacToe2, view)
    private fun btnTicTacToe3_Click(view: View) = playCell(btnTicTacToe3, view)
    private fun btnTicTacToe4_Click(view: View) = playCell(btnTicTacToe4, view)
    private fun btnTicTacToe5_Click(view: View) = playCell(btnTicTacToe5, view)
    private fun btnTicTacToe6_Click(view: View) = playCell(btnTicTacToe6, view)
    private fun btnTicTacToe7_Click(view: View) = playCell(btnTicTacToe7, view)
    private fun btnTicTacToe8_Click(view: View) = playCell(btnTicTacToe8, view)
    private fun btnTicTacToe9_Click(view: View) = playCell(btnTicTacToe9, view)

    private fun btnNew_Click(view: View) {
        InitializeGame()
    }

    private fun btnExit_Click(view: View) {
        finish()
    }

    private fun dp(value: Int): Int =
            Math.round(value * resources.displayMetrics.density)
}
