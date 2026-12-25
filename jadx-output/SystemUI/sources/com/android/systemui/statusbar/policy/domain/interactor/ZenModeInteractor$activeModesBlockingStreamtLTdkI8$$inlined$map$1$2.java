package com.android.systemui.statusbar.policy.domain.interactor;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$activeModesBlockingStream-tLTdkI8$$inlined$map$1$2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class ZenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ Function1 $isBlockingStream$inlined;
    public /* synthetic */ FlowCollector $this_unsafeFlow;

    /* renamed from: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$activeModesBlockingStream-tLTdkI8$$inlined$map$1$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ZenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$activeModesBlockingStream-tLTdkI8$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$activeModesBlockingStream-tLTdkI8$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$activeModesBlockingStream-tLTdkI8$$inlined$map$1$2$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            java.lang.Object r8 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
            java.lang.Object r8 = r0.L$1
            com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$activeModesBlockingStream-tLTdkI8$$inlined$map$1$2$1 r8 = (com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$1$2.AnonymousClass1) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L8e
        L31:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L38:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
            r2 = r9
            java.util.List r2 = (java.util.List) r2
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L4b:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L6a
            java.lang.Object r5 = r2.next()
            r6 = r5
            com.android.settingslib.notification.modes.ZenMode r6 = (com.android.settingslib.notification.modes.ZenMode) r6
            kotlin.jvm.functions.Function1 r7 = r8.$isBlockingStream$inlined
            java.lang.Object r6 = r7.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L4b
            r4.add(r5)
            goto L4b
        L6a:
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r0.L$1 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$2 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$3 = r8
            r8 = 0
            r0.I$0 = r8
            r0.label = r3
            java.lang.Object r8 = r10.emit(r4, r0)
            if (r8 != r1) goto L8e
            return r1
        L8e:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor$activeModesBlockingStreamtLTdkI8$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
