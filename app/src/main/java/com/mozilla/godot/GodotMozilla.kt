package com.mozilla.godot


// Documentation 1 : https://firefox-source-docs.mozilla.org/mobile/android/geckoview/consumer/geckoview-quick-start.html
//import androidx.annotation.NonNull
//import androidx.collection.ArraySet
import android.app.Activity
import android.widget.FrameLayout
import android.view.ViewGroup
import org.mozilla.geckoview.GeckoRuntime
import org.mozilla.geckoview.GeckoSession
import org.mozilla.geckoview.GeckoView


import org.godotengine.godot.Godot
import org.godotengine.godot.plugin.GodotPlugin
//import org.godotengine.godot.plugin.SignalInfo
import org.godotengine.godot.plugin.UsedByGodot

// Class Constants are mapped to Godot's GDScript Error Enumerations

class GodotMozilla(godot : Godot) : GodotPlugin(godot) {
    private var myGeckoView : GeckoView? = null
    private var geckoSession: GeckoSession? = null
    private var geckoRuntime: GeckoRuntime? = null
    //private var chromeDevTools : Dictionary = Dictionary() // for debugging the Web view class

    //You're using a companion object in Kotlin to define constants
    //or functions that belong to the class itself rather than its instances.
    companion object {
        private const val MOZILLA : String = "GodotMozilla"
    }


    override fun getPluginName(): String {
        return MOZILLA
    }


    // Example of a custom function that can be called from GDScript
    @UsedByGodot
    fun myCustomFunction(param: String): String {
        return "Hello from Kotlin: $param"
    }




    // This function will dynamically add a WebView on top of the Godot view
    // Returns an Integer so can be checked with var err == OK
    @UsedByGodot
    fun helloWorld(url: String): Int {
        //Get the Godot Context
        val context = activity?.applicationContext ?: return 1  // Avoids null issues //= godot.context

        // Get the Godot activity
        val activity: Activity = godot.activity ?: return 1



        // Run WebView Init On Main UI Thread
        activity.runOnUiThread {


                if (myGeckoView == null) { //avoid recreating webview instances
                    myGeckoView = GeckoView(context)
                    // Create a runtime (shared engine instance)
                    geckoRuntime = GeckoRuntime.create(context)

                    // Create a browsing session
                    geckoSession = GeckoSession()

                    // Open session with runtime
                    geckoSession!!.open(geckoRuntime!!)

                    // Attach session to view
                    myGeckoView!!.setSession(geckoSession!!)

                    // Load a test page
                    geckoSession!!.loadUri(url)


                }


                // Get the root layout of the Godot activity
                val rootView = activity.findViewById<FrameLayout>(android.R.id.content)

                //Webview Layout
                // Create default fullscreen layout parameters for the WebView
                val layoutParams = FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                    // default layer above all UI elements
                    // Add the WebView to the root view of the activity
                    rootView.addView(myGeckoView, layoutParams)




        }
        return 0
    }


    //override fun onMainLoop() {
        // You can override this to hook into Godot's main loop if necessary
    //}
    // Used To Remove The WebView From The ViewPort
    @UsedByGodot
    fun goodByeWorld(): Int{
        return 0
    }







}
