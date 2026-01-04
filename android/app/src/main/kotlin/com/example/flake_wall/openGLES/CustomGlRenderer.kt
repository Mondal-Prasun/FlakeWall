package com.example.flake_wall.openGLES

import android.opengl.GLES30
import android.opengl.GLSurfaceView
import android.opengl.Matrix
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10

class CustomGlRenderer : GLSurfaceView.Renderer {

    private lateinit var vertexBuffer: FloatBuffer
    private var program = 0
    private var mvpHandle = 0

    private val triangleData = floatArrayOf(
        // X, Y,     R, G, B
        0.0f,  0.3f, 1f, 0f, 0f,
        -0.3f, -0.3f, 0f, 1f, 0f,
        0.3f, -0.3f, 0f, 0f, 1f
    )

    private val projection = FloatArray(16)
    private val model = FloatArray(16)
    private val mvp = FloatArray(16)

    private var startTime = System.nanoTime()

    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        GLES30.glClearColor(0f, 0f, 0f, 1f)

        vertexBuffer = ByteBuffer
            .allocateDirect(triangleData.size * 4)
            .order(ByteOrder.nativeOrder())
            .asFloatBuffer()
            .apply {
                put(triangleData)
                position(0)
            }

        val vs = """
            #version 300 es
            layout (location = 0) in vec2 aPos;
            layout (location = 1) in vec3 aColor;

            uniform mat4 uMVP;
            out vec3 vColor;

            void main() {
                gl_Position = uMVP * vec4(aPos, 0.0, 1.0);
                vColor = aColor;
            }
        """

        val fs = """
            #version 300 es
            precision mediump float;

            in vec3 vColor;
            out vec4 fragColor;

            void main() {
                fragColor = vec4(vColor, 1.0);
            }
        """

        val vertexShader = loadShader(GLES30.GL_VERTEX_SHADER, vs)
        val fragmentShader = loadShader(GLES30.GL_FRAGMENT_SHADER, fs)

        program = GLES30.glCreateProgram().also {
            GLES30.glAttachShader(it, vertexShader)
            GLES30.glAttachShader(it, fragmentShader)
            GLES30.glLinkProgram(it)
        }

        mvpHandle = GLES30.glGetUniformLocation(program, "uMVP")
    }

    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) {
        GLES30.glViewport(0, 0, width, height)

        val aspect = width.toFloat() / height
        Matrix.orthoM(projection, 0, -aspect, aspect, -1f, 1f, -1f, 1f)
    }

    override fun onDrawFrame(gl: GL10?) {
        GLES30.glClear(GLES30.GL_COLOR_BUFFER_BIT)
        GLES30.glUseProgram(program)

        val elapsed = (System.nanoTime() - startTime) / 1_000_000_000f
        val angle = elapsed * 60f  // degrees per second

        Matrix.setIdentityM(model, 0)
        Matrix.rotateM(model, 0, angle, 0f, 0f, 1f)

        Matrix.multiplyMM(mvp, 0, projection, 0, model, 0)
        GLES30.glUniformMatrix4fv(mvpHandle, 1, false, mvp, 0)

        val stride = 5 * 4

        vertexBuffer.position(0)
        GLES30.glVertexAttribPointer(0, 2, GLES30.GL_FLOAT, false, stride, vertexBuffer)
        GLES30.glEnableVertexAttribArray(0)

        vertexBuffer.position(2)
        GLES30.glVertexAttribPointer(1, 3, GLES30.GL_FLOAT, false, stride, vertexBuffer)
        GLES30.glEnableVertexAttribArray(1)

        GLES30.glDrawArrays(GLES30.GL_TRIANGLES, 0, 3)
    }

    private fun loadShader(type: Int, code: String): Int {
        return GLES30.glCreateShader(type).also {
            GLES30.glShaderSource(it, code)
            GLES30.glCompileShader(it)
        }
    }
}