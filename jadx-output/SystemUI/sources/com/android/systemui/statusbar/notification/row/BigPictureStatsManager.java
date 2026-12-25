package com.android.systemui.statusbar.notification.row;

import android.util.IndentingPrintWriter;
import android.util.Log;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BigPictureStatsManager implements Dumpable {
    private final List<Integer> durations;
    private final LatencyTracker latencyTracker;
    private final Object lock;
    private final CoroutineDispatcher mainDispatcher;
    private final ConcurrentHashMap<String, Long> startTimes;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.BigPictureStatsManager$measure$1, reason: invalid class name */
    final class AnonymousClass1<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BigPictureStatsManager.this.measure(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.BigPictureStatsManager$trackEvent$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $duration;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(int i, Continuation continuation) {
            super(2, continuation);
            this.$duration = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BigPictureStatsManager.this.new AnonymousClass3(this.$duration, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BigPictureStatsManager.this.latencyTracker.logAction(23, this.$duration);
            return Unit.INSTANCE;
        }
    }

    public BigPictureStatsManager(LatencyTracker latencyTracker, CoroutineDispatcher coroutineDispatcher, DumpManager dumpManager) {
        this.latencyTracker = latencyTracker;
        this.mainDispatcher = coroutineDispatcher;
        dumpManager.registerNormalDumpable("BigPictureStatsManager", this);
        this.startTimes = new ConcurrentHashMap<>();
        this.durations = new ArrayList();
        this.lock = new Object();
    }

    public static int percentile(List list, double d) {
        return ((Number) CollectionsKt___CollectionsKt.sorted(list).get(MathKt.roundToInt((d / 100.0d) * list.size()) - 1)).intValue();
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        synchronized (this.lock) {
            if (this.durations.isEmpty()) {
                printWriter.println("No entries");
                return;
            }
            int iIntValue = ((Number) CollectionsKt___CollectionsKt.m10857maxOrThrow((Iterable) this.durations)).intValue();
            int iRoundToInt = MathKt.roundToInt(CollectionsKt___CollectionsKt.averageOfInt(this.durations));
            int iPercentile = percentile(this.durations, 90.0d);
            int iPercentile2 = percentile(this.durations, 99.0d);
            IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter);
            indentingPrintWriter.println("Lazy-loaded " + this.durations.size() + " images:");
            indentingPrintWriter.increaseIndent();
            indentingPrintWriter.println("Avg: " + iRoundToInt + " ms");
            indentingPrintWriter.println("Max: " + iIntValue + " ms");
            indentingPrintWriter.println("P90: " + iPercentile + " ms");
            indentingPrintWriter.println("P99: " + iPercentile2 + " ms");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object measure(kotlin.jvm.functions.Function0 r7, kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.statusbar.notification.row.BigPictureStatsManager.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.statusbar.notification.row.BigPictureStatsManager$measure$1 r0 = (com.android.systemui.statusbar.notification.row.BigPictureStatsManager.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.notification.row.BigPictureStatsManager$measure$1 r0 = new com.android.systemui.statusbar.notification.row.BigPictureStatsManager$measure$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4e
            if (r2 == r4) goto L40
            if (r2 == r3) goto L2f
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L2f:
            java.lang.Object r6 = r0.L$2
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r7 = r0.L$0
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lb7
        L40:
            java.lang.Object r6 = r0.L$2
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r7 = r0.L$0
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            kotlin.ResultKt.throwOnFailure(r8)
            return r6
        L4e:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.UUID r8 = java.util.UUID.randomUUID()
            java.lang.String r8 = r8.toString()
            r6.onBegin(r8)
            r2 = 0
            java.lang.Object r3 = r7.invoke()     // Catch: java.lang.Throwable -> L89
            java.lang.Integer r5 = r6.onEnd(r8)
            if (r5 == 0) goto L88
            int r5 = r5.intValue()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r7
            r0.L$2 = r3
            r0.I$0 = r2
            r0.I$1 = r5
            r0.I$2 = r2
            r0.label = r4
            java.lang.Object r6 = r6.trackEvent(r5, r0)
            if (r6 != r1) goto L88
            goto Lb5
        L88:
            return r3
        L89:
            r4 = move-exception
            r6.onCancel(r8)     // Catch: java.lang.Throwable -> L8e
            throw r4     // Catch: java.lang.Throwable -> L8e
        L8e:
            r4 = move-exception
            java.lang.Integer r5 = r6.onEnd(r8)
            if (r5 == 0) goto Lb8
            int r5 = r5.intValue()
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r7
            r0.L$2 = r4
            r0.I$0 = r2
            r0.I$1 = r5
            r0.I$2 = r2
            r0.label = r3
            java.lang.Object r6 = r6.trackEvent(r5, r0)
            if (r6 != r1) goto Lb6
        Lb5:
            return r1
        Lb6:
            r6 = r4
        Lb7:
            r4 = r6
        Lb8:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.BigPictureStatsManager.measure(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onBegin(String str) {
        if (!this.startTimes.contains(str)) {
            this.startTimes.put(str, Long.valueOf(System.nanoTime()));
            return;
        }
        Log.wtf("BigPictureStatsManager", "key " + str + " is already in use");
    }

    public final void onCancel(String str) {
        this.startTimes.remove(str);
    }

    public final Integer onEnd(String str) {
        Long lRemove = this.startTimes.remove(str);
        if (lRemove != null) {
            return Integer.valueOf((int) ((System.nanoTime() - lRemove.longValue()) / 1000000));
        }
        Log.wtf("BigPictureStatsManager", "No matching begin call for this " + str);
        return null;
    }

    public final Object trackEvent(int i, Continuation continuation) {
        synchronized (this.lock) {
            this.durations.add(Boxing.boxInt(i));
        }
        Object objWithContext = BuildersKt.withContext(this.mainDispatcher, new AnonymousClass3(i, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
