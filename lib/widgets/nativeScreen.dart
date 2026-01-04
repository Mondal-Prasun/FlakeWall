import 'package:flutter/foundation.dart';
import 'package:flutter/gestures.dart';
import 'package:flutter/material.dart';
import 'package:flutter/rendering.dart';
import 'package:flutter/services.dart';

class NativeScreen extends StatelessWidget {
  const NativeScreen({super.key});

  @override
  Widget build(BuildContext context) {
    const String viewType = "<platfrom-view>";

    const Map<String, dynamic> creationParams = {};

    return PlatformViewLink(
      surfaceFactory: (context, controller) {
        return AndroidViewSurface(
          controller: controller as AndroidViewController,
          hitTestBehavior: PlatformViewHitTestBehavior.opaque,
          gestureRecognizers: const <Factory<OneSequenceGestureRecognizer>>{},
        );
      },
      onCreatePlatformView: (param) {
        return PlatformViewsService.initSurfaceAndroidView(
            id: param.id,
            viewType: viewType,
            layoutDirection: TextDirection.ltr,
            creationParams: creationParams,
            creationParamsCodec: const StandardMessageCodec(),
            onFocus: () {
              param.onFocusChanged(true);
            },
          )
          ..addOnPlatformViewCreatedListener(param.onPlatformViewCreated)
          ..create();
      },
      viewType: viewType,
    );
  }
}
