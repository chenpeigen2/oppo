package com.android.systemui.compose;

import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.tooling.SnapshotInstanceObservers;
import androidx.compose.runtime.snapshots.tooling.SnapshotObserver;
import androidx.compose.runtime.tooling.CompositionObserver;
import androidx.compose.runtime.tooling.CompositionRegistrationObserver;
import androidx.compose.runtime.tooling.ObservableComposition;
import com.android.internal.dev.perfetto.sdk.PerfettoTrace;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RecompositionStateTracingObserver implements CompositionObserver, CompositionRegistrationObserver, AutoCloseable, SnapshotObserver {
    public static final Companion Companion = new Companion();
    private static final long[] EMPTY_FLOW_IDS = new long[0];
    private final MutableScatterMap compositionHandles = ScatterMapKt.mutableScatterMapOf();
    private final MutableScatterMap scopes = ScatterMapKt.mutableScatterMapOf();
    private final Tracer tracer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final long[] getEMPTY_FLOW_IDS$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            return RecompositionStateTracingObserver.EMPTY_FLOW_IDS;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Tracer {
        void beginSection(String str, String str2, long[] jArr, long[] jArr2);

        void instantEvent(String str, String str2, long[] jArr, long[] jArr2);
    }

    public RecompositionStateTracingObserver(Tracer tracer) {
        this.tracer = tracer;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    @Override // java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            r14 = this;
            androidx.collection.MutableScatterMap r0 = r14.compositionHandles
            java.lang.Object[] r1 = r0.values
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L47
            r3 = 0
            r4 = r3
        Ld:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L42
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L27:
            if (r9 >= r7) goto L40
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L3c
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.runtime.tooling.CompositionObserverHandle r10 = (androidx.compose.runtime.tooling.CompositionObserverHandle) r10
            r10.dispose()
        L3c:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L27
        L40:
            if (r7 != r8) goto L47
        L42:
            if (r4 == r2) goto L47
            int r4 = r4 + 1
            goto Ld
        L47:
            androidx.collection.MutableScatterMap r0 = r14.compositionHandles
            r0.clear()
            androidx.collection.MutableScatterMap r14 = r14.scopes
            r14.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.compose.RecompositionStateTracingObserver.close():void");
    }

    @Override // androidx.compose.runtime.snapshots.tooling.SnapshotObserver
    public /* bridge */ /* synthetic */ void onApplied(Snapshot snapshot, Set set) {
        super.onApplied(snapshot, set);
    }

    @Override // androidx.compose.runtime.tooling.CompositionObserver
    public void onBeginComposition(ObservableComposition observableComposition) {
    }

    @Override // androidx.compose.runtime.tooling.CompositionRegistrationObserver
    public void onCompositionRegistered(ObservableComposition observableComposition) {
        this.compositionHandles.set(observableComposition, observableComposition.setObserver(this));
    }

    @Override // androidx.compose.runtime.tooling.CompositionRegistrationObserver
    public void onCompositionUnregistered(ObservableComposition observableComposition) {
        this.compositionHandles.remove(observableComposition);
    }

    @Override // androidx.compose.runtime.snapshots.tooling.SnapshotObserver
    public /* bridge */ /* synthetic */ void onCreated(Snapshot snapshot, Snapshot snapshot2, SnapshotInstanceObservers snapshotInstanceObservers) {
        super.onCreated(snapshot, snapshot2, snapshotInstanceObservers);
    }

    @Override // androidx.compose.runtime.tooling.CompositionObserver
    public void onEndComposition(ObservableComposition observableComposition) {
    }

    @Override // androidx.compose.runtime.snapshots.tooling.SnapshotObserver
    public /* bridge */ /* synthetic */ SnapshotInstanceObservers onPreCreate(Snapshot snapshot, boolean z) {
        return super.onPreCreate(snapshot, z);
    }

    @Override // androidx.compose.runtime.snapshots.tooling.SnapshotObserver
    public /* bridge */ /* synthetic */ void onPreDispose(Snapshot snapshot) {
        super.onPreDispose(snapshot);
    }

    @Override // androidx.compose.runtime.tooling.CompositionObserver
    public void onReadInScope(RecomposeScope recomposeScope, Object obj) {
        ((PerfettoSdkTracer) this.tracer).getClass();
        if (PerfettoSdkTracerKt.RECOMPOSITION_CATEGORY.isEnabled()) {
            ScopeData scopeData = (ScopeData) this.scopes.get(recomposeScope);
            if (scopeData == null) {
                scopeData = new ScopeData(recomposeScope);
                this.scopes.set(recomposeScope, scopeData);
            }
            ((PerfettoSdkTracer) this.tracer).instantEvent(OpaqueKey$$ExternalSyntheticOutline0.m(obj, "State read of "), ArraysKt___ArraysKt.joinToString$default(new Exception().getStackTrace(), OplusKeyguardSimInputViewController.LINE_BREAKS, null, new RecompositionTracerKt$$ExternalSyntheticLambda0(), 30), new long[]{(RecompositionTracerKt.identityHashCode(recomposeScope) << 32) | RecompositionTracerKt.identityHashCode(obj)}, EMPTY_FLOW_IDS);
            scopeData.read(obj);
        }
    }

    @Override // androidx.compose.runtime.tooling.CompositionObserver
    public void onScopeDisposed(RecomposeScope recomposeScope) {
        this.scopes.remove(recomposeScope);
    }

    @Override // androidx.compose.runtime.tooling.CompositionObserver
    public void onScopeEnter(RecomposeScope recomposeScope) {
        ScopeData scopeData;
        ((PerfettoSdkTracer) this.tracer).getClass();
        if (PerfettoSdkTracerKt.RECOMPOSITION_CATEGORY.isEnabled() && (scopeData = (ScopeData) this.scopes.get(recomposeScope)) != null) {
            scopeData.resetReads();
            if (scopeData.hasInvalidations()) {
                ((PerfettoSdkTracer) this.tracer).beginSection("Recompose group", "", EMPTY_FLOW_IDS, scopeData.invalidationFlowIds());
                scopeData.setStartedSlice(true);
            }
        }
    }

    @Override // androidx.compose.runtime.tooling.CompositionObserver
    public void onScopeExit(RecomposeScope recomposeScope) {
        ((PerfettoSdkTracer) this.tracer).getClass();
        if (PerfettoSdkTracerKt.RECOMPOSITION_CATEGORY.isEnabled()) {
            ScopeData scopeData = (ScopeData) this.scopes.get(recomposeScope);
            if (scopeData != null) {
                scopeData.resetInvalidations();
            }
            if (scopeData == null || !scopeData.getStartedSlice()) {
                return;
            }
            scopeData.setStartedSlice(false);
            ((PerfettoSdkTracer) this.tracer).getClass();
            PerfettoTrace.end(PerfettoSdkTracerKt.RECOMPOSITION_CATEGORY).emit();
        }
    }

    @Override // androidx.compose.runtime.tooling.CompositionObserver
    public void onScopeInvalidated(RecomposeScope recomposeScope, Object obj) {
        ((PerfettoSdkTracer) this.tracer).getClass();
        if (PerfettoSdkTracerKt.RECOMPOSITION_CATEGORY.isEnabled()) {
            if (obj == null) {
                ((PerfettoSdkTracer) this.tracer).instantEvent("Direct invalidation", ArraysKt___ArraysKt.joinToString$default(new Exception().getStackTrace(), OplusKeyguardSimInputViewController.LINE_BREAKS, null, new RecompositionTracerKt$$ExternalSyntheticLambda0(), 30), new long[]{(RecompositionTracerKt.identityHashCode(recomposeScope) << 32) | RecompositionTracerKt.identityHashCode(null)}, EMPTY_FLOW_IDS);
            }
            ScopeData scopeData = (ScopeData) this.scopes.get(recomposeScope);
            if (scopeData != null) {
                scopeData.invalidateWith(obj);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStateWrite(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.compose.RecompositionStateTracingObserver.onStateWrite(java.lang.Object):void");
    }
}
