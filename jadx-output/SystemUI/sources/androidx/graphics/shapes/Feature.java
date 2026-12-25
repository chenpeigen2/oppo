package androidx.graphics.shapes;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Feature {
    public static final Factory Factory = new Factory();
    private final List<Cubic> cubics;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Corner extends Feature {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final boolean convex;

        public Corner(List<? extends Cubic> list, boolean z) {
            super(list);
            this.convex = z;
        }

        public final boolean getConvex() {
            return this.convex;
        }

        @Override // androidx.graphics.shapes.Feature
        public Corner reversed() {
            ArrayList arrayList = new ArrayList();
            for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(getCubics()); -1 < lastIndex; lastIndex--) {
                arrayList.add(getCubics().get(lastIndex).reverse());
            }
            return new Corner(arrayList, !this.convex);
        }

        public String toString() {
            return "Corner: cubics=" + CollectionsKt___CollectionsKt.joinToString$default(getCubics(), ", ", null, null, new Feature$Corner$$ExternalSyntheticLambda0(), 30) + " convex=" + this.convex;
        }

        @Override // androidx.graphics.shapes.Feature
        public Feature transformed(PointTransformer pointTransformer) {
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            int size = getCubics().size();
            for (int i = 0; i < size; i++) {
                listCreateListBuilder.add(getCubics().get(i).transformed(pointTransformer));
            }
            return new Corner(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), this.convex);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Edge extends Feature {
        public Edge(List<? extends Cubic> list) {
            super(list);
        }

        @Override // androidx.graphics.shapes.Feature
        public Edge reversed() {
            ArrayList arrayList = new ArrayList();
            for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(getCubics()); -1 < lastIndex; lastIndex--) {
                arrayList.add(getCubics().get(lastIndex).reverse());
            }
            return new Edge(arrayList);
        }

        public String toString() {
            return "Edge";
        }

        @Override // androidx.graphics.shapes.Feature
        public Edge transformed(PointTransformer pointTransformer) {
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            int size = getCubics().size();
            for (int i = 0; i < size; i++) {
                listCreateListBuilder.add(getCubics().get(i).transformed(pointTransformer));
            }
            return new Edge(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory {
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
        
            okio.Path$$ExternalSyntheticBUOutline0.m("Feature must be continuous, with the anchor points of all cubics matching the anchor points of the preceding and succeeding cubics");
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x005b, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void validated(androidx.graphics.shapes.Feature r6) {
            /*
                java.util.List r0 = r6.getCubics()
                java.util.Collection r0 = (java.util.Collection) r0
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L5c
                java.util.List r0 = r6.getCubics()
                java.lang.Object r0 = kotlin.collections.CollectionsKt___CollectionsKt.first(r0)
                androidx.graphics.shapes.Cubic r0 = (androidx.graphics.shapes.Cubic) r0
                java.util.List r1 = r6.getCubics()
                int r1 = kotlin.collections.CollectionsKt__CollectionsKt.getLastIndex(r1)
                r2 = 1
                if (r2 > r1) goto L5b
            L21:
                java.util.List r3 = r6.getCubics()
                java.lang.Object r3 = r3.get(r2)
                androidx.graphics.shapes.Cubic r3 = (androidx.graphics.shapes.Cubic) r3
                float r4 = r3.getAnchor0X()
                float r5 = r0.getAnchor1X()
                float r4 = r4 - r5
                float r4 = java.lang.Math.abs(r4)
                r5 = 953267991(0x38d1b717, float:1.0E-4)
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 > 0) goto L56
                float r4 = r3.getAnchor0Y()
                float r0 = r0.getAnchor1Y()
                float r4 = r4 - r0
                float r0 = java.lang.Math.abs(r4)
                int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r0 > 0) goto L56
                if (r2 == r1) goto L5b
                int r2 = r2 + 1
                r0 = r3
                goto L21
            L56:
                java.lang.String r6 = "Feature must be continuous, with the anchor points of all cubics matching the anchor points of the preceding and succeeding cubics"
                okio.Path$$ExternalSyntheticBUOutline0.m(r6)
            L5b:
                return
            L5c:
                java.lang.String r6 = "Features need at least one cubic."
                okio.Path$$ExternalSyntheticBUOutline0.m(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.graphics.shapes.Feature.Factory.validated(androidx.graphics.shapes.Feature):void");
        }

        public final Feature buildConcaveCorner(List<? extends Cubic> list) {
            Corner corner = new Corner(list, false);
            validated(corner);
            return corner;
        }

        public final Feature buildConvexCorner(List<? extends Cubic> list) {
            Corner corner = new Corner(list, true);
            validated(corner);
            return corner;
        }

        public final Feature buildEdge(Cubic cubic) {
            return new Edge(CollectionsKt__CollectionsJVMKt.listOf(cubic));
        }

        public final Feature buildIgnorableFeature(List<? extends Cubic> list) {
            Edge edge = new Edge(list);
            validated(edge);
            return edge;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Feature(List<? extends Cubic> list) {
        this.cubics = list;
    }

    public final List<Cubic> getCubics() {
        return this.cubics;
    }

    public abstract Feature reversed();

    public abstract Feature transformed(PointTransformer pointTransformer);
}
