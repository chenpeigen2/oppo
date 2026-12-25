package com.oplus.systemui.notification.lockscreen;

import com.android.systemui.power.shared.model.WakefulnessModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class OplusNotificationCapsuleInteractorImpl$keyguardNotificationCapsule$5 extends SuspendLambda implements Function6 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    int label;
    final /* synthetic */ OplusNotificationCapsuleInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusNotificationCapsuleInteractorImpl$keyguardNotificationCapsule$5(OplusNotificationCapsuleInteractorImpl oplusNotificationCapsuleInteractorImpl, Continuation continuation) {
        super(6, continuation);
        this.this$0 = oplusNotificationCapsuleInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
        OplusNotificationCapsuleInteractorImpl$keyguardNotificationCapsule$5 oplusNotificationCapsuleInteractorImpl$keyguardNotificationCapsule$5 = new OplusNotificationCapsuleInteractorImpl$keyguardNotificationCapsule$5(this.this$0, (Continuation) obj6);
        oplusNotificationCapsuleInteractorImpl$keyguardNotificationCapsule$5.L$0 = (WakefulnessModel) obj;
        oplusNotificationCapsuleInteractorImpl$keyguardNotificationCapsule$5.Z$0 = zBooleanValue;
        oplusNotificationCapsuleInteractorImpl$keyguardNotificationCapsule$5.Z$1 = zBooleanValue2;
        oplusNotificationCapsuleInteractorImpl$keyguardNotificationCapsule$5.Z$2 = zBooleanValue3;
        oplusNotificationCapsuleInteractorImpl$keyguardNotificationCapsule$5.Z$3 = zBooleanValue4;
        return oplusNotificationCapsuleInteractorImpl$keyguardNotificationCapsule$5.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.L$0
            com.android.systemui.power.shared.model.WakefulnessModel r0 = (com.android.systemui.power.shared.model.WakefulnessModel) r0
            boolean r1 = r12.Z$0
            boolean r2 = r12.Z$1
            boolean r3 = r12.Z$2
            boolean r4 = r12.Z$3
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r12.label
            if (r5 != 0) goto Ld2
            kotlin.ResultKt.throwOnFailure(r13)
            com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl r13 = r12.this$0
            com.android.systemui.shade.data.repository.ShadeRepository r13 = com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl.access$getShadeRepository$p(r13)
            kotlinx.coroutines.flow.StateFlow r13 = r13.getLockscreenShadeExpansion()
            java.lang.Object r13 = r13.getValue()
            java.lang.Number r13 = (java.lang.Number) r13
            float r13 = r13.floatValue()
            r5 = 0
            int r5 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            r6 = 0
            r7 = 1
            if (r5 != 0) goto L33
            r5 = r7
            goto L34
        L33:
            r5 = r6
        L34:
            if (r2 == 0) goto L3a
            if (r5 == 0) goto L3a
            r5 = r7
            goto L3b
        L3a:
            r5 = r6
        L3b:
            com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl r8 = r12.this$0
            dagger.Lazy r8 = com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl.access$getLockScreenExtStateController$p(r8)
            java.lang.Object r8 = r8.get()
            com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager r8 = (com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager) r8
            boolean r8 = r8.isImmersiveState()
            com.android.systemui.util.SeparateModeHelper r9 = com.android.systemui.util.SeparateModeHelper.INSTANCE
            boolean r9 = r9.getSeparateMode()
            boolean r10 = r0.isAwake()
            if (r10 != 0) goto L78
            com.oplus.systemui.aod.display.SmoothTransitionController$Companion r10 = com.oplus.systemui.aod.display.SmoothTransitionController.Companion
            com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl r11 = r12.this$0
            android.content.Context r11 = com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl.access$getContext$p(r11)
            boolean r11 = r10.isPanoramicAodEnable(r11)
            if (r11 != 0) goto L78
            com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl r12 = r12.this$0
            android.content.Context r12 = com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl.access$getContext$p(r12)
            com.oplus.systemui.aod.display.SmoothTransitionController r12 = r10.getInstance(r12)
            boolean r12 = r12.isWorkShopAod()
            if (r12 == 0) goto L76
            goto L78
        L76:
            r12 = r6
            goto L79
        L78:
            r12 = r7
        L79:
            if (r5 == 0) goto L81
            if (r9 != 0) goto L7f
            if (r8 != 0) goto L81
        L7f:
            r5 = r7
            goto L82
        L81:
            r5 = r6
        L82:
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r8 == 0) goto Lc2
            java.lang.String r8 = "Keyguard"
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r8)
            if (r8 == 0) goto Lc2
            boolean r0 = r0.isAwake()
            java.lang.String r8 = ", isAllowShowInOff="
            java.lang.String r9 = ", isKeyguardShowing="
            java.lang.String r10 = "keyguardNotificationCapsule: detailedWakefulness isAwake="
            java.lang.StringBuilder r0 = androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0.m(r10, r8, r9, r0, r12)
            java.lang.String r8 = ", isQuickSettingsVisible="
            java.lang.String r9 = ", lockscreenShadeExpansion="
            com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0.m(r8, r9, r0, r1, r2)
            r0.append(r13)
            java.lang.String r13 = ", isKeyguardToNtfCenterComplete="
            r0.append(r13)
            r0.append(r3)
            java.lang.String r13 = ", forceHide="
            r0.append(r13)
            java.lang.String r13 = ", hideCapsuleForQsVisible="
            java.lang.String r2 = "OplusNotificationCapsuleInteractor-->"
            java.lang.String r13 = com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(r13, r2, r0, r4, r5)
            java.lang.String r0 = "SystemUi--Keyguard"
            android.util.Log.d(r0, r13)
        Lc2:
            if (r12 == 0) goto Lcd
            if (r1 == 0) goto Lcd
            if (r5 != 0) goto Lcd
            if (r3 != 0) goto Lcd
            if (r4 != 0) goto Lcd
            r6 = r7
        Lcd:
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r12
        Ld2:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            r12 = 0
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl$keyguardNotificationCapsule$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
