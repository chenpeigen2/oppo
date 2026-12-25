package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class HorizontalFloatingToolbarOverrideScope {
    public final float collapsedShadowElevation;
    private final FloatingToolbarColors colors;
    private final Function3 content;
    private final PaddingValues contentPadding;
    public final float expandedShadowElevation;
    public final boolean isExpanded;
    private final Function3 leadingContent;
    private final Modifier modifier;
    private final FloatingToolbarScrollBehavior scrollBehavior;
    private final Shape shape;
    private final Function3 trailingContent;

    public HorizontalFloatingToolbarOverrideScope(boolean z, Modifier modifier, FloatingToolbarColors floatingToolbarColors, PaddingValues paddingValues, FloatingToolbarScrollBehavior floatingToolbarScrollBehavior, Shape shape, Function3 function3, Function3 function32, float f, float f2, Function3 function33) {
        this.isExpanded = z;
        this.modifier = modifier;
        this.colors = floatingToolbarColors;
        this.contentPadding = paddingValues;
        this.scrollBehavior = floatingToolbarScrollBehavior;
        this.shape = shape;
        this.leadingContent = function3;
        this.trailingContent = function32;
        this.expandedShadowElevation = f;
        this.collapsedShadowElevation = f2;
        this.content = function33;
    }

    /* renamed from: getCollapsedShadowElevation-D9Ej5fM, reason: not valid java name */
    public final float m1329getCollapsedShadowElevationD9Ej5fM() {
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
    public final float m1330getExpandedShadowElevationD9Ej5fM() {
        return this.expandedShadowElevation;
    }

    public final Function3 getLeadingContent() {
        return this.leadingContent;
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

    public final Function3 getTrailingContent() {
        return this.trailingContent;
    }
}
