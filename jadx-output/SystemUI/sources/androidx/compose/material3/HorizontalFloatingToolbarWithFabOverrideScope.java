package androidx.compose.material3;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class HorizontalFloatingToolbarWithFabOverrideScope {
    private final FiniteAnimationSpec animationSpec;
    public final float collapsedShadowElevation;
    private final FloatingToolbarColors colors;
    private final Function3 content;
    private final PaddingValues contentPadding;
    public final float expandedShadowElevation;
    private final Function2 floatingActionButton;
    public final int floatingActionButtonPosition;
    public final boolean isExpanded;
    private final Modifier modifier;
    private final FloatingToolbarScrollBehavior scrollBehavior;
    private final Shape shape;

    public HorizontalFloatingToolbarWithFabOverrideScope(boolean z, Function2 function2, Modifier modifier, FloatingToolbarColors floatingToolbarColors, PaddingValues paddingValues, FloatingToolbarScrollBehavior floatingToolbarScrollBehavior, Shape shape, int i, FiniteAnimationSpec finiteAnimationSpec, float f, float f2, Function3 function3) {
        this.isExpanded = z;
        this.floatingActionButton = function2;
        this.modifier = modifier;
        this.colors = floatingToolbarColors;
        this.contentPadding = paddingValues;
        this.scrollBehavior = floatingToolbarScrollBehavior;
        this.shape = shape;
        this.floatingActionButtonPosition = i;
        this.animationSpec = finiteAnimationSpec;
        this.expandedShadowElevation = f;
        this.collapsedShadowElevation = f2;
        this.content = function3;
    }

    public final FiniteAnimationSpec getAnimationSpec() {
        return this.animationSpec;
    }

    /* renamed from: getCollapsedShadowElevation-D9Ej5fM, reason: not valid java name */
    public final float m1331getCollapsedShadowElevationD9Ej5fM() {
        return this.collapsedShadowElevation;
    }

    public final FloatingToolbarColors getColors() {
        return this.colors;
    }

    public final Function3 getContent() {
        return this.content;
    }

    public final PaddingValues getContentPadding() {
        return this.contentPadding;
    }

    /* renamed from: getExpandedShadowElevation-D9Ej5fM, reason: not valid java name */
    public final float m1332getExpandedShadowElevationD9Ej5fM() {
        return this.expandedShadowElevation;
    }

    public final Function2 getFloatingActionButton() {
        return this.floatingActionButton;
    }

    /* renamed from: getFloatingActionButtonPosition-EdPuMIg, reason: not valid java name */
    public final int m1333getFloatingActionButtonPositionEdPuMIg() {
        return this.floatingActionButtonPosition;
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    public final FloatingToolbarScrollBehavior getScrollBehavior() {
        return this.scrollBehavior;
    }

    public final Shape getShape() {
        return this.shape;
    }
}
