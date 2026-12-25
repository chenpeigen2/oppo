package com.android.systemui.statusbar.notification.row;

import android.graphics.drawable.Icon;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BigPictureIconManager$startLoadingJob$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Icon $icon;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BigPictureIconManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigPictureIconManager$startLoadingJob$1(BigPictureIconManager bigPictureIconManager, Icon icon, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bigPictureIconManager;
        this.$icon = icon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BigPictureIconManager$startLoadingJob$1(this.this$0, this.$icon, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BigPictureIconManager$startLoadingJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x009b, code lost:
    
        if (r6.trackEvent(r2, r8) == r0) goto L38;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L4a
            if (r1 == r4) goto L3a
            if (r1 == r3) goto L2a
            if (r1 == r2) goto L19
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L19:
            java.lang.Object r0 = r8.L$2
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            java.lang.Object r1 = r8.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r8 = r8.L$0
            com.android.systemui.statusbar.notification.row.BigPictureStatsManager r8 = (com.android.systemui.statusbar.notification.row.BigPictureStatsManager) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto Ld1
        L2a:
            java.lang.Object r0 = r8.L$2
            kotlin.Unit r0 = (kotlin.Unit) r0
            java.lang.Object r0 = r8.L$1
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r8 = r8.L$0
            com.android.systemui.statusbar.notification.row.BigPictureStatsManager r8 = (com.android.systemui.statusbar.notification.row.BigPictureStatsManager) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9e
        L3a:
            int r1 = r8.I$0
            java.lang.Object r4 = r8.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r6 = r8.L$0
            com.android.systemui.statusbar.notification.row.BigPictureStatsManager r6 = (com.android.systemui.statusbar.notification.row.BigPictureStatsManager) r6
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L48
            goto L75
        L48:
            r9 = move-exception
            goto La4
        L4a:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.statusbar.notification.row.BigPictureIconManager r9 = r8.this$0
            com.android.systemui.statusbar.notification.row.BigPictureStatsManager r6 = com.android.systemui.statusbar.notification.row.BigPictureIconManager.access$getStatsManager$p(r9)
            com.android.systemui.statusbar.notification.row.BigPictureIconManager r9 = r8.this$0
            android.graphics.drawable.Icon r1 = r8.$icon
            java.util.UUID r7 = java.util.UUID.randomUUID()
            java.lang.String r7 = r7.toString()
            r6.onBegin(r7)
            r8.L$0 = r6     // Catch: java.lang.Throwable -> La1
            r8.L$1 = r7     // Catch: java.lang.Throwable -> La1
            r8.I$0 = r5     // Catch: java.lang.Throwable -> La1
            r8.I$1 = r5     // Catch: java.lang.Throwable -> La1
            r8.label = r4     // Catch: java.lang.Throwable -> La1
            java.lang.Object r9 = com.android.systemui.statusbar.notification.row.BigPictureIconManager.access$loadImage(r9, r1, r8)     // Catch: java.lang.Throwable -> La1
            if (r9 != r0) goto L73
            goto Lcf
        L73:
            r1 = r5
            r4 = r7
        L75:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L48
            java.lang.Integer r2 = r6.onEnd(r4)
            if (r2 == 0) goto L9e
            int r2 = r2.intValue()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r8.L$0 = r7
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r8.L$1 = r4
            r8.L$2 = r9
            r8.I$0 = r1
            r8.I$1 = r2
            r8.I$2 = r5
            r8.label = r3
            java.lang.Object r8 = r6.trackEvent(r2, r8)
            if (r8 != r0) goto L9e
            goto Lcf
        L9e:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        La1:
            r9 = move-exception
            r1 = r5
            r4 = r7
        La4:
            r6.onCancel(r4)     // Catch: java.lang.Throwable -> La8
            throw r9     // Catch: java.lang.Throwable -> La8
        La8:
            r9 = move-exception
            java.lang.Integer r3 = r6.onEnd(r4)
            if (r3 == 0) goto Ld2
            int r3 = r3.intValue()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r8.L$0 = r7
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r8.L$1 = r4
            r8.L$2 = r9
            r8.I$0 = r1
            r8.I$1 = r3
            r8.I$2 = r5
            r8.label = r2
            java.lang.Object r8 = r6.trackEvent(r3, r8)
            if (r8 != r0) goto Ld0
        Lcf:
            return r0
        Ld0:
            r0 = r9
        Ld1:
            r9 = r0
        Ld2:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.BigPictureIconManager$startLoadingJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
