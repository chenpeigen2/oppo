package com.android.systemui.keyguard.domain.interactor.scenetransition;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LockscreenSceneTransitionInteractor$listenForSceneTransitionProgress$1$$ExternalSyntheticLambda0 implements Function2 {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
        /*
            r1 = this;
            com.android.compose.animation.scene.ObservableTransitionState r2 = (com.android.compose.animation.scene.ObservableTransitionState) r2
            com.android.compose.animation.scene.ObservableTransitionState r3 = (com.android.compose.animation.scene.ObservableTransitionState) r3
            boolean r1 = r2 instanceof com.android.compose.animation.scene.ObservableTransitionState.Idle
            if (r1 == 0) goto L2d
            boolean r1 = r3 instanceof com.android.compose.animation.scene.ObservableTransitionState.Idle
            if (r1 == 0) goto L57
            com.android.compose.animation.scene.ObservableTransitionState$Idle r3 = (com.android.compose.animation.scene.ObservableTransitionState.Idle) r3
            com.android.compose.animation.scene.SceneKey r1 = r3.getCurrentScene()
            com.android.compose.animation.scene.ObservableTransitionState$Idle r2 = (com.android.compose.animation.scene.ObservableTransitionState.Idle) r2
            com.android.compose.animation.scene.SceneKey r0 = r2.getCurrentScene()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r1 == 0) goto L57
            java.util.Set r1 = r3.getCurrentOverlays()
            java.util.Set r2 = r2.getCurrentOverlays()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L57
            goto L55
        L2d:
            boolean r1 = r2 instanceof com.android.compose.animation.scene.ObservableTransitionState.Transition
            if (r1 == 0) goto L5d
            boolean r1 = r3 instanceof com.android.compose.animation.scene.ObservableTransitionState.Transition
            if (r1 == 0) goto L57
            com.android.compose.animation.scene.ObservableTransitionState$Transition r3 = (com.android.compose.animation.scene.ObservableTransitionState.Transition) r3
            com.android.compose.animation.scene.ContentKey r1 = r3.getFromContent()
            com.android.compose.animation.scene.ObservableTransitionState$Transition r2 = (com.android.compose.animation.scene.ObservableTransitionState.Transition) r2
            com.android.compose.animation.scene.ContentKey r0 = r2.getFromContent()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r1 == 0) goto L57
            com.android.compose.animation.scene.ContentKey r1 = r3.getToContent()
            com.android.compose.animation.scene.ContentKey r2 = r2.getToContent()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L57
        L55:
            r1 = 1
            goto L58
        L57:
            r1 = 0
        L58:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L5d:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$listenForSceneTransitionProgress$1$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
