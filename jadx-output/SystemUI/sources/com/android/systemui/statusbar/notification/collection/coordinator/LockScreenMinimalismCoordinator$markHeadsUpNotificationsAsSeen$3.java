package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3 extends SuspendLambda implements Function2 {
    int I$0;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LockScreenMinimalismCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3(LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator, Continuation continuation) {
        super(2, continuation);
        this.this$0 = lockScreenMinimalismCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3 lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3 = new LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3(this.this$0, continuation);
        lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3.L$0 = obj;
        return lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LockScreenMinimalismCoordinator lockScreenMinimalismCoordinator = this.this$0;
            ?? r2 = 0;
            r2 = 0;
            if (str == null) {
                lockScreenMinimalismCoordinator.logger.logTopHeadsUpRow(null, false);
            } else {
                Set set = lockScreenMinimalismCoordinator.unseenNotifications;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it = set.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(((NotificationEntry) it.next()).getKey(), str)) {
                            r2 = 1;
                            break;
                        }
                    }
                }
                this.this$0.logger.logTopHeadsUpRow(str, r2);
                if (r2 != 0) {
                    long j = LockScreenMinimalismCoordinator.HEADS_UP_SEEN_TIMEOUT;
                    this.L$0 = str;
                    this.I$0 = r2;
                    this.label = 1;
                    if (DelayKt.m11125delayVtjQ1oo(j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Set set2 = this.this$0.unseenNotifications;
        LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3$wasUnseenAfterDelay$1 lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3$wasUnseenAfterDelay$1 = new LockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3$wasUnseenAfterDelay$1();
        lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3$wasUnseenAfterDelay$1.$key = str;
        VarHandle.storeStoreFence();
        this.this$0.logger.logHunHasBeenSeen(str, set2.removeIf(lockScreenMinimalismCoordinator$markHeadsUpNotificationsAsSeen$3$wasUnseenAfterDelay$1));
        return Unit.INSTANCE;
    }
}
