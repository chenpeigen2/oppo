package com.android.systemui.navigationbar.gestural;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.core.animation.Interpolator;
import androidx.core.animation.PathInterpolator;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt__RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EdgePanelParams {
    public BackIndicatorDimens activeIndicator;
    public PathInterpolator activeWidthInterpolator;
    public Interpolator arrowAngleInterpolator;
    public int arrowPaddingEnd;
    public float arrowThickness;
    public BackIndicatorDimens cancelledIndicator;
    public BackIndicatorDimens committedIndicator;
    public float deactivationTriggerThreshold;
    public ClosedFloatingPointRange dynamicTriggerThresholdRange;
    public PathInterpolator edgeCornerInterpolator;
    public BackIndicatorDimens entryIndicator;
    public PathInterpolator entryWidthInterpolator;
    public PathInterpolator entryWidthTowardsEdgeInterpolator;
    public PathInterpolator farCornerInterpolator;
    public int fingerOffset;
    public BackIndicatorDimens flungIndicator;
    public BackIndicatorDimens fullyStretchedIndicator;
    public PathInterpolator heightInterpolator;
    public PathInterpolator horizontalTranslationInterpolator;
    public int minArrowYPosition;
    public BackIndicatorDimens preThresholdIndicator;
    public float reactivationTriggerThreshold;
    private Resources resources;
    public float staticTriggerThreshold;
    public float swipeProgressThreshold;
    public PathInterpolator verticalTranslationInterpolator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ArrowDimens {
        public final float alpha;
        private Step alphaInterpolator;
        private Step alphaSpring;
        private final Float height;
        private final SpringForce heightSpring;
        private final Float length;
        private final SpringForce lengthSpring;

        public ArrowDimens(Float f, Float f2, float f3, SpringForce springForce, SpringForce springForce2, Step step, Step step2) {
            this.length = f;
            this.height = f2;
            this.alpha = f3;
            this.heightSpring = springForce;
            this.lengthSpring = springForce2;
            this.alphaSpring = step;
            this.alphaInterpolator = step2;
        }

        public static /* synthetic */ ArrowDimens copy$default(ArrowDimens arrowDimens, Float f, Float f2, SpringForce springForce, SpringForce springForce2) {
            return arrowDimens.copy(f, f2, arrowDimens.alpha, springForce, springForce2, arrowDimens.alphaSpring, arrowDimens.alphaInterpolator);
        }

        public final Float component1() {
            return this.length;
        }

        public final Float component2() {
            return this.height;
        }

        public final SpringForce component4() {
            return this.heightSpring;
        }

        public final SpringForce component5() {
            return this.lengthSpring;
        }

        public final Step component6() {
            return this.alphaSpring;
        }

        public final Step component7() {
            return this.alphaInterpolator;
        }

        public final ArrowDimens copy(Float f, Float f2, float f3, SpringForce springForce, SpringForce springForce2, Step step, Step step2) {
            return new ArrowDimens(f, f2, f3, springForce, springForce2, step, step2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ArrowDimens)) {
                return false;
            }
            ArrowDimens arrowDimens = (ArrowDimens) obj;
            return Intrinsics.areEqual((Object) this.length, (Object) arrowDimens.length) && Intrinsics.areEqual((Object) this.height, (Object) arrowDimens.height) && Float.compare(this.alpha, arrowDimens.alpha) == 0 && Intrinsics.areEqual(this.heightSpring, arrowDimens.heightSpring) && Intrinsics.areEqual(this.lengthSpring, arrowDimens.lengthSpring) && Intrinsics.areEqual(this.alphaSpring, arrowDimens.alphaSpring) && Intrinsics.areEqual(this.alphaInterpolator, arrowDimens.alphaInterpolator);
        }

        public final float getAlpha() {
            return this.alpha;
        }

        public final Step getAlphaInterpolator() {
            return this.alphaInterpolator;
        }

        public final Step getAlphaSpring() {
            return this.alphaSpring;
        }

        public final Float getHeight() {
            return this.height;
        }

        public final SpringForce getHeightSpring() {
            return this.heightSpring;
        }

        public final Float getLength() {
            return this.length;
        }

        public final SpringForce getLengthSpring() {
            return this.lengthSpring;
        }

        public final int hashCode() {
            Float f = this.length;
            int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
            Float f2 = this.height;
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.alpha, (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31, 31);
            SpringForce springForce = this.heightSpring;
            int iHashCode2 = (iM + (springForce == null ? 0 : springForce.hashCode())) * 31;
            SpringForce springForce2 = this.lengthSpring;
            int iHashCode3 = (iHashCode2 + (springForce2 == null ? 0 : springForce2.hashCode())) * 31;
            Step step = this.alphaSpring;
            int iHashCode4 = (iHashCode3 + (step == null ? 0 : step.hashCode())) * 31;
            Step step2 = this.alphaInterpolator;
            return iHashCode4 + (step2 != null ? step2.hashCode() : 0);
        }

        public final void setAlphaInterpolator(Step step) {
            this.alphaInterpolator = step;
        }

        public final void setAlphaSpring(Step step) {
            this.alphaSpring = step;
        }

        public String toString() {
            return "ArrowDimens(length=" + this.length + ", height=" + this.height + ", alpha=" + this.alpha + ", heightSpring=" + this.heightSpring + ", lengthSpring=" + this.lengthSpring + ", alphaSpring=" + this.alphaSpring + ", alphaInterpolator=" + this.alphaInterpolator + ")";
        }
    }

    public EdgePanelParams(Resources resources) {
        this.resources = resources;
        update(resources);
    }

    public final EdgePanelParams copy(Resources resources) {
        return new EdgePanelParams(resources);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EdgePanelParams) && Intrinsics.areEqual(this.resources, ((EdgePanelParams) obj).resources);
    }

    public final BackIndicatorDimens getActiveIndicator() {
        BackIndicatorDimens backIndicatorDimens = this.activeIndicator;
        if (backIndicatorDimens != null) {
            return backIndicatorDimens;
        }
        return null;
    }

    public final Interpolator getActiveWidthInterpolator() {
        PathInterpolator pathInterpolator = this.activeWidthInterpolator;
        if (pathInterpolator != null) {
            return pathInterpolator;
        }
        return null;
    }

    public final Interpolator getArrowAngleInterpolator() {
        Interpolator interpolator = this.arrowAngleInterpolator;
        if (interpolator != null) {
            return interpolator;
        }
        return null;
    }

    public final int getArrowPaddingEnd() {
        return this.arrowPaddingEnd;
    }

    public final float getArrowThickness() {
        return this.arrowThickness;
    }

    public final BackIndicatorDimens getCancelledIndicator() {
        BackIndicatorDimens backIndicatorDimens = this.cancelledIndicator;
        if (backIndicatorDimens != null) {
            return backIndicatorDimens;
        }
        return null;
    }

    public final BackIndicatorDimens getCommittedIndicator() {
        BackIndicatorDimens backIndicatorDimens = this.committedIndicator;
        if (backIndicatorDimens != null) {
            return backIndicatorDimens;
        }
        return null;
    }

    public final float getDeactivationTriggerThreshold() {
        return -this.deactivationTriggerThreshold;
    }

    public final float getDimenFloat(int i) throws Resources.NotFoundException {
        TypedValue typedValue = new TypedValue();
        this.resources.getValue(i, typedValue, true);
        return typedValue.getFloat();
    }

    public final ClosedRange getDynamicTriggerThresholdRange() {
        ClosedFloatingPointRange closedFloatingPointRange = this.dynamicTriggerThresholdRange;
        if (closedFloatingPointRange != null) {
            return closedFloatingPointRange;
        }
        return null;
    }

    public final Interpolator getEdgeCornerInterpolator() {
        PathInterpolator pathInterpolator = this.edgeCornerInterpolator;
        if (pathInterpolator != null) {
            return pathInterpolator;
        }
        return null;
    }

    public final BackIndicatorDimens getEntryIndicator() {
        BackIndicatorDimens backIndicatorDimens = this.entryIndicator;
        if (backIndicatorDimens != null) {
            return backIndicatorDimens;
        }
        return null;
    }

    public final Interpolator getEntryWidthInterpolator() {
        PathInterpolator pathInterpolator = this.entryWidthInterpolator;
        if (pathInterpolator != null) {
            return pathInterpolator;
        }
        return null;
    }

    public final Interpolator getEntryWidthTowardsEdgeInterpolator() {
        PathInterpolator pathInterpolator = this.entryWidthTowardsEdgeInterpolator;
        if (pathInterpolator != null) {
            return pathInterpolator;
        }
        return null;
    }

    public final Interpolator getFarCornerInterpolator() {
        PathInterpolator pathInterpolator = this.farCornerInterpolator;
        if (pathInterpolator != null) {
            return pathInterpolator;
        }
        return null;
    }

    public final int getFingerOffset() {
        return this.fingerOffset;
    }

    public final BackIndicatorDimens getFlungIndicator() {
        BackIndicatorDimens backIndicatorDimens = this.flungIndicator;
        if (backIndicatorDimens != null) {
            return backIndicatorDimens;
        }
        return null;
    }

    public final BackIndicatorDimens getFullyStretchedIndicator() {
        BackIndicatorDimens backIndicatorDimens = this.fullyStretchedIndicator;
        if (backIndicatorDimens != null) {
            return backIndicatorDimens;
        }
        return null;
    }

    public final Interpolator getHeightInterpolator() {
        PathInterpolator pathInterpolator = this.heightInterpolator;
        if (pathInterpolator != null) {
            return pathInterpolator;
        }
        return null;
    }

    public final Interpolator getHorizontalTranslationInterpolator() {
        PathInterpolator pathInterpolator = this.horizontalTranslationInterpolator;
        if (pathInterpolator != null) {
            return pathInterpolator;
        }
        return null;
    }

    public final int getMinArrowYPosition() {
        return this.minArrowYPosition;
    }

    public final BackIndicatorDimens getPreThresholdIndicator() {
        BackIndicatorDimens backIndicatorDimens = this.preThresholdIndicator;
        if (backIndicatorDimens != null) {
            return backIndicatorDimens;
        }
        return null;
    }

    public final float getReactivationTriggerThreshold() {
        return this.reactivationTriggerThreshold;
    }

    public final float getStaticTriggerThreshold() {
        return this.staticTriggerThreshold;
    }

    public final float getSwipeProgressThreshold() {
        return this.swipeProgressThreshold;
    }

    public final Interpolator getVerticalTranslationInterpolator() {
        PathInterpolator pathInterpolator = this.verticalTranslationInterpolator;
        if (pathInterpolator != null) {
            return pathInterpolator;
        }
        return null;
    }

    public final int hashCode() {
        return this.resources.hashCode();
    }

    public String toString() {
        return "EdgePanelParams(resources=" + this.resources + ")";
    }

    public final void update(Resources resources) {
        this.resources = resources;
        this.arrowThickness = resources.getDimension(R.dimen.navigation_edge_arrow_thickness);
        this.arrowPaddingEnd = this.resources.getDimensionPixelSize(R.dimen.navigation_edge_panel_padding);
        this.minArrowYPosition = this.resources.getDimensionPixelSize(R.dimen.navigation_edge_arrow_min_y);
        this.fingerOffset = this.resources.getDimensionPixelSize(R.dimen.navigation_edge_finger_offset);
        this.staticTriggerThreshold = this.resources.getDimension(R.dimen.navigation_edge_action_drag_threshold);
        this.reactivationTriggerThreshold = this.resources.getDimension(R.dimen.navigation_edge_action_reactivation_drag_threshold);
        this.deactivationTriggerThreshold = this.resources.getDimension(R.dimen.navigation_edge_action_deactivation_drag_threshold);
        this.dynamicTriggerThresholdRange = RangesKt__RangesKt.rangeTo(this.reactivationTriggerThreshold, getDeactivationTriggerThreshold());
        this.swipeProgressThreshold = this.resources.getDimension(R.dimen.navigation_edge_action_progress_threshold);
        this.entryWidthInterpolator = new PathInterpolator(0.19f, 1.27f, 0.71f, 0.86f);
        this.entryWidthTowardsEdgeInterpolator = new PathInterpolator(1.0f, -3.0f, 1.0f, 1.2f);
        this.activeWidthInterpolator = new PathInterpolator(0.7f, -0.24f, 0.48f, 1.21f);
        this.arrowAngleInterpolator = getEntryWidthInterpolator();
        this.horizontalTranslationInterpolator = new PathInterpolator(0.2f, 1.0f, 1.0f, 1.0f);
        this.verticalTranslationInterpolator = new PathInterpolator(0.5f, 1.15f, 0.41f, 0.94f);
        this.farCornerInterpolator = new PathInterpolator(0.03f, 0.19f, 0.14f, 1.09f);
        Float fValueOf = Float.valueOf(0.0f);
        this.edgeCornerInterpolator = new PathInterpolator(0.0f, 1.11f, 0.85f, 0.84f);
        this.heightInterpolator = new PathInterpolator(1.0f, 0.05f, 0.9f, -0.29f);
        SpringForce springForceCreateSpring = EdgePanelParamsKt.createSpring(1500.0f, 0.29f);
        SpringForce springForceCreateSpring2 = EdgePanelParamsKt.createSpring(1500.0f, 0.29f);
        SpringForce springForceCreateSpring3 = EdgePanelParamsKt.createSpring(10000.0f, 1.0f);
        SpringForce springForceCreateSpring4 = EdgePanelParamsKt.createSpring(10000.0f, 1.0f);
        SpringForce springForceCreateSpring5 = EdgePanelParamsKt.createSpring(10000.0f, 1.0f);
        SpringForce springForceCreateSpring6 = EdgePanelParamsKt.createSpring(10000.0f, 1.0f);
        Step step = new Step(EdgePanelParamsKt.createSpring(180.0f, 0.9f), EdgePanelParamsKt.createSpring(2000.0f, 0.6f));
        Step step2 = new Step(Float.valueOf(1.0f), fValueOf);
        float dimension = this.resources.getDimension(R.dimen.navigation_edge_entry_margin);
        float dimenFloat = getDimenFloat(R.dimen.navigation_edge_entry_scale);
        float dimension2 = this.resources.getDimension(R.dimen.navigation_edge_pre_threshold_background_width);
        SpringForce springForceCreateSpring7 = EdgePanelParamsKt.createSpring(800.0f, 0.76f);
        SpringForce springForceCreateSpring8 = EdgePanelParamsKt.createSpring(30000.0f, 1.0f);
        SpringForce springForceCreateSpring9 = EdgePanelParamsKt.createSpring(120.0f, 0.8f);
        float dimension3 = this.resources.getDimension(R.dimen.navigation_edge_entry_arrow_length);
        float dimension4 = this.resources.getDimension(R.dimen.navigation_edge_entry_arrow_height);
        SpringForce springForceCreateSpring10 = EdgePanelParamsKt.createSpring(600.0f, 0.4f);
        ArrowDimens arrowDimens = new ArrowDimens(Float.valueOf(dimension3), Float.valueOf(dimension4), 0.0f, EdgePanelParamsKt.createSpring(600.0f, 0.4f), springForceCreateSpring10, step, step2);
        float dimension5 = this.resources.getDimension(R.dimen.navigation_edge_entry_background_width);
        this.entryIndicator = new BackIndicatorDimens(Float.valueOf(dimension), dimenFloat, Float.valueOf(dimension2), arrowDimens, new BackgroundDimens(Float.valueOf(dimension5), this.resources.getDimension(R.dimen.navigation_edge_entry_background_height), this.resources.getDimension(R.dimen.navigation_edge_entry_edge_corners), this.resources.getDimension(R.dimen.navigation_edge_entry_far_corners), EdgePanelParamsKt.createSpring(450.0f, 0.65f), EdgePanelParamsKt.createSpring(1500.0f, 0.45f), EdgePanelParamsKt.createSpring(300.0f, 0.5f), EdgePanelParamsKt.createSpring(150.0f, 0.5f)), springForceCreateSpring8, springForceCreateSpring7, springForceCreateSpring9);
        float dimension6 = this.resources.getDimension(R.dimen.navigation_edge_active_margin);
        float dimenFloat2 = getDimenFloat(R.dimen.navigation_edge_active_scale);
        SpringForce springForceCreateSpring11 = EdgePanelParamsKt.createSpring(1000.0f, 0.8f);
        SpringForce springForceCreateSpring12 = EdgePanelParamsKt.createSpring(325.0f, 0.55f);
        float dimension7 = this.resources.getDimension(R.dimen.navigation_edge_active_background_width);
        ArrowDimens arrowDimens2 = new ArrowDimens(Float.valueOf(this.resources.getDimension(R.dimen.navigation_edge_active_arrow_length)), Float.valueOf(this.resources.getDimension(R.dimen.navigation_edge_active_arrow_height)), 1.0f, springForceCreateSpring2, springForceCreateSpring, step, step2);
        float dimension8 = this.resources.getDimension(R.dimen.navigation_edge_active_background_width);
        float dimension9 = this.resources.getDimension(R.dimen.navigation_edge_active_background_height);
        float dimension10 = this.resources.getDimension(R.dimen.navigation_edge_active_edge_corners);
        float dimension11 = this.resources.getDimension(R.dimen.navigation_edge_active_far_corners);
        SpringForce springForceCreateSpring13 = EdgePanelParamsKt.createSpring(850.0f, 0.75f);
        SpringForce springForceCreateSpring14 = EdgePanelParamsKt.createSpring(10000.0f, 1.0f);
        SpringForce springForceCreateSpring15 = EdgePanelParamsKt.createSpring(2600.0f, 0.855f);
        int i = 32;
        this.activeIndicator = new BackIndicatorDimens(Float.valueOf(dimension6), dimenFloat2, Float.valueOf(dimension7), arrowDimens2, new BackgroundDimens(Float.valueOf(dimension8), dimension9, dimension10, dimension11, springForceCreateSpring13, springForceCreateSpring14, EdgePanelParamsKt.createSpring(1200.0f, 0.3f), springForceCreateSpring15), springForceCreateSpring11, springForceCreateSpring12, i);
        float dimension12 = this.resources.getDimension(R.dimen.navigation_edge_pre_threshold_margin);
        float dimenFloat3 = getDimenFloat(R.dimen.navigation_edge_pre_threshold_scale);
        float dimension13 = this.resources.getDimension(R.dimen.navigation_edge_pre_threshold_background_width);
        SpringForce springForceCreateSpring16 = EdgePanelParamsKt.createSpring(120.0f, 0.8f);
        SpringForce springForceCreateSpring17 = EdgePanelParamsKt.createSpring(6000.0f, 1.0f);
        float dimension14 = this.resources.getDimension(R.dimen.navigation_edge_pre_threshold_arrow_length);
        float dimension15 = this.resources.getDimension(R.dimen.navigation_edge_pre_threshold_arrow_height);
        SpringForce springForceCreateSpring18 = EdgePanelParamsKt.createSpring(100.0f, 0.6f);
        ArrowDimens arrowDimens3 = new ArrowDimens(Float.valueOf(dimension14), Float.valueOf(dimension15), 1.0f, EdgePanelParamsKt.createSpring(100.0f, 0.6f), springForceCreateSpring18, step, step2);
        float dimension16 = this.resources.getDimension(R.dimen.navigation_edge_pre_threshold_background_width);
        this.preThresholdIndicator = new BackIndicatorDimens(Float.valueOf(dimension12), dimenFloat3, Float.valueOf(dimension13), arrowDimens3, new BackgroundDimens(Float.valueOf(dimension16), this.resources.getDimension(R.dimen.navigation_edge_pre_threshold_background_height), this.resources.getDimension(R.dimen.navigation_edge_pre_threshold_edge_corners), this.resources.getDimension(R.dimen.navigation_edge_pre_threshold_far_corners), EdgePanelParamsKt.createSpring(650.0f, 1.0f), EdgePanelParamsKt.createSpring(1500.0f, 0.45f), EdgePanelParamsKt.createSpring(300.0f, 1.0f), EdgePanelParamsKt.createSpring(250.0f, 0.5f)), springForceCreateSpring17, springForceCreateSpring16, i);
        this.committedIndicator = BackIndicatorDimens.copy$default(getActiveIndicator(), ArrowDimens.copy$default(getActiveIndicator().getArrowDimens(), null, null, springForceCreateSpring2, springForceCreateSpring), BackgroundDimens.copy$default(getActiveIndicator().getBackgroundDimens(), null, springForceCreateSpring5, springForceCreateSpring6, springForceCreateSpring4, springForceCreateSpring3, EdgePanelParamsKt.createSpring(1400.0f, 1.0f), 14), EdgePanelParamsKt.createSpring(5700.0f, 1.0f), 96);
        BackIndicatorDimens committedIndicator = getCommittedIndicator();
        ArrowDimens arrowDimens4 = getCommittedIndicator().getArrowDimens();
        SpringForce springForceCreateSpring19 = EdgePanelParamsKt.createSpring(850.0f, 0.46f);
        this.flungIndicator = BackIndicatorDimens.copy$default(committedIndicator, ArrowDimens.copy$default(arrowDimens4, getActiveIndicator().getArrowDimens().getLength(), getActiveIndicator().getArrowDimens().getHeight(), EdgePanelParamsKt.createSpring(850.0f, 0.46f), springForceCreateSpring19), BackgroundDimens.copy$default(getCommittedIndicator().getBackgroundDimens(), null, springForceCreateSpring5, springForceCreateSpring6, springForceCreateSpring4, springForceCreateSpring3, null, 543), null, 231);
        this.cancelledIndicator = BackIndicatorDimens.copy$default(getEntryIndicator(), null, BackgroundDimens.copy$default(getEntryIndicator().getBackgroundDimens(), fValueOf, null, null, null, null, EdgePanelParamsKt.createSpring(450.0f, 1.0f), 494), null, 239);
        float dimension17 = this.resources.getDimension(R.dimen.navigation_edge_stretch_margin);
        float dimenFloat4 = getDimenFloat(R.dimen.navigation_edge_stretch_scale);
        ArrowDimens arrowDimens5 = new ArrowDimens(Float.valueOf(this.resources.getDimension(R.dimen.navigation_edge_stretched_arrow_length)), Float.valueOf(this.resources.getDimension(R.dimen.navigation_edge_stretched_arrow_height)), 1.0f, null, null, null, null);
        float dimension18 = this.resources.getDimension(R.dimen.navigation_edge_stretch_background_width);
        Float f = null;
        this.fullyStretchedIndicator = new BackIndicatorDimens(Float.valueOf(dimension17), dimenFloat4, f, arrowDimens5, new BackgroundDimens(Float.valueOf(dimension18), this.resources.getDimension(R.dimen.navigation_edge_stretch_background_height), this.resources.getDimension(R.dimen.navigation_edge_stretch_edge_corners), this.resources.getDimension(R.dimen.navigation_edge_stretch_far_corners), 1.0f, null, null, null, null, null), (SpringForce) null, (SpringForce) null, 4);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BackgroundDimens {
        public final float alpha;
        private final SpringForce alphaSpring;
        public final float edgeCornerRadius;
        private final SpringForce edgeCornerRadiusSpring;
        public final float farCornerRadius;
        private final SpringForce farCornerRadiusSpring;
        public final float height;
        private final SpringForce heightSpring;
        private final Float width;
        private final SpringForce widthSpring;

        public BackgroundDimens(Float f, float f2, float f3, float f4, float f5, SpringForce springForce, SpringForce springForce2, SpringForce springForce3, SpringForce springForce4, SpringForce springForce5) {
            this.width = f;
            this.height = f2;
            this.edgeCornerRadius = f3;
            this.farCornerRadius = f4;
            this.alpha = f5;
            this.widthSpring = springForce;
            this.heightSpring = springForce2;
            this.farCornerRadiusSpring = springForce3;
            this.edgeCornerRadiusSpring = springForce4;
            this.alphaSpring = springForce5;
        }

        public static /* synthetic */ BackgroundDimens copy$default(BackgroundDimens backgroundDimens, Float f, SpringForce springForce, SpringForce springForce2, SpringForce springForce3, SpringForce springForce4, SpringForce springForce5, int i) {
            if ((i & 1) != 0) {
                f = backgroundDimens.width;
            }
            Float f2 = f;
            float f3 = backgroundDimens.height;
            float f4 = backgroundDimens.edgeCornerRadius;
            float f5 = backgroundDimens.farCornerRadius;
            float f6 = (i & 16) != 0 ? backgroundDimens.alpha : 0.0f;
            if ((i & 32) != 0) {
                springForce = backgroundDimens.widthSpring;
            }
            SpringForce springForce6 = springForce;
            if ((i & 64) != 0) {
                springForce2 = backgroundDimens.heightSpring;
            }
            SpringForce springForce7 = springForce2;
            if ((i & 128) != 0) {
                springForce3 = backgroundDimens.farCornerRadiusSpring;
            }
            return backgroundDimens.copy(f2, f3, f4, f5, f6, springForce6, springForce7, springForce3, (i & 256) != 0 ? backgroundDimens.edgeCornerRadiusSpring : springForce4, (i & 512) != 0 ? backgroundDimens.alphaSpring : springForce5);
        }

        public final Float component1() {
            return this.width;
        }

        public final SpringForce component10() {
            return this.alphaSpring;
        }

        public final SpringForce component6() {
            return this.widthSpring;
        }

        public final SpringForce component7() {
            return this.heightSpring;
        }

        public final SpringForce component8() {
            return this.farCornerRadiusSpring;
        }

        public final SpringForce component9() {
            return this.edgeCornerRadiusSpring;
        }

        public final BackgroundDimens copy(Float f, float f2, float f3, float f4, float f5, SpringForce springForce, SpringForce springForce2, SpringForce springForce3, SpringForce springForce4, SpringForce springForce5) {
            return new BackgroundDimens(f, f2, f3, f4, f5, springForce, springForce2, springForce3, springForce4, springForce5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BackgroundDimens)) {
                return false;
            }
            BackgroundDimens backgroundDimens = (BackgroundDimens) obj;
            return Intrinsics.areEqual((Object) this.width, (Object) backgroundDimens.width) && Float.compare(this.height, backgroundDimens.height) == 0 && Float.compare(this.edgeCornerRadius, backgroundDimens.edgeCornerRadius) == 0 && Float.compare(this.farCornerRadius, backgroundDimens.farCornerRadius) == 0 && Float.compare(this.alpha, backgroundDimens.alpha) == 0 && Intrinsics.areEqual(this.widthSpring, backgroundDimens.widthSpring) && Intrinsics.areEqual(this.heightSpring, backgroundDimens.heightSpring) && Intrinsics.areEqual(this.farCornerRadiusSpring, backgroundDimens.farCornerRadiusSpring) && Intrinsics.areEqual(this.edgeCornerRadiusSpring, backgroundDimens.edgeCornerRadiusSpring) && Intrinsics.areEqual(this.alphaSpring, backgroundDimens.alphaSpring);
        }

        public final float getAlpha() {
            return this.alpha;
        }

        public final SpringForce getAlphaSpring() {
            return this.alphaSpring;
        }

        public final float getEdgeCornerRadius() {
            return this.edgeCornerRadius;
        }

        public final SpringForce getEdgeCornerRadiusSpring() {
            return this.edgeCornerRadiusSpring;
        }

        public final float getFarCornerRadius() {
            return this.farCornerRadius;
        }

        public final SpringForce getFarCornerRadiusSpring() {
            return this.farCornerRadiusSpring;
        }

        public final float getHeight() {
            return this.height;
        }

        public final SpringForce getHeightSpring() {
            return this.heightSpring;
        }

        public final Float getWidth() {
            return this.width;
        }

        public final SpringForce getWidthSpring() {
            return this.widthSpring;
        }

        public final int hashCode() {
            Float f = this.width;
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.alpha, ChangeSize$$ExternalSyntheticOutline0.m(this.farCornerRadius, ChangeSize$$ExternalSyntheticOutline0.m(this.edgeCornerRadius, ChangeSize$$ExternalSyntheticOutline0.m(this.height, (f == null ? 0 : f.hashCode()) * 31, 31), 31), 31), 31);
            SpringForce springForce = this.widthSpring;
            int iHashCode = (iM + (springForce == null ? 0 : springForce.hashCode())) * 31;
            SpringForce springForce2 = this.heightSpring;
            int iHashCode2 = (iHashCode + (springForce2 == null ? 0 : springForce2.hashCode())) * 31;
            SpringForce springForce3 = this.farCornerRadiusSpring;
            int iHashCode3 = (iHashCode2 + (springForce3 == null ? 0 : springForce3.hashCode())) * 31;
            SpringForce springForce4 = this.edgeCornerRadiusSpring;
            int iHashCode4 = (iHashCode3 + (springForce4 == null ? 0 : springForce4.hashCode())) * 31;
            SpringForce springForce5 = this.alphaSpring;
            return iHashCode4 + (springForce5 != null ? springForce5.hashCode() : 0);
        }

        public String toString() {
            Float f = this.width;
            SpringForce springForce = this.widthSpring;
            SpringForce springForce2 = this.heightSpring;
            SpringForce springForce3 = this.farCornerRadiusSpring;
            SpringForce springForce4 = this.edgeCornerRadiusSpring;
            SpringForce springForce5 = this.alphaSpring;
            StringBuilder sb = new StringBuilder("BackgroundDimens(width=");
            sb.append(f);
            sb.append(", height=");
            sb.append(this.height);
            sb.append(", edgeCornerRadius=");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, this.edgeCornerRadius, ", farCornerRadius=", this.farCornerRadius, ", alpha=");
            sb.append(this.alpha);
            sb.append(", widthSpring=");
            sb.append(springForce);
            sb.append(", heightSpring=");
            sb.append(springForce2);
            sb.append(", farCornerRadiusSpring=");
            sb.append(springForce3);
            sb.append(", edgeCornerRadiusSpring=");
            sb.append(springForce4);
            sb.append(", alphaSpring=");
            sb.append(springForce5);
            sb.append(")");
            return sb.toString();
        }

        public /* synthetic */ BackgroundDimens(Float f, float f2, float f3, float f4, SpringForce springForce, SpringForce springForce2, SpringForce springForce3, SpringForce springForce4) {
            this(f, f2, f3, f4, 1.0f, springForce, springForce2, springForce3, springForce4, null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BackIndicatorDimens {
        private final ArrowDimens arrowDimens;
        private final BackgroundDimens backgroundDimens;
        private final Float horizontalTranslation;
        private final SpringForce horizontalTranslationSpring;
        public final float scale;
        private final Float scalePivotX;
        private final SpringForce scaleSpring;
        private final SpringForce verticalTranslationSpring;

        public /* synthetic */ BackIndicatorDimens(Float f, float f2, Float f3, ArrowDimens arrowDimens, BackgroundDimens backgroundDimens, SpringForce springForce, SpringForce springForce2, int i) {
            this(f, f2, (i & 4) != 0 ? null : f3, arrowDimens, backgroundDimens, (SpringForce) null, (i & 64) != 0 ? null : springForce, (i & 128) != 0 ? null : springForce2);
        }

        public static /* synthetic */ BackIndicatorDimens copy$default(BackIndicatorDimens backIndicatorDimens, ArrowDimens arrowDimens, BackgroundDimens backgroundDimens, SpringForce springForce, int i) {
            Float f = (i & 1) != 0 ? backIndicatorDimens.horizontalTranslation : null;
            float f2 = (i & 2) != 0 ? backIndicatorDimens.scale : 0.86f;
            Float f3 = (i & 4) != 0 ? backIndicatorDimens.scalePivotX : null;
            if ((i & 8) != 0) {
                arrowDimens = backIndicatorDimens.arrowDimens;
            }
            ArrowDimens arrowDimens2 = arrowDimens;
            SpringForce springForce2 = backIndicatorDimens.verticalTranslationSpring;
            SpringForce springForce3 = backIndicatorDimens.horizontalTranslationSpring;
            if ((i & 128) != 0) {
                springForce = backIndicatorDimens.scaleSpring;
            }
            return backIndicatorDimens.copy(f, f2, f3, arrowDimens2, backgroundDimens, springForce2, springForce3, springForce);
        }

        public final Float component1() {
            return this.horizontalTranslation;
        }

        public final Float component3() {
            return this.scalePivotX;
        }

        public final ArrowDimens component4() {
            return this.arrowDimens;
        }

        public final BackgroundDimens component5() {
            return this.backgroundDimens;
        }

        public final SpringForce component6() {
            return this.verticalTranslationSpring;
        }

        public final SpringForce component7() {
            return this.horizontalTranslationSpring;
        }

        public final SpringForce component8() {
            return this.scaleSpring;
        }

        public final BackIndicatorDimens copy(Float f, float f2, Float f3, ArrowDimens arrowDimens, BackgroundDimens backgroundDimens, SpringForce springForce, SpringForce springForce2, SpringForce springForce3) {
            return new BackIndicatorDimens(f, f2, f3, arrowDimens, backgroundDimens, springForce, springForce2, springForce3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BackIndicatorDimens)) {
                return false;
            }
            BackIndicatorDimens backIndicatorDimens = (BackIndicatorDimens) obj;
            return Intrinsics.areEqual((Object) this.horizontalTranslation, (Object) backIndicatorDimens.horizontalTranslation) && Float.compare(this.scale, backIndicatorDimens.scale) == 0 && Intrinsics.areEqual((Object) this.scalePivotX, (Object) backIndicatorDimens.scalePivotX) && Intrinsics.areEqual(this.arrowDimens, backIndicatorDimens.arrowDimens) && Intrinsics.areEqual(this.backgroundDimens, backIndicatorDimens.backgroundDimens) && Intrinsics.areEqual(this.verticalTranslationSpring, backIndicatorDimens.verticalTranslationSpring) && Intrinsics.areEqual(this.horizontalTranslationSpring, backIndicatorDimens.horizontalTranslationSpring) && Intrinsics.areEqual(this.scaleSpring, backIndicatorDimens.scaleSpring);
        }

        public final ArrowDimens getArrowDimens() {
            return this.arrowDimens;
        }

        public final BackgroundDimens getBackgroundDimens() {
            return this.backgroundDimens;
        }

        public final Float getHorizontalTranslation() {
            return this.horizontalTranslation;
        }

        public final SpringForce getHorizontalTranslationSpring() {
            return this.horizontalTranslationSpring;
        }

        public final float getScale() {
            return this.scale;
        }

        public final Float getScalePivotX() {
            return this.scalePivotX;
        }

        public final SpringForce getScaleSpring() {
            return this.scaleSpring;
        }

        public final SpringForce getVerticalTranslationSpring() {
            return this.verticalTranslationSpring;
        }

        public final int hashCode() {
            Float f = this.horizontalTranslation;
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.scale, (f == null ? 0 : f.hashCode()) * 31, 31);
            Float f2 = this.scalePivotX;
            int iHashCode = (this.backgroundDimens.hashCode() + ((this.arrowDimens.hashCode() + ((iM + (f2 == null ? 0 : f2.hashCode())) * 31)) * 31)) * 31;
            SpringForce springForce = this.verticalTranslationSpring;
            int iHashCode2 = (iHashCode + (springForce == null ? 0 : springForce.hashCode())) * 31;
            SpringForce springForce2 = this.horizontalTranslationSpring;
            int iHashCode3 = (iHashCode2 + (springForce2 == null ? 0 : springForce2.hashCode())) * 31;
            SpringForce springForce3 = this.scaleSpring;
            return iHashCode3 + (springForce3 != null ? springForce3.hashCode() : 0);
        }

        public String toString() {
            return "BackIndicatorDimens(horizontalTranslation=" + this.horizontalTranslation + ", scale=" + this.scale + ", scalePivotX=" + this.scalePivotX + ", arrowDimens=" + this.arrowDimens + ", backgroundDimens=" + this.backgroundDimens + ", verticalTranslationSpring=" + this.verticalTranslationSpring + ", horizontalTranslationSpring=" + this.horizontalTranslationSpring + ", scaleSpring=" + this.scaleSpring + ")";
        }

        public BackIndicatorDimens(Float f, float f2, Float f3, ArrowDimens arrowDimens, BackgroundDimens backgroundDimens, SpringForce springForce, SpringForce springForce2, SpringForce springForce3) {
            this.horizontalTranslation = f;
            this.scale = f2;
            this.scalePivotX = f3;
            this.arrowDimens = arrowDimens;
            this.backgroundDimens = backgroundDimens;
            this.verticalTranslationSpring = springForce;
            this.horizontalTranslationSpring = springForce2;
            this.scaleSpring = springForce3;
        }
    }
}
