package com.example.editeurdetexte

import android.graphics.Typeface
import android.os.Bundle
import android.text.SpannableStringBuilder
import android.text.style.StyleSpan
import android.text.style.UnderlineSpan
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import yuku.ambilwarna.AmbilWarnaDialog

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtArea = findViewById<EditText>(R.id.textEdit)
        val bold = findViewById<TextView>(R.id.textBold)
        val italique = findViewById<TextView>(R.id.text_I)
        val souligner = findViewById<TextView>(R.id.text_U)
        val spinnerFonts = findViewById<Spinner>(R.id.spinner_font)
        val spinnerSizes = findViewById<Spinner>(R.id.spinner_size)
        val colorbtn = findViewById<Button>(R.id.btnColor)

        fun initFontSpinner() {
            val adapter = ArrayAdapter.createFromResource(this, R.array.font, android.R.layout.simple_spinner_item)

            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerFonts.adapter = adapter
            val index = adapter.getPosition("jetbrains")
            if (index >= 0) spinnerFonts.setSelection(index)

            spinnerFonts.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                    val fontName = parent?.getItemAtPosition(position).toString().plus(".ttf")
                        val style = Typeface.createFromAsset(assets, "font/$fontName")
                        txtArea.typeface = style

                }
                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }
        }

        fun initSizeSpinner() {
            val values = mutableListOf<Int>()
            for (i in 9..12) values.add(i)
            for (i in 14..30) if (i % 2 == 0) values.add(i)

            val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, values)
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            val index = adapter.getPosition(14)
            spinnerSizes.setSelection(index)
            spinnerSizes.adapter = adapter
            spinnerSizes.setSelection(adapter.getPosition(14))

            spinnerSizes.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                    val size = parent?.getItemAtPosition(position).toString().toFloat()
                    txtArea.textSize = size
                }
                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }
        }
        bold.setOnClickListener {
            val start = txtArea.selectionStart
            val end = txtArea.selectionEnd

            if (start == end) {
                Toast.makeText(this, "Sélectionne du texte", Toast.LENGTH_SHORT).show()
            } else {
                val span = SpannableStringBuilder(txtArea.text)
                span.setSpan(StyleSpan(Typeface.BOLD), start, end, 0)
                txtArea.setText(span)
                txtArea.setSelection(end)
            }
        }

        italique.setOnClickListener {
            val start = txtArea.selectionStart
            val end = txtArea.selectionEnd

            if (start == end) {
                Toast.makeText(this, "Sélectionne du texte ", Toast.LENGTH_SHORT).show()
            } else {
                val span = SpannableStringBuilder(txtArea.text)
                span.setSpan(StyleSpan(Typeface.ITALIC), start, end, 0)
                txtArea.setText(span)
                txtArea.setSelection(end)
            }
        }

        souligner.setOnClickListener {
            val start = txtArea.selectionStart
            val end = txtArea.selectionEnd

            if (start == end) {
                Toast.makeText(this, "Sélectionne du texte", Toast.LENGTH_SHORT).show()
            } else {
                val span = SpannableStringBuilder(txtArea.text)
                span.setSpan(UnderlineSpan(), start, end, 0)
                txtArea.setText(span)
                txtArea.setSelection(end)
            }
        }

        fun initColorPicker() {
            colorbtn.setOnClickListener {
                val dialog = AmbilWarnaDialog(this, txtArea.currentTextColor,
                    object : AmbilWarnaDialog.OnAmbilWarnaListener {
                        override fun onCancel(dialog: AmbilWarnaDialog) {}
                        override fun onOk(dialog: AmbilWarnaDialog, color: Int) {
                            txtArea.setTextColor(color)
                        }
                    }, "OK", "Cancel"
                )
                    dialog.show()
            }
        }

        initFontSpinner()
        initSizeSpinner()
        initColorPicker()
    }
}