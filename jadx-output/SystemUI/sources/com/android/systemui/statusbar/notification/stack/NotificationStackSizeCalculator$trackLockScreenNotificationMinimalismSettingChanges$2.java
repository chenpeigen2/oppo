package com.android.systemui.statusbar.notification.stack;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class NotificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ NotificationStackSizeCalculator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2(NotificationStackSizeCalculator notificationStackSizeCalculator, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationStackSizeCalculator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NotificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2 notificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2 = new NotificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2(this.this$0, continuation);
        notificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2.Z$0 = ((Boolean) obj).booleanValue();
        return notificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((NotificationStackSizeCalculator$trackLockScreenNotificationMinimalismSettingChanges$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        NotificationStackSizeCalculator notificationStackSizeCalculator = this.this$0;
        if (z != notificationStackSizeCalculator.minimalismSettingEnabled) {
            notificationStackSizeCalculator.minimalismSettingEnabled = z;
        }
        Log.i("NotifStackSizeCalc", "minimalismSettingEnabled: " + notificationStackSizeCalculator.minimalismSettingEnabled);
        return Unit.INSTANCE;
    }
}
