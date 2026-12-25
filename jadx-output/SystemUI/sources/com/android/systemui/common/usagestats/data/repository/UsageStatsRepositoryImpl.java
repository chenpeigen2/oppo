package com.android.systemui.common.usagestats.data.repository;

import android.app.usage.UsageEvents;
import android.app.usage.UsageEventsQuery;
import android.app.usage.UsageStatsManager;
import com.android.systemui.common.usagestats.data.model.UsageStatsQuery;
import com.android.systemui.common.usagestats.shared.model.ActivityEventModel;
import java.util.Arrays;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UsageStatsRepositoryImpl implements UsageStatsRepository {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "UsageStatsRepository";
    private final CoroutineContext bgContext;
    private final UsageStatsManager usageStatsManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl$queryActivityEvents$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UsageStatsRepositoryImpl.this.queryActivityEvents(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl$queryActivityEvents$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ UsageStatsQuery $query;
        int label;
        final /* synthetic */ UsageStatsRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UsageStatsQuery usageStatsQuery, UsageStatsRepositoryImpl usageStatsRepositoryImpl, Continuation continuation) {
            super(2, continuation);
            this.$query = usageStatsQuery;
            this.this$0 = usageStatsRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$query, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            UsageEventsQuery.Builder builder = new UsageEventsQuery.Builder(this.$query.getStartTime(), this.$query.getEndTime());
            UsageStatsQuery usageStatsQuery = this.$query;
            builder.setUserId(usageStatsQuery.getUser().getIdentifier());
            builder.setEventTypes(new int[]{1, 2, 23, 24});
            if (!usageStatsQuery.getPackageNames().isEmpty()) {
                String[] strArr = (String[]) usageStatsQuery.getPackageNames().toArray(new String[0]);
                builder.setPackageNames((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            UsageEvents usageEventsQueryEvents = this.this$0.usageStatsManager.queryEvents(builder.build());
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            if (usageEventsQueryEvents != null) {
                UsageEvents.Event event = new UsageEvents.Event();
                while (usageEventsQueryEvents.getNextEvent(event)) {
                    int eventType = event.getEventType();
                    listCreateListBuilder.add(new ActivityEventModel(event.getInstanceId(), event.getPackageName(), eventType != 1 ? eventType != 2 ? eventType != 23 ? eventType != 24 ? ActivityEventModel.Lifecycle.UNKNOWN : ActivityEventModel.Lifecycle.DESTROYED : ActivityEventModel.Lifecycle.STOPPED : ActivityEventModel.Lifecycle.PAUSED : ActivityEventModel.Lifecycle.RESUMED, event.getTimeStamp()));
                }
            }
            return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        }
    }

    public UsageStatsRepositoryImpl(CoroutineContext coroutineContext, UsageStatsManager usageStatsManager) {
        this.bgContext = coroutineContext;
        this.usageStatsManager = usageStatsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.common.usagestats.data.repository.UsageStatsRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object queryActivityEvents(com.android.systemui.common.usagestats.data.model.UsageStatsQuery r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl$queryActivityEvents$1 r0 = (com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl$queryActivityEvents$1 r0 = new com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl$queryActivityEvents$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 != r4) goto L42
            java.lang.Object r5 = r0.L$5
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$4
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            java.lang.Object r5 = r0.L$3
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$2
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r0.L$0
            com.android.systemui.common.usagestats.data.model.UsageStatsQuery r5 = (com.android.systemui.common.usagestats.data.model.UsageStatsQuery) r5
            kotlin.ResultKt.throwOnFailure(r7)
            return r7
        L42:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L48:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.coroutines.CoroutineContext r7 = r5.bgContext
            com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl$queryActivityEvents$2 r2 = new com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl$queryActivityEvents$2
            r2.<init>(r6, r5, r3)
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r5
            java.lang.String r5 = "UsageStatsRepository#queryActivityEvents"
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$1 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$2 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$3 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$4 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$5 = r5
            r5 = 0
            r0.I$0 = r5
            r0.I$1 = r5
            r0.I$2 = r5
            r0.I$3 = r5
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r5 != r1) goto L8a
            return r1
        L8a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.usagestats.data.repository.UsageStatsRepositoryImpl.queryActivityEvents(com.android.systemui.common.usagestats.data.model.UsageStatsQuery, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
