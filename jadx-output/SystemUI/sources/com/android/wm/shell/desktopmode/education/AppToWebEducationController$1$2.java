package com.android.wm.shell.desktopmode.education;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class AppToWebEducationController$1$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ AppToWebEducationController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppToWebEducationController$1$2(AppToWebEducationController appToWebEducationController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = appToWebEducationController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppToWebEducationController$1$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AppToWebEducationController$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (r5.collect(r1, r4) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 == r2) goto L15
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
        L13:
            r4 = 0
            return r4
        L15:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L50
        L19:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L2b
        L1d:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.wm.shell.desktopmode.education.AppToWebEducationController r5 = r4.this$0
            r4.label = r3
            java.lang.Object r5 = com.android.wm.shell.desktopmode.education.AppToWebEducationController.access$isFeatureUsed(r5, r4)
            if (r5 != r0) goto L2b
            goto L4f
        L2b:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L36
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L36:
            com.android.wm.shell.desktopmode.education.AppToWebEducationController r5 = r4.this$0
            com.android.wm.shell.desktopmode.WindowDecorCaptionRepository r5 = com.android.wm.shell.desktopmode.education.AppToWebEducationController.access$getWindowDecorCaptionRepository$p(r5)
            kotlinx.coroutines.flow.MutableSharedFlow r5 = r5.getAppToWebUsageFlow()
            com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$2$1 r1 = new com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$2$1
            com.android.wm.shell.desktopmode.education.AppToWebEducationController r3 = r4.this$0
            r1.<init>()
            r4.label = r2
            java.lang.Object r4 = r5.collect(r1, r4)
            if (r4 != r0) goto L50
        L4f:
            return r0
        L50:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
