package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SystemUIBottomSheetDialog$WindowLayout$ExternalDisplayDialogWindowLayout$calculate$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ SystemUIBottomSheetDialog.WindowLayout.ExternalDisplayDialogWindowLayout this$0;

    /* renamed from: com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$WindowLayout$ExternalDisplayDialogWindowLayout$calculate$$inlined$map$1$2$1, reason: invalid class name */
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
            return SystemUIBottomSheetDialog$WindowLayout$ExternalDisplayDialogWindowLayout$calculate$$inlined$map$1$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$WindowLayout$ExternalDisplayDialogWindowLayout r0 = r6.this$0
            boolean r1 = r8 instanceof com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$WindowLayout$ExternalDisplayDialogWindowLayout$calculate$$inlined$map$1$2.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r8
            com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$WindowLayout$ExternalDisplayDialogWindowLayout$calculate$$inlined$map$1$2$1 r1 = (com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$WindowLayout$ExternalDisplayDialogWindowLayout$calculate$$inlined$map$1$2.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$WindowLayout$ExternalDisplayDialogWindowLayout$calculate$$inlined$map$1$2$1 r1 = new com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$WindowLayout$ExternalDisplayDialogWindowLayout$calculate$$inlined$map$1$2$1
            r1.<init>(r8)
        L1a:
            java.lang.Object r8 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L3a
            if (r3 != r4) goto L33
            java.lang.Object r6 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r1.L$1
            com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$WindowLayout$ExternalDisplayDialogWindowLayout$calculate$$inlined$map$1$2$1 r6 = (com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$WindowLayout$ExternalDisplayDialogWindowLayout$calculate$$inlined$map$1$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L93
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
            r8 = r7
            android.content.res.Configuration r8 = (android.content.res.Configuration) r8
            android.content.Context r3 = com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog.WindowLayout.ExternalDisplayDialogWindowLayout.access$getContext$p(r0)
            android.content.res.Resources r3 = r3.getResources()
            r5 = 2131166128(0x7f0703b0, float:1.7946493E38)
            int r3 = r3.getDimensionPixelSize(r5)
            int r8 = r8.orientation
            r5 = 2
            if (r8 != r5) goto L57
            goto L69
        L57:
            android.content.Context r8 = com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog.WindowLayout.ExternalDisplayDialogWindowLayout.access$getContext$p(r0)
            android.content.res.Resources r8 = r8.getResources()
            r0 = 2131034146(0x7f050022, float:1.7678801E38)
            boolean r8 = r8.getBoolean(r0)
            if (r8 == 0) goto L69
            r3 = -1
        L69:
            com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$WindowLayout$Layout r8 = new com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$WindowLayout$Layout
            r0 = -2
            r8.<init>(r3, r0)
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r1.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r1.L$1 = r0
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r1.L$2 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r1.L$3 = r7
            r7 = 0
            r1.I$0 = r7
            r1.label = r4
            java.lang.Object r6 = r6.emit(r8, r1)
            if (r6 != r2) goto L93
            return r2
        L93:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$WindowLayout$ExternalDisplayDialogWindowLayout$calculate$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
