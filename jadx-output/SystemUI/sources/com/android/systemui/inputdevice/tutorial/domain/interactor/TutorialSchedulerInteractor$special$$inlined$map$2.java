package com.android.systemui.inputdevice.tutorial.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TutorialSchedulerInteractor$special$$inlined$map$2 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ TutorialSchedulerInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$special$$inlined$map$2$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ TutorialSchedulerInteractor this$0;

        /* renamed from: com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$special$$inlined$map$2$2$1, reason: invalid class name */
        /* loaded from: classes6.dex */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:43:0x01e8, code lost:
        
            if (r7.emit(r5, r3) == r4) goto L44;
         */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0173  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x01b7 A[PHI: r0 r5 r7 r8 r9 r11 r12 r16
  0x01b7: PHI (r0v8 int) = (r0v5 int), (r0v5 int), (r0v14 int) binds: [B:40:0x01b4, B:38:0x0175, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x01b7: PHI (r5v13 com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType) = 
  (r5v10 com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType)
  (r5v10 com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType)
  (r5v17 com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$TutorialType)
 binds: [B:40:0x01b4, B:38:0x0175, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x01b7: PHI (r7v6 kotlinx.coroutines.flow.FlowCollector) = 
  (r7v4 kotlinx.coroutines.flow.FlowCollector)
  (r7v4 kotlinx.coroutines.flow.FlowCollector)
  (r7v12 kotlinx.coroutines.flow.FlowCollector)
 binds: [B:40:0x01b4, B:38:0x0175, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x01b7: PHI (r8v8 kotlinx.coroutines.flow.FlowCollector) = 
  (r8v5 kotlinx.coroutines.flow.FlowCollector)
  (r8v5 kotlinx.coroutines.flow.FlowCollector)
  (r8v12 kotlinx.coroutines.flow.FlowCollector)
 binds: [B:40:0x01b4, B:38:0x0175, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x01b7: PHI (r9v7 java.lang.Object) = (r9v4 java.lang.Object), (r9v4 java.lang.Object), (r9v13 java.lang.Object) binds: [B:40:0x01b4, B:38:0x0175, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x01b7: PHI (r11v6 kotlin.coroutines.Continuation) = (r11v3 kotlin.coroutines.Continuation), (r11v3 kotlin.coroutines.Continuation), (r11v13 kotlin.coroutines.Continuation) binds: [B:40:0x01b4, B:38:0x0175, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x01b7: PHI (r12v6 java.lang.Object) = (r12v3 java.lang.Object), (r12v3 java.lang.Object), (r12v12 java.lang.Object) binds: [B:40:0x01b4, B:38:0x0175, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x01b7: PHI (r16v4 com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor) = 
  (r16v2 com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor)
  (r16v2 com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor)
  (r16v6 com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor)
 binds: [B:40:0x01b4, B:38:0x0175, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r19, kotlin.coroutines.Continuation r20) {
            /*
                Method dump skipped, instructions count: 494
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.domain.interactor.TutorialSchedulerInteractor$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        TutorialSchedulerInteractor tutorialSchedulerInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = tutorialSchedulerInteractor;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
