package com.android.systemui.activity.data.repository;

import android.app.PendingIntent;
import android.content.pm.PackageManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.activity.data.repository.ActivityIntentRepository;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ActivityIntentRepositoryImpl implements ActivityIntentRepository {
    private final CoroutineDispatcher backgroundDispatcher;
    private final CoroutineScope backgroundScope;
    private final PackageManager packageManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.activity.data.repository.ActivityIntentRepositoryImpl$wouldPendingIntentShowOverLockscreen$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ WouldPendingIntentShowOverLockscreenCallback $callback;
        final /* synthetic */ Object $callbackParameters;
        final /* synthetic */ int $currentUserId;
        final /* synthetic */ Executor $executor;
        final /* synthetic */ PendingIntent $intent;
        int I$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.activity.data.repository.ActivityIntentRepositoryImpl$wouldPendingIntentShowOverLockscreen$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC00751 implements Runnable {
            public /* synthetic */ Object $callbackParameters;

            @Override // java.lang.Runnable
            public final void run() {
                throw null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PendingIntent pendingIntent, int i, Executor executor, Object obj, Continuation continuation) {
            super(2, continuation);
            this.$intent = pendingIntent;
            this.$currentUserId = i;
            this.$executor = executor;
            this.$callbackParameters = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ActivityIntentRepositoryImpl.this.new AnonymousClass1(this.$intent, this.$currentUserId, this.$executor, this.$callbackParameters, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                ActivityIntentRepository.Companion.getClass();
                CoroutineDispatcher coroutineDispatcher = ActivityIntentRepositoryImpl.this.backgroundDispatcher;
                ActivityIntentRepositoryImpl$wouldPendingIntentShowOverLockscreen$1$intentComponents$1 activityIntentRepositoryImpl$wouldPendingIntentShowOverLockscreen$1$intentComponents$1 = new ActivityIntentRepositoryImpl$wouldPendingIntentShowOverLockscreen$1$intentComponents$1(this.$intent, 852096, null);
                this.I$0 = 852096;
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcher, activityIntentRepositoryImpl$wouldPendingIntentShowOverLockscreen$1$intentComponents$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = 852096;
            } else {
                if (i2 != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i3 = this.I$0;
                ResultKt.throwOnFailure(obj);
                i = i3;
            }
            ActivityIntentRepository.Companion companion = ActivityIntentRepository.Companion;
            companion.wouldActivityInfoShowOverLockscreen(companion.toActivityInfo((List) obj, this.$intent.getIntent(), i, this.$currentUserId, ActivityIntentRepositoryImpl.this.packageManager));
            Executor executor = this.$executor;
            Object obj2 = this.$callbackParameters;
            RunnableC00751 runnableC00751 = new RunnableC00751();
            runnableC00751.$callbackParameters = obj2;
            VarHandle.storeStoreFence();
            executor.execute(runnableC00751);
            return Unit.INSTANCE;
        }
    }

    public ActivityIntentRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, PackageManager packageManager) {
        this.backgroundScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.packageManager = packageManager;
    }

    @Override // com.android.systemui.activity.data.repository.ActivityIntentRepository
    public <T> void wouldPendingIntentShowOverLockscreen(PendingIntent pendingIntent, int i, Executor executor, T t, WouldPendingIntentShowOverLockscreenCallback wouldPendingIntentShowOverLockscreenCallback) {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass1(pendingIntent, i, executor, t, null), 7);
    }
}
