package com.android.systemui.inputmethod.domain.interactor;

import com.android.systemui.inputmethod.data.repository.InputMethodRepository;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class InputMethodInteractor {
    private final InputMethodRepository repository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor$hasMultipleEnabledImesOrSubtypes$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InputMethodInteractor.this.hasMultipleEnabledImesOrSubtypes(0, this);
        }
    }

    public InputMethodInteractor(InputMethodRepository inputMethodRepository) {
        this.repository = inputMethodRepository;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bb, code lost:
    
        if (r10 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object hasMultipleEnabledImesOrSubtypes(int r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor$hasMultipleEnabledImesOrSubtypes$1 r0 = (com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor$hasMultipleEnabledImesOrSubtypes$1 r0 = new com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor$hasMultipleEnabledImesOrSubtypes$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L57
            if (r2 == r5) goto L4d
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L38
            java.lang.Object r8 = r0.L$1
            kotlinx.coroutines.flow.Flow r8 = (kotlinx.coroutines.flow.Flow) r8
            java.lang.Object r8 = r0.L$0
            android.os.UserHandle r8 = (android.os.UserHandle) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lbe
        L38:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L3f:
            int r9 = r0.I$0
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.flow.Flow r2 = (kotlinx.coroutines.flow.Flow) r2
            java.lang.Object r4 = r0.L$0
            android.os.UserHandle r4 = (android.os.UserHandle) r4
            kotlin.ResultKt.throwOnFailure(r10)
            goto L9a
        L4d:
            int r9 = r0.I$0
            java.lang.Object r2 = r0.L$0
            android.os.UserHandle r2 = (android.os.UserHandle) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L73
        L57:
            kotlin.ResultKt.throwOnFailure(r10)
            android.os.UserHandle r10 = android.os.UserHandle.of(r9)
            com.android.systemui.inputmethod.data.repository.InputMethodRepository r2 = r8.repository
            r10.getClass()
            r0.L$0 = r10
            r0.I$0 = r9
            r0.label = r5
            java.lang.Object r2 = r2.enabledInputMethods(r10, r5, r0)
            if (r2 != r1) goto L70
            goto Lbd
        L70:
            r7 = r2
            r2 = r10
            r10 = r7
        L73:
            kotlinx.coroutines.flow.Flow r10 = (kotlinx.coroutines.flow.Flow) r10
            com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor$hasMultipleEnabledImesOrSubtypes$$inlined$filter$1 r6 = new com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor$hasMultipleEnabledImesOrSubtypes$$inlined$filter$1
            r6.<init>()
            r6.$this_unsafeTransform$inlined = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlinx.coroutines.flow.Flow r10 = kotlinx.coroutines.flow.FlowKt.take(r6, r4)
            r0.L$0 = r2
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$1 = r6
            r0.I$0 = r9
            r0.label = r4
            java.lang.Object r4 = kotlinx.coroutines.flow.FlowKt.count(r10, r0)
            if (r4 != r1) goto L96
            goto Lbd
        L96:
            r7 = r2
            r2 = r10
            r10 = r4
            r4 = r7
        L9a:
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            if (r10 > r5) goto Lc8
            com.android.systemui.inputmethod.data.repository.InputMethodRepository r8 = r8.repository
            r4.getClass()
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r0.L$0 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$1 = r10
            r0.I$0 = r9
            r0.label = r3
            java.lang.Object r10 = r8.selectedInputMethodSubtypes(r4, r0)
            if (r10 != r1) goto Lbe
        Lbd:
            return r1
        Lbe:
            java.util.List r10 = (java.util.List) r10
            int r8 = r10.size()
            if (r8 <= r5) goto Lc7
            goto Lc8
        Lc7:
            r5 = 0
        Lc8:
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputmethod.domain.interactor.InputMethodInteractor.hasMultipleEnabledImesOrSubtypes(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object showInputMethodPicker(boolean z, int i, int i2, Continuation continuation) {
        Object objShowInputMethodPicker = this.repository.showInputMethodPicker(z, i, i2, continuation);
        return objShowInputMethodPicker == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objShowInputMethodPicker : Unit.INSTANCE;
    }
}
