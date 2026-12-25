package com.android.systemui.qs.pipeline.data.repository;

import com.android.systemui.qs.pipeline.data.model.RestoreData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ QSSettingsRestoredBroadcastRepository $this_run;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3(QSSettingsRestoredBroadcastRepository qSSettingsRestoredBroadcastRepository, Continuation continuation) {
        super(2, continuation);
        this.$this_run = qSSettingsRestoredBroadcastRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3 qSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3 = new QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3(this.$this_run, continuation);
        qSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3.L$0 = obj;
        return qSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QSSettingsRestoredBroadcastRepository$restoreData$1$restoresFromUserSetup$3) create((RestoreData) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RestoreData restoreData = (RestoreData) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.$this_run.logger.logSettingsRestoredOnUserSetupComplete(restoreData.getUserId());
        return Unit.INSTANCE;
    }
}
