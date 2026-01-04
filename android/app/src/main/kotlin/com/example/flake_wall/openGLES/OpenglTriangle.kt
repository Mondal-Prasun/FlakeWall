package com.example.flake_wall.openGLES

import android.content.Context
import android.opengl.GLSurfaceView
import android.view.MotionEvent

class OpenglTriangle(context: Context ) : GLSurfaceView(context) {

    private val glRenderer : CustomGlRenderer

    init {
        setEGLContextClientVersion(3)
        glRenderer = CustomGlRenderer()
        setRenderer(glRenderer)
        renderMode = RENDERMODE_CONTINUOUSLY
    }


}