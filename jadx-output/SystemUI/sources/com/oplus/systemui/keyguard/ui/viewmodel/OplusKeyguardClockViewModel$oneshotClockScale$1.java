package com.oplus.systemui.keyguard.ui.viewmodel;

import dagger.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusKeyguardClockViewModel$oneshotClockScale$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Lazy $oplusPanelKeyguardAnimControllerImpl;
    /* synthetic */ float F$0;
    /* synthetic */ float F$1;
    int label;
    final /* synthetic */ OplusKeyguardClockViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardClockViewModel$oneshotClockScale$1(OplusKeyguardClockViewModel oplusKeyguardClockViewModel, Lazy lazy, Continuation continuation) {
        super(3, continuation);
        this.this$0 = oplusKeyguardClockViewModel;
        this.$oplusPanelKeyguardAnimControllerImpl = lazy;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        OplusKeyguardClockViewModel$oneshotClockScale$1 oplusKeyguardClockViewModel$oneshotClockScale$1 = new OplusKeyguardClockViewModel$oneshotClockScale$1(this.this$0, this.$oplusPanelKeyguardAnimControllerImpl, (Continuation) obj3);
        oplusKeyguardClockViewModel$oneshotClockScale$1.F$0 = fFloatValue;
        oplusKeyguardClockViewModel$oneshotClockScale$1.F$1 = fFloatValue2;
        return oplusKeyguardClockViewModel$oneshotClockScale$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            float r0 = r8.F$0
            float r1 = r8.F$1
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            if (r2 != 0) goto La0
            kotlin.ResultKt.throwOnFailure(r9)
            com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel r9 = r8.this$0
            dagger.Lazy r9 = com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel.access$getOneShotAnimControllerLazy$p(r9)
            java.lang.Object r9 = r9.get()
            com.oplus.systemui.keyguard.oneshot.OneShotAnimController r9 = (com.oplus.systemui.keyguard.oneshot.OneShotAnimController) r9
            com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel r2 = r8.this$0
            dagger.Lazy r2 = com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel.access$getOneShotAnimStateLazy$p(r2)
            java.lang.Object r2 = r2.get()
            com.oplus.systemui.keyguard.oneshot.OneShotAnimState r2 = (com.oplus.systemui.keyguard.oneshot.OneShotAnimState) r2
            com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel r3 = r8.this$0
            dagger.Lazy r3 = com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel.access$getKeyguardStateControllerLazy$p(r3)
            java.lang.Object r3 = r3.get()
            com.android.systemui.statusbar.policy.KeyguardStateController r3 = (com.android.systemui.statusbar.policy.KeyguardStateController) r3
            dagger.Lazy r4 = r8.$oplusPanelKeyguardAnimControllerImpl
            java.lang.Object r4 = r4.get()
            com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl r4 = (com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl) r4
            boolean r2 = r2.isInOneShotAnimScene()
            kotlinx.coroutines.flow.MutableStateFlow r4 = r4.getShadeState()
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r5 = 0
            r6 = 1
            if (r4 != 0) goto L52
            r4 = r6
            goto L53
        L52:
            r4 = r5
        L53:
            boolean r9 = r9.willSupportOneShotForUnlock()
            r7 = 1065353216(0x3f800000, float:1.0)
            if (r9 == 0) goto L6e
            r9 = r3
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r9 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r9
            boolean r9 = r9.mShowing
            if (r9 == 0) goto L6e
            r9 = r3
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r9 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r9
            boolean r9 = r9.mCanDismissLockScreen
            if (r9 == 0) goto L6e
            int r9 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r9 >= 0) goto L6e
            r5 = r6
        L6e:
            com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel r8 = r8.this$0
            r9 = r3
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r9 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r9
            boolean r9 = r9.mKeyguardGoingAway
            boolean r8 = com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel.access$shouldUseAnimScaleForWorkshopAod(r8, r9)
            if (r2 != 0) goto L9b
            if (r4 != 0) goto L9b
            if (r8 == 0) goto L80
            goto L9b
        L80:
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r3 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r3
            boolean r8 = r3.mOccluded
            if (r8 == 0) goto L93
            com.oplus.systemui.aod.display.SmoothTransitionController$Companion r8 = com.oplus.systemui.aod.display.SmoothTransitionController.Companion
            r8.getClass()
            boolean r8 = com.oplus.systemui.aod.display.SmoothTransitionController.isGoingToSleep
            if (r8 != 0) goto L93
            boolean r8 = com.oplus.systemui.aod.display.SmoothTransitionController.isDreaming
            if (r8 == 0) goto L95
        L93:
            if (r5 == 0) goto L97
        L95:
            r1 = r7
            goto L9b
        L97:
            float r1 = android.util.MathUtils.min(r0, r1)
        L9b:
            java.lang.Float r8 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            return r8
        La0:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel$oneshotClockScale$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
