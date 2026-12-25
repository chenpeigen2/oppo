package com.oplus.systemui.qs.scenario.ui.template;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.scenario.domain.model.ScenarioTileSpanSize;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileGridMetrics {
    public final int height1x1Px;
    public final int height2x1Px;
    public final int height2x2Px;
    public final int height4x1Px;
    public final int horizontalSpacingPx;
    public final int sectionSpacingPx;
    public final int stackedItemSpacingPx;
    public final int subtitleMarginTopPx;
    public final int titleMarginTop1x1Px;
    public final int width1x1Px;
    public final int width2x1Px;
    public final int width2x2Px;
    public final int width4x1Px;

    public ScenarioTileGridMetrics(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.horizontalSpacingPx = i;
        this.stackedItemSpacingPx = i2;
        this.sectionSpacingPx = i3;
        this.titleMarginTop1x1Px = i4;
        this.subtitleMarginTopPx = i5;
        this.width1x1Px = i6;
        this.height1x1Px = i7;
        this.width2x1Px = i8;
        this.height2x1Px = i9;
        this.width2x2Px = i10;
        this.height2x2Px = i11;
        this.width4x1Px = i12;
        this.height4x1Px = i13;
    }

    public final ScenarioTileGridMetrics copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        return new ScenarioTileGridMetrics(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScenarioTileGridMetrics)) {
            return false;
        }
        ScenarioTileGridMetrics scenarioTileGridMetrics = (ScenarioTileGridMetrics) obj;
        return this.horizontalSpacingPx == scenarioTileGridMetrics.horizontalSpacingPx && this.stackedItemSpacingPx == scenarioTileGridMetrics.stackedItemSpacingPx && this.sectionSpacingPx == scenarioTileGridMetrics.sectionSpacingPx && this.titleMarginTop1x1Px == scenarioTileGridMetrics.titleMarginTop1x1Px && this.subtitleMarginTopPx == scenarioTileGridMetrics.subtitleMarginTopPx && this.width1x1Px == scenarioTileGridMetrics.width1x1Px && this.height1x1Px == scenarioTileGridMetrics.height1x1Px && this.width2x1Px == scenarioTileGridMetrics.width2x1Px && this.height2x1Px == scenarioTileGridMetrics.height2x1Px && this.width2x2Px == scenarioTileGridMetrics.width2x2Px && this.height2x2Px == scenarioTileGridMetrics.height2x2Px && this.width4x1Px == scenarioTileGridMetrics.width4x1Px && this.height4x1Px == scenarioTileGridMetrics.height4x1Px;
    }

    public final int getHorizontalSpacingPx() {
        return this.horizontalSpacingPx;
    }

    public final int getSectionSpacingPx() {
        return this.sectionSpacingPx;
    }

    public final int getStackedItemSpacingPx() {
        return this.stackedItemSpacingPx;
    }

    public final int getSubtitleMarginTopPx() {
        return this.subtitleMarginTopPx;
    }

    public final int getTitleMarginTop1x1Px() {
        return this.titleMarginTop1x1Px;
    }

    public final int hashCode() {
        return Integer.hashCode(this.height4x1Px) + MonoSpline$$ExternalSyntheticOutline0.m(this.width4x1Px, MonoSpline$$ExternalSyntheticOutline0.m(this.height2x2Px, MonoSpline$$ExternalSyntheticOutline0.m(this.width2x2Px, MonoSpline$$ExternalSyntheticOutline0.m(this.height2x1Px, MonoSpline$$ExternalSyntheticOutline0.m(this.width2x1Px, MonoSpline$$ExternalSyntheticOutline0.m(this.height1x1Px, MonoSpline$$ExternalSyntheticOutline0.m(this.width1x1Px, MonoSpline$$ExternalSyntheticOutline0.m(this.subtitleMarginTopPx, MonoSpline$$ExternalSyntheticOutline0.m(this.titleMarginTop1x1Px, MonoSpline$$ExternalSyntheticOutline0.m(this.sectionSpacingPx, MonoSpline$$ExternalSyntheticOutline0.m(this.stackedItemSpacingPx, Integer.hashCode(this.horizontalSpacingPx) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final int heightFor(ScenarioTileSpanSize scenarioTileSpanSize) {
        ScenarioTileSpanSize.Companion companion = ScenarioTileSpanSize.Companion;
        return Intrinsics.areEqual(scenarioTileSpanSize, companion.getONE_X_ONE()) ? this.height1x1Px : Intrinsics.areEqual(scenarioTileSpanSize, companion.getTWO_X_ONE()) ? this.height2x1Px : Intrinsics.areEqual(scenarioTileSpanSize, companion.getTWO_X_TWO()) ? this.height2x2Px : this.height4x1Px;
    }

    public String toString() {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("ScenarioTileGridMetrics(horizontalSpacingPx=", this.horizontalSpacingPx, this.stackedItemSpacingPx, ", stackedItemSpacingPx=", ", sectionSpacingPx=");
        RectList$$ExternalSyntheticOutline0.m(this.sectionSpacingPx, this.titleMarginTop1x1Px, ", titleMarginTop1x1Px=", ", subtitleMarginTopPx=", sbM);
        RectList$$ExternalSyntheticOutline0.m(this.subtitleMarginTopPx, this.width1x1Px, ", width1x1Px=", ", height1x1Px=", sbM);
        RectList$$ExternalSyntheticOutline0.m(this.height1x1Px, this.width2x1Px, ", width2x1Px=", ", height2x1Px=", sbM);
        RectList$$ExternalSyntheticOutline0.m(this.height2x1Px, this.width2x2Px, ", width2x2Px=", ", height2x2Px=", sbM);
        RectList$$ExternalSyntheticOutline0.m(this.height2x2Px, this.width4x1Px, ", width4x1Px=", ", height4x1Px=", sbM);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.height4x1Px, ")", sbM);
    }

    public final int widthFor(ScenarioTileSpanSize scenarioTileSpanSize) {
        ScenarioTileSpanSize.Companion companion = ScenarioTileSpanSize.Companion;
        return Intrinsics.areEqual(scenarioTileSpanSize, companion.getONE_X_ONE()) ? this.width1x1Px : Intrinsics.areEqual(scenarioTileSpanSize, companion.getTWO_X_ONE()) ? this.width2x1Px : Intrinsics.areEqual(scenarioTileSpanSize, companion.getTWO_X_TWO()) ? this.width2x2Px : this.width4x1Px;
    }
}
