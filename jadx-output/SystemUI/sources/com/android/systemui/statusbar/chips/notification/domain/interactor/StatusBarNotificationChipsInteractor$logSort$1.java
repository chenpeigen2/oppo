package com.android.systemui.statusbar.chips.notification.domain.interactor;

import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class StatusBarNotificationChipsInteractor$logSort$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StatusBarNotificationChipsInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusBarNotificationChipsInteractor$logSort$1(StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = statusBarNotificationChipsInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        StatusBarNotificationChipsInteractor$logSort$1 statusBarNotificationChipsInteractor$logSort$1 = new StatusBarNotificationChipsInteractor$logSort$1(this.this$0, continuation);
        statusBarNotificationChipsInteractor$logSort$1.L$0 = obj;
        return statusBarNotificationChipsInteractor$logSort$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StatusBarNotificationChipsInteractor$logSort$1) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, new StatusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0(0), 31);
        Logger logger = this.this$0.logger;
        StatusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0 statusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0 = new StatusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0(1);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, statusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(strJoinToString$default);
        logger.getBuffer().commit(logMessageObtain);
        return Unit.INSTANCE;
    }
}
