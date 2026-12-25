package com.android.systemui.qs.pipeline.data.repository;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromTwoBroadcasts$4 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromTwoBroadcasts$4 qSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromTwoBroadcasts$4 = new QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromTwoBroadcasts$4(3, (Continuation) obj3);
        qSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromTwoBroadcasts$4.L$0 = (Throwable) obj2;
        return qSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromTwoBroadcasts$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = (Throwable) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Log.e("QSSettingsRestoredBroadcastRepository", "Error parsing broadcast", th);
        return Unit.INSTANCE;
    }
}
