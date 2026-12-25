package com.android.systemui.communal.widgets;

import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1 implements WidgetConfigurator {
    public /* synthetic */ IGlanceableHubWidgetManagerService.IConfigureWidgetCallback $callback;
    public /* synthetic */ GlanceableHubWidgetManagerService this$0;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.communal.widgets.WidgetConfigurator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object configureWidget(int r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$configureWidget$1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$configureWidget$1 r0 = (com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$configureWidget$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$configureWidget$1 r0 = new com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$configureWidget$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L34
            java.lang.Object r7 = r0.L$1
            com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$resultReceiver$1 r7 = (com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$resultReceiver$1) r7
            java.lang.Object r7 = r0.L$0
            kotlinx.coroutines.CompletableDeferred r7 = (kotlinx.coroutines.CompletableDeferred) r7
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: android.os.RemoteException -> L32
            goto L62
        L32:
            r7 = move-exception
            goto L69
        L34:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CompletableDeferred r8 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred(r3)     // Catch: android.os.RemoteException -> L32
            com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$resultReceiver$1 r2 = new com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$resultReceiver$1     // Catch: android.os.RemoteException -> L32
            r2.<init>()     // Catch: android.os.RemoteException -> L32
            com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService$IConfigureWidgetCallback r5 = r6.$callback     // Catch: android.os.RemoteException -> L32
            r5.onConfigureWidget(r7, r2)     // Catch: android.os.RemoteException -> L32
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: android.os.RemoteException -> L32
            r0.L$0 = r5     // Catch: android.os.RemoteException -> L32
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)     // Catch: android.os.RemoteException -> L32
            r0.L$1 = r2     // Catch: android.os.RemoteException -> L32
            r0.I$0 = r7     // Catch: android.os.RemoteException -> L32
            r0.label = r4     // Catch: android.os.RemoteException -> L32
            java.lang.Object r8 = r8.await(r0)     // Catch: android.os.RemoteException -> L32
            if (r8 != r1) goto L62
            return r1
        L62:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: android.os.RemoteException -> L32
            boolean r6 = r8.booleanValue()     // Catch: android.os.RemoteException -> L32
            goto L91
        L69:
            com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService r6 = r6.this$0
            com.android.systemui.log.core.Logger r6 = com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService.access$getLogger$p(r6)
            com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 r8 = new com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0
            r8.<init>(r4)
            com.android.systemui.log.core.LogLevel r0 = com.android.systemui.log.core.LogLevel.ERROR
            com.android.systemui.log.core.MessageBuffer r1 = r6.getBuffer()
            java.lang.String r2 = r6.getTag()
            com.android.systemui.log.core.LogMessage r8 = r1.obtain(r2, r0, r8, r3)
            java.lang.String r7 = r7.getLocalizedMessage()
            r8.setStr1(r7)
            com.android.systemui.log.core.MessageBuffer r6 = r6.getBuffer()
            r6.commit(r8)
            r6 = 0
        L91:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.widgets.GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1.configureWidget(int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
