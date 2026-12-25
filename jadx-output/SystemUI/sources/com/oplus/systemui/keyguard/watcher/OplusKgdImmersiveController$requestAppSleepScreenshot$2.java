package com.oplus.systemui.keyguard.watcher;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusKgdImmersiveController$requestAppSleepScreenshot$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $token;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ OplusKgdImmersiveController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKgdImmersiveController$requestAppSleepScreenshot$2(OplusKgdImmersiveController oplusKgdImmersiveController, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusKgdImmersiveController;
        this.$token = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusKgdImmersiveController$requestAppSleepScreenshot$2 oplusKgdImmersiveController$requestAppSleepScreenshot$2 = new OplusKgdImmersiveController$requestAppSleepScreenshot$2(this.this$0, this.$token, continuation);
        oplusKgdImmersiveController$requestAppSleepScreenshot$2.L$0 = obj;
        return oplusKgdImmersiveController$requestAppSleepScreenshot$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusKgdImmersiveController$requestAppSleepScreenshot$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.L$0
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r11.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L27
            if (r2 != r4) goto L21
            java.lang.Object r0 = r11.L$2
            kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
            java.lang.Object r0 = r11.L$1
            com.oplusos.systemui.common.blurability.screenshot.CaptureParams r0 = (com.oplusos.systemui.common.blurability.screenshot.CaptureParams) r0
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L1d
            r10 = r11
            goto L6e
        L1d:
            r0 = move-exception
            r12 = r0
            r10 = r11
            goto L81
        L21:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r3
        L27:
            kotlin.ResultKt.throwOnFailure(r12)
            com.oplusos.systemui.common.blurability.screenshot.CaptureParams r8 = new com.oplusos.systemui.common.blurability.screenshot.CaptureParams
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r12 = r11.this$0
            android.os.IBinder[] r12 = com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.access$getExcludeWindowTokens(r12)
            r2 = 1056964608(0x3f000000, float:0.5)
            r8.<init>(r2, r12, r3)
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r12 = r11.this$0
            int r2 = r11.$token
            com.oplusos.systemui.common.blurability.screenshot.OplusScreenshotHelper r5 = com.oplusos.systemui.common.blurability.screenshot.OplusScreenshotHelper.INSTANCE     // Catch: java.lang.Throwable -> L78
            android.content.Context r6 = com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.access$getContext$p(r12)     // Catch: java.lang.Throwable -> L78
            java.lang.String r7 = "immersiveWallpaperAppSleep"
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController$requestAppSleepScreenshot$2$1$1 r9 = new com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController$requestAppSleepScreenshot$2$1$1     // Catch: java.lang.Throwable -> L78
            r9.<init>()     // Catch: java.lang.Throwable -> L7d
            r9.this$0 = r12     // Catch: java.lang.Throwable -> L7d
            r9.$token = r2     // Catch: java.lang.Throwable -> L7d
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L78
            r11.L$0 = r12     // Catch: java.lang.Throwable -> L78
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Throwable -> L78
            r11.L$1 = r12     // Catch: java.lang.Throwable -> L78
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)     // Catch: java.lang.Throwable -> L78
            r11.L$2 = r12     // Catch: java.lang.Throwable -> L78
            r12 = 0
            r11.I$0 = r12     // Catch: java.lang.Throwable -> L78
            r11.label = r4     // Catch: java.lang.Throwable -> L78
            r10 = r11
            java.lang.Object r11 = r5.start(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L75
            if (r11 != r1) goto L6e
            return r1
        L6e:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L75
            java.lang.Object r11 = kotlin.Result.m10817constructorimpl(r11)     // Catch: java.lang.Throwable -> L75
            goto L89
        L75:
            r0 = move-exception
        L76:
            r12 = r0
            goto L81
        L78:
            r0 = move-exception
            r10 = r11
            goto L76
        L7b:
            r12 = r11
            goto L81
        L7d:
            r0 = move-exception
            r10 = r11
            r11 = r0
            goto L7b
        L81:
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r12)
            java.lang.Object r11 = kotlin.Result.m10817constructorimpl(r11)
        L89:
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController r12 = r10.this$0
            int r0 = r10.$token
            java.lang.Throwable r11 = kotlin.Result.m10818exceptionOrNullimpl(r11)
            if (r11 == 0) goto Lbe
            java.lang.String r11 = r11.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "requestAppSleepScreenshot exception:"
            r1.<init>(r2)
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            java.lang.String r1 = "OplusKgdImmersiveController"
            com.oplusos.keyguard.utils.KgdLogUtil.e(r1, r11)
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController$handler$1 r11 = com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController.access$getHandler$p(r12)
            com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController$handleImmersiveTypeChange$1 r1 = new com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController$handleImmersiveTypeChange$1
            r1.<init>(r4)
            r1.this$0 = r12
            r1.$loadGeneration = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.post(r1)
        Lbe:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController$requestAppSleepScreenshot$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
