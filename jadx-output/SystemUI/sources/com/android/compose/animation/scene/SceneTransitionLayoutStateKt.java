package com.android.compose.animation.scene;

import androidx.compose.material3.MotionScheme;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SceneTransitionLayoutStateKt {
    private static final String TAG = "SceneTransitionLayoutState";

    public static final HoistedSceneTransitionLayoutState HoistedSceneTransitionLayoutState(SceneKey sceneKey, Set<OverlayKey> set, Function1 function1, Function1 function12, Function1 function13, Function2 function2, Function1 function14, Function1 function15, Function1 function16, boolean z) {
        return new HoistedSceneTransitionLayoutStateImpl(sceneKey, set, function1, function12, function13, function2, function14, function15, function16, z);
    }

    @Deprecated
    public static final MutableSceneTransitionLayoutState MutableSceneTransitionLayoutState(SceneKey sceneKey, MotionScheme motionScheme, SceneTransitions sceneTransitions, Set<OverlayKey> set, Function1 function1, Function1 function12, Function1 function13, Function2 function2, Function1 function14, Function1 function15, Function1 function16, boolean z) {
        SceneTransitionLayoutStateKt$MutableSceneTransitionLayoutState$uiDelegate$1 sceneTransitionLayoutStateKt$MutableSceneTransitionLayoutState$uiDelegate$1 = new SceneTransitionLayoutStateKt$MutableSceneTransitionLayoutState$uiDelegate$1();
        sceneTransitionLayoutStateKt$MutableSceneTransitionLayoutState$uiDelegate$1.transitions = sceneTransitions;
        sceneTransitionLayoutStateKt$MutableSceneTransitionLayoutState$uiDelegate$1.motionScheme = motionScheme;
        VarHandle.storeStoreFence();
        SceneTransitionLayoutStateKt$$ExternalSyntheticLambda0 sceneTransitionLayoutStateKt$$ExternalSyntheticLambda0 = new SceneTransitionLayoutStateKt$$ExternalSyntheticLambda0(0);
        sceneTransitionLayoutStateKt$$ExternalSyntheticLambda0.f$0 = sceneTransitionLayoutStateKt$MutableSceneTransitionLayoutState$uiDelegate$1;
        VarHandle.storeStoreFence();
        return new MutableSceneTransitionLayoutStateImpl(sceneKey, set, function1, function12, function13, function2, function14, function15, function16, z, sceneTransitionLayoutStateKt$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0287  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.android.compose.animation.scene.MutableSceneTransitionLayoutState rememberMutableSceneTransitionLayoutState(com.android.compose.animation.scene.SceneKey r20, com.android.compose.animation.scene.SceneTransitions r21, java.util.Set<com.android.compose.animation.scene.OverlayKey> r22, kotlin.jvm.functions.Function1 r23, kotlin.jvm.functions.Function1 r24, kotlin.jvm.functions.Function1 r25, kotlin.jvm.functions.Function2 r26, kotlin.jvm.functions.Function1 r27, kotlin.jvm.functions.Function1 r28, kotlin.jvm.functions.Function1 r29, boolean r30, androidx.compose.runtime.Composer r31, int r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.SceneTransitionLayoutStateKt.rememberMutableSceneTransitionLayoutState(com.android.compose.animation.scene.SceneKey, com.android.compose.animation.scene.SceneTransitions, java.util.Set, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.Composer, int, int, int):com.android.compose.animation.scene.MutableSceneTransitionLayoutState");
    }
}
