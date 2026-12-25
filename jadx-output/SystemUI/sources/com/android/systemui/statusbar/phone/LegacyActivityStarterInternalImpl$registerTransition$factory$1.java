package com.android.systemui.statusbar.phone;

import android.content.ComponentName;
import com.android.systemui.animation.ActivityTransitionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LegacyActivityStarterInternalImpl$registerTransition$factory$1 extends ActivityTransitionAnimator.ControllerFactory {
    public final /* synthetic */ ActivityTransitionAnimator.ControllerFactory $controllerFactory;
    public final /* synthetic */ LegacyActivityStarterInternalImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyActivityStarterInternalImpl$registerTransition$factory$1(ActivityTransitionAnimator.ControllerFactory controllerFactory, LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num, Integer num2) {
        super(transitionCookie, componentName, num, num2);
        this.$controllerFactory = controllerFactory;
        this.this$0 = legacyActivityStarterInternalImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.animation.ActivityTransitionAnimator.ControllerFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createController(boolean r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.statusbar.phone.LegacyActivityStarterInternalImpl$registerTransition$factory$1$createController$1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.statusbar.phone.LegacyActivityStarterInternalImpl$registerTransition$factory$1$createController$1 r0 = (com.android.systemui.statusbar.phone.LegacyActivityStarterInternalImpl$registerTransition$factory$1$createController$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.phone.LegacyActivityStarterInternalImpl$registerTransition$factory$1$createController$1 r0 = new com.android.systemui.statusbar.phone.LegacyActivityStarterInternalImpl$registerTransition$factory$1$createController$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r7)
            goto L40
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.Z$0 = r6
            r0.label = r4
            com.android.systemui.animation.ActivityTransitionAnimator$ControllerFactory r7 = r5.$controllerFactory
            java.lang.Object r7 = r7.createController(r6, r0)
            if (r7 != r1) goto L40
            return r1
        L40:
            com.android.systemui.animation.ActivityTransitionAnimator$Controller r7 = (com.android.systemui.animation.ActivityTransitionAnimator.Controller) r7
            android.view.ViewGroup r6 = r7.getTransitionContainer()
            android.view.View r6 = r6.getRootView()
            com.android.systemui.statusbar.phone.LegacyActivityStarterInternalImpl r5 = r5.this$0
            com.android.systemui.statusbar.window.StatusBarWindowControllerStore r5 = com.android.systemui.statusbar.phone.LegacyActivityStarterInternalImpl.access$getStatusBarWindowControllerStore$p(r5)
            android.content.Context r0 = r6.getContext()
            int r0 = r0.getDisplayId()
            java.lang.Object r5 = r5.forDisplay(r0)
            com.android.systemui.statusbar.window.StatusBarWindowController r5 = (com.android.systemui.statusbar.window.StatusBarWindowController) r5
            if (r5 == 0) goto L66
            com.android.systemui.statusbar.window.StatusBarWindowControllerImpl r5 = (com.android.systemui.statusbar.window.StatusBarWindowControllerImpl) r5
            java.util.Optional r3 = r5.wrapAnimationControllerIfInStatusBar(r6, r7)
        L66:
            if (r3 == 0) goto L78
            boolean r5 = r3.isPresent()
            if (r5 != r4) goto L78
            java.lang.Object r5 = r3.get()
            r5.getClass()
            com.android.systemui.animation.ActivityTransitionAnimator$Controller r5 = (com.android.systemui.animation.ActivityTransitionAnimator.Controller) r5
            return r5
        L78:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.LegacyActivityStarterInternalImpl$registerTransition$factory$1.createController(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
