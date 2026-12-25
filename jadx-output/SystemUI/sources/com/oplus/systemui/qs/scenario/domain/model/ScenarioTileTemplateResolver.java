package com.oplus.systemui.qs.scenario.domain.model;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.scenario.domain.model.ScenarioTileSpanSize;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileTemplateResolver {
    public static final ScenarioTileTemplateResolver INSTANCE = new ScenarioTileTemplateResolver();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PositionedTile {
        public final int col;
        public final int row;
        private final ScenarioTileTemplateItem templateItem;

        public PositionedTile(ScenarioTileTemplateItem scenarioTileTemplateItem, int i, int i2) {
            this.templateItem = scenarioTileTemplateItem;
            this.row = i;
            this.col = i2;
        }

        public final ScenarioTileTemplateItem component1() {
            return this.templateItem;
        }

        public final PositionedTile copy(ScenarioTileTemplateItem scenarioTileTemplateItem, int i, int i2) {
            return new PositionedTile(scenarioTileTemplateItem, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PositionedTile)) {
                return false;
            }
            PositionedTile positionedTile = (PositionedTile) obj;
            return Intrinsics.areEqual(this.templateItem, positionedTile.templateItem) && this.row == positionedTile.row && this.col == positionedTile.col;
        }

        public final int getCol() {
            return this.col;
        }

        public final int getRow() {
            return this.row;
        }

        public final ScenarioTileTemplateItem getTemplateItem() {
            return this.templateItem;
        }

        public final int hashCode() {
            return Integer.hashCode(this.col) + MonoSpline$$ExternalSyntheticOutline0.m(this.row, this.templateItem.hashCode() * 31, 31);
        }

        public String toString() {
            ScenarioTileTemplateItem scenarioTileTemplateItem = this.templateItem;
            StringBuilder sb = new StringBuilder("PositionedTile(templateItem=");
            sb.append(scenarioTileTemplateItem);
            sb.append(", row=");
            sb.append(this.row);
            sb.append(", col=");
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.col, ")", sb);
        }
    }

    public static List resolveSpans(int i) {
        if (i <= 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int i2 = 0;
        switch (i) {
            case 1:
                return CollectionsKt__CollectionsJVMKt.listOf(ScenarioTileSpanSize.Companion.getFOUR_X_ONE());
            case 2:
                ArrayList arrayList = new ArrayList(2);
                while (i2 < 2) {
                    arrayList.add(ScenarioTileSpanSize.Companion.getTWO_X_ONE());
                    i2++;
                }
                return arrayList;
            case 3:
                ScenarioTileSpanSize.Companion companion = ScenarioTileSpanSize.Companion;
                return CollectionsKt__CollectionsKt.listOf((Object[]) new ScenarioTileSpanSize[]{companion.getFOUR_X_ONE(), companion.getTWO_X_ONE(), companion.getTWO_X_ONE()});
            case 4:
                ScenarioTileSpanSize.Companion companion2 = ScenarioTileSpanSize.Companion;
                return CollectionsKt__CollectionsKt.listOf((Object[]) new ScenarioTileSpanSize[]{companion2.getTWO_X_ONE(), companion2.getTWO_X_ONE(), companion2.getTWO_X_ONE(), companion2.getTWO_X_ONE()});
            case 5:
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(ScenarioTileSpanSize.Companion.getFOUR_X_ONE());
                ArrayList arrayList2 = new ArrayList(4);
                while (i2 < 4) {
                    arrayList2.add(ScenarioTileSpanSize.Companion.getONE_X_ONE());
                    i2++;
                }
                return CollectionsKt___CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList2);
            case 6:
                ArrayList arrayList3 = new ArrayList(2);
                for (int i3 = 0; i3 < 2; i3++) {
                    arrayList3.add(ScenarioTileSpanSize.Companion.getTWO_X_ONE());
                }
                ArrayList arrayList4 = new ArrayList(4);
                while (i2 < 4) {
                    arrayList4.add(ScenarioTileSpanSize.Companion.getONE_X_ONE());
                    i2++;
                }
                return CollectionsKt___CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList4);
            case 7:
                ScenarioTileSpanSize.Companion companion3 = ScenarioTileSpanSize.Companion;
                List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new ScenarioTileSpanSize[]{companion3.getTWO_X_TWO(), companion3.getTWO_X_ONE(), companion3.getTWO_X_ONE()});
                ArrayList arrayList5 = new ArrayList(4);
                while (i2 < 4) {
                    arrayList5.add(ScenarioTileSpanSize.Companion.getONE_X_ONE());
                    i2++;
                }
                return CollectionsKt___CollectionsKt.plus((Collection) listListOf2, (Iterable) arrayList5);
            case 8:
                ArrayList arrayList6 = new ArrayList(4);
                for (int i4 = 0; i4 < 4; i4++) {
                    arrayList6.add(ScenarioTileSpanSize.Companion.getTWO_X_ONE());
                }
                ArrayList arrayList7 = new ArrayList(4);
                while (i2 < 4) {
                    arrayList7.add(ScenarioTileSpanSize.Companion.getONE_X_ONE());
                    i2++;
                }
                return CollectionsKt___CollectionsKt.plus((Collection) arrayList6, (Iterable) arrayList7);
            default:
                List listResolveSpans = resolveSpans(8);
                int i5 = i - 8;
                ArrayList arrayList8 = new ArrayList(i5);
                while (i2 < i5) {
                    arrayList8.add(ScenarioTileSpanSize.Companion.getONE_X_ONE());
                    i2++;
                }
                return CollectionsKt___CollectionsKt.plus((Collection) listResolveSpans, (Iterable) arrayList8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c2, code lost:
    
        if (r14 == r13) goto L122;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.oplus.systemui.qs.scenario.domain.model.ScenarioTileRenderItem> resolve(java.util.List<? extends com.oplus.systemui.qs.slider.detail.tile.QsDetailTile> r21) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.scenario.domain.model.ScenarioTileTemplateResolver.resolve(java.util.List):java.util.List");
    }
}
