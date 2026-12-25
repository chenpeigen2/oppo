package com.android.systemui.keyguard.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class KeyguardTouchHandlingInteractor$scheduleAutomaticMenuHiding$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ KeyguardTouchHandlingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardTouchHandlingInteractor$scheduleAutomaticMenuHiding$1(KeyguardTouchHandlingInteractor keyguardTouchHandlingInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardTouchHandlingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyguardTouchHandlingInteractor$scheduleAutomaticMenuHiding$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardTouchHandlingInteractor$scheduleAutomaticMenuHiding$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v0 long, still in use, count: 1, list:
          (r3v0 long) from 0x0021: INVOKE (r6v2 java.lang.Object) = 
          (r3v0 long)
          (r5v0 'this' com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor$scheduleAutomaticMenuHiding$1 A[IMMUTABLE_TYPE, THIS])
         STATIC call: kotlinx.coroutines.DelayKt.delay(long, kotlin.coroutines.Continuation):java.lang.Object A[MD:(long, kotlin.coroutines.Continuation):java.lang.Object (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:468)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)
            goto L28
        Lf:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L16:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor r6 = r5.this$0
            long r3 = com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor.access$timeOutMs(r6)
            r5.label = r2
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r5)
            if (r6 != r0) goto L28
            return r0
        L28:
            com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor r5 = r5.this$0
            r5.hideMenu()
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor$scheduleAutomaticMenuHiding$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
