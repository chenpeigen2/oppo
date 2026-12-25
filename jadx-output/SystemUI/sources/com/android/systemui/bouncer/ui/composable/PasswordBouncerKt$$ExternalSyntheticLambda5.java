package com.android.systemui.bouncer.ui.composable;

import com.android.compose.animation.scene.ContentScope;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PasswordBouncerKt$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ ContentScope f$0;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke() {
        /*
            r7 = this;
            com.android.compose.animation.scene.ContentScope r7 = r7.f$0
            com.android.compose.animation.scene.SceneTransitionLayoutState r7 = r7.getLayoutState()
            com.android.compose.animation.scene.content.state.TransitionState r7 = r7.getTransitionState()
            com.android.compose.animation.scene.OverlayKey r0 = com.android.systemui.scene.shared.model.Overlays.Bouncer
            boolean r1 = r7.isIdle(r0)
            r2 = 1
            if (r1 == 0) goto L14
            goto L51
        L14:
            boolean r1 = r7 instanceof com.android.compose.animation.scene.content.state.TransitionState.Transition
            r3 = 0
            if (r1 == 0) goto L1d
            r1 = r7
            com.android.compose.animation.scene.content.state.TransitionState$Transition r1 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r1
            goto L1e
        L1d:
            r1 = r3
        L1e:
            r4 = 4604930618986332160(0x3fe8000000000000, double:0.75)
            if (r1 == 0) goto L3b
            boolean r6 = com.android.compose.animation.scene.content.state.TransitionState.isTransitioning$default(r1, r3, r0, r2)
            if (r6 != r2) goto L3b
            com.android.compose.animation.scene.content.state.TransitionState$Transition r7 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r7
            boolean r0 = r7.isInitiatedByUserInput()
            if (r0 == 0) goto L31
            goto L50
        L31:
            float r7 = r7.getProgress()
            double r0 = (double) r7
            int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r7 < 0) goto L50
            goto L51
        L3b:
            if (r1 == 0) goto L50
            r6 = 2
            boolean r0 = com.android.compose.animation.scene.content.state.TransitionState.isTransitioning$default(r1, r0, r3, r6)
            if (r0 != r2) goto L50
            com.android.compose.animation.scene.content.state.TransitionState$Transition r7 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r7
            float r7 = r7.getProgress()
            double r0 = (double) r7
            int r7 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r7 >= 0) goto L50
            goto L51
        L50:
            r2 = 0
        L51:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PasswordBouncerKt$$ExternalSyntheticLambda5.invoke():java.lang.Object");
    }
}
