package com.example.flake_wall.nv

import android.content.Context
import io.flutter.plugin.common.StandardMessageCodec
import io.flutter.plugin.platform.PlatformView
import io.flutter.plugin.platform.PlatformViewFactory

class NativeViewFactory: PlatformViewFactory(StandardMessageCodec.INSTANCE){
    override fun create(
        context: Context?,
        viewId: Int,
        args: Any?
    ): PlatformView {
        val creationArgs = args as Map<String, Any?>?
        return NativeView(context!!, viewId, creationArgs)
    }
}