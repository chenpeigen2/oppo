package com.android.systemui.statusbar.notification.collection.coordinator;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class LockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ LockScreenMinimalismCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2(LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lockScreenMinimalismCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2 lockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2 = new LockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2(this.this$0, continuation);
        lockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2.Z$0 = ((Boolean) obj).booleanValue();
        return lockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((LockScreenMinimalismCoordinator$trackLockScreenNotificationMinimalismSettingChanges$2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.this$0;
            if (z != lockScreenMinimalismCoordinator.minimalismEnabled) {
                lockScreenMinimalismCoordinator.minimalismEnabled = z;
                lockScreenMinimalismCoordinator.unseenNotifications.clear();
                this.this$0.getUnseenNotifPromoter().invalidateList("unseen setting changed");
            }
            this.this$0.logger.logTrackingUnseen(z);
            if (z) {
                LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator2 = this.this$0;
                this.Z$0 = z;
                this.label = 1;
                lockScreenMinimalismCoordinator2.getClass();
                Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new LockScreenMinimalismCoordinator$trackSeenNotifications$2(lockScreenMinimalismCoordinator2, null), this);
                if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCoroutineScope = Unit.INSTANCE;
                }
                if (objCoroutineScope == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
