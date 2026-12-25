package com.android.systemui.classifier;

import android.content.res.Resources;
import android.hardware.devicestate.DeviceStateManager;
import android.view.ViewConfiguration;
import com.android.systemui.R;
import com.android.systemui.util.Utils;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FalsingModule {
    static Set<FalsingClassifier> providesBrightLineGestureClassifiers(DistanceClassifier distanceClassifier, ProximityClassifier proximityClassifier, PointerCountClassifier pointerCountClassifier, TypeClassifier typeClassifier, DiagonalClassifier diagonalClassifier, ZigZagClassifier zigZagClassifier) {
        return new HashSet(Arrays.asList(pointerCountClassifier, typeClassifier, diagonalClassifier, distanceClassifier, proximityClassifier, zigZagClassifier));
    }

    static long providesDoubleTapTimeoutMs() {
        return 1200L;
    }

    static float providesDoubleTapTouchSlop(Resources resources) {
        return resources.getDimension(R.dimen.double_tap_slop);
    }

    static FalsingCollector providesFalsingCollectorLegacy(FalsingCollectorImpl falsingCollectorImpl, FalsingCollectorNoOp falsingCollectorNoOp) {
        return falsingCollectorImpl;
    }

    static boolean providesIsFoldableDevice(Resources resources, DeviceStateManager deviceStateManager) {
        return Utils.isDeviceFoldable(deviceStateManager);
    }

    static float providesLongTapTouchSlop(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledTouchSlop() * 1.25f;
    }

    static float providesSingleTapTouchSlop(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledTouchSlop();
    }
}
