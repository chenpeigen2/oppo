package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.heytap.accessory.constant.AFConstants;
import java.util.Map;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnimateSharedAsStateKt {
    public static final void access$maybePruneMaps(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, ElementKey elementKey, ValueKey valueKey, Map map, SharedValue sharedValue, Map map2) {
        if (map2.isEmpty() && map.get(elementKey) == sharedValue) {
            map.remove(elementKey);
            if (map.isEmpty() && sceneTransitionLayoutImpl.getSharedValues$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().get(valueKey) == map) {
                sceneTransitionLayoutImpl.getSharedValues$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().remove(valueKey);
            }
        }
    }

    /* renamed from: animateContentColorAsState-iJQMabo, reason: not valid java name */
    public static final AnimatedState m4855animateContentColorAsStateiJQMabo(ContentScope contentScope, long j, ValueKey valueKey, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1125254905, i, -1, "com.android.compose.animation.scene.animateContentColorAsState (AnimateSharedAsState.kt:217)");
        }
        int i2 = i >> 3;
        AnimatedState animatedStateAnimateContentValueAsState = contentScope.animateContentValueAsState(Color.m2994boximpl(j), valueKey, SharedColorType.INSTANCE, false, composer, (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i2 & 14) | 3456 | ((i << 12) & 57344));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return animatedStateAnimateContentValueAsState;
    }

    /* renamed from: animateContentDpAsState-DzVHIIc, reason: not valid java name */
    public static final AnimatedState m4856animateContentDpAsStateDzVHIIc(ContentScope contentScope, float f, ValueKey valueKey, boolean z, Composer composer, int i, int i2) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1113760469, i, -1, "com.android.compose.animation.scene.animateContentDpAsState (AnimateSharedAsState.kt:172)");
        }
        int i3 = i >> 3;
        AnimatedState animatedStateAnimateContentValueAsState = contentScope.animateContentValueAsState(Dp.m4512boximpl(f), valueKey, SharedDpType.INSTANCE, z2, composer, (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i3 & 14) | 384 | (i & 7168) | ((i << 12) & 57344));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return animatedStateAnimateContentValueAsState;
    }

    public static final AnimatedState animateContentFloatAsState(ContentScope contentScope, float f, ValueKey valueKey, boolean z, Composer composer, int i, int i2) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-527033397, i, -1, "com.android.compose.animation.scene.animateContentFloatAsState (AnimateSharedAsState.kt:121)");
        }
        int i3 = i >> 3;
        AnimatedState animatedStateAnimateContentValueAsState = contentScope.animateContentValueAsState(Float.valueOf(f), valueKey, SharedFloatType.INSTANCE, z2, composer, (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i3 & 14) | 384 | (i & 7168) | ((i << 12) & 57344));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return animatedStateAnimateContentValueAsState;
    }

    public static final AnimatedState animateContentIntAsState(ContentScope contentScope, int i, ValueKey valueKey, boolean z, Composer composer, int i2, int i3) {
        if ((i3 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(813867, i2, -1, "com.android.compose.animation.scene.animateContentIntAsState (AnimateSharedAsState.kt:81)");
        }
        int i4 = i2 >> 3;
        AnimatedState animatedStateAnimateContentValueAsState = contentScope.animateContentValueAsState(Integer.valueOf(i), valueKey, SharedIntType.INSTANCE, z2, composer, (i4 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i4 & 14) | 384 | (i2 & 7168) | ((i2 << 12) & 57344));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return animatedStateAnimateContentValueAsState;
    }

    /* renamed from: animateElementColorAsState-iJQMabo, reason: not valid java name */
    public static final AnimatedState m4857animateElementColorAsStateiJQMabo(ElementScope<?> elementScope, long j, ValueKey valueKey, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2046655475, i, -1, "com.android.compose.animation.scene.animateElementColorAsState (AnimateSharedAsState.kt:227)");
        }
        int i2 = i >> 3;
        AnimatedState animatedStateAnimateElementValueAsState = elementScope.animateElementValueAsState(Color.m2994boximpl(j), valueKey, SharedColorType.INSTANCE, false, composer, (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i2 & 14) | 3456 | ((i << 12) & 57344));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return animatedStateAnimateElementValueAsState;
    }

    /* renamed from: animateElementDpAsState-DzVHIIc, reason: not valid java name */
    public static final AnimatedState m4858animateElementDpAsStateDzVHIIc(ElementScope<?> elementScope, float f, ValueKey valueKey, boolean z, Composer composer, int i, int i2) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(411075675, i, -1, "com.android.compose.animation.scene.animateElementDpAsState (AnimateSharedAsState.kt:194)");
        }
        int i3 = i >> 3;
        AnimatedState animatedStateAnimateElementValueAsState = elementScope.animateElementValueAsState(Dp.m4512boximpl(f), valueKey, SharedDpType.INSTANCE, z2, composer, (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i3 & 14) | 384 | (i & 7168) | ((i << 12) & 57344));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return animatedStateAnimateElementValueAsState;
    }

    public static final AnimatedState animateElementFloatAsState(ElementScope<?> elementScope, float f, ValueKey valueKey, boolean z, Composer composer, int i, int i2) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-141934383, i, -1, "com.android.compose.animation.scene.animateElementFloatAsState (AnimateSharedAsState.kt:146)");
        }
        int i3 = i >> 3;
        AnimatedState animatedStateAnimateElementValueAsState = elementScope.animateElementValueAsState(Float.valueOf(f), valueKey, SharedFloatType.INSTANCE, z2, composer, (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i3 & 14) | 384 | (i & 7168) | ((i << 12) & 57344));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return animatedStateAnimateElementValueAsState;
    }

    public static final AnimatedState animateElementIntAsState(ElementScope<?> elementScope, int i, ValueKey valueKey, boolean z, Composer composer, int i2, int i3) {
        if ((i3 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-969407695, i2, -1, "com.android.compose.animation.scene.animateElementIntAsState (AnimateSharedAsState.kt:95)");
        }
        int i4 = i2 >> 3;
        AnimatedState animatedStateAnimateElementValueAsState = elementScope.animateElementValueAsState(Integer.valueOf(i), valueKey, SharedIntType.INSTANCE, z2, composer, (i4 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i4 & 14) | 384 | (i2 & 7168) | ((i2 << 12) & 57344));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return animatedStateAnimateElementValueAsState;
    }

    @Deprecated
    /* renamed from: animateSceneDpAsState-DzVHIIc, reason: not valid java name */
    public static final AnimatedState m4859animateSceneDpAsStateDzVHIIc(ContentScope contentScope, float f, ValueKey valueKey, boolean z, Composer composer, int i, int i2) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1601673752, i, -1, "com.android.compose.animation.scene.animateSceneDpAsState (AnimateSharedAsState.kt:182)");
        }
        AnimatedState animatedStateM4856animateContentDpAsStateDzVHIIc = m4856animateContentDpAsStateDzVHIIc(contentScope, f, valueKey, z2, composer, i & 8190, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return animatedStateM4856animateContentDpAsStateDzVHIIc;
    }

    @Deprecated
    public static final AnimatedState animateSceneFloatAsState(ContentScope contentScope, float f, ValueKey valueKey, boolean z, Composer composer, int i, int i2) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1691089762, i, -1, "com.android.compose.animation.scene.animateSceneFloatAsState (AnimateSharedAsState.kt:134)");
        }
        AnimatedState animatedStateAnimateContentFloatAsState = animateContentFloatAsState(contentScope, f, valueKey, z2, composer, i & 8190, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return animatedStateAnimateContentFloatAsState;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0261 A[PHI: r9
  0x0261: PHI (r9v27 boolean) = (r9v25 boolean), (r9v28 boolean) binds: [B:175:0x025f, B:171:0x0259] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> com.android.compose.animation.scene.AnimatedState animateSharedValueAsState(com.android.compose.animation.scene.SceneTransitionLayoutImpl r21, com.android.compose.animation.scene.ContentKey r22, com.android.compose.animation.scene.ElementKey r23, com.android.compose.animation.scene.ValueKey r24, T r25, com.android.compose.animation.scene.SharedValueType r26, boolean r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.AnimateSharedAsStateKt.animateSharedValueAsState(com.android.compose.animation.scene.SceneTransitionLayoutImpl, com.android.compose.animation.scene.ContentKey, com.android.compose.animation.scene.ElementKey, com.android.compose.animation.scene.ValueKey, java.lang.Object, com.android.compose.animation.scene.SharedValueType, boolean, androidx.compose.runtime.Composer, int):com.android.compose.animation.scene.AnimatedState");
    }
}
