package com.android.systemui.biometrics.ui.viewmodel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptFallbackViewModel$special$$inlined$map$4$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;

    /* renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel$special$$inlined$map$4$2$1, reason: invalid class name */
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
            return PromptFallbackViewModel$special$$inlined$map$4$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel$special$$inlined$map$4$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel$special$$inlined$map$4$2$1 r0 = (com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel$special$$inlined$map$4$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel$special$$inlined$map$4$2$1 r0 = new com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel$special$$inlined$map$4$2$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            java.lang.Object r4 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            java.lang.Object r4 = r0.L$1
            com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel$special$$inlined$map$4$2$1 r4 = (com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel$special$$inlined$map$4$2.AnonymousClass1) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L97
        L31:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.FlowCollector r4 = r4.$this_unsafeFlow
            r6 = r5
            com.android.systemui.biometrics.shared.model.PromptKind r6 = (com.android.systemui.biometrics.shared.model.PromptKind) r6
            com.android.systemui.biometrics.shared.model.PromptKind$Pin r2 = com.android.systemui.biometrics.shared.model.PromptKind.Pin.INSTANCE
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            if (r2 == 0) goto L4f
            androidx.compose.material.icons.Icons$Filled r6 = androidx.compose.material.icons.Icons.Filled.INSTANCE
            androidx.compose.ui.graphics.vector.ImageVector r6 = androidx.compose.material.icons.filled.PinKt.getPin(r6)
            goto L73
        L4f:
            com.android.systemui.biometrics.shared.model.PromptKind$Password r2 = com.android.systemui.biometrics.shared.model.PromptKind.Password.INSTANCE
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            if (r2 == 0) goto L5e
            androidx.compose.material.icons.Icons$Filled r6 = androidx.compose.material.icons.Icons.Filled.INSTANCE
            androidx.compose.ui.graphics.vector.ImageVector r6 = androidx.compose.material.icons.filled.PasswordKt.getPassword(r6)
            goto L73
        L5e:
            com.android.systemui.biometrics.shared.model.PromptKind$Pattern r2 = com.android.systemui.biometrics.shared.model.PromptKind.Pattern.INSTANCE
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            if (r6 == 0) goto L6d
            androidx.compose.material.icons.Icons$Filled r6 = androidx.compose.material.icons.Icons.Filled.INSTANCE
            androidx.compose.ui.graphics.vector.ImageVector r6 = androidx.compose.material.icons.filled.PatternKt.getPattern(r6)
            goto L73
        L6d:
            androidx.compose.material.icons.Icons$Filled r6 = androidx.compose.material.icons.Icons.Filled.INSTANCE
            androidx.compose.ui.graphics.vector.ImageVector r6 = androidx.compose.material.icons.filled.PasswordKt.getPassword(r6)
        L73:
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r0.L$1 = r2
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$2 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r0.L$3 = r5
            r5 = 0
            r0.I$0 = r5
            r0.label = r3
            java.lang.Object r4 = r4.emit(r6, r0)
            if (r4 != r1) goto L97
            return r1
        L97:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel$special$$inlined$map$4$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
