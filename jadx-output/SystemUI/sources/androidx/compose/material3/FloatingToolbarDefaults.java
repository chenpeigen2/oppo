package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.material3.tokens.FabBaselineTokens;
import androidx.compose.material3.tokens.FabMediumTokens;
import androidx.compose.material3.tokens.FloatingToolbarTokens;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.heytap.accessory.constant.AFConstants;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt__RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FloatingToolbarDefaults {
    public static final float ContainerCollapsedElevation;
    public static final float ContainerCollapsedElevationWithFab;
    public static final float ContainerExpandedElevation;
    public static final float ContainerExpandedElevationWithFab;
    public static final float ContainerSize;
    private static final PaddingValues ContentPadding;
    private static final ClosedRange FabSizeRange;
    public static final FloatingToolbarDefaults INSTANCE = new FloatingToolbarDefaults();
    public static final float ScreenOffset;
    public static final float ScrollDistanceThreshold;
    public static final float ToolbarToFabGap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VerticalNestedScrollExpansionElement extends ModifierNodeElement {
        public final float collapseScrollThreshold;
        public final float expandScrollThreshold;
        public final boolean expanded;
        private final Function0 onCollapse;
        private final Function0 onExpand;
        public final boolean reverseLayout;

        public VerticalNestedScrollExpansionElement(boolean z, Function0 function0, Function0 function02, boolean z2, float f, float f2) {
            this.expanded = z;
            this.onExpand = function0;
            this.onCollapse = function02;
            this.reverseLayout = z2;
            this.expandScrollThreshold = f;
            this.collapseScrollThreshold = f2;
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
            return super.all(function1);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
            return super.any(function1);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public VerticalNestedScrollExpansionNode create() {
            return new VerticalNestedScrollExpansionNode(this.expanded, this.onExpand, this.onCollapse, this.reverseLayout, this.expandScrollThreshold, this.collapseScrollThreshold);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VerticalNestedScrollExpansionElement)) {
                return false;
            }
            VerticalNestedScrollExpansionElement verticalNestedScrollExpansionElement = (VerticalNestedScrollExpansionElement) obj;
            return this.expanded == verticalNestedScrollExpansionElement.expanded && this.reverseLayout == verticalNestedScrollExpansionElement.reverseLayout && this.onExpand == verticalNestedScrollExpansionElement.onExpand && this.onCollapse == verticalNestedScrollExpansionElement.onCollapse && Dp.m4515equalsimpl0(this.expandScrollThreshold, verticalNestedScrollExpansionElement.expandScrollThreshold) && Dp.m4515equalsimpl0(this.collapseScrollThreshold, verticalNestedScrollExpansionElement.collapseScrollThreshold);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
            return super.foldIn(obj, function2);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
            return super.foldOut(obj, function2);
        }

        /* renamed from: getCollapseScrollThreshold-D9Ej5fM, reason: not valid java name */
        public final float m1302getCollapseScrollThresholdD9Ej5fM() {
            return this.collapseScrollThreshold;
        }

        /* renamed from: getExpandScrollThreshold-D9Ej5fM, reason: not valid java name */
        public final float m1303getExpandScrollThresholdD9Ej5fM() {
            return this.expandScrollThreshold;
        }

        public final boolean getExpanded() {
            return this.expanded;
        }

        public final Function0 getOnCollapse() {
            return this.onCollapse;
        }

        public final Function0 getOnExpand() {
            return this.onExpand;
        }

        public final boolean getReverseLayout() {
            return this.reverseLayout;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.expanded) * 31, 31, this.reverseLayout), 31, this.onExpand), 31, this.onCollapse);
            Dp.Companion companion = Dp.Companion;
            return Float.hashCode(this.collapseScrollThreshold) + ChangeSize$$ExternalSyntheticOutline0.m(this.expandScrollThreshold, iM, 31);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public void inspectableProperties(InspectorInfo inspectorInfo) {
            inspectorInfo.setName("floatingToolbarVerticalNestedScroll");
            ClickableElement$$ExternalSyntheticOutline0.m(this.reverseLayout, ClickableElement$$ExternalSyntheticOutline0.m(this.collapseScrollThreshold, ClickableElement$$ExternalSyntheticOutline0.m(this.expandScrollThreshold, ClickableElement$$ExternalSyntheticOutline0.m(this.expanded, inspectorInfo.getProperties(), "expanded", inspectorInfo), "expandScrollThreshold", inspectorInfo), "collapseScrollThreshold", inspectorInfo), "reverseLayout", inspectorInfo).set("onExpand", this.onExpand);
            inspectorInfo.getProperties().set("onCollapse", this.onCollapse);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
        public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
            return super.then(modifier);
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public void update(VerticalNestedScrollExpansionNode verticalNestedScrollExpansionNode) {
            verticalNestedScrollExpansionNode.m1308updateNodeKr38dQ(this.expanded, this.onExpand, this.onCollapse, this.reverseLayout, this.expandScrollThreshold, this.collapseScrollThreshold);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VerticalNestedScrollExpansionNode extends DelegatingNode implements CompositionLocalConsumerModifierNode, NestedScrollConnection {
        public float collapseScrollThreshold;
        public float collapseScrollThresholdPx;
        public float contentOffset;
        public float expandScrollThreshold;
        public float expandScrollThresholdPx;
        public boolean expanded;
        private DelegatableNode nestedScrollNode;
        private Function0 onCollapse;
        private Function0 onExpand;
        public boolean reverseLayout;
        public int reverseLayoutFactor;
        public float threshold;

        public VerticalNestedScrollExpansionNode(boolean z, Function0 function0, Function0 function02, boolean z2, float f, float f2) {
            this.expanded = z;
            this.onExpand = function0;
            this.onCollapse = function02;
            this.reverseLayout = z2;
            this.expandScrollThreshold = f;
            this.collapseScrollThreshold = f2;
            this.reverseLayoutFactor = z2 ? -1 : 1;
            this.nestedScrollNode = NestedScrollNodeKt.nestedScrollModifierNode(this, null);
        }

        /* renamed from: getCollapseScrollThreshold-D9Ej5fM, reason: not valid java name */
        public final float m1304getCollapseScrollThresholdD9Ej5fM() {
            return this.collapseScrollThreshold;
        }

        /* renamed from: getExpandScrollThreshold-D9Ej5fM, reason: not valid java name */
        public final float m1305getExpandScrollThresholdD9Ej5fM() {
            return this.expandScrollThreshold;
        }

        public final boolean getExpanded() {
            return this.expanded;
        }

        public final Function0 getOnCollapse() {
            return this.onCollapse;
        }

        public final Function0 getOnExpand() {
            return this.onExpand;
        }

        public final boolean getReverseLayout() {
            return this.reverseLayout;
        }

        @Override // androidx.compose.ui.Modifier.Node
        public boolean getShouldAutoInvalidate() {
            return false;
        }

        @Override // androidx.compose.ui.Modifier.Node
        public final void onAttach() {
            delegate(this.nestedScrollNode);
            Density densityRequireDensity = DelegatableNodeKt.requireDensity(this.nestedScrollNode);
            this.expandScrollThresholdPx = densityRequireDensity.mo239toPx0680j_4(this.expandScrollThreshold);
            this.collapseScrollThresholdPx = densityRequireDensity.mo239toPx0680j_4(this.collapseScrollThreshold);
            updateThreshold();
        }

        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        /* renamed from: onPostFling-RZ2iAVY */
        public /* bridge */ /* synthetic */ Object mo314onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
            return super.mo314onPostFlingRZ2iAVY(j, j2, continuation);
        }

        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        /* renamed from: onPostScroll-DzOQY0M */
        public final long mo315onPostScrollDzOQY0M(int i, long j, long j2) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L)) * this.reverseLayoutFactor;
            float f = this.contentOffset + fIntBitsToFloat;
            this.contentOffset = f;
            if (fIntBitsToFloat < 0.0f && f <= this.threshold) {
                this.threshold = f + this.expandScrollThresholdPx;
                this.onCollapse.invoke();
            } else if (fIntBitsToFloat > 0.0f && f >= this.threshold) {
                this.threshold = f - this.collapseScrollThresholdPx;
                this.onExpand.invoke();
            }
            return Offset.Companion.m2843getZeroF1C5BW0();
        }

        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        /* renamed from: onPreFling-QWom1Mo */
        public /* bridge */ /* synthetic */ Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
            return super.mo316onPreFlingQWom1Mo(j, continuation);
        }

        /* renamed from: setCollapseScrollThreshold-0680j_4, reason: not valid java name */
        public final void m1306setCollapseScrollThreshold0680j_4(float f) {
            this.collapseScrollThreshold = f;
        }

        /* renamed from: setExpandScrollThreshold-0680j_4, reason: not valid java name */
        public final void m1307setExpandScrollThreshold0680j_4(float f) {
            this.expandScrollThreshold = f;
        }

        public final void setExpanded(boolean z) {
            this.expanded = z;
        }

        public final void setOnCollapse(Function0 function0) {
            this.onCollapse = function0;
        }

        public final void setOnExpand(Function0 function0) {
            this.onExpand = function0;
        }

        public final void setReverseLayout(boolean z) {
            this.reverseLayout = z;
        }

        /* renamed from: updateNode-Kr38-dQ, reason: not valid java name */
        public final void m1308updateNodeKr38dQ(boolean z, Function0 function0, Function0 function02, boolean z2, float f, float f2) {
            if (!Dp.m4515equalsimpl0(this.expandScrollThreshold, f) || !Dp.m4515equalsimpl0(this.collapseScrollThreshold, f2)) {
                this.expandScrollThreshold = f;
                this.collapseScrollThreshold = f2;
                Density densityRequireDensity = DelegatableNodeKt.requireDensity(this.nestedScrollNode);
                this.expandScrollThresholdPx = densityRequireDensity.mo239toPx0680j_4(f);
                this.collapseScrollThresholdPx = densityRequireDensity.mo239toPx0680j_4(f2);
                updateThreshold();
            }
            if (this.reverseLayout != z2) {
                this.reverseLayout = z2;
                this.reverseLayoutFactor = z2 ? -1 : 1;
            }
            this.onExpand = function0;
            this.onCollapse = function02;
            if (this.expanded != z) {
                this.expanded = z;
                updateThreshold();
            }
        }

        public final void updateThreshold() {
            boolean z = this.expanded;
            float f = this.contentOffset;
            this.threshold = z ? f - this.collapseScrollThresholdPx : f + this.expandScrollThresholdPx;
        }
    }

    static {
        FloatingToolbarTokens floatingToolbarTokens = FloatingToolbarTokens.INSTANCE;
        ContainerSize = floatingToolbarTokens.m2214getContainerHeightD9Ej5fM();
        ElevationTokens elevationTokens = ElevationTokens.INSTANCE;
        ContainerExpandedElevation = elevationTokens.m2136getLevel0D9Ej5fM();
        ContainerCollapsedElevation = elevationTokens.m2136getLevel0D9Ej5fM();
        ContainerExpandedElevationWithFab = elevationTokens.m2137getLevel1D9Ej5fM();
        ContainerCollapsedElevationWithFab = elevationTokens.m2136getLevel0D9Ej5fM();
        ContentPadding = PaddingKt.m461PaddingValuesa9UjIt4(floatingToolbarTokens.m2215getContainerLeadingSpaceD9Ej5fM(), floatingToolbarTokens.m2215getContainerLeadingSpaceD9Ej5fM(), floatingToolbarTokens.m2216getContainerTrailingSpaceD9Ej5fM(), floatingToolbarTokens.m2216getContainerTrailingSpaceD9Ej5fM());
        ScreenOffset = floatingToolbarTokens.m2213getContainerExternalPaddingD9Ej5fM();
        ScrollDistanceThreshold = Dp.m4514constructorimpl(40.0f);
        FabSizeRange = RangesKt__RangesKt.rangeTo(Dp.m4512boximpl(FabBaselineTokens.INSTANCE.m2168getContainerWidthD9Ej5fM()), Dp.m4512boximpl(FabMediumTokens.INSTANCE.m2174getContainerWidthD9Ej5fM()));
        ToolbarToFabGap = Dp.m4514constructorimpl(8.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e4  */
    /* renamed from: StandardFloatingActionButton-vRFhKjU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1288StandardFloatingActionButtonvRFhKjU(kotlin.jvm.functions.Function0 r26, androidx.compose.ui.Modifier r27, androidx.compose.ui.graphics.Shape r28, long r29, long r31, androidx.compose.foundation.interaction.MutableInteractionSource r33, kotlin.jvm.functions.Function2 r34, androidx.compose.runtime.Composer r35, int r36, int r37) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingToolbarDefaults.m1288StandardFloatingActionButtonvRFhKjU(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Shape, long, long, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e4  */
    /* renamed from: VibrantFloatingActionButton-vRFhKjU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1289VibrantFloatingActionButtonvRFhKjU(kotlin.jvm.functions.Function0 r25, androidx.compose.ui.Modifier r26, androidx.compose.ui.graphics.Shape r27, long r28, long r30, androidx.compose.foundation.interaction.MutableInteractionSource r32, kotlin.jvm.functions.Function2 r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingToolbarDefaults.m1289VibrantFloatingActionButtonvRFhKjU(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Shape, long, long, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public final <T> FiniteAnimationSpec animationSpec(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1357414174, i, -1, "androidx.compose.material3.FloatingToolbarDefaults.animationSpec (FloatingToolbar.kt:795)");
        }
        FiniteAnimationSpec finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.FastSpatial, composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return finiteAnimationSpecValue;
    }

    /* renamed from: exitAlwaysScrollBehavior-YyGo6vs, reason: not valid java name */
    public final FloatingToolbarScrollBehavior m1290exitAlwaysScrollBehaviorYyGo6vs(int i, FloatingToolbarState floatingToolbarState, AnimationSpec animationSpec, DecayAnimationSpec decayAnimationSpec, Composer composer, int i2, int i3) {
        Composer composer2;
        if ((i3 & 2) != 0) {
            composer2 = composer;
            floatingToolbarState = FloatingToolbarKt.rememberFloatingToolbarState(0.0f, 0.0f, 0.0f, composer2, 0, 7);
        } else {
            composer2 = composer;
        }
        if ((i3 & 4) != 0) {
            animationSpec = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composer2, 6);
        }
        if ((i3 & 8) != 0) {
            decayAnimationSpec = SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(composer2, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(735238945, i2, -1, "androidx.compose.material3.FloatingToolbarDefaults.exitAlwaysScrollBehavior (FloatingToolbar.kt:829)");
        }
        boolean zChanged = ((((i2 & 14) ^ 6) > 4 && composer2.changed(i)) || (i2 & 6) == 4) | ((((i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer2.changed(floatingToolbarState)) || (i2 & 48) == 32) | composer2.changed(animationSpec) | composer2.changed(decayAnimationSpec);
        Object objRememberedValue = composer2.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new ExitAlwaysFloatingToolbarScrollBehavior(i, floatingToolbarState, animationSpec, decayAnimationSpec);
            composer2.updateRememberedValue(objRememberedValue);
        }
        ExitAlwaysFloatingToolbarScrollBehavior exitAlwaysFloatingToolbarScrollBehavior = (ExitAlwaysFloatingToolbarScrollBehavior) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return exitAlwaysFloatingToolbarScrollBehavior;
    }

    /* renamed from: floatingToolbarVerticalNestedScroll-gKdo67w, reason: not valid java name */
    public final Modifier m1291floatingToolbarVerticalNestedScrollgKdo67w(Modifier modifier, boolean z, Function0 function0, Function0 function02, float f, float f2, boolean z2) {
        return modifier.then(new VerticalNestedScrollExpansionElement(z, function0, function02, z2, f, f2));
    }

    /* renamed from: getContainerCollapsedElevation-D9Ej5fM, reason: not valid java name */
    public final float m1292getContainerCollapsedElevationD9Ej5fM() {
        return ContainerCollapsedElevation;
    }

    /* renamed from: getContainerCollapsedElevationWithFab-D9Ej5fM, reason: not valid java name */
    public final float m1293getContainerCollapsedElevationWithFabD9Ej5fM() {
        return ContainerCollapsedElevationWithFab;
    }

    /* renamed from: getContainerExpandedElevation-D9Ej5fM, reason: not valid java name */
    public final float m1294getContainerExpandedElevationD9Ej5fM() {
        return ContainerExpandedElevation;
    }

    /* renamed from: getContainerExpandedElevationWithFab-D9Ej5fM, reason: not valid java name */
    public final float m1295getContainerExpandedElevationWithFabD9Ej5fM() {
        return ContainerExpandedElevationWithFab;
    }

    public final Shape getContainerShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(177994961, i, -1, "androidx.compose.material3.FloatingToolbarDefaults.<get-ContainerShape> (FloatingToolbar.kt:769)");
        }
        Shape value = ShapesKt.getValue(FloatingToolbarTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getContainerSize-D9Ej5fM, reason: not valid java name */
    public final float m1296getContainerSizeD9Ej5fM() {
        return ContainerSize;
    }

    public final PaddingValues getContentPadding() {
        return ContentPadding;
    }

    public final FloatingToolbarColors getDefaultFloatingToolbarStandardColors$material3(ColorScheme colorScheme) {
        FloatingToolbarColors defaultFloatingToolbarStandardColorsCached$material3 = colorScheme.getDefaultFloatingToolbarStandardColorsCached$material3();
        if (defaultFloatingToolbarStandardColorsCached$material3 != null) {
            return defaultFloatingToolbarStandardColorsCached$material3;
        }
        FloatingToolbarTokens floatingToolbarTokens = FloatingToolbarTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, floatingToolbarTokens.getStandardContainerColor());
        long jM1204contentColorFor4WTKRHQ = ColorSchemeKt.m1204contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, floatingToolbarTokens.getStandardContainerColor()));
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.PrimaryContainer;
        FloatingToolbarColors floatingToolbarColors = new FloatingToolbarColors(jFromToken, jM1204contentColorFor4WTKRHQ, ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens), ColorSchemeKt.m1204contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens)));
        colorScheme.setDefaultFloatingToolbarStandardColorsCached$material3(floatingToolbarColors);
        return floatingToolbarColors;
    }

    public final FloatingToolbarColors getDefaultFloatingToolbarVibrantColors$material3(ColorScheme colorScheme) {
        FloatingToolbarColors defaultFloatingToolbarVibrantColorsCached$material3 = colorScheme.getDefaultFloatingToolbarVibrantColorsCached$material3();
        if (defaultFloatingToolbarVibrantColorsCached$material3 != null) {
            return defaultFloatingToolbarVibrantColorsCached$material3;
        }
        FloatingToolbarTokens floatingToolbarTokens = FloatingToolbarTokens.INSTANCE;
        long jFromToken = ColorSchemeKt.fromToken(colorScheme, floatingToolbarTokens.getVibrantContainerColor());
        long jM1204contentColorFor4WTKRHQ = ColorSchemeKt.m1204contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, floatingToolbarTokens.getVibrantContainerColor()));
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.TertiaryContainer;
        FloatingToolbarColors floatingToolbarColors = new FloatingToolbarColors(jFromToken, jM1204contentColorFor4WTKRHQ, ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens), ColorSchemeKt.m1204contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, colorSchemeKeyTokens)));
        colorScheme.setDefaultFloatingToolbarVibrantColorsCached$material3(floatingToolbarColors);
        return floatingToolbarColors;
    }

    public final ClosedRange getFabSizeRange$material3() {
        return FabSizeRange;
    }

    /* renamed from: getScreenOffset-D9Ej5fM, reason: not valid java name */
    public final float m1297getScreenOffsetD9Ej5fM() {
        return ScreenOffset;
    }

    /* renamed from: getScrollDistanceThreshold-D9Ej5fM, reason: not valid java name */
    public final float m1298getScrollDistanceThresholdD9Ej5fM() {
        return ScrollDistanceThreshold;
    }

    /* renamed from: getToolbarToFabGap-D9Ej5fM$material3, reason: not valid java name */
    public final float m1299getToolbarToFabGapD9Ej5fM$material3() {
        return ToolbarToFabGap;
    }

    public final EnterTransition horizontalEnterTransition(Alignment.Horizontal horizontal, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(206634759, i, -1, "androidx.compose.material3.FloatingToolbarDefaults.horizontalEnterTransition (FloatingToolbar.kt:841)");
        }
        EnterTransition enterTransitionExpandHorizontally$default = EnterExitTransitionKt.expandHorizontally$default(animationSpec(composer, (i >> 3) & 14), horizontal, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return enterTransitionExpandHorizontally$default;
    }

    public final ExitTransition horizontalExitTransition(Alignment.Horizontal horizontal, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1906978713, i, -1, "androidx.compose.material3.FloatingToolbarDefaults.horizontalExitTransition (FloatingToolbar.kt:851)");
        }
        ExitTransition exitTransitionShrinkHorizontally$default = EnterExitTransitionKt.shrinkHorizontally$default(animationSpec(composer, (i >> 3) & 14), horizontal, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return exitTransitionShrinkHorizontally$default;
    }

    public final FloatingToolbarColors standardFloatingToolbarColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1804011246, i, -1, "androidx.compose.material3.FloatingToolbarDefaults.standardFloatingToolbarColors (FloatingToolbar.kt:864)");
        }
        FloatingToolbarColors defaultFloatingToolbarStandardColors$material3 = getDefaultFloatingToolbarStandardColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultFloatingToolbarStandardColors$material3;
    }

    /* renamed from: standardFloatingToolbarColors-ro_MJ88, reason: not valid java name */
    public final FloatingToolbarColors m1300standardFloatingToolbarColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            j = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 2) != 0) {
            j2 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 4) != 0) {
            j3 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 8) != 0) {
            j4 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1582276582, i, -1, "androidx.compose.material3.FloatingToolbarDefaults.standardFloatingToolbarColors (FloatingToolbar.kt:890)");
        }
        long j5 = j2;
        long j6 = j;
        FloatingToolbarColors floatingToolbarColorsM1283copyjRlVdoo = getDefaultFloatingToolbarStandardColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1283copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return floatingToolbarColorsM1283copyjRlVdoo;
    }

    public final EnterTransition verticalEnterTransition(Alignment.Vertical vertical, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-319808989, i, -1, "androidx.compose.material3.FloatingToolbarDefaults.verticalEnterTransition (FloatingToolbar.kt:846)");
        }
        EnterTransition enterTransitionExpandVertically$default = EnterExitTransitionKt.expandVertically$default(animationSpec(composer, (i >> 3) & 14), vertical, null, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return enterTransitionExpandVertically$default;
    }

    public final ExitTransition verticalExitTransition(Alignment.Vertical vertical, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1329237351, i, -1, "androidx.compose.material3.FloatingToolbarDefaults.verticalExitTransition (FloatingToolbar.kt:856)");
        }
        ExitTransition exitTransitionShrinkVertically$default = EnterExitTransitionKt.shrinkVertically$default(animationSpec(composer, (i >> 3) & 14), vertical, null, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return exitTransitionShrinkVertically$default;
    }

    public final FloatingToolbarColors vibrantFloatingToolbarColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1253239623, i, -1, "androidx.compose.material3.FloatingToolbarDefaults.vibrantFloatingToolbarColors (FloatingToolbar.kt:872)");
        }
        FloatingToolbarColors defaultFloatingToolbarVibrantColors$material3 = getDefaultFloatingToolbarVibrantColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultFloatingToolbarVibrantColors$material3;
    }

    /* renamed from: vibrantFloatingToolbarColors-ro_MJ88, reason: not valid java name */
    public final FloatingToolbarColors m1301vibrantFloatingToolbarColorsro_MJ88(long j, long j2, long j3, long j4, Composer composer, int i, int i2) {
        if ((i2 & 1) != 0) {
            j = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 2) != 0) {
            j2 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 4) != 0) {
            j3 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if ((i2 & 8) != 0) {
            j4 = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1566048785, i, -1, "androidx.compose.material3.FloatingToolbarDefaults.vibrantFloatingToolbarColors (FloatingToolbar.kt:913)");
        }
        long j5 = j2;
        long j6 = j;
        FloatingToolbarColors floatingToolbarColorsM1283copyjRlVdoo = getDefaultFloatingToolbarVibrantColors$material3(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1283copyjRlVdoo(j6, j5, j3, j4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return floatingToolbarColorsM1283copyjRlVdoo;
    }
}
