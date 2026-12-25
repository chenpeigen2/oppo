package com.android.systemui.statusbar.policy;

import android.app.NotificationManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ZenModesCleanupStartable implements CoreStartable {
    private final CoroutineScope applicationCoroutineScope;
    private final CoroutineContext bgContext;
    private final NotificationManager notificationManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.ZenModesCleanupStartable$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ZenModesCleanupStartable.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ZenModesCleanupStartable zenModesCleanupStartable = ZenModesCleanupStartable.this;
                this.label = 1;
                if (ZenModesCleanupStartable.access$deleteObsoleteGamingModes(zenModesCleanupStartable, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    public ZenModesCleanupStartable(CoroutineScope coroutineScope, CoroutineContext coroutineContext, NotificationManager notificationManager) {
        this.applicationCoroutineScope = coroutineScope;
        this.bgContext = coroutineContext;
        this.notificationManager = notificationManager;
    }

    public static final Object access$deleteObsoleteGamingModes(ZenModesCleanupStartable zenModesCleanupStartable, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(zenModesCleanupStartable.bgContext, new ZenModesCleanupStartable$deleteObsoleteGamingModes$2(zenModesCleanupStartable, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final NotificationManager getNotificationManager() {
        return this.notificationManager;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationCoroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
