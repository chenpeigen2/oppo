package com.android.systemui.communal.ui.viewmodel;

import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalAppWidgetViewModel$onActivated$2$1 implements FlowCollector {
    public /* synthetic */ CommunalAppWidgetViewModel this$0;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        if (com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel.access$handleSetListener(r0, r6, r2, r1) == r8) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0096, code lost:
    
        if (com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel.access$handleUpdateSize(r0, r2, r6, r1) == r8) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(com.android.systemui.communal.ui.viewmodel.Request r7, kotlin.coroutines.Continuation r8) throws java.lang.Exception {
        /*
            r6 = this;
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel r0 = r6.this$0
            boolean r1 = r8 instanceof com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$2$1$emit$1
            if (r1 == 0) goto L15
            r1 = r8
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$2$1$emit$1 r1 = (com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$2$1$emit$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$2$1$emit$1 r1 = new com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$2$1$emit$1
            r1.<init>(r6, r8)
        L1a:
            java.lang.Object r6 = r1.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r1.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L41
            if (r2 == r5) goto L39
            if (r2 != r4) goto L33
            java.lang.Object r7 = r1.L$0
            com.android.systemui.communal.ui.viewmodel.Request r7 = (com.android.systemui.communal.ui.viewmodel.Request) r7
            kotlin.ResultKt.throwOnFailure(r6)
            goto L99
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L39:
            java.lang.Object r7 = r1.L$0
            com.android.systemui.communal.ui.viewmodel.Request r7 = (com.android.systemui.communal.ui.viewmodel.Request) r7
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L65
            goto L77
        L41:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r7 instanceof com.android.systemui.communal.ui.viewmodel.SetListener
            if (r6 == 0) goto L7b
            r6 = r7
            com.android.systemui.communal.ui.viewmodel.SetListener r6 = (com.android.systemui.communal.ui.viewmodel.SetListener) r6     // Catch: java.lang.Exception -> L65
            int r6 = r6.getAppWidgetId()     // Catch: java.lang.Exception -> L65
            r2 = r7
            com.android.systemui.communal.ui.viewmodel.SetListener r2 = (com.android.systemui.communal.ui.viewmodel.SetListener) r2     // Catch: java.lang.Exception -> L65
            android.appwidget.AppWidgetHost$AppWidgetHostListener r2 = r2.getListener()     // Catch: java.lang.Exception -> L65
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Exception -> L65
            r1.L$0 = r7     // Catch: java.lang.Exception -> L65
            r1.label = r5     // Catch: java.lang.Exception -> L65
            java.lang.Object r6 = com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel.access$handleSetListener(r0, r6, r2, r1)     // Catch: java.lang.Exception -> L65
            if (r6 != r8) goto L77
            goto L98
        L65:
            r6 = move-exception
            boolean r7 = com.android.systemui.communal.widgets.ExceptionExtKt.isBinderSizeError(r6)
            if (r7 == 0) goto L7a
            java.lang.String r7 = "CommunalAppWidgetViewModel"
            java.lang.String r8 = "could not set listener"
            int r6 = android.util.Log.e(r7, r8, r6)
            kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
        L77:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L7a:
            throw r6
        L7b:
            boolean r6 = r7 instanceof com.android.systemui.communal.ui.viewmodel.UpdateSize
            if (r6 == 0) goto L9c
            r6 = r7
            com.android.systemui.communal.ui.viewmodel.UpdateSize r6 = (com.android.systemui.communal.ui.viewmodel.UpdateSize) r6
            android.util.SizeF r2 = r6.getSize()
            android.appwidget.AppWidgetHostView r6 = r6.getView()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r1.L$0 = r7
            r1.label = r4
            java.lang.Object r6 = com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel.access$handleUpdateSize(r0, r2, r6, r1)
            if (r6 != r8) goto L99
        L98:
            return r8
        L99:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L9c:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.viewmodel.CommunalAppWidgetViewModel$onActivated$2$1.emit(com.android.systemui.communal.ui.viewmodel.Request, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
