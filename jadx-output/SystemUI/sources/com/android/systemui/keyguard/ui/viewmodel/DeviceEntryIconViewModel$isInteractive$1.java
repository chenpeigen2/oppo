package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DeviceEntryIconViewModel$isInteractive$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        DeviceEntryIconViewModel$isInteractive$1 deviceEntryIconViewModel$isInteractive$1 = new DeviceEntryIconViewModel$isInteractive$1(3, (Continuation) obj3);
        deviceEntryIconViewModel$isInteractive$1.L$0 = (DeviceEntryIconView.IconType) obj;
        deviceEntryIconViewModel$isInteractive$1.Z$0 = zBooleanValue;
        return deviceEntryIconViewModel$isInteractive$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.L$0
            com.android.systemui.keyguard.ui.view.DeviceEntryIconView$IconType r0 = (com.android.systemui.keyguard.ui.view.DeviceEntryIconView.IconType) r0
            boolean r1 = r2.Z$0
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r2.label
            if (r2 != 0) goto L30
            kotlin.ResultKt.throwOnFailure(r3)
            int r2 = r0.ordinal()
            r3 = 0
            r0 = 1
            if (r2 == 0) goto L28
            if (r2 == r0) goto L26
            r0 = 2
            if (r2 == r0) goto L2b
            r0 = 3
            if (r2 != r0) goto L21
            goto L2b
        L21:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
        L24:
            r2 = 0
            return r2
        L26:
            r3 = r0
            goto L2b
        L28:
            if (r1 == 0) goto L2b
            goto L26
        L2b:
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r2
        L30:
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r2)
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel$isInteractive$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
