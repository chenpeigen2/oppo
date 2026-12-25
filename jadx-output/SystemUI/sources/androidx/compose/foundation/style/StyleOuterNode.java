package androidx.compose.foundation.style;

import androidx.collection.MutableObjectList;
import androidx.compose.foundation.border.BorderLogic;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.text.modifiers.StylePhase;
import androidx.compose.foundation.text.modifiers.TextStyleProviderNode;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalAccessorScope;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.shadow.DropShadowPainter;
import androidx.compose.ui.graphics.shadow.InnerShadowPainter;
import androidx.compose.ui.graphics.shadow.Shadow;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.node.TraversableNodeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StyleOuterNode extends DelegatingNode implements LayoutModifierNode, DrawModifierNode, TraversableNode, CompositionLocalConsumerModifierNode, ObserverModifierNode, CompositionLocalAccessorScope, TextStyleProviderNode {
    private ResolvedStyle _bufferOrNull;
    private StyleState _state;
    private MutableObjectList ancestorNodes;
    private StyleAnimations animations;
    private GraphicsLayer borderLayer;
    private Function0 borderLayerProvider;
    private DropShadowPainter[] cachedDropShadowPainters;
    private ResolvedStyle cachedInheritedStyle;
    private InnerShadowPainter[] cachedInnerShadowPainters;
    private InteractionSource currentInteractionSource;
    public boolean inheritedStyleDirty;
    private StyleInnerNode innerNodeField;
    private Shadow[] lastDropShadow;
    private Shadow[] lastInnerShadow;
    private LayoutDirection lastLayoutDirection;
    private Outline lastOutline;
    private Shape lastShape;
    public long lastSize;
    private Function1 layerBlock;
    private Job sourceJob;
    private Style style;
    private ResolvedStyle _resolved = new ResolvedStyle();
    private final BorderLogic borderLogic = new BorderLogic();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, androidx.collection.MutableObjectList] */
    public static void $r8$lambda$5skSN1iDaXHDrGxqjpCZb2sTHug(Ref$ObjectRef ref$ObjectRef, StyleOuterNode styleOuterNode, TraversableNode traversableNode) {
        StyleAnimations styleAnimations;
        if (traversableNode instanceof StyleOuterNode) {
            StyleOuterNode styleOuterNode2 = (StyleOuterNode) traversableNode;
            if ((styleOuterNode2._resolved.flags & 96) != 0 || ((styleAnimations = styleOuterNode2.animations) != null && styleAnimations.size > 0)) {
                MutableObjectList mutableObjectList = (MutableObjectList) ref$ObjectRef.element;
                MutableObjectList mutableObjectList2 = mutableObjectList;
                if (mutableObjectList == null) {
                    ?? mutableObjectList3 = new MutableObjectList();
                    ref$ObjectRef.element = mutableObjectList3;
                    styleOuterNode.ancestorNodes = mutableObjectList3;
                    mutableObjectList2 = mutableObjectList3;
                }
                mutableObjectList2.add(traversableNode);
            }
        }
    }

    public static GraphicsLayer $r8$lambda$UspRTUUixvr7EOMZNaZAnsYlyRs(StyleOuterNode styleOuterNode) {
        GraphicsLayer graphicsLayer = styleOuterNode.borderLayer;
        if (graphicsLayer != null) {
            return graphicsLayer;
        }
        GraphicsLayer graphicsLayerCreateGraphicsLayer = DelegatableNodeKt.requireGraphicsContext(styleOuterNode).createGraphicsLayer();
        styleOuterNode.borderLayer = graphicsLayerCreateGraphicsLayer;
        return graphicsLayerCreateGraphicsLayer;
    }

    public static Unit $r8$lambda$_sNKRTrPC1VJrGadUsfXvMKXdjU(ResolvedStyle resolvedStyle, StyleOuterNode styleOuterNode, Density density, ResolvedStyle resolvedStyle2, Ref$IntRef ref$IntRef, boolean z) {
        resolvedStyle.resolve$foundation(styleOuterNode.style, styleOuterNode, density, false);
        styleOuterNode._resolved = resolvedStyle;
        styleOuterNode._bufferOrNull = resolvedStyle2;
        StyleAnimations styleAnimations = styleOuterNode.animations;
        ref$IntRef.element = styleAnimations != null ? styleAnimations.postResolve(styleOuterNode, density, !z) : 0;
        return Unit.INSTANCE;
    }

    public StyleOuterNode(StyleState styleState, Style style) {
        this.style = style;
        this._state = styleState == null ? new MutableStyleState(null) : styleState;
        this.lastSize = Size.Companion.m2878getUnspecifiedNHjbRc();
    }

    private final ResolvedStyle getBufferNonNull() {
        if (this._bufferOrNull == null) {
            this._bufferOrNull = new ResolvedStyle();
        }
        ResolvedStyle resolvedStyle = this._bufferOrNull;
        resolvedStyle.getClass();
        return resolvedStyle;
    }

    @Override // androidx.compose.foundation.text.modifiers.TextStyleProviderNode
    /* renamed from: computeInheritedTextStyle-B-LjeIk, reason: not valid java name */
    public TextStyle mo671computeInheritedTextStyleBLjeIk(int i, TextStyle textStyle) {
        TextStyle textStyle$foundation;
        StylePhase.Companion companion = StylePhase.Companion;
        ResolvedStyle resolvedStyleResolveInheritedStyle$foundation = resolveInheritedStyle$foundation(i == companion.m948getLayoutoWBPZag() ? 32 : i == companion.m947getDrawoWBPZag() ? 64 : 96);
        return (resolvedStyleResolveInheritedStyle$foundation == null || (textStyle$foundation = resolvedStyleResolveInheritedStyle$foundation.toTextStyle$foundation(textStyle)) == null) ? textStyle : textStyle$foundation;
    }

    public final ResolvedStyle currentLayoutStyle() {
        return resolveAnimatedStyleFor$foundation(8, this._resolved);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        Shape shape;
        boolean z;
        Shape shape2;
        boolean z2;
        ResolvedStyle resolvedStyleResolveAnimatedStyleFor$foundation = resolveAnimatedStyleFor$foundation(2, this._resolved);
        long jM645getBackgroundColor0d7_KjU$foundation = resolvedStyleResolveAnimatedStyleFor$foundation.m645getBackgroundColor0d7_KjU$foundation();
        Brush backgroundBrush$foundation = resolvedStyleResolveAnimatedStyleFor$foundation.getBackgroundBrush$foundation();
        long jM652getForegroundColor0d7_KjU$foundation = resolvedStyleResolveAnimatedStyleFor$foundation.m652getForegroundColor0d7_KjU$foundation();
        Brush foregroundBrush$foundation = resolvedStyleResolveAnimatedStyleFor$foundation.getForegroundBrush$foundation();
        long jM647getBorderColor0d7_KjU$foundation = resolvedStyleResolveAnimatedStyleFor$foundation.m647getBorderColor0d7_KjU$foundation();
        Brush borderBrush$foundation = resolvedStyleResolveAnimatedStyleFor$foundation.getBorderBrush$foundation();
        float borderWidth$foundation = resolvedStyleResolveAnimatedStyleFor$foundation.getBorderWidth$foundation();
        float f = borderWidth$foundation / 2.0f;
        Shape shape$foundation = resolvedStyleResolveAnimatedStyleFor$foundation.getShape$foundation();
        if (f > 0.0f) {
            shape = shape$foundation;
            z = true;
        } else {
            shape = shape$foundation;
            z = false;
        }
        if (jM645getBackgroundColor0d7_KjU$foundation == 16 && backgroundBrush$foundation == null) {
            shape2 = shape;
            z2 = false;
        } else {
            shape2 = shape;
            z2 = true;
        }
        boolean z3 = (jM652getForegroundColor0d7_KjU$foundation == 16 && foregroundBrush$foundation == null) ? false : true;
        drawDropShadow(contentDrawScope, resolvedStyleResolveAnimatedStyleFor$foundation);
        Shape shape3 = shape2;
        m672drawForShape9zt3ed4(contentDrawScope, shape3, z2, z, z3, jM645getBackgroundColor0d7_KjU$foundation, backgroundBrush$foundation, jM647getBorderColor0d7_KjU$foundation, borderBrush$foundation, jM652getForegroundColor0d7_KjU$foundation, foregroundBrush$foundation, borderWidth$foundation);
        drawInnerShadow(contentDrawScope, resolvedStyleResolveAnimatedStyleFor$foundation);
        this.lastShape = shape3;
    }

    public final void drawDropShadow(ContentDrawScope contentDrawScope, int i, Shape shape, Shadow shadow) {
        Shadow[] shadowArr = this.lastDropShadow;
        Shadow shadow2 = shadowArr != null ? (Shadow) ArraysKt___ArraysKt.getOrNull(shadowArr, i) : null;
        DropShadowPainter[] dropShadowPainterArr = this.cachedDropShadowPainters;
        DropShadowPainter dropShadowPainterCreateDropShadowPainter = dropShadowPainterArr != null ? (DropShadowPainter) ArraysKt___ArraysKt.getOrNull(dropShadowPainterArr, i) : null;
        if (!Intrinsics.areEqual(shadow2, shadow) || dropShadowPainterCreateDropShadowPainter == null) {
            dropShadowPainterCreateDropShadowPainter = DelegatableNodeKt.requireGraphicsContext(this).getShadowContext().createDropShadowPainter(shape, shadow);
        }
        Shadow[] shadowArr2 = this.lastDropShadow;
        if (shadowArr2 != null) {
            shadowArr2[i] = shadow;
        }
        DropShadowPainter[] dropShadowPainterArr2 = this.cachedDropShadowPainters;
        if (dropShadowPainterArr2 != null) {
            dropShadowPainterArr2[i] = dropShadowPainterCreateDropShadowPainter;
        }
        dropShadowPainterCreateDropShadowPainter.m3302drawx_KDEd0(contentDrawScope, contentDrawScope.mo3230getSizeNHjbRc(), 1.0f, null);
    }

    /* renamed from: drawForShape-9zt3ed4, reason: not valid java name */
    public final void m672drawForShape9zt3ed4(ContentDrawScope contentDrawScope, Shape shape, boolean z, boolean z2, boolean z3, long j, Brush brush, long j2, Brush brush2, long j3, Brush brush3, float f) {
        Outline outlineMo170createOutlinePq9zytI;
        long jMo3230getSizeNHjbRc = contentDrawScope.mo3230getSizeNHjbRc();
        if (Size.m2872equalsimpl0(this.lastSize, jMo3230getSizeNHjbRc) && this.lastLayoutDirection == contentDrawScope.getLayoutDirection() && Intrinsics.areEqual(this.lastShape, shape)) {
            outlineMo170createOutlinePq9zytI = this.lastOutline;
            outlineMo170createOutlinePq9zytI.getClass();
        } else {
            outlineMo170createOutlinePq9zytI = shape.mo170createOutlinePq9zytI(jMo3230getSizeNHjbRc, contentDrawScope.getLayoutDirection(), contentDrawScope);
        }
        Outline outline = outlineMo170createOutlinePq9zytI;
        this.lastOutline = outline;
        this.lastSize = jMo3230getSizeNHjbRc;
        this.lastLayoutDirection = contentDrawScope.getLayoutDirection();
        if (z) {
            if (brush != null) {
                OutlineKt.m3108drawOutlinehn5TExg$default(contentDrawScope, outline, brush, 0.0f, 60);
            } else {
                OutlineKt.m3110drawOutlinewDX37Ww$default(contentDrawScope, outline, j, 0.0f, 60);
            }
        }
        ((LayoutNodeDrawScope) contentDrawScope).drawContent();
        if (z3) {
            if (brush3 != null) {
                OutlineKt.m3108drawOutlinehn5TExg$default(contentDrawScope, outline, brush3, 0.0f, 60);
            } else {
                OutlineKt.m3110drawOutlinewDX37Ww$default(contentDrawScope, outline, j3, 0.0f, 60);
            }
        }
        if (z2) {
            Brush solidColor = brush2 == null ? new SolidColor(j2) : brush2;
            BorderLogic borderLogic = this.borderLogic;
            StyleOuterNode$$ExternalSyntheticLambda0 styleOuterNode$$ExternalSyntheticLambda0 = new StyleOuterNode$$ExternalSyntheticLambda0();
            styleOuterNode$$ExternalSyntheticLambda0.f$0 = f;
            VarHandle.storeStoreFence();
            Function0 function0 = this.borderLayerProvider;
            Function0 function02 = function0;
            if (function0 == null) {
                StyleOuterNode$$ExternalSyntheticLambda1 styleOuterNode$$ExternalSyntheticLambda1 = new StyleOuterNode$$ExternalSyntheticLambda1();
                styleOuterNode$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                this.borderLayerProvider = styleOuterNode$$ExternalSyntheticLambda1;
                function02 = styleOuterNode$$ExternalSyntheticLambda1;
            }
            borderLogic.m198drawBorder2gY9BTk$foundation(contentDrawScope, styleOuterNode$$ExternalSyntheticLambda0, solidColor, function02, outline, Offset.Companion.m2843getZeroF1C5BW0());
        }
    }

    public final void drawInnerShadow(ContentDrawScope contentDrawScope, int i, Shape shape, Shadow shadow) {
        Shadow[] shadowArr = this.lastInnerShadow;
        Shadow shadow2 = shadowArr != null ? (Shadow) ArraysKt___ArraysKt.getOrNull(shadowArr, i) : null;
        InnerShadowPainter[] innerShadowPainterArr = this.cachedInnerShadowPainters;
        InnerShadowPainter innerShadowPainterCreateInnerShadowPainter = innerShadowPainterArr != null ? (InnerShadowPainter) ArraysKt___ArraysKt.getOrNull(innerShadowPainterArr, i) : null;
        if (!Intrinsics.areEqual(shadow2, shadow) || innerShadowPainterCreateInnerShadowPainter == null) {
            innerShadowPainterCreateInnerShadowPainter = DelegatableNodeKt.requireGraphicsContext(this).getShadowContext().createInnerShadowPainter(shape, shadow);
        }
        Shadow[] shadowArr2 = this.lastInnerShadow;
        if (shadowArr2 != null) {
            shadowArr2[i] = shadow;
        }
        InnerShadowPainter[] innerShadowPainterArr2 = this.cachedInnerShadowPainters;
        if (innerShadowPainterArr2 != null) {
            innerShadowPainterArr2[i] = innerShadowPainterCreateInnerShadowPainter;
        }
        innerShadowPainterCreateInnerShadowPainter.m3302drawx_KDEd0(contentDrawScope, contentDrawScope.mo3230getSizeNHjbRc(), 1.0f, null);
    }

    public final MutableObjectList getAncestorNodes$foundation() {
        return this.ancestorNodes;
    }

    public final StyleAnimations getAnimations$foundation() {
        return this.animations;
    }

    public final ResolvedStyle getCachedInheritedStyle$foundation() {
        if (this.inheritedStyleDirty) {
            return null;
        }
        return this.cachedInheritedStyle;
    }

    @Override // androidx.compose.runtime.CompositionLocalAccessorScope
    public <T> T getCurrentValue(CompositionLocal compositionLocal) {
        return (T) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, compositionLocal);
    }

    public final StyleInnerNode getInnerNode$foundation() {
        StyleInnerNode styleInnerNode = this.innerNodeField;
        if (styleInnerNode != null) {
            return styleInnerNode;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("StyleOuterNode with no corresponding StyleInnerNode");
        return null;
    }

    public final StyleInnerNode getInnerNodeField$foundation() {
        return this.innerNodeField;
    }

    public final Function1 getLayerBlock$foundation() {
        return this.layerBlock;
    }

    public final Function1 getLayerBlockNonNull$foundation() {
        Function1 function1 = this.layerBlock;
        if (function1 != null) {
            return function1;
        }
        StyleOuterNode$$ExternalSyntheticLambda4 styleOuterNode$$ExternalSyntheticLambda4 = new StyleOuterNode$$ExternalSyntheticLambda4();
        styleOuterNode$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.layerBlock = styleOuterNode$$ExternalSyntheticLambda4;
        return styleOuterNode$$ExternalSyntheticLambda4;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final Job getSourceJob() {
        return this.sourceJob;
    }

    public final StyleState getState$foundation() {
        return this._state;
    }

    public final Style getStyle$foundation() {
        return this.style;
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public Object getTraverseKey() {
        return StyleModifierKt.OuterNodeKey;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011b  */
    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.ui.layout.MeasureResult mo50measure3p2s80s(androidx.compose.ui.layout.MeasureScope r17, androidx.compose.ui.layout.Measurable r18, long r19) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.style.StyleOuterNode.mo50measure3p2s80s(androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.Measurable, long):androidx.compose.ui.layout.MeasureResult");
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        GraphicsLayer graphicsLayer = this.borderLayer;
        if (graphicsLayer != null) {
            DelegatableNodeKt.requireGraphicsContext(this).releaseGraphicsLayer(graphicsLayer);
            this.borderLayer = null;
        }
        this.borderLayerProvider = null;
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        resolveStyleAndInvalidate(false);
    }

    public final void reconcileDropShadowCache(Object obj, Shape shape) {
        DropShadowPainter[] dropShadowPainterArr;
        Shadow[] shadowArr = this.lastDropShadow;
        DropShadowPainter[] dropShadowPainterArr2 = this.cachedDropShadowPainters;
        int length = obj instanceof Object[] ? ((Object[]) obj).length : 1;
        int i = 0;
        if (shadowArr == null || !Intrinsics.areEqual(this.lastShape, shape)) {
            Shadow[] shadowArr2 = new Shadow[length];
            for (int i2 = 0; i2 < length; i2++) {
                shadowArr2[i2] = null;
            }
            this.lastDropShadow = shadowArr2;
            DropShadowPainter[] dropShadowPainterArr3 = new DropShadowPainter[length];
            while (i < length) {
                dropShadowPainterArr3[i] = null;
                i++;
            }
            this.cachedDropShadowPainters = dropShadowPainterArr3;
            return;
        }
        if (shadowArr.length != length) {
            this.lastDropShadow = (Shadow[]) Arrays.copyOf(shadowArr, length);
            if (dropShadowPainterArr2 != null) {
                dropShadowPainterArr = (DropShadowPainter[]) Arrays.copyOf(dropShadowPainterArr2, length);
            } else {
                DropShadowPainter[] dropShadowPainterArr4 = new DropShadowPainter[length];
                while (i < length) {
                    dropShadowPainterArr4[i] = null;
                    i++;
                }
                dropShadowPainterArr = dropShadowPainterArr4;
            }
            this.cachedDropShadowPainters = dropShadowPainterArr;
        }
    }

    public final void reconcileInnerShadowCache(Object obj, Shape shape) {
        InnerShadowPainter[] innerShadowPainterArr;
        Shadow[] shadowArr = this.lastInnerShadow;
        InnerShadowPainter[] innerShadowPainterArr2 = this.cachedInnerShadowPainters;
        int length = obj instanceof Object[] ? ((Object[]) obj).length : 1;
        int i = 0;
        if (shadowArr == null || !Intrinsics.areEqual(this.lastShape, shape)) {
            Shadow[] shadowArr2 = new Shadow[length];
            for (int i2 = 0; i2 < length; i2++) {
                shadowArr2[i2] = null;
            }
            this.lastInnerShadow = shadowArr2;
            InnerShadowPainter[] innerShadowPainterArr3 = new InnerShadowPainter[length];
            while (i < length) {
                innerShadowPainterArr3[i] = null;
                i++;
            }
            this.cachedInnerShadowPainters = innerShadowPainterArr3;
            return;
        }
        if (shadowArr.length != length) {
            this.lastInnerShadow = (Shadow[]) Arrays.copyOf(shadowArr, length);
            if (innerShadowPainterArr2 != null) {
                innerShadowPainterArr = (InnerShadowPainter[]) Arrays.copyOf(innerShadowPainterArr2, length);
            } else {
                InnerShadowPainter[] innerShadowPainterArr4 = new InnerShadowPainter[length];
                while (i < length) {
                    innerShadowPainterArr4[i] = null;
                    i++;
                }
                innerShadowPainterArr = innerShadowPainterArr4;
            }
            this.cachedInnerShadowPainters = innerShadowPainterArr;
        }
    }

    public final ResolvedStyle resolveAnimatedStyleFor$foundation(int i, ResolvedStyle resolvedStyle) {
        StyleAnimations styleAnimations = this.animations;
        return (styleAnimations == null || styleAnimations.size <= 0) ? resolvedStyle : styleAnimations.withAnimations(DelegatableNodeKt.requireDensity(this), resolvedStyle, this, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, androidx.collection.MutableObjectList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, androidx.collection.MutableObjectList] */
    public final ResolvedStyle resolveInheritedStyle$foundation(int i) {
        StyleOuterNode styleOuterNode;
        StyleOuterNode styleOuterNode2;
        StyleAnimations styleAnimations;
        StyleAnimations styleAnimations2;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        MutableObjectList mutableObjectList = this.ancestorNodes;
        ref$ObjectRef.element = mutableObjectList;
        if ((this._resolved.flags & 96) != 0 || ((styleAnimations2 = this.animations) != null && styleAnimations2.size > 0)) {
            if (mutableObjectList == 0) {
                mutableObjectList = new MutableObjectList();
                ref$ObjectRef.element = mutableObjectList;
                this.ancestorNodes = mutableObjectList;
            }
            mutableObjectList.add(this);
        }
        StyleOuterNode$$ExternalSyntheticLambda5 styleOuterNode$$ExternalSyntheticLambda5 = new StyleOuterNode$$ExternalSyntheticLambda5();
        styleOuterNode$$ExternalSyntheticLambda5.f$0 = ref$ObjectRef;
        styleOuterNode$$ExternalSyntheticLambda5.f$1 = this;
        VarHandle.storeStoreFence();
        TraversableNodeKt.traverseAncestors(this, StyleModifierKt.OuterNodeKey, styleOuterNode$$ExternalSyntheticLambda5);
        ResolvedStyle cachedInheritedStyle$foundation = getCachedInheritedStyle$foundation();
        int size = cachedInheritedStyle$foundation != null ? -1 : -2;
        StyleAnimations styleAnimations3 = this.animations;
        boolean z = styleAnimations3 != null && styleAnimations3.size > 0;
        int i2 = this._resolved.flags & 96;
        MutableObjectList mutableObjectList2 = (MutableObjectList) ref$ObjectRef.element;
        if (mutableObjectList2 != null) {
            Object[] objArr = mutableObjectList2.content;
            int i3 = mutableObjectList2._size;
            for (int i4 = 0; i4 < i3; i4++) {
                StyleOuterNode styleOuterNode3 = (StyleOuterNode) objArr[i4];
                ResolvedStyle cachedInheritedStyle$foundation2 = styleOuterNode3.getCachedInheritedStyle$foundation();
                z = z || ((styleAnimations = styleOuterNode3.animations) != null && styleAnimations.size > 0);
                i2 |= styleOuterNode3._resolved.flags & 96;
                if (cachedInheritedStyle$foundation2 == null) {
                    size = -2;
                    cachedInheritedStyle$foundation = null;
                } else if (cachedInheritedStyle$foundation == null) {
                    size = i4;
                    cachedInheritedStyle$foundation = cachedInheritedStyle$foundation2;
                }
            }
        }
        if (i2 == 0) {
            return null;
        }
        if (cachedInheritedStyle$foundation != null && size < 0 && !z) {
            return cachedInheritedStyle$foundation;
        }
        T t = ref$ObjectRef.element;
        if (t != 0 && size < -1) {
            size = ((MutableObjectList) t).getSize() - 1;
        }
        while (-2 < size) {
            if (size < 0) {
                styleOuterNode2 = this;
            } else {
                MutableObjectList mutableObjectList3 = (MutableObjectList) ref$ObjectRef.element;
                if (mutableObjectList3 == null) {
                    size--;
                } else {
                    styleOuterNode2 = (StyleOuterNode) mutableObjectList3.get(size);
                }
            }
            ResolvedStyle resolvedStyle = styleOuterNode2.cachedInheritedStyle;
            if (resolvedStyle == null) {
                resolvedStyle = new ResolvedStyle();
            }
            if (cachedInheritedStyle$foundation != null) {
                cachedInheritedStyle$foundation.copyInheritedStylesInto$foundation(resolvedStyle);
            }
            resolvedStyle.applyInheritableStyles$foundation(styleOuterNode2._resolved);
            styleOuterNode2.saveInheritedStyles$foundation(resolvedStyle);
            cachedInheritedStyle$foundation = resolvedStyle;
            size--;
        }
        if (!z) {
            return cachedInheritedStyle$foundation;
        }
        ResolvedStyle resolvedStyle2 = new ResolvedStyle();
        if (cachedInheritedStyle$foundation != null) {
            cachedInheritedStyle$foundation.copyInheritedStylesInto$foundation(resolvedStyle2);
        }
        MutableObjectList mutableObjectList4 = (MutableObjectList) ref$ObjectRef.element;
        int size2 = mutableObjectList4 != null ? mutableObjectList4.getSize() : 0;
        Density densityRequireDensity = DelegatableNodeKt.requireDensity(this);
        for (int i5 = size2 - 1; -2 < i5; i5--) {
            if (i5 < 0) {
                styleOuterNode = this;
            } else {
                MutableObjectList mutableObjectList5 = (MutableObjectList) ref$ObjectRef.element;
                if (mutableObjectList5 != null) {
                    styleOuterNode = (StyleOuterNode) mutableObjectList5.get(i5);
                }
            }
            StyleAnimations styleAnimations4 = styleOuterNode.animations;
            if (styleAnimations4 != null) {
                styleAnimations4.applyAnimationsTo(resolvedStyle2, densityRequireDensity, styleOuterNode, i);
            }
        }
        return resolvedStyle2;
    }

    public final void resolveStyleAndInvalidate(boolean z) {
        if (this.isAttached) {
            ResolvedStyle resolvedStyle = z ? null : this._resolved;
            ResolvedStyle bufferNonNull = z ? this._resolved : getBufferNonNull();
            Density densityRequireDensity = DelegatableNodeKt.requireDensity(this);
            bufferNonNull.getClass();
            ResolvedStyleKt.EmptyResolvedStyle.copyInto$foundation(bufferNonNull);
            StyleAnimations styleAnimations = this.animations;
            if (styleAnimations != null) {
                styleAnimations.preResolve();
            }
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            StyleOuterNode$$ExternalSyntheticLambda3 styleOuterNode$$ExternalSyntheticLambda3 = new StyleOuterNode$$ExternalSyntheticLambda3();
            styleOuterNode$$ExternalSyntheticLambda3.f$0 = bufferNonNull;
            styleOuterNode$$ExternalSyntheticLambda3.f$1 = this;
            styleOuterNode$$ExternalSyntheticLambda3.f$2 = densityRequireDensity;
            styleOuterNode$$ExternalSyntheticLambda3.f$3 = resolvedStyle;
            styleOuterNode$$ExternalSyntheticLambda3.f$4 = ref$IntRef;
            styleOuterNode$$ExternalSyntheticLambda3.f$5 = z;
            VarHandle.storeStoreFence();
            ObserverModifierNodeKt.observeReads(this, styleOuterNode$$ExternalSyntheticLambda3);
            int iDiff$foundation = (resolvedStyle != null ? resolvedStyle.diff$foundation(bufferNonNull, -1) : bufferNonNull.flags) | ref$IntRef.element;
            if (!Intrinsics.areEqual(this._state.getInteractionSource$foundation(), this.currentInteractionSource)) {
                Job job = this.sourceJob;
                if (job != null) {
                    Job.Key key = Job.Key;
                    job.cancel(null);
                }
                InteractionSource interactionSource$foundation = this._state.getInteractionSource$foundation();
                this.currentInteractionSource = interactionSource$foundation;
                if (interactionSource$foundation != null) {
                    this.sourceJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new StyleOuterNode$updateInteractionSources$1(this, interactionSource$foundation, null), 3);
                }
            }
            if (z) {
                return;
            }
            if ((iDiff$foundation & 1) != 0) {
                LayoutModifierNodeKt.invalidateMeasurement(getInnerNode$foundation());
            }
            if ((iDiff$foundation & 8) != 0) {
                LayoutModifierNodeKt.invalidateMeasurement(this);
            }
            if ((iDiff$foundation & 2) != 0) {
                LayoutModifierNodeKt.invalidateLayer(getInnerNode$foundation());
            }
            if ((iDiff$foundation & 4) != 0) {
                LayoutModifierNodeKt.updateLayerBlock(this, getLayerBlockNonNull$foundation());
            }
            if ((iDiff$foundation & 32) != 0) {
                this.inheritedStyleDirty = true;
                DelegatableNodeKt.invalidateMeasurementForSubtree(this);
            }
            if ((iDiff$foundation & 64) != 0) {
                this.inheritedStyleDirty = true;
                DelegatableNodeKt.invalidateDrawForSubtree(this);
            }
        }
    }

    public final void saveInheritedStyles$foundation(ResolvedStyle resolvedStyle) {
        this.inheritedStyleDirty = false;
        this.cachedInheritedStyle = resolvedStyle;
    }

    public final void setAncestorNodes$foundation(MutableObjectList mutableObjectList) {
        this.ancestorNodes = mutableObjectList;
    }

    public final void setAnimations$foundation(StyleAnimations styleAnimations) {
        this.animations = styleAnimations;
    }

    public final void setInnerNode$foundation(StyleInnerNode styleInnerNode) {
        this.innerNodeField = styleInnerNode;
    }

    public final void setInnerNodeField$foundation(StyleInnerNode styleInnerNode) {
        this.innerNodeField = styleInnerNode;
    }

    public final void setLayerBlock$foundation(Function1 function1) {
        this.layerBlock = function1;
    }

    public final void setSourceJob(Job job) {
        this.sourceJob = job;
    }

    public final void setState$foundation(StyleState styleState) {
        if (Intrinsics.areEqual(this._state, styleState)) {
            return;
        }
        this._state = styleState;
        resolveStyleAndInvalidate(false);
        LayoutModifierNodeKt.invalidateLayer(getInnerNode$foundation());
    }

    public final void setStyle$foundation(Style style) {
        this.style = style;
        resolveStyleAndInvalidate(false);
    }

    public final void drawDropShadow(ContentDrawScope contentDrawScope, ResolvedStyle resolvedStyle) {
        Object dropShadow$foundation = resolvedStyle.getDropShadow$foundation();
        if (dropShadow$foundation == null) {
            return;
        }
        Shape shape$foundation = resolvedStyle.getShape$foundation();
        reconcileDropShadowCache(dropShadow$foundation, shape$foundation);
        if (dropShadow$foundation instanceof Object[]) {
            Object[] objArr = (Object[]) dropShadow$foundation;
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                Object obj = objArr[i];
                if (obj instanceof Shadow) {
                    drawDropShadow(contentDrawScope, i, shape$foundation, (Shadow) obj);
                }
            }
            return;
        }
        if (dropShadow$foundation instanceof Shadow) {
            drawDropShadow(contentDrawScope, 0, shape$foundation, (Shadow) dropShadow$foundation);
        }
    }

    public final void drawInnerShadow(ContentDrawScope contentDrawScope, ResolvedStyle resolvedStyle) {
        Object innerShadow$foundation = resolvedStyle.getInnerShadow$foundation();
        if (innerShadow$foundation == null) {
            return;
        }
        Shape shape$foundation = resolvedStyle.getShape$foundation();
        reconcileInnerShadowCache(innerShadow$foundation, shape$foundation);
        if (innerShadow$foundation instanceof Object[]) {
            Object[] objArr = (Object[]) innerShadow$foundation;
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                Object obj = objArr[i];
                if (obj instanceof Shadow) {
                    drawInnerShadow(contentDrawScope, i, shape$foundation, (Shadow) obj);
                }
            }
            return;
        }
        if (innerShadow$foundation instanceof Shadow) {
            drawInnerShadow(contentDrawScope, 0, shape$foundation, (Shadow) innerShadow$foundation);
        }
    }
}
