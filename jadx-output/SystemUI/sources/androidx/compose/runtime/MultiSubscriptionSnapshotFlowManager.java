package androidx.compose.runtime;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.runtime.collection.ScopeMap;
import androidx.compose.runtime.snapshots.ObserverHandle;
import androidx.compose.runtime.snapshots.Snapshot;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.SendChannel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MultiSubscriptionSnapshotFlowManager extends SnapshotFlowManagerImpl {
    private final ObserverHandle unregisterApplyObserver;
    private MutableScatterMap subscriptions = ScopeMap.m2620constructorimpl(ScatterMapKt.mutableScatterMapOf());
    private final List<SubscriptionChange> pendingChanges = new ArrayList();
    private final MutableScatterSet toNotify = ScatterSetKt.mutableScatterSetOf();
    private final MutableScatterMap readObserverCache = ScatterMapKt.mutableScatterMapOf();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Add implements SubscriptionChange {
        private final SendChannel channel;
        private final Object obj;

        public Add(Object obj, SendChannel sendChannel) {
            this.obj = obj;
            this.channel = sendChannel;
        }

        public final SendChannel getChannel() {
            return this.channel;
        }

        public final Object getObj() {
            return this.obj;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RemoveScope implements SubscriptionChange {
        private final SendChannel channel;

        public RemoveScope(SendChannel sendChannel) {
            this.channel = sendChannel;
        }

        public final SendChannel getChannel() {
            return this.channel;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SubscriptionChange {
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /* renamed from: $r8$lambda$KH-Pzbxs2bsYzb7EDcqOsQ_xdjg, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit m2591$r8$lambda$KHPzbxs2bsYzb7EDcqOsQ_xdjg(androidx.compose.runtime.MultiSubscriptionSnapshotFlowManager r14, java.util.Set r15) {
        /*
            java.lang.Object r0 = r14.getLock()
            monitor-enter(r0)
            androidx.collection.MutableScatterMap r1 = r14.subscriptions     // Catch: java.lang.Throwable -> L56
            androidx.compose.runtime.MultiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0 r2 = new androidx.compose.runtime.MultiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L56
            r3 = 1
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L56
            r2.f$1 = r15     // Catch: java.lang.Throwable -> L56
            r2.f$0 = r14     // Catch: java.lang.Throwable -> L56
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L56
            androidx.compose.runtime.collection.ScopeMap.m2624forEachKeyimpl(r1, r2)     // Catch: java.lang.Throwable -> L56
            androidx.collection.MutableScatterSet r15 = r14.toNotify     // Catch: java.lang.Throwable -> L56
            java.lang.Object[] r1 = r15.elements     // Catch: java.lang.Throwable -> L56
            long[] r15 = r15.metadata     // Catch: java.lang.Throwable -> L56
            int r2 = r15.length     // Catch: java.lang.Throwable -> L56
            int r2 = r2 + (-2)
            if (r2 < 0) goto L63
            r3 = 0
            r4 = r3
        L24:
            r5 = r15[r4]     // Catch: java.lang.Throwable -> L56
            long r7 = ~r5     // Catch: java.lang.Throwable -> L56
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L5e
            int r7 = r4 - r2
            int r7 = ~r7     // Catch: java.lang.Throwable -> L56
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L3e:
            if (r9 >= r7) goto L5c
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L58
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]     // Catch: java.lang.Throwable -> L56
            kotlinx.coroutines.channels.SendChannel r10 = (kotlinx.coroutines.channels.SendChannel) r10     // Catch: java.lang.Throwable -> L56
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L56
            r10.mo11133trySendJP2dKIU(r11)     // Catch: java.lang.Throwable -> L56
            goto L58
        L56:
            r14 = move-exception
            goto L6c
        L58:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L3e
        L5c:
            if (r7 != r8) goto L63
        L5e:
            if (r4 == r2) goto L63
            int r4 = r4 + 1
            goto L24
        L63:
            androidx.collection.MutableScatterSet r14 = r14.toNotify     // Catch: java.lang.Throwable -> L56
            r14.clear()     // Catch: java.lang.Throwable -> L56
            monitor-exit(r0)
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L6c:
            monitor-exit(r0)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.MultiSubscriptionSnapshotFlowManager.m2591$r8$lambda$KHPzbxs2bsYzb7EDcqOsQ_xdjg(androidx.compose.runtime.MultiSubscriptionSnapshotFlowManager, java.util.Set):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* renamed from: $r8$lambda$xNNEdMVot8VHS-aAteXRpilElDA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit m2592$r8$lambda$xNNEdMVot8VHSaAteXRpilElDA(java.util.Set r12, androidx.compose.runtime.MultiSubscriptionSnapshotFlowManager r13, java.lang.Object r14) {
        /*
            boolean r12 = r12.contains(r14)
            if (r12 == 0) goto L62
            androidx.collection.MutableScatterMap r12 = r13.subscriptions
            java.lang.Object r12 = r12.get(r14)
            if (r12 == 0) goto L62
            boolean r14 = r12 instanceof androidx.collection.MutableScatterSet
            if (r14 == 0) goto L5b
            androidx.collection.MutableScatterSet r12 = (androidx.collection.MutableScatterSet) r12
            java.lang.Object[] r14 = r12.elements
            long[] r12 = r12.metadata
            int r0 = r12.length
            int r0 = r0 + (-2)
            if (r0 < 0) goto L62
            r1 = 0
            r2 = r1
        L1f:
            r3 = r12[r2]
            long r5 = ~r3
            r7 = 7
            long r5 = r5 << r7
            long r5 = r5 & r3
            r7 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r7
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 == 0) goto L56
            int r5 = r2 - r0
            int r5 = ~r5
            int r5 = r5 >>> 31
            r6 = 8
            int r5 = 8 - r5
            r7 = r1
        L39:
            if (r7 >= r5) goto L54
            r8 = 255(0xff, double:1.26E-321)
            long r8 = r8 & r3
            r10 = 128(0x80, double:6.3E-322)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 >= 0) goto L50
            int r8 = r2 << 3
            int r8 = r8 + r7
            r8 = r14[r8]
            kotlinx.coroutines.channels.SendChannel r8 = (kotlinx.coroutines.channels.SendChannel) r8
            androidx.collection.MutableScatterSet r9 = r13.toNotify
            r9.add(r8)
        L50:
            long r3 = r3 >> r6
            int r7 = r7 + 1
            goto L39
        L54:
            if (r5 != r6) goto L62
        L56:
            if (r2 == r0) goto L62
            int r2 = r2 + 1
            goto L1f
        L5b:
            kotlinx.coroutines.channels.SendChannel r12 = (kotlinx.coroutines.channels.SendChannel) r12
            androidx.collection.MutableScatterSet r13 = r13.toNotify
            r13.add(r12)
        L62:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.MultiSubscriptionSnapshotFlowManager.m2592$r8$lambda$xNNEdMVot8VHSaAteXRpilElDA(java.util.Set, androidx.compose.runtime.MultiSubscriptionSnapshotFlowManager, java.lang.Object):kotlin.Unit");
    }

    public MultiSubscriptionSnapshotFlowManager() {
        Snapshot.Companion companion = Snapshot.Companion;
        MultiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda1 multiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda1 = new MultiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda1();
        multiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.unregisterApplyObserver = companion.registerApplyObserver(multiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda1);
    }

    @Override // androidx.compose.runtime.SnapshotFlowManagerImpl
    public void clearWatchSet$runtime(SendChannel sendChannel) {
        this.pendingChanges.add(new RemoveScope(sendChannel));
    }

    @Override // androidx.compose.runtime.SnapshotFlowManagerImpl
    public final void commitSubscriptionChanges$runtime() {
        synchronized (getLock()) {
            try {
                List<SubscriptionChange> list = this.pendingChanges;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    SubscriptionChange subscriptionChange = list.get(i);
                    if (subscriptionChange instanceof Add) {
                        ScopeMap.m2616addimpl(this.subscriptions, ((Add) subscriptionChange).getObj(), ((Add) subscriptionChange).getChannel());
                    } else {
                        if (!(subscriptionChange instanceof RemoveScope)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ScopeMap.m2630removeScopeimpl(this.subscriptions, ((RemoveScope) subscriptionChange).getChannel());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.pendingChanges.clear();
    }

    @Override // androidx.compose.runtime.SnapshotFlowManagerImpl
    public final void dispose$runtime() {
        this.unregisterApplyObserver.dispose();
        this.pendingChanges.clear();
        this.readObserverCache.clear();
        synchronized (getLock()) {
            this.subscriptions.clear();
        }
    }

    @Override // androidx.compose.runtime.SnapshotFlowManagerImpl
    public Function1 readObserverFor$runtime(SendChannel sendChannel) {
        Function1 function1 = (Function1) this.readObserverCache.get(sendChannel);
        if (function1 != null) {
            return function1;
        }
        MultiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0 multiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0 = new MultiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0(0);
        multiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0.f$0 = this;
        multiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0.f$1 = sendChannel;
        VarHandle.storeStoreFence();
        this.readObserverCache.put(sendChannel, multiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0);
        return multiSubscriptionSnapshotFlowManager$$ExternalSyntheticLambda0;
    }

    @Override // androidx.compose.runtime.SnapshotFlowManagerImpl
    public void watch$runtime(SendChannel sendChannel, Object obj) {
        this.pendingChanges.add(new Add(obj, sendChannel));
    }
}
