package com.android.compose.animation;

import android.view.ViewGroupOverlay;
import androidx.compose.ui.platform.ComposeView;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda11 implements Function1 {
    public /* synthetic */ ViewGroupOverlay f$0;
    public /* synthetic */ ComposeView f$1;
    public /* synthetic */ ExpandableControllerImpl f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewGroupOverlay viewGroupOverlay = this.f$0;
        ComposeView composeView = this.f$1;
        ExpandableControllerImpl expandableControllerImpl = this.f$2;
        Function1 function1 = this.f$3;
        viewGroupOverlay.add(composeView);
        TransitionAnimator.State animatorState = expandableControllerImpl.getAnimatorState();
        if (animatorState == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("AnimatedContentInOverlay shouldn't be composed with null animatorState.");
            return null;
        }
        ExpandableKt.measureAndLayoutComposeViewInOverlay(composeView, animatorState);
        function1.invoke(composeView);
        ExpandableKt$AnimatedContentInOverlay_vzil_yM$lambda$52$lambda$51$$inlined$onDispose$1 expandableKt$AnimatedContentInOverlay_vzil_yM$lambda$52$lambda$51$$inlined$onDispose$1 = new ExpandableKt$AnimatedContentInOverlay_vzil_yM$lambda$52$lambda$51$$inlined$onDispose$1();
        expandableKt$AnimatedContentInOverlay_vzil_yM$lambda$52$lambda$51$$inlined$onDispose$1.$composeViewInOverlay$inlined = composeView;
        expandableKt$AnimatedContentInOverlay_vzil_yM$lambda$52$lambda$51$$inlined$onDispose$1.$overlay$inlined = viewGroupOverlay;
        expandableKt$AnimatedContentInOverlay_vzil_yM$lambda$52$lambda$51$$inlined$onDispose$1.$onOverlayComposeViewChanged$inlined = function1;
        VarHandle.storeStoreFence();
        return expandableKt$AnimatedContentInOverlay_vzil_yM$lambda$52$lambda$51$$inlined$onDispose$1;
    }
}
