package com.android.systemui.keyguard.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class InWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ InWindowLauncherUnlockAnimationInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1(InWindowLauncherUnlockAnimationInteractor inWindowLauncherUnlockAnimationInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = inWindowLauncherUnlockAnimationInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new InWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
        /*
            r2 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r2.label
            r1 = 0
            if (r0 != 0) goto L4f
            kotlin.ResultKt.throwOnFailure(r3)
            com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor r3 = r2.this$0
            com.android.systemui.keyguard.data.repository.InWindowLauncherUnlockAnimationRepository r3 = com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor.access$getRepository$p(r3)
            com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor r0 = r2.this$0
            com.android.systemui.keyguard.data.repository.InWindowLauncherUnlockAnimationRepository r0 = com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor.access$getRepository$p(r0)
            kotlinx.coroutines.flow.MutableStateFlow r0 = r0.getLauncherActivityClass()
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L48
            com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor r2 = r2.this$0
            com.android.systemui.shared.system.ActivityManagerWrapper r2 = com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor.access$getActivityManager$p(r2)
            android.app.ActivityManager$RunningTaskInfo r2 = r2.getRunningTask()
            if (r2 == 0) goto L41
            android.content.ComponentName r2 = r2.topActivity
            if (r2 == 0) goto L41
            java.lang.String r2 = r2.getClassName()
            if (r2 == 0) goto L41
            boolean r2 = r2.equals(r0)
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
        L41:
            if (r1 == 0) goto L48
            boolean r2 = r1.booleanValue()
            goto L49
        L48:
            r2 = 0
        L49:
            r3.setIsLauncherUnderneath(r2)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L4f:
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.InWindowLauncherUnlockAnimationInteractor$updateIsLauncherUnderneath$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
