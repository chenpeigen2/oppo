package androidx.compose.ui.graphics.layer;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.ui.graphics.InlineClassHelperKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ChildLayerDependenciesTracker {
    private MutableScatterSet dependenciesSet;
    private GraphicsLayer dependency;
    private MutableScatterSet oldDependenciesSet;
    private GraphicsLayer oldDependency;
    public boolean trackingInProgress;

    public final boolean onDependencyAdded(GraphicsLayer graphicsLayer) {
        if (!this.trackingInProgress) {
            InlineClassHelperKt.throwIllegalArgumentException("Only add dependencies during a tracking");
        }
        MutableScatterSet mutableScatterSet = this.dependenciesSet;
        if (mutableScatterSet != null) {
            mutableScatterSet.add(graphicsLayer);
        } else if (this.dependency != null) {
            MutableScatterSet mutableScatterSetMutableScatterSetOf = ScatterSetKt.mutableScatterSetOf();
            GraphicsLayer graphicsLayer2 = this.dependency;
            graphicsLayer2.getClass();
            mutableScatterSetMutableScatterSetOf.add(graphicsLayer2);
            mutableScatterSetMutableScatterSetOf.add(graphicsLayer);
            this.dependenciesSet = mutableScatterSetMutableScatterSetOf;
            this.dependency = null;
        } else {
            this.dependency = graphicsLayer;
        }
        if (this.oldDependenciesSet != null) {
            return !r0.remove(graphicsLayer);
        }
        if (this.oldDependency != graphicsLayer) {
            return true;
        }
        this.oldDependency = null;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void removeDependencies(kotlin.jvm.functions.Function1 r15) {
        /*
            r14 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r14.dependency
            if (r0 == 0) goto La
            r15.invoke(r0)
            r0 = 0
            r14.dependency = r0
        La:
            androidx.collection.MutableScatterSet r14 = r14.dependenciesSet
            if (r14 == 0) goto L54
            java.lang.Object[] r0 = r14.elements
            long[] r1 = r14.metadata
            int r2 = r1.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L51
            r3 = 0
            r4 = r3
        L19:
            r5 = r1[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L4c
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L33:
            if (r9 >= r7) goto L4a
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L46
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r0[r10]
            r15.invoke(r10)
        L46:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L33
        L4a:
            if (r7 != r8) goto L51
        L4c:
            if (r4 == r2) goto L51
            int r4 = r4 + 1
            goto L19
        L51:
            r14.clear()
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.removeDependencies(kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void withTracking(kotlin.jvm.functions.Function1 r14, kotlin.jvm.functions.Function0 r15) {
        /*
            r13 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r13.dependency
            r13.oldDependency = r0
            androidx.collection.MutableScatterSet r0 = r13.dependenciesSet
            if (r0 == 0) goto L1e
            boolean r1 = r0.isNotEmpty()
            if (r1 == 0) goto L1e
            androidx.collection.MutableScatterSet r1 = r13.oldDependenciesSet
            if (r1 != 0) goto L18
            androidx.collection.MutableScatterSet r1 = androidx.collection.ScatterSetKt.mutableScatterSetOf()
            r13.oldDependenciesSet = r1
        L18:
            r1.addAll(r0)
            r0.clear()
        L1e:
            r0 = 1
            r13.trackingInProgress = r0
            r15.invoke()
            r15 = 0
            r13.trackingInProgress = r15
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r13.oldDependency
            if (r0 == 0) goto L2e
            r14.invoke(r0)
        L2e:
            androidx.collection.MutableScatterSet r13 = r13.oldDependenciesSet
            if (r13 == 0) goto L7d
            boolean r0 = r13.isNotEmpty()
            if (r0 == 0) goto L7d
            java.lang.Object[] r0 = r13.elements
            long[] r1 = r13.metadata
            int r2 = r1.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L7a
            r3 = r15
        L42:
            r4 = r1[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L75
            int r6 = r3 - r2
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r15
        L5c:
            if (r8 >= r6) goto L73
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L6f
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            r14.invoke(r9)
        L6f:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L5c
        L73:
            if (r6 != r7) goto L7a
        L75:
            if (r3 == r2) goto L7a
            int r3 = r3 + 1
            goto L42
        L7a:
            r13.clear()
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker.withTracking(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0):void");
    }
}
