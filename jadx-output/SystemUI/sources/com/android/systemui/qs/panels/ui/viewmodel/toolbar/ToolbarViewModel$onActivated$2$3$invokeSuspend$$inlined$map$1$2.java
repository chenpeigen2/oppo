package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ ToolbarViewModel this$0;

    /* renamed from: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
            return ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r14
            com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2$1 r0 = (com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2$1 r0 = new com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L32
            java.lang.Object r12 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r12 = (kotlinx.coroutines.flow.FlowCollector) r12
            java.lang.Object r12 = r0.L$1
            com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2$1 r12 = (com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2.AnonymousClass1) r12
            kotlin.ResultKt.throwOnFailure(r14)
            goto L79
        L32:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r3
        L38:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlinx.coroutines.flow.FlowCollector r14 = r12.$this_unsafeFlow
            r2 = r13
            com.android.systemui.qs.footer.domain.model.SecurityButtonConfig r2 = (com.android.systemui.qs.footer.domain.model.SecurityButtonConfig) r2
            if (r2 == 0) goto L55
            com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$1$1$1 r5 = new com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$1$1$1
            com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel r7 = r12.this$0
            java.lang.String r10 = "onSecurityButtonClicked(Landroid/content/Context;Lcom/android/systemui/animation/Expandable;)V"
            r11 = 0
            r6 = 2
            java.lang.Class<com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel> r8 = com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel.class
            java.lang.String r9 = "onSecurityButtonClicked"
            r5.<init>(r6, r7, r8, r9, r10, r11)
            com.android.systemui.qs.footer.ui.viewmodel.FooterActionsSecurityButtonViewModel r3 = com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt.securityButtonViewModel(r2, r5)
        L55:
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r0.L$0 = r12
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r0.L$1 = r12
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r0.L$2 = r12
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r0.L$3 = r12
            r12 = 0
            r0.I$0 = r12
            r0.label = r4
            java.lang.Object r12 = r14.emit(r3, r0)
            if (r12 != r1) goto L79
            return r1
        L79:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel$onActivated$2$3$invokeSuspend$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
