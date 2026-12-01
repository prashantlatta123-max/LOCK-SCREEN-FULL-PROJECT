package com.sarotech.lockscreen

import android.app.WallpaperManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.PowerManager
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.sarotech.lockscreen.theme.*
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var vm: ThemeViewModel
    private lateinit var preview: LinearLayout
    private lateinit var clock: TextView
    private lateinit var date: TextView
    private lateinit var power: PowerManager

    private val imagePicker = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) applyPickedWallpaper(uri)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        power = getSystemService(Context.POWER_SERVICE) as PowerManager
        vm = ViewModelProvider(this, Factory {
            ThemeViewModel(ThemeRepository(ThemeDataStore(applicationContext)))
        })[ThemeViewModel::class.java]
        buildScreen()
        lifecycleScope.launch { vm.config.collect { render(it) } }
    }

    private fun buildScreen() {
        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18),dp(24),dp(18),dp(32))
            setBackgroundColor(0xFF101014.toInt())
        }
        scroll.addView(root); setContentView(scroll)
        root.addView(text("SAROTECH",24f,true))
        root.addView(text("LOCK SCREEN  /  THEME STUDIO",12f,false).apply { setPadding(0,dp(4),0,dp(18)) })

        preview = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER
            setPadding(dp(16),dp(28),dp(16),dp(28))
        }
        clock = text("9:41",52f,true)
        date = text("TUESDAY  ·  1 DECEMBER",12f,false)
        preview.addView(clock); preview.addView(date)
        root.addView(preview,LinearLayout.LayoutParams(-1,dp(205)).apply { bottomMargin=dp(20) })

        section(root,"GLASS COLLECTION")
        ThemeId.values().forEach { id ->
            val row = TextView(this).apply {
                text = "${id.title}   ›\n${id.subtitle}"
                textSize=15f; setTextColor(0xFFFFFFFF.toInt())
                setPadding(dp(14),dp(13),dp(14),dp(13))
                setOnClickListener { vm.selectTheme(id) }
            }
            root.addView(row,LinearLayout.LayoutParams(-1,-2).apply { bottomMargin=dp(4) })
        }

        section(root,"APPEARANCE")
        addSlider(root,"Glass intensity",70) { vm.setGlassIntensity(it) }
        addSlider(root,"Transparency",72) { vm.setTransparency(it) }
        addSlider(root,"Reflection",45) { vm.setReflection(it) }

        section(root,"ANIMATION MODE")
        addChoice(root,listOf("Adaptive","Full","Minimal")) { vm.setAnimationMode(AnimationMode.valueOf(it.uppercase())) }

        section(root,"CUSTOM ACCENT COLOR")
        val hex = EditText(this).apply {
            hint="#B76E86"; setSingleLine(true); setTextColor(0xFFFFFFFF.toInt())
            setHintTextColor(0xFF999999.toInt())
        }
        root.addView(hex)
        root.addView(action("Apply HEX accent") {
            if (!vm.setCustomAccent(hex.text.toString().trim())) hex.error="Example: #B76E86"
        })

        section(root,"WALLPAPER")
        root.addView(action("Choose wallpaper from gallery") { imagePicker.launch(arrayOf("image/*")) })
        root.addView(action("Open Android lock-screen settings") {
            runCatching { startActivity(Intent(Settings.ACTION_DISPLAY_SETTINGS)) }
        })

        section(root,"NOTIFICATIONS")
        root.addView(text("Notification preview requires explicit Notification Access. Android keeps the actual lock-screen notification layout under system control.",12f,false))
        root.addView(action("Open Notification Access settings") {
            startActivity(Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"))
        })

        section(root,"WEATHER")
        root.addView(text("Weather data source: Open-Meteo. Location-based live weather UI and location permission flow are a follow-up integration; this project includes the API repository.",12f,false))
        root.addView(action("Open App Permissions") { startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:$packageName"))) })

        section(root,"SECURITY")
        root.addView(text("Your real Android PIN, Pattern and Fingerprint remain controlled by Android. This app does not imitate or bypass Keyguard.",12f,false))
    }

    private fun applyPickedWallpaper(uri: Uri) {
        try {
            val bitmap: Bitmap = if (Build.VERSION.SDK_INT >= 28) {
                ImageDecoder.decodeBitmap(ImageDecoder.createSource(contentResolver,uri)) { decoder,_,_ ->
                    decoder.isMutableRequired = false
                    decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
                }
            } else {
                @Suppress("DEPRECATION")
                android.provider.MediaStore.Images.Media.getBitmap(contentResolver,uri)
            }
            WallpaperManager.getInstance(this).setBitmap(bitmap,null,true,WallpaperManager.FLAG_LOCK)
            Toast.makeText(this,"Lock-screen wallpaper applied",Toast.LENGTH_LONG).show()
        } catch (e: Exception) {
            Toast.makeText(this,"Could not apply wallpaper: ${e.message}",Toast.LENGTH_LONG).show()
        }
    }

    private fun render(c: ThemeConfig) {
        ThemeRenderer.applyBackground(preview,c)
        ThemeRenderer.applyText(clock,c)
        ThemeRenderer.applyText(date,c,true)
        AdaptiveMotion.animate(preview,c.animationMode,power)
    }

    private fun addSlider(root: LinearLayout,label: String,initial: Int,onChange:(Int)->Unit) {
        root.addView(text(label,13f,true))
        root.addView(SeekBar(this).apply {
            max=100; progress=initial
            setOnSeekBarChangeListener(object:SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(s:SeekBar?,v:Int,user:Boolean) { if(user) onChange(v) }
                override fun onStartTrackingTouch(s:SeekBar?) {}
                override fun onStopTrackingTouch(s:SeekBar?) {}
            })
        })
    }
    private fun addChoice(root:LinearLayout,items:List<String>,choose:(String)->Unit) {
        items.forEach { item -> root.addView(action(item) { choose(item) }) }
    }
    private fun section(root:LinearLayout,name:String) { root.addView(text(name,13f,true).apply { setPadding(0,dp(18),0,dp(8)) }) }
    private fun action(label:String,click:()->Unit) = TextView(this).apply {
        text=label; textSize=14f; setTextColor(0xFFFFFFFF.toInt())
        setPadding(dp(14),dp(13),dp(14),dp(13)); setOnClickListener { click() }
    }
    private fun text(value:String,size:Float,bold:Boolean) = TextView(this).apply {
        text=value; textSize=size; setTextColor(0xFFFFFFFF.toInt())
        if(bold) setTypeface(typeface,android.graphics.Typeface.BOLD)
    }
    private fun dp(v:Int)=(v*resources.displayMetrics.density).toInt()

    private class Factory<T:ViewModel>(val create:()->T):ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <VM:ViewModel> create(modelClass:Class<VM>):VM=create() as VM
    }
}
