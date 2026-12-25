package com.android.systemui.kairos.internal;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSet;
import androidx.collection.ScatterSetKt;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.MuxLifecycleState;
import com.android.systemui.kairos.internal.util.Bag;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BiFunction;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DepthTracker {
    public boolean dirty_depthIsDirect;
    public int dirty_directDepth;
    public int dirty_indirectDepth;
    public boolean dirty_isIndirectRoot;
    public int snapshotDirectDepth;
    public int snapshotIndirectDepth;
    public boolean snapshotIsDirect;
    public boolean snapshotIsIndirectRoot;
    private final MutableScatterSet _snapshotIndirectRoots = new MutableScatterSet();
    private final MutableScatterSet indirectAdditions = new MutableScatterSet();
    private final MutableScatterSet indirectRemovals = new MutableScatterSet();
    private final TreeMap<Integer, Integer> dirty_directUpstreamDepths = new TreeMap<>();
    private final TreeMap<Integer, Integer> dirty_indirectUpstreamDepths = new TreeMap<>();
    private final Bag dirty_indirectUpstreamRoots = new Bag();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.DepthTracker$addDirectUpstream$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements BiFunction {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Integer num = (Integer) obj2;
            if (num == null) {
                return null;
            }
            int iIntValue = num.intValue() - 1;
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (iIntValue > 0) {
                return numValueOf;
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.DepthTracker$addDirectUpstream$2, reason: invalid class name */
    public final class AnonymousClass2 implements BiFunction {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Integer num = (Integer) obj2;
            return Integer.valueOf(num != null ? 1 + num.intValue() : 1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.DepthTracker$addIndirectUpstream$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class C13571 implements BiFunction {
        public static final C13571 INSTANCE = new C13571();

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Integer num = (Integer) obj2;
            if (num == null) {
                return null;
            }
            int iIntValue = num.intValue() - 1;
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (iIntValue > 0) {
                return numValueOf;
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.DepthTracker$addIndirectUpstream$2, reason: invalid class name and case insensitive filesystem */
    public final class C13582 implements BiFunction {
        public static final C13582 INSTANCE = new C13582();

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Integer num = (Integer) obj2;
            return Integer.valueOf(num != null ? 1 + num.intValue() : 1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.DepthTracker$removeDirectUpstream$1, reason: invalid class name and case insensitive filesystem */
    public final class C13591 implements BiFunction {
        public static final C13591 INSTANCE = new C13591();

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Integer num = (Integer) obj2;
            if (num == null) {
                return null;
            }
            int iIntValue = num.intValue() - 1;
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (iIntValue > 0) {
                return numValueOf;
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.internal.DepthTracker$removeIndirectUpstream$1, reason: invalid class name and case insensitive filesystem */
    public final class C13601 implements BiFunction {
        public static final C13601 INSTANCE = new C13601();

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Integer num = (Integer) obj2;
            if (num == null) {
                return null;
            }
            int iIntValue = num.intValue() - 1;
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (iIntValue > 0) {
                return numValueOf;
            }
            return null;
        }
    }

    /* renamed from: $r8$lambda$7ZobJQkvZTUfxiM-cPBbfO3fIKU, reason: not valid java name */
    public static Unit m5826$r8$lambda$7ZobJQkvZTUfxiMcPBbfO3fIKU(DepthTracker depthTracker, boolean z, MuxNode muxNode, MutableScatterSet mutableScatterSet) {
        mutableScatterSet.addAll(depthTracker.indirectRemovals);
        if (z && !depthTracker.dirty_isIndirectRoot) {
            mutableScatterSet.add((MuxDeferredNode) muxNode);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$hj84lBs73oIm9ykfEegwotsr2k0(DepthTracker depthTracker, boolean z, MuxNode muxNode, MutableScatterSet mutableScatterSet) {
        mutableScatterSet.addAll(depthTracker.indirectAdditions);
        if (!z && depthTracker.dirty_isIndirectRoot) {
            mutableScatterSet.add((MuxDeferredNode) muxNode);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$zlNb6vltPs4N1EPKFm9V2kspAYY(DepthTracker depthTracker, MuxNode muxNode, MutableScatterSet mutableScatterSet) {
        depthTracker.dirty_indirectUpstreamRoots.addAllKeysTo(mutableScatterSet);
        if (depthTracker.dirty_isIndirectRoot) {
            mutableScatterSet.add((MuxDeferredNode) muxNode);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.collection.ScatterSet applyRemovalDiff(androidx.collection.MutableScatterSet r14, androidx.collection.ScatterSet r15) {
        /*
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto L7
            return r15
        L7:
            androidx.collection.MutableScatterSet r0 = androidx.collection.ScatterSetKt.mutableScatterSetOf()
            java.lang.Object[] r1 = r15.elements
            long[] r15 = r15.metadata
            int r2 = r15.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L54
            r3 = 0
            r4 = r3
        L16:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L4f
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L30:
            if (r9 >= r7) goto L4d
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L49
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            boolean r11 = r14.remove(r10)
            if (r11 != 0) goto L49
            r0.add(r10)
        L49:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L30
        L4d:
            if (r7 != r8) goto L54
        L4f:
            if (r4 == r2) goto L54
            int r4 = r4 + 1
            goto L16
        L54:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.DepthTracker.applyRemovalDiff(androidx.collection.MutableScatterSet, androidx.collection.ScatterSet):androidx.collection.ScatterSet");
    }

    private final boolean getTrackIndirectRootDiffs() {
        return !this.snapshotIsDirect;
    }

    public static /* synthetic */ boolean updateIndirectRoots$default(DepthTracker depthTracker, ScatterSet scatterSet, ScatterSet scatterSet2, MuxDeferredNode muxDeferredNode, int i) {
        if ((i & 1) != 0) {
            scatterSet = null;
        }
        if ((i & 2) != 0) {
            scatterSet2 = null;
        }
        if ((i & 4) != 0) {
            muxDeferredNode = null;
        }
        return depthTracker.updateIndirectRoots(scatterSet, scatterSet2, muxDeferredNode);
    }

    public final boolean addDirectUpstream(Integer num, int i) {
        if (num != null) {
            this.dirty_directUpstreamDepths.compute(num, AnonymousClass1.INSTANCE);
        }
        this.dirty_directUpstreamDepths.compute(Integer.valueOf(i), AnonymousClass2.INSTANCE);
        return recalcDepth();
    }

    public final boolean addIndirectUpstream(Integer num, int i) {
        if (num != null && num.intValue() == i) {
            return false;
        }
        if (num != null) {
            this.dirty_indirectUpstreamDepths.compute(num, C13571.INSTANCE);
        }
        this.dirty_indirectUpstreamDepths.compute(Integer.valueOf(i), C13582.INSTANCE);
        return recalcIndirDepth();
    }

    public final void applyChanges(Scheduler scheduler, DownstreamSet downstreamSet, MuxNode muxNode) {
        if (this.dirty_depthIsDirect) {
            if (this.snapshotIsDirect) {
                int i = this.snapshotDirectDepth;
                reset(muxNode instanceof MuxDeferredNode ? (MuxDeferredNode) muxNode : null);
                downstreamSet.adjustDirectUpstream(scheduler, i, this.dirty_directDepth);
                return;
            } else {
                int i2 = this.snapshotIndirectDepth;
                ScatterSet snapshotIndirectRoots = getSnapshotIndirectRoots();
                reset(muxNode instanceof MuxDeferredNode ? (MuxDeferredNode) muxNode : null);
                downstreamSet.moveIndirectUpstreamToDirect(scheduler, i2, snapshotIndirectRoots, this.dirty_directDepth);
                return;
            }
        }
        if (!this.dirty_indirectUpstreamRoots.isNotEmpty() && !this.dirty_isIndirectRoot) {
            muxNode.getLifecycle().setLifecycleState(MuxLifecycleState.Dead.INSTANCE);
            if (this.snapshotIsDirect) {
                downstreamSet.removeDirectUpstream(scheduler, this.snapshotDirectDepth);
                return;
            } else {
                downstreamSet.removeIndirectUpstream(scheduler, this.snapshotIndirectDepth, getSnapshotIndirectRoots());
                return;
            }
        }
        if (this.snapshotIsDirect) {
            int i3 = this.snapshotDirectDepth;
            DepthTracker$$ExternalSyntheticLambda0 depthTracker$$ExternalSyntheticLambda0 = new DepthTracker$$ExternalSyntheticLambda0();
            depthTracker$$ExternalSyntheticLambda0.f$0 = this;
            depthTracker$$ExternalSyntheticLambda0.f$1 = muxNode;
            VarHandle.storeStoreFence();
            MutableScatterSet mutableScatterSetMutableScatterSetOf = ScatterSetKt.mutableScatterSetOf();
            depthTracker$$ExternalSyntheticLambda0.invoke(mutableScatterSetMutableScatterSetOf);
            reset(muxNode instanceof MuxDeferredNode ? (MuxDeferredNode) muxNode : null);
            downstreamSet.moveDirectUpstreamToIndirect(scheduler, i3, this.dirty_indirectDepth, mutableScatterSetMutableScatterSetOf);
            return;
        }
        int i4 = this.snapshotIndirectDepth;
        boolean z = this.snapshotIsIndirectRoot;
        DepthTracker$$ExternalSyntheticLambda1 depthTracker$$ExternalSyntheticLambda1 = new DepthTracker$$ExternalSyntheticLambda1(0);
        depthTracker$$ExternalSyntheticLambda1.f$0 = this;
        depthTracker$$ExternalSyntheticLambda1.f$1 = z;
        depthTracker$$ExternalSyntheticLambda1.f$2 = muxNode;
        VarHandle.storeStoreFence();
        MutableScatterSet mutableScatterSetMutableScatterSetOf2 = ScatterSetKt.mutableScatterSetOf();
        depthTracker$$ExternalSyntheticLambda1.invoke(mutableScatterSetMutableScatterSetOf2);
        DepthTracker$$ExternalSyntheticLambda1 depthTracker$$ExternalSyntheticLambda12 = new DepthTracker$$ExternalSyntheticLambda1(1);
        depthTracker$$ExternalSyntheticLambda12.f$0 = this;
        depthTracker$$ExternalSyntheticLambda12.f$1 = z;
        depthTracker$$ExternalSyntheticLambda12.f$2 = muxNode;
        VarHandle.storeStoreFence();
        MutableScatterSet mutableScatterSetMutableScatterSetOf3 = ScatterSetKt.mutableScatterSetOf();
        depthTracker$$ExternalSyntheticLambda12.invoke(mutableScatterSetMutableScatterSetOf3);
        reset(muxNode instanceof MuxDeferredNode ? (MuxDeferredNode) muxNode : null);
        downstreamSet.adjustIndirectUpstream(scheduler, i4, this.dirty_indirectDepth, mutableScatterSetMutableScatterSetOf2, mutableScatterSetMutableScatterSetOf3);
    }

    public final int getDirty_directDepth() {
        return this.dirty_directDepth;
    }

    public final int getSnapshotDirectDepth() {
        return this.snapshotDirectDepth;
    }

    public final int getSnapshotIndirectDepth() {
        return this.snapshotIndirectDepth;
    }

    public final ScatterSet getSnapshotIndirectRoots() {
        MutableScatterSet mutableScatterSet = this._snapshotIndirectRoots;
        MutableScatterSet mutableScatterSetMutableScatterSetOf = ScatterSetKt.mutableScatterSetOf();
        mutableScatterSetMutableScatterSetOf.addAll(mutableScatterSet);
        return mutableScatterSetMutableScatterSetOf;
    }

    public final boolean getSnapshotIsDirect() {
        return this.snapshotIsDirect;
    }

    public final boolean isDirty() {
        boolean z = this.snapshotIsDirect;
        boolean z2 = this.dirty_depthIsDirect;
        return z ? (z2 && this.snapshotDirectDepth == this.dirty_directDepth) ? false : true : z2 || this.snapshotIsIndirectRoot != this.dirty_isIndirectRoot || this.snapshotIndirectDepth != this.dirty_indirectDepth || this.indirectAdditions.isNotEmpty() || this.indirectRemovals.isNotEmpty();
    }

    public final void propagateChanges(Scheduler scheduler, MuxNode muxNode) {
        if (isDirty()) {
            schedule(scheduler, muxNode);
        }
    }

    public final boolean recalcDepth() {
        Map.Entry<Integer, Integer> entryLastEntry = this.dirty_directUpstreamDepths.lastEntry();
        int iIntValue = entryLastEntry != null ? entryLastEntry.getKey().intValue() + 1 : 0;
        boolean z = !this.dirty_directUpstreamDepths.isEmpty();
        boolean z2 = this.dirty_depthIsDirect != z;
        this.dirty_depthIsDirect = z;
        boolean z3 = iIntValue != this.dirty_directDepth;
        this.dirty_directDepth = iIntValue;
        return z3 | z2;
    }

    public final boolean recalcIndirDepth() {
        Map.Entry<Integer, Integer> entryLastEntry = this.dirty_indirectUpstreamDepths.lastEntry();
        boolean z = false;
        int iIntValue = entryLastEntry != null ? entryLastEntry.getKey().intValue() + 1 : 0;
        if (!this.dirty_depthIsDirect && !this.dirty_isIndirectRoot && iIntValue != this.dirty_indirectDepth) {
            z = true;
        }
        this.dirty_indirectDepth = iIntValue;
        return z;
    }

    public final boolean removeDirectUpstream(int i) {
        this.dirty_directUpstreamDepths.compute(Integer.valueOf(i), C13591.INSTANCE);
        return recalcDepth();
    }

    public final boolean removeIndirectUpstream(int i) {
        this.dirty_indirectUpstreamDepths.compute(Integer.valueOf(i), C13601.INSTANCE);
        return recalcIndirDepth();
    }

    public final void reset(MuxDeferredNode muxDeferredNode) {
        this.snapshotIsDirect = this.dirty_depthIsDirect;
        this.snapshotDirectDepth = this.dirty_directDepth;
        this.snapshotIndirectDepth = this.dirty_indirectDepth;
        if (this.indirectAdditions.isNotEmpty() || this.indirectRemovals.isNotEmpty() || this.snapshotIsIndirectRoot != this.dirty_isIndirectRoot) {
            this._snapshotIndirectRoots.clear();
            this.dirty_indirectUpstreamRoots.addAllKeysTo(this._snapshotIndirectRoots);
            if (this.dirty_isIndirectRoot) {
                MutableScatterSet mutableScatterSet = this._snapshotIndirectRoots;
                muxDeferredNode.getClass();
                mutableScatterSet.add(muxDeferredNode);
            }
        }
        this.snapshotIsIndirectRoot = this.dirty_isIndirectRoot;
        this.indirectAdditions.clear();
        this.indirectRemovals.clear();
    }

    public final void schedule(Scheduler scheduler, MuxNode muxNode) {
        if (this.dirty_depthIsDirect) {
            scheduler.schedule(this.dirty_directDepth, muxNode);
        } else {
            scheduler.scheduleIndirect(this.dirty_indirectDepth, muxNode);
        }
    }

    public final void setDirty_directDepth(int i) {
        this.dirty_directDepth = i;
    }

    public final boolean setIsIndirectRoot(boolean z) {
        if (z == this.dirty_isIndirectRoot) {
            return false;
        }
        this.dirty_isIndirectRoot = z;
        return !this.dirty_depthIsDirect;
    }

    public final void setSnapshotDirectDepth(int i) {
        this.snapshotDirectDepth = i;
    }

    public final void setSnapshotIndirectDepth(int i) {
        this.snapshotIndirectDepth = i;
    }

    public final void setSnapshotIsDirect(boolean z) {
        this.snapshotIsDirect = z;
    }

    public String toString() {
        boolean z = this.snapshotIsDirect;
        int i = this.snapshotDirectDepth;
        int i2 = this.snapshotIndirectDepth;
        ScatterSet snapshotIndirectRoots = getSnapshotIndirectRoots();
        boolean z2 = this.dirty_isIndirectRoot;
        TreeMap<Integer, Integer> treeMap = this.dirty_directUpstreamDepths;
        TreeMap<Integer, Integer> treeMap2 = this.dirty_indirectUpstreamDepths;
        Bag bag = this.dirty_indirectUpstreamRoots;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("DepthTracker(sIsDirect=", i, ", sDirectDepth=", ", sIndirectDepth=", z);
        sbM.append(i2);
        sbM.append(", sIndirectRoots=");
        sbM.append(snapshotIndirectRoots);
        sbM.append(", dIsIndirectRoot=");
        sbM.append(z2);
        sbM.append(", dDirectDepths=");
        sbM.append(treeMap);
        sbM.append(", dIndirectDepths=");
        sbM.append(treeMap2);
        sbM.append(", dIndirectRoots=");
        sbM.append(bag);
        sbM.append(")");
        return sbM.toString();
    }

    public final boolean updateIndirectRoots(ScatterSet scatterSet, ScatterSet scatterSet2, MuxDeferredNode muxDeferredNode) {
        boolean z;
        boolean z2;
        ScatterSet scatterSetRemoveAll;
        ScatterSet scatterSetAddAll;
        if (scatterSet == null || (scatterSetAddAll = this.dirty_indirectUpstreamRoots.addAll(scatterSet, muxDeferredNode)) == null) {
            z = false;
        } else {
            if (!this.snapshotIsDirect) {
                this.indirectAdditions.addAll(applyRemovalDiff(this.indirectRemovals, scatterSetAddAll));
            }
            z = true;
        }
        if (scatterSet2 == null || (scatterSetRemoveAll = this.dirty_indirectUpstreamRoots.removeAll(scatterSet2)) == null) {
            z2 = false;
        } else {
            if (!this.snapshotIsDirect) {
                this.indirectRemovals.addAll(applyRemovalDiff(this.indirectAdditions, scatterSetRemoveAll));
            }
            z2 = true;
        }
        return !this.dirty_depthIsDirect && (z || z2);
    }
}
