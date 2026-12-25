package com.android.systemui.activity.data.repository;

import android.app.ActivityManager;
import com.android.systemui.activity.data.model.AppVisibilityModel;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ActivityManagerRepositoryImpl implements ActivityManagerRepository {
    public static final Companion Companion = new Companion();
    private final ActivityManager activityManager;
    private final CoroutineContext backgroundContext;
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createAppVisibilityFlow$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ String $identifyingLogTag;
        final /* synthetic */ Logger $logger;
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Logger logger, String str, Continuation continuation) {
            super(3, continuation);
            this.$logger = logger;
            this.$identifyingLogTag = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = ActivityManagerRepositoryImpl.this.new AnonymousClass1(this.$logger, this.$identifyingLogTag, (Continuation) obj3);
            anonymousClass1.L$0 = (AppVisibilityModel) obj;
            anonymousClass1.Z$0 = zBooleanValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AppVisibilityModel appVisibilityModel = (AppVisibilityModel) this.L$0;
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (!z) {
                return appVisibilityModel.copy(false, appVisibilityModel.lastAppVisibleTime);
            }
            ((SystemClockImpl) ActivityManagerRepositoryImpl.this.systemClock).getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Logger logger = this.$logger;
            ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0 activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0 = new ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0(1);
            String str = this.$identifyingLogTag;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(str);
            logMessageObtain.setLong1(jCurrentTimeMillis);
            logger.getBuffer().commit(logMessageObtain);
            return new AppVisibilityModel(true, Boxing.boxLong(jCurrentTimeMillis));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C11891 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $creationUid;
        final /* synthetic */ String $identifyingLogTag;
        final /* synthetic */ Logger $logger;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ ActivityManagerRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11891(int i, ActivityManagerRepositoryImpl activityManagerRepositoryImpl, Logger logger, String str, Continuation continuation) {
            super(2, continuation);
            this.this$0 = activityManagerRepositoryImpl;
            this.$logger = logger;
            this.$creationUid = i;
            this.$identifyingLogTag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C11891 c11891 = new C11891(this.$creationUid, this.this$0, this.$logger, this.$identifyingLogTag, continuation);
            c11891.L$0 = obj;
            return c11891;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C11891) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                int i2 = this.$creationUid;
                ActivityManagerRepositoryImpl activityManagerRepositoryImpl = this.this$0;
                Logger logger = this.$logger;
                String str = this.$identifyingLogTag;
                ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1 activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1 = new ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1();
                activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1.$creationUid = i2;
                activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1.this$0 = activityManagerRepositoryImpl;
                activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1.$logger = logger;
                activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1.$identifyingLogTag = str;
                VarHandle.storeStoreFence();
                try {
                    activityManagerRepositoryImpl.activityManager.addOnUidImportanceListener(activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1, 100);
                } catch (SecurityException e) {
                    Logger logger2 = this.$logger;
                    ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0 activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0 = new ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0(0);
                    String str2 = this.$identifyingLogTag;
                    LogMessage logMessageObtain = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.ERROR, activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0, e);
                    logMessageObtain.setStr1(str2);
                    logger2.getBuffer().commit(logMessageObtain);
                }
                ActivityManagerRepositoryImpl activityManagerRepositoryImpl2 = this.this$0;
                ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1 activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1 = new ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1();
                activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1.f$0 = activityManagerRepositoryImpl2;
                activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1.f$1 = activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(activityManagerRepositoryImpl$createIsAppVisibleFlow$1$listener$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, activityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $creationUid;
        final /* synthetic */ String $identifyingLogTag;
        final /* synthetic */ Logger $logger;
        private /* synthetic */ Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        final /* synthetic */ ActivityManagerRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, ActivityManagerRepositoryImpl activityManagerRepositoryImpl, Logger logger, String str, Continuation continuation) {
            super(2, continuation);
            this.this$0 = activityManagerRepositoryImpl;
            this.$creationUid = i;
            this.$logger = logger;
            this.$identifyingLogTag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$creationUid, this.this$0, this.$logger, this.$identifyingLogTag, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0073, code lost:
        
            if (r12 == r1) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x00ae, code lost:
        
            if (r0.emit(r2, r12) != r1) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x00b0, code lost:
        
            return r1;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v10 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = r12.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r12.label
                r3 = 0
                r4 = 0
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L2a
                if (r2 == r6) goto L23
                if (r2 != r5) goto L1d
                java.lang.Object r12 = r12.L$1
                java.lang.SecurityException r12 = (java.lang.SecurityException) r12
                kotlin.ResultKt.throwOnFailure(r13)
                goto Lb1
            L1d:
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
                return r3
            L23:
                kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.SecurityException -> L28
                goto Lb1
            L28:
                r13 = move-exception
                goto L76
            L2a:
                kotlin.ResultKt.throwOnFailure(r13)
                com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl r13 = r12.this$0     // Catch: java.lang.SecurityException -> L28
                android.app.ActivityManager r13 = com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl.access$getActivityManager$p(r13)     // Catch: java.lang.SecurityException -> L28
                int r2 = r12.$creationUid     // Catch: java.lang.SecurityException -> L28
                int r13 = r13.getUidImportance(r2)     // Catch: java.lang.SecurityException -> L28
                r2 = 100
                if (r13 > r2) goto L3f
                r13 = r6
                goto L40
            L3f:
                r13 = r4
            L40:
                com.android.systemui.log.core.Logger r2 = r12.$logger     // Catch: java.lang.SecurityException -> L28
                com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0 r7 = new com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0     // Catch: java.lang.SecurityException -> L28
                r8 = 3
                r7.<init>(r8)     // Catch: java.lang.SecurityException -> L28
                java.lang.String r8 = r12.$identifyingLogTag     // Catch: java.lang.SecurityException -> L28
                com.android.systemui.log.core.LogLevel r9 = com.android.systemui.log.core.LogLevel.DEBUG     // Catch: java.lang.SecurityException -> L28
                com.android.systemui.log.core.MessageBuffer r10 = r2.getBuffer()     // Catch: java.lang.SecurityException -> L28
                java.lang.String r11 = r2.getTag()     // Catch: java.lang.SecurityException -> L28
                com.android.systemui.log.core.LogMessage r3 = r10.obtain(r11, r9, r7, r3)     // Catch: java.lang.SecurityException -> L28
                r3.setStr1(r8)     // Catch: java.lang.SecurityException -> L28
                r3.setBool1(r13)     // Catch: java.lang.SecurityException -> L28
                com.android.systemui.log.core.MessageBuffer r2 = r2.getBuffer()     // Catch: java.lang.SecurityException -> L28
                r2.commit(r3)     // Catch: java.lang.SecurityException -> L28
                java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r13)     // Catch: java.lang.SecurityException -> L28
                r12.L$0 = r0     // Catch: java.lang.SecurityException -> L28
                r12.Z$0 = r13     // Catch: java.lang.SecurityException -> L28
                r12.label = r6     // Catch: java.lang.SecurityException -> L28
                java.lang.Object r12 = r0.emit(r2, r12)     // Catch: java.lang.SecurityException -> L28
                if (r12 != r1) goto Lb1
                goto Lb0
            L76:
                com.android.systemui.log.core.Logger r2 = r12.$logger
                com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0 r3 = new com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticLambda0
                r6 = 4
                r3.<init>(r6)
                java.lang.String r6 = r12.$identifyingLogTag
                com.android.systemui.log.core.LogLevel r7 = com.android.systemui.log.core.LogLevel.ERROR
                com.android.systemui.log.core.MessageBuffer r8 = r2.getBuffer()
                java.lang.String r9 = r2.getTag()
                com.android.systemui.log.core.LogMessage r3 = r8.obtain(r9, r7, r3, r13)
                r3.setStr1(r6)
                com.android.systemui.log.core.MessageBuffer r2 = r2.getBuffer()
                r2.commit(r3)
                java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
                java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r12.L$0 = r3
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
                r12.L$1 = r13
                r12.label = r5
                java.lang.Object r12 = r0.emit(r2, r12)
                if (r12 != r1) goto Lb1
            Lb0:
                return r1
            Lb1:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ActivityManagerRepositoryImpl(CoroutineContext coroutineContext, SystemClock systemClock, ActivityManager activityManager) {
        this.backgroundContext = coroutineContext;
        this.systemClock = systemClock;
        this.activityManager = activityManager;
    }

    @Override // com.android.systemui.activity.data.repository.ActivityManagerRepository
    public Flow createAppVisibilityFlow(int i, Logger logger, String str) {
        return FlowKt.distinctUntilChanged(FlowKt.scan(FlowKt.distinctUntilChanged(createIsAppVisibleFlow(i, logger, str)), new AppVisibilityModel(false, null), new AnonymousClass1(logger, str, null)));
    }

    @Override // com.android.systemui.activity.data.repository.ActivityManagerRepository
    public Flow createIsAppVisibleFlow(int i, Logger logger, String str) {
        return FlowKt.flowOn(FlowKt.onStart(FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new C11891(i, this, logger, str, null))), new AnonymousClass2(i, this, logger, str, null)), this.backgroundContext);
    }
}
