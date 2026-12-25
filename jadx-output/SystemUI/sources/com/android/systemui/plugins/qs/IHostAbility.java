package com.android.systemui.plugins.qs;

import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface IHostAbility {
    LayoutConstraint getLayoutInfo(SpanSizeInPlugin spanSizeInPlugin);

    void onPanelSizeChanged(SpanSizeInPlugin spanSizeInPlugin, SpanSizeInPlugin spanSizeInPlugin2);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class TwoXOneTextStyleInfo {
        public static final int $stable = 0;
        private final int twoXOneLabelDescLineHeight;
        private final float twoXOneLabelDescTextSize;
        private final int twoXOneLabelLineHeight;
        private final float twoXOneLabelTextSize;

        public /* synthetic */ TwoXOneTextStyleInfo(float f, float f2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0.0f : f, (i3 & 2) != 0 ? 0.0f : f2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
        }

        public static /* synthetic */ TwoXOneTextStyleInfo copy$default(TwoXOneTextStyleInfo twoXOneTextStyleInfo, float f, float f2, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                f = twoXOneTextStyleInfo.twoXOneLabelTextSize;
            }
            if ((i3 & 2) != 0) {
                f2 = twoXOneTextStyleInfo.twoXOneLabelDescTextSize;
            }
            if ((i3 & 4) != 0) {
                i = twoXOneTextStyleInfo.twoXOneLabelLineHeight;
            }
            if ((i3 & 8) != 0) {
                i2 = twoXOneTextStyleInfo.twoXOneLabelDescLineHeight;
            }
            return twoXOneTextStyleInfo.copy(f, f2, i, i2);
        }

        public final float component1() {
            return this.twoXOneLabelTextSize;
        }

        public final float component2() {
            return this.twoXOneLabelDescTextSize;
        }

        public final int component3() {
            return this.twoXOneLabelLineHeight;
        }

        public final int component4() {
            return this.twoXOneLabelDescLineHeight;
        }

        public final TwoXOneTextStyleInfo copy(float f, float f2, int i, int i2) {
            return new TwoXOneTextStyleInfo(f, f2, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TwoXOneTextStyleInfo)) {
                return false;
            }
            TwoXOneTextStyleInfo twoXOneTextStyleInfo = (TwoXOneTextStyleInfo) obj;
            return Float.compare(this.twoXOneLabelTextSize, twoXOneTextStyleInfo.twoXOneLabelTextSize) == 0 && Float.compare(this.twoXOneLabelDescTextSize, twoXOneTextStyleInfo.twoXOneLabelDescTextSize) == 0 && this.twoXOneLabelLineHeight == twoXOneTextStyleInfo.twoXOneLabelLineHeight && this.twoXOneLabelDescLineHeight == twoXOneTextStyleInfo.twoXOneLabelDescLineHeight;
        }

        public final int getTwoXOneLabelDescLineHeight() {
            return this.twoXOneLabelDescLineHeight;
        }

        public final float getTwoXOneLabelDescTextSize() {
            return this.twoXOneLabelDescTextSize;
        }

        public final int getTwoXOneLabelLineHeight() {
            return this.twoXOneLabelLineHeight;
        }

        public final float getTwoXOneLabelTextSize() {
            return this.twoXOneLabelTextSize;
        }

        public int hashCode() {
            return Integer.hashCode(this.twoXOneLabelDescLineHeight) + MonoSpline$$ExternalSyntheticOutline0.m(this.twoXOneLabelLineHeight, ChangeSize$$ExternalSyntheticOutline0.m(this.twoXOneLabelDescTextSize, Float.hashCode(this.twoXOneLabelTextSize) * 31, 31), 31);
        }

        public String toString() {
            return TimerSpan$$ExternalSyntheticOutline0.m(this.twoXOneLabelLineHeight, this.twoXOneLabelDescLineHeight, ", twoXOneLabelDescLineHeight=", ")", MonoSpline$$ExternalSyntheticOutline0.m("TwoXOneTextStyleInfo(twoXOneLabelTextSize=", this.twoXOneLabelTextSize, ", twoXOneLabelDescTextSize=", this.twoXOneLabelDescTextSize, ", twoXOneLabelLineHeight="));
        }

        public TwoXOneTextStyleInfo(float f, float f2, int i, int i2) {
            this.twoXOneLabelTextSize = f;
            this.twoXOneLabelDescTextSize = f2;
            this.twoXOneLabelLineHeight = i;
            this.twoXOneLabelDescLineHeight = i2;
        }

        public TwoXOneTextStyleInfo() {
            this(0.0f, 0.0f, 0, 0, 15, null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class LayoutConstraint {
        public static final int $stable = 0;
        private final int capsuleHeight;
        private final int capsuleWidth;
        private final float innerContentRatio;
        private final float innerMarginRatio;
        private final int labelLineHeight;
        private final int labelLines;
        private final int labelMarginTop;
        private final int labelSize;
        private final int labelViewHeight;
        private final int maxLabelWidth;
        private final int spaceHorizontal;
        private final int spaceVertical;
        private final TwoXOneTextStyleInfo twoXOneTextStyleInfo;
        private final boolean withLabelView;

        public /* synthetic */ LayoutConstraint(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f, float f2, boolean z, int i9, int i10, TwoXOneTextStyleInfo twoXOneTextStyleInfo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 0 : i, (i11 & 2) != 0 ? 0 : i2, (i11 & 4) != 0 ? 0 : i3, (i11 & 8) != 0 ? 0 : i4, (i11 & 16) != 0 ? 0 : i5, (i11 & 32) != 0 ? 0 : i6, (i11 & 64) != 0 ? 0 : i7, (i11 & 128) != 0 ? 0 : i8, (i11 & 256) != 0 ? 0.0f : f, (i11 & 512) != 0 ? 0.0f : f2, (i11 & 1024) != 0 ? false : z, (i11 & 2048) != 0 ? 0 : i9, (i11 & 4096) != 0 ? 0 : i10, twoXOneTextStyleInfo);
        }

        public final int component1() {
            return this.capsuleWidth;
        }

        public final float component10() {
            return this.innerMarginRatio;
        }

        public final boolean component11() {
            return this.withLabelView;
        }

        public final int component12() {
            return this.spaceHorizontal;
        }

        public final int component13() {
            return this.spaceVertical;
        }

        public final TwoXOneTextStyleInfo component14() {
            return this.twoXOneTextStyleInfo;
        }

        public final int component2() {
            return this.capsuleHeight;
        }

        public final int component3() {
            return this.labelMarginTop;
        }

        public final int component4() {
            return this.labelSize;
        }

        public final int component5() {
            return this.labelLines;
        }

        public final int component6() {
            return this.labelLineHeight;
        }

        public final int component7() {
            return this.labelViewHeight;
        }

        public final int component8() {
            return this.maxLabelWidth;
        }

        public final float component9() {
            return this.innerContentRatio;
        }

        public final LayoutConstraint copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f, float f2, boolean z, int i9, int i10, TwoXOneTextStyleInfo twoXOneTextStyleInfo) {
            return new LayoutConstraint(i, i2, i3, i4, i5, i6, i7, i8, f, f2, z, i9, i10, twoXOneTextStyleInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LayoutConstraint)) {
                return false;
            }
            LayoutConstraint layoutConstraint = (LayoutConstraint) obj;
            return this.capsuleWidth == layoutConstraint.capsuleWidth && this.capsuleHeight == layoutConstraint.capsuleHeight && this.labelMarginTop == layoutConstraint.labelMarginTop && this.labelSize == layoutConstraint.labelSize && this.labelLines == layoutConstraint.labelLines && this.labelLineHeight == layoutConstraint.labelLineHeight && this.labelViewHeight == layoutConstraint.labelViewHeight && this.maxLabelWidth == layoutConstraint.maxLabelWidth && Float.compare(this.innerContentRatio, layoutConstraint.innerContentRatio) == 0 && Float.compare(this.innerMarginRatio, layoutConstraint.innerMarginRatio) == 0 && this.withLabelView == layoutConstraint.withLabelView && this.spaceHorizontal == layoutConstraint.spaceHorizontal && this.spaceVertical == layoutConstraint.spaceVertical && Intrinsics.areEqual(this.twoXOneTextStyleInfo, layoutConstraint.twoXOneTextStyleInfo);
        }

        public final int getCapsuleHeight() {
            return this.capsuleHeight;
        }

        public final int getCapsuleWidth() {
            return this.capsuleWidth;
        }

        public final float getInnerContentRatio() {
            return this.innerContentRatio;
        }

        public final float getInnerMarginRatio() {
            return this.innerMarginRatio;
        }

        public final int getLabelLineHeight() {
            return this.labelLineHeight;
        }

        public final int getLabelLines() {
            return this.labelLines;
        }

        public final int getLabelMarginTop() {
            return this.labelMarginTop;
        }

        public final int getLabelSize() {
            return this.labelSize;
        }

        public final int getLabelViewHeight() {
            return this.labelViewHeight;
        }

        public final int getMaxLabelWidth() {
            return this.maxLabelWidth;
        }

        public final int getSpaceHorizontal() {
            return this.spaceHorizontal;
        }

        public final int getSpaceVertical() {
            return this.spaceVertical;
        }

        public final TwoXOneTextStyleInfo getTwoXOneTextStyleInfo() {
            return this.twoXOneTextStyleInfo;
        }

        public final boolean getWithLabelView() {
            return this.withLabelView;
        }

        public int hashCode() {
            return this.twoXOneTextStyleInfo.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.spaceVertical, MonoSpline$$ExternalSyntheticOutline0.m(this.spaceHorizontal, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.innerMarginRatio, ChangeSize$$ExternalSyntheticOutline0.m(this.innerContentRatio, MonoSpline$$ExternalSyntheticOutline0.m(this.maxLabelWidth, MonoSpline$$ExternalSyntheticOutline0.m(this.labelViewHeight, MonoSpline$$ExternalSyntheticOutline0.m(this.labelLineHeight, MonoSpline$$ExternalSyntheticOutline0.m(this.labelLines, MonoSpline$$ExternalSyntheticOutline0.m(this.labelSize, MonoSpline$$ExternalSyntheticOutline0.m(this.labelMarginTop, MonoSpline$$ExternalSyntheticOutline0.m(this.capsuleHeight, Integer.hashCode(this.capsuleWidth) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.withLabelView), 31), 31);
        }

        public String toString() {
            int i = this.capsuleWidth;
            int i2 = this.capsuleHeight;
            int i3 = this.labelMarginTop;
            int i4 = this.labelSize;
            int i5 = this.labelLines;
            int i6 = this.labelLineHeight;
            int i7 = this.labelViewHeight;
            int i8 = this.maxLabelWidth;
            float f = this.innerContentRatio;
            float f2 = this.innerMarginRatio;
            boolean z = this.withLabelView;
            int i9 = this.spaceHorizontal;
            int i10 = this.spaceVertical;
            TwoXOneTextStyleInfo twoXOneTextStyleInfo = this.twoXOneTextStyleInfo;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("LayoutConstraint(capsuleWidth=", i, i2, ", capsuleHeight=", ", labelMarginTop=");
            RectList$$ExternalSyntheticOutline0.m(i3, i4, ", labelSize=", ", labelLines=", sbM);
            RectList$$ExternalSyntheticOutline0.m(i5, i6, ", labelLineHeight=", ", labelViewHeight=", sbM);
            RectList$$ExternalSyntheticOutline0.m(i7, i8, ", maxLabelWidth=", ", innerContentRatio=", sbM);
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f, ", innerMarginRatio=", f2, ", withLabelView=");
            PromptIconState$$ExternalSyntheticOutline0.m(i9, ", spaceHorizontal=", ", spaceVertical=", sbM, z);
            sbM.append(i10);
            sbM.append(", twoXOneTextStyleInfo=");
            sbM.append(twoXOneTextStyleInfo);
            sbM.append(")");
            return sbM.toString();
        }

        public LayoutConstraint(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f, float f2, boolean z, int i9, int i10, TwoXOneTextStyleInfo twoXOneTextStyleInfo) {
            this.capsuleWidth = i;
            this.capsuleHeight = i2;
            this.labelMarginTop = i3;
            this.labelSize = i4;
            this.labelLines = i5;
            this.labelLineHeight = i6;
            this.labelViewHeight = i7;
            this.maxLabelWidth = i8;
            this.innerContentRatio = f;
            this.innerMarginRatio = f2;
            this.withLabelView = z;
            this.spaceHorizontal = i9;
            this.spaceVertical = i10;
            this.twoXOneTextStyleInfo = twoXOneTextStyleInfo;
        }
    }
}
