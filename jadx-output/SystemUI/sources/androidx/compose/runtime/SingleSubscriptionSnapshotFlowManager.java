package androidx.compose.runtime;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.snapshots.ObserverHandle;
import androidx.compose.runtime.snapshots.Snapshot;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SingleSubscriptionSnapshotFlowManager extends SnapshotFlowManagerImpl {
    private final Function1 readObserverCache;
    private Object soleWatchedObject;
    private SendChannel subscribedChannel;
    private final ObserverHandle unregisterApplyObserver;
    private MutableScatterSet watchSet;
    private Object workingSoleWatchedObject;
    private MutableScatterSet workingWatchSet;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065 A[EDGE_INSN: B:38:0x0065->B:28:0x0065 BREAK  A[LOOP:0: B:14:0x0027->B:27:0x0062], EDGE_INSN: B:39:0x0065->B:28:0x0065 BREAK  A[LOOP:0: B:14:0x0027->B:27:0x0062]] */
    /* renamed from: $r8$lambda$ByfOE6DhPjdwYgisXPeMY4-66ls, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit m2594$r8$lambda$ByfOE6DhPjdwYgisXPeMY466ls(androidx.compose.runtime.SingleSubscriptionSnapshotFlowManager r17, java.util.Set r18) {
        /*
            r0 = r17
            r1 = r18
            java.lang.Object r2 = r0.getLock()
            monitor-enter(r2)
            androidx.collection.MutableScatterSet r3 = r0.watchSet     // Catch: java.lang.Throwable -> L1a
            if (r3 != 0) goto L1c
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r3 = r0.soleWatchedObject     // Catch: java.lang.Throwable -> L1a
            boolean r1 = kotlin.collections.CollectionsKt___CollectionsKt.contains(r1, r3)     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L65
            kotlinx.coroutines.channels.SendChannel r0 = r0.subscribedChannel     // Catch: java.lang.Throwable -> L1a
            goto L66
        L1a:
            r0 = move-exception
            goto L71
        L1c:
            java.lang.Object[] r4 = r3.elements     // Catch: java.lang.Throwable -> L1a
            long[] r3 = r3.metadata     // Catch: java.lang.Throwable -> L1a
            int r5 = r3.length     // Catch: java.lang.Throwable -> L1a
            int r5 = r5 + (-2)
            if (r5 < 0) goto L65
            r6 = 0
            r7 = r6
        L27:
            r8 = r3[r7]     // Catch: java.lang.Throwable -> L1a
            long r10 = ~r8     // Catch: java.lang.Throwable -> L1a
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L60
            int r10 = r7 - r5
            int r10 = ~r10     // Catch: java.lang.Throwable -> L1a
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L41:
            if (r12 >= r10) goto L5e
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L5a
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]     // Catch: java.lang.Throwable -> L1a
            boolean r13 = r1.contains(r13)     // Catch: java.lang.Throwable -> L1a
            if (r13 == 0) goto L5a
            kotlinx.coroutines.channels.SendChannel r0 = r0.subscribedChannel     // Catch: java.lang.Throwable -> L1a
            goto L66
        L5a:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L41
        L5e:
            if (r10 != r11) goto L65
        L60:
            if (r7 == r5) goto L65
            int r7 = r7 + 1
            goto L27
        L65:
            r0 = 0
        L66:
            monitor-exit(r2)
            if (r0 == 0) goto L6e
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r0.mo11133trySendJP2dKIU(r1)
        L6e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L71:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.SingleSubscriptionSnapshotFlowManager.m2594$r8$lambda$ByfOE6DhPjdwYgisXPeMY466ls(androidx.compose.runtime.SingleSubscriptionSnapshotFlowManager, java.util.Set):kotlin.Unit");
    }

    public static Unit $r8$lambda$JKwg6kd0fdXK21YvtS9MoCiuMFU(SingleSubscriptionSnapshotFlowManager singleSubscriptionSnapshotFlowManager, Object obj) {
        SendChannel sendChannel = singleSubscriptionSnapshotFlowManager.subscribedChannel;
        sendChannel.getClass();
        singleSubscriptionSnapshotFlowManager.watch$runtime(sendChannel, obj);
        return Unit.INSTANCE;
    }

    public SingleSubscriptionSnapshotFlowManager() {
        SingleSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0 singleSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0 = new SingleSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0();
        singleSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.readObserverCache = singleSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0;
        Snapshot.Companion companion = Snapshot.Companion;
        SingleSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda1 singleSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda1 = new SingleSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda1();
        singleSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.unregisterApplyObserver = companion.registerApplyObserver(singleSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda1);
    }

    @Override // androidx.compose.runtime.SnapshotFlowManagerImpl
    public void clearWatchSet$runtime(SendChannel sendChannel) {
        this.workingSoleWatchedObject = null;
        this.workingWatchSet = null;
    }

    @Override // androidx.compose.runtime.SnapshotFlowManagerImpl
    public final void commitSubscriptionChanges$runtime() {
        synchronized (getLock()) {
            try {
                this.soleWatchedObject = this.workingSoleWatchedObject;
                if (this.workingWatchSet == null) {
                    this.watchSet = null;
                } else {
                    if (this.watchSet == null) {
                        this.watchSet = ScatterSetKt.mutableScatterSetOf();
                    }
                    MutableScatterSet mutableScatterSet = this.watchSet;
                    this.watchSet = this.workingWatchSet;
                    this.workingWatchSet = mutableScatterSet;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.SnapshotFlowManagerImpl
    public final void dispose$runtime() {
        this.unregisterApplyObserver.dispose();
        this.workingSoleWatchedObject = null;
        this.workingWatchSet = null;
        synchronized (getLock()) {
            this.subscribedChannel = null;
            this.soleWatchedObject = null;
            this.watchSet = null;
        }
    }

    public final SendChannel getSubscribedChannel() {
        return this.subscribedChannel;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.runtime.MultiSubscriptionSnapshotFlowManager promote() {
        /*
            r17 = this;
            r0 = r17
            androidx.compose.runtime.MultiSubscriptionSnapshotFlowManager r1 = new androidx.compose.runtime.MultiSubscriptionSnapshotFlowManager
            r1.<init>()
            kotlinx.coroutines.channels.SendChannel r2 = r0.subscribedChannel
            if (r2 == 0) goto Lc
            goto L12
        Lc:
            java.lang.String r3 = "promote must only be called when a manager is managing subscriptions for one channel and needs to start managing them for a second"
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r3)
        L12:
            androidx.collection.MutableScatterSet r3 = r0.watchSet
            if (r3 != 0) goto L1f
            java.lang.Object r3 = r0.soleWatchedObject
            r3.getClass()
            r1.watch$runtime(r2, r3)
            goto L62
        L1f:
            java.lang.Object[] r4 = r3.elements
            long[] r3 = r3.metadata
            int r5 = r3.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L62
            r6 = 0
            r7 = r6
        L2a:
            r8 = r3[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L5d
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L44:
            if (r12 >= r10) goto L5b
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L57
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            r1.watch$runtime(r2, r13)
        L57:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L44
        L5b:
            if (r10 != r11) goto L62
        L5d:
            if (r7 == r5) goto L62
            int r7 = r7 + 1
            goto L2a
        L62:
            r1.commitSubscriptionChanges$runtime()
            r0.dispose$runtime()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.SingleSubscriptionSnapshotFlowManager.promote():androidx.compose.runtime.MultiSubscriptionSnapshotFlowManager");
    }

    @Override // androidx.compose.runtime.SnapshotFlowManagerImpl
    public Function1 readObserverFor$runtime(SendChannel sendChannel) {
        SendChannel sendChannel2 = this.subscribedChannel;
        if (!(sendChannel2 == null || Intrinsics.areEqual(sendChannel2, sendChannel))) {
            PreconditionsKt.throwIllegalStateException("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
        }
        this.subscribedChannel = sendChannel;
        return this.readObserverCache;
    }

    public final void setSubscribedChannel(SendChannel sendChannel) {
        this.subscribedChannel = sendChannel;
    }

    @Override // androidx.compose.runtime.SnapshotFlowManagerImpl
    public void watch$runtime(SendChannel sendChannel, Object obj) {
        if (!Intrinsics.areEqual(this.subscribedChannel, sendChannel)) {
            PreconditionsKt.throwIllegalStateException("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
        }
        MutableScatterSet mutableScatterSet = this.workingWatchSet;
        Object obj2 = this.workingSoleWatchedObject;
        if (mutableScatterSet != null) {
            if (!(obj2 == null)) {
                PreconditionsKt.throwIllegalStateException("workingSoleWatchedObject must be null when workingWatchSet is non-null");
            }
            mutableScatterSet.add(obj);
        } else {
            if (obj2 == null) {
                this.workingSoleWatchedObject = obj;
                return;
            }
            MutableScatterSet mutableScatterSetMutableScatterSetOf = ScatterSetKt.mutableScatterSetOf();
            mutableScatterSetMutableScatterSetOf.add(obj2);
            mutableScatterSetMutableScatterSetOf.add(obj);
            this.workingWatchSet = mutableScatterSetMutableScatterSetOf;
            this.workingSoleWatchedObject = null;
        }
    }
}
