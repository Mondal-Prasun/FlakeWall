package com.example.flake_wall.nv

import android.content.Context
import android.view.View
import com.example.flake_wall.openGLES.OpenglTriangle
import io.flutter.plugin.platform.PlatformView

class NativeView(context: Context, id: Int, creationParams: Map<String,Any?>? ) : PlatformView {
    private val openglTriangle: OpenglTriangle = OpenglTriangle(context)

    override fun getView(): View {
        return openglTriangle
    }

    override fun dispose() {
        TODO("Not yet implemented")
    }


}