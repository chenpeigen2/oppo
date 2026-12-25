package com.android.systemui.statusbar.notification.stack.domain.interactor;

import com.android.systemui.util.kotlin.WithPrev;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class HideNotificationsInteractor$waitForDisplaySwitchFinish$2$waitForDisplaySwitchOrAnimation$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ WithPrev $screenSizeChange;
    int label;
    final /* synthetic */ HideNotificationsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HideNotificationsInteractor$waitForDisplaySwitchFinish$2$waitForDisplaySwitchOrAnimation$1(HideNotificationsInteractor hideNotificationsInteractor, WithPrev withPrev, Continuation continuation) {
        super(1, continuation);
        this.this$0 = hideNotificationsInteractor;
        this.$screenSizeChange = withPrev;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new HideNotificationsInteractor$waitForDisplaySwitchFinish$2$waitForDisplaySwitchOrAnimation$1(this.this$0, this.$screenSizeChange, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((HideNotificationsInteractor$waitForDisplaySwitchFinish$2$waitForDisplaySwitchOrAnimation$1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
    
        if (r6.waitForTransitionFinish(r5) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        if (com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor.access$waitForScreenTurnedOn(r1, r5) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L20
            if (r1 == r4) goto L1c
            if (r1 == r3) goto L11
            if (r1 != r2) goto L15
        L11:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L50
        L15:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L1c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L30
        L20:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor r6 = r5.this$0
            com.android.systemui.util.kotlin.WithPrev r1 = r5.$screenSizeChange
            r5.label = r4
            java.lang.Object r6 = com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor.access$shouldWaitForAnimationEnd(r6, r1, r5)
            if (r6 != r0) goto L30
            goto L4f
        L30:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor r1 = r5.this$0
            if (r6 == 0) goto L47
            com.android.systemui.unfold.domain.interactor.UnfoldTransitionInteractor r6 = com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor.access$getUnfoldTransitionInteractor$p(r1)
            r5.label = r3
            java.lang.Object r5 = r6.waitForTransitionFinish(r5)
            if (r5 != r0) goto L50
            goto L4f
        L47:
            r5.label = r2
            java.lang.Object r5 = com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor.access$waitForScreenTurnedOn(r1, r5)
            if (r5 != r0) goto L50
        L4f:
            return r0
        L50:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.domain.interactor.HideNotificationsInteractor$waitForDisplaySwitchFinish$2$waitForDisplaySwitchOrAnimation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
