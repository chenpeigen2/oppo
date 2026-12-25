package com.android.systemui.statusbar.notification.logging;

import android.app.StatsManager;
import android.os.Trace;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.List;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationMemoryLogger implements StatsManager.StatsPullAtomCallback {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationMemoryLogger";
    private final Executor backgroundExecutor;
    private final CoroutineDispatcher mainDispatcher;
    private final Provider notificationPipeline;
    private final StatsManager statsManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class NotificationMemoryUseAtomBuilder {
        public int bigPictureBitmapCount;
        public int bigPictureObject;
        public int count;
        public int countWithInflatedViews;
        public int customViews;
        public int extenders;
        public int extras;
        public int largeIconBitmapCount;
        public int largeIconObject;
        public int largeIconViews;
        public int seenCount;
        public int smallIconBitmapCount;
        public int smallIconObject;
        public int smallIconViews;
        public int softwareBitmaps;
        public final int style;
        public int styleViews;
        public int systemIconViews;
        public final int uid;

        public NotificationMemoryUseAtomBuilder(int i, int i2) {
            this.uid = i;
            this.style = i2;
        }

        public final NotificationMemoryUseAtomBuilder copy(int i, int i2) {
            return new NotificationMemoryUseAtomBuilder(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NotificationMemoryUseAtomBuilder)) {
                return false;
            }
            NotificationMemoryUseAtomBuilder notificationMemoryUseAtomBuilder = (NotificationMemoryUseAtomBuilder) obj;
            return this.uid == notificationMemoryUseAtomBuilder.uid && this.style == notificationMemoryUseAtomBuilder.style;
        }

        public final int getBigPictureBitmapCount() {
            return this.bigPictureBitmapCount;
        }

        public final int getBigPictureObject() {
            return this.bigPictureObject;
        }

        public final int getCount() {
            return this.count;
        }

        public final int getCountWithInflatedViews() {
            return this.countWithInflatedViews;
        }

        public final int getCustomViews() {
            return this.customViews;
        }

        public final int getExtenders() {
            return this.extenders;
        }

        public final int getExtras() {
            return this.extras;
        }

        public final int getLargeIconBitmapCount() {
            return this.largeIconBitmapCount;
        }

        public final int getLargeIconObject() {
            return this.largeIconObject;
        }

        public final int getLargeIconViews() {
            return this.largeIconViews;
        }

        public final int getSeenCount() {
            return this.seenCount;
        }

        public final int getSmallIconBitmapCount() {
            return this.smallIconBitmapCount;
        }

        public final int getSmallIconObject() {
            return this.smallIconObject;
        }

        public final int getSmallIconViews() {
            return this.smallIconViews;
        }

        public final int getSoftwareBitmaps() {
            return this.softwareBitmaps;
        }

        public final int getStyle() {
            return this.style;
        }

        public final int getStyleViews() {
            return this.styleViews;
        }

        public final int getSystemIconViews() {
            return this.systemIconViews;
        }

        public final int getUid() {
            return this.uid;
        }

        public final int hashCode() {
            return Integer.hashCode(this.style) + (Integer.hashCode(this.uid) * 31);
        }

        public final void setBigPictureBitmapCount(int i) {
            this.bigPictureBitmapCount = i;
        }

        public final void setBigPictureObject(int i) {
            this.bigPictureObject = i;
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public final void setCountWithInflatedViews(int i) {
            this.countWithInflatedViews = i;
        }

        public final void setCustomViews(int i) {
            this.customViews = i;
        }

        public final void setExtenders(int i) {
            this.extenders = i;
        }

        public final void setExtras(int i) {
            this.extras = i;
        }

        public final void setLargeIconBitmapCount(int i) {
            this.largeIconBitmapCount = i;
        }

        public final void setLargeIconObject(int i) {
            this.largeIconObject = i;
        }

        public final void setLargeIconViews(int i) {
            this.largeIconViews = i;
        }

        public final void setSeenCount(int i) {
            this.seenCount = i;
        }

        public final void setSmallIconBitmapCount(int i) {
            this.smallIconBitmapCount = i;
        }

        public final void setSmallIconObject(int i) {
            this.smallIconObject = i;
        }

        public final void setSmallIconViews(int i) {
            this.smallIconViews = i;
        }

        public final void setSoftwareBitmaps(int i) {
            this.softwareBitmaps = i;
        }

        public final void setStyleViews(int i) {
            this.styleViews = i;
        }

        public final void setSystemIconViews(int i) {
            this.systemIconViews = i;
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("NotificationMemoryUseAtomBuilder(uid=", this.uid, this.style, ", style=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.logging.NotificationMemoryLogger$getAllNotifications$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationMemoryLogger.this.new AnonymousClass2(continuation);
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
            NotificationMemoryLogger notificationMemoryLogger = NotificationMemoryLogger.this;
            String str = Trace.isTagEnabled(4096L) ? "NML#getNotifications" : null;
            boolean z = str != null;
            if (z) {
                TraceUtilsKt.beginSlice(4096L, str);
            }
            try {
                return CollectionsKt___CollectionsKt.toList(((NotifPipeline) notificationMemoryLogger.notificationPipeline.get()).getAllNotifs());
            } finally {
                if (z) {
                    Trace.traceEnd(4096L);
                }
            }
        }
    }

    public NotificationMemoryLogger(Provider provider, StatsManager statsManager, CoroutineDispatcher coroutineDispatcher, Executor executor) {
        this.notificationPipeline = provider;
        this.statsManager = statsManager;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundExecutor = executor;
    }

    private final List<NotificationEntry> getAllNotifications() {
        return (List) CoroutineTracingKt.runBlockingTraced$default(this.mainDispatcher, new AnonymousClass2(null), 1);
    }

    public final void init() {
        this.statsManager.setPullAtomCallback(10174, new StatsManager.PullAtomMetadata.Builder().setTimeoutMillis(5000L).build(), this.backgroundExecutor, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int onPullAtom(int r28, java.util.List<android.util.StatsEvent> r29) {
        /*
            r27 = this;
            java.lang.String r1 = "NotificationMemoryLogger"
            r2 = 4096(0x1000, double:2.0237E-320)
            boolean r0 = android.os.Trace.isTagEnabled(r2)
            if (r0 == 0) goto Ld
            java.lang.String r0 = "NML#onPullAtom"
            goto Le
        Ld:
            r0 = 0
        Le:
            r4 = 0
            r5 = 1
            if (r0 == 0) goto L14
            r6 = r5
            goto L15
        L14:
            r6 = r4
        L15:
            if (r6 == 0) goto L1a
            com.android.app.tracing.TraceUtilsKt.beginSlice(r2, r0)
        L1a:
            r0 = 10174(0x27be, float:1.4257E-41)
            r7 = r28
            if (r7 == r0) goto L26
            if (r6 == 0) goto L10d
            android.os.Trace.traceEnd(r2)
            return r5
        L26:
            java.util.List r0 = r27.getAllNotifications()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            com.android.systemui.statusbar.notification.logging.NotificationMemoryMeter r7 = com.android.systemui.statusbar.notification.logging.NotificationMemoryMeter.INSTANCE     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            java.util.List r0 = r7.notificationMemoryUse(r0)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            com.android.systemui.statusbar.notification.logging.NotificationMemoryLogger$$ExternalSyntheticLambda0 r7 = new com.android.systemui.statusbar.notification.logging.NotificationMemoryLogger$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            r7.<init>()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            com.android.systemui.statusbar.notification.logging.NotificationMemoryLogger$$ExternalSyntheticLambda0 r8 = new com.android.systemui.statusbar.notification.logging.NotificationMemoryLogger$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            r8.<init>()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            com.android.systemui.statusbar.notification.logging.NotificationMemoryLogger$$ExternalSyntheticLambda0 r9 = new com.android.systemui.statusbar.notification.logging.NotificationMemoryLogger$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            r10 = 2
            r9.<init>()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            kotlin.jvm.functions.Function1[] r7 = new kotlin.jvm.functions.Function1[]{r7, r8, r9}     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            java.util.Comparator r7 = kotlin.comparisons.ComparisonsKt__ComparisonsKt.compareBy(r7)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            java.util.List r0 = kotlin.collections.CollectionsKt___CollectionsKt.sortedWith(r0, r7)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            java.util.Map r0 = com.android.systemui.statusbar.notification.logging.NotificationMemoryLoggerKt.aggregateMemoryUsageData(r0)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
        L5c:
            boolean r7 = r0.hasNext()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            if (r7 == 0) goto Lf7
            java.lang.Object r7 = r0.next()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            com.android.systemui.statusbar.notification.logging.NotificationMemoryLogger$NotificationMemoryUseAtomBuilder r7 = (com.android.systemui.statusbar.notification.logging.NotificationMemoryLogger.NotificationMemoryUseAtomBuilder) r7     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r8 = r7.getUid()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r9 = r7.getStyle()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r10 = r7.getCount()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r11 = r7.getCountWithInflatedViews()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r12 = r7.getSmallIconObject()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r12 = com.android.systemui.statusbar.notification.logging.NotificationMemoryLoggerKt.access$toKb(r12)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r13 = r7.getSmallIconBitmapCount()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r14 = r7.getLargeIconObject()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r14 = com.android.systemui.statusbar.notification.logging.NotificationMemoryLoggerKt.access$toKb(r14)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r15 = r7.getLargeIconBitmapCount()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r16 = r7.getBigPictureObject()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r16 = com.android.systemui.statusbar.notification.logging.NotificationMemoryLoggerKt.access$toKb(r16)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r17 = r7.getBigPictureBitmapCount()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r18 = r7.getExtras()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r18 = com.android.systemui.statusbar.notification.logging.NotificationMemoryLoggerKt.access$toKb(r18)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r19 = r7.getExtenders()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r19 = com.android.systemui.statusbar.notification.logging.NotificationMemoryLoggerKt.access$toKb(r19)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r20 = r7.getSmallIconViews()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r20 = com.android.systemui.statusbar.notification.logging.NotificationMemoryLoggerKt.access$toKb(r20)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r21 = r7.getLargeIconViews()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r21 = com.android.systemui.statusbar.notification.logging.NotificationMemoryLoggerKt.access$toKb(r21)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r22 = r7.getSystemIconViews()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r22 = com.android.systemui.statusbar.notification.logging.NotificationMemoryLoggerKt.access$toKb(r22)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r23 = r7.getStyleViews()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r23 = com.android.systemui.statusbar.notification.logging.NotificationMemoryLoggerKt.access$toKb(r23)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r24 = r7.getCustomViews()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r24 = com.android.systemui.statusbar.notification.logging.NotificationMemoryLoggerKt.access$toKb(r24)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r25 = r7.getSoftwareBitmaps()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r25 = com.android.systemui.statusbar.notification.logging.NotificationMemoryLoggerKt.access$toKb(r25)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            int r26 = r7.getSeenCount()     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            android.util.StatsEvent r7 = com.android.systemui.shared.system.SysUiStatsLog.buildStatsEvent(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            r8 = r29
            r8.add(r7)     // Catch: java.lang.Throwable -> Lf1 java.lang.Exception -> Lf3 java.lang.InterruptedException -> Lf5
            goto L5c
        Lf1:
            r0 = move-exception
            goto L10e
        Lf3:
            r0 = move-exception
            goto Lfd
        Lf5:
            r0 = move-exception
            goto L103
        Lf7:
            if (r6 == 0) goto Lfc
            android.os.Trace.traceEnd(r2)
        Lfc:
            return r4
        Lfd:
            java.lang.String r4 = "Failed to measure notification memory."
            android.util.Log.wtf(r1, r4, r0)     // Catch: java.lang.Throwable -> Lf1
            goto L108
        L103:
            java.lang.String r4 = "Timed out when measuring notification memory."
            android.util.Log.w(r1, r4, r0)     // Catch: java.lang.Throwable -> Lf1
        L108:
            if (r6 == 0) goto L10d
            android.os.Trace.traceEnd(r2)
        L10d:
            return r5
        L10e:
            if (r6 == 0) goto L113
            android.os.Trace.traceEnd(r2)
        L113:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.logging.NotificationMemoryLogger.onPullAtom(int, java.util.List):int");
    }
}
