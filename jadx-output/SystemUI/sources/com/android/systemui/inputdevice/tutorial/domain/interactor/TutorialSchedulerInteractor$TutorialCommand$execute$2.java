package com.android.systemui.inputdevice.tutorial.domain.interactor;

import java.io.PrintWriter;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class TutorialSchedulerInteractor$TutorialCommand$execute$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ PrintWriter $pw;
    Object L$0;
    int label;
    final /* synthetic */ TutorialSchedulerInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TutorialSchedulerInteractor$TutorialCommand$execute$2(TutorialSchedulerInteractor tutorialSchedulerInteractor, PrintWriter printWriter, Continuation continuation) {
        super(2, continuation);
        this.$pw = printWriter;
        this.this$0 = tutorialSchedulerInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TutorialSchedulerInteractor$TutorialCommand$execute$2(this.this$0, this.$pw, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TutorialSchedulerInteractor$TutorialCommand$execute$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007c A[PHI: r1 r7
  0x007c: PHI (r1v6 java.io.PrintWriter) = (r1v3 java.io.PrintWriter), (r1v9 java.io.PrintWriter) binds: [B:16:0x0079, B:10:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x007c: PHI (r7v8 java.lang.Object) = (r7v7 java.lang.Object), (r7v0 java.lang.Object) binds: [B:16:0x0079, B:10:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0095 A[PHI: r1 r7
  0x0095: PHI (r1v10 java.io.PrintWriter) = (r1v7 java.io.PrintWriter), (r1v13 java.io.PrintWriter) binds: [B:19:0x0092, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r7v12 java.lang.Object) = (r7v11 java.lang.Object), (r7v0 java.lang.Object) binds: [B:19:0x0092, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae A[PHI: r1 r7
  0x00ae: PHI (r1v14 java.io.PrintWriter) = (r1v11 java.io.PrintWriter), (r1v17 java.io.PrintWriter) binds: [B:22:0x00ab, B:8:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x00ae: PHI (r7v16 java.lang.Object) = (r7v15 java.lang.Object), (r7v0 java.lang.Object) binds: [B:22:0x00ab, B:8:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c9 A[PHI: r1 r7
  0x00c9: PHI (r1v18 java.io.PrintWriter) = (r1v15 java.io.PrintWriter), (r1v23 java.io.PrintWriter) binds: [B:25:0x00c6, B:7:0x001d] A[DONT_GENERATE, DONT_INLINE]
  0x00c9: PHI (r7v20 java.lang.Object) = (r7v19 java.lang.Object), (r7v0 java.lang.Object) binds: [B:25:0x00c6, B:7:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialCommand$execute$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
