package com.himan.ytthumbnaildownloader

import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.annotation.RequiresApi
import androidx.browser.customtabs.CustomTabsIntent
import androidx.fragment.app.Fragment
import androidx.core.net.toUri

class WebViewFragment /*private constructor()*/: Fragment(R.layout.fragment_web_view) {

    companion object {
        fun newInstance(url: String): WebViewFragment {
            return WebViewFragment().apply {
                arguments = Bundle().apply {
                    putString("Url", url)
                }
                Log.d("TAG", "newInstance: $arguments")
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        /*require(arguments != null) {
            val url = arguments?.getString("Url") ?: "about:blank"
        }.runCatching {

        }*/

        val url = arguments?.getString("Url") ?: "about:blank"

// Using WebView
        val myWebView = view.findViewById<WebView>(R.id.webView)

        /*//myWebView.webViewClient = WebViewClient()
        myWebView.loadUrl(url)
        //myWebView.settings.setJavaScriptEnabled(true)
        //myWebView.settings.javaScriptEnabled = true
        //myWebView.settings.safeBrowsingEnabled = true*/


// Using "Chrome Custom Tabs", instead of WebView
        /*val url = "https://www.google.com"
        val builder = CustomTabsIntent.Builder()

        // Optional: Customize the toolbar color to match your app
        builder.setToolbarColor(ContextCompat.getColor(this, R.color.purple_500))

        val customTabsIntent = builder.build()
        customTabsIntent.launchUrl(this, Uri.parse(url))*/

        /*CustomTabsIntent.Builder()
            .build()
            .launchUrl(requireContext(), url.toUri())*/

        /*CustomTabsIntent.Builder()
            .build().apply {
                intent.setPackage("")
                launchUrl(requireContext(), url.toUri())
            }*/


        val builder = CustomTabsIntent.Builder()
        val customTabsIntent = builder.build()
        // Explicitly set Chrome as the handler
        customTabsIntent.intent.setPackage("com.android.chrome")
        customTabsIntent.launchUrl(requireContext(), url.toUri())
    }
}