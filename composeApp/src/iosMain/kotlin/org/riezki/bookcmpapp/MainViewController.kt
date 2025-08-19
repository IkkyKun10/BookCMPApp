package org.riezki.bookcmpapp

import androidx.compose.ui.window.ComposeUIViewController
import org.riezki.bookcmpapp.app.App
import org.riezki.bookcmpapp.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    },
    content = {
        App()
    }
)