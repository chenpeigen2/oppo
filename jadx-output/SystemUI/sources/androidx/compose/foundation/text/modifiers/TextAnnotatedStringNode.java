package androidx.compose.foundation.text.modifiers;

import android.os.Trace;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextAnnotatedStringNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, SemanticsModifierNode {
    private MultiParagraphLayoutCache _layoutCache;
    private TextAutoSize autoSize;
    private Map<AlignmentLine, Integer> baselineCache;
    private FontFamily.Resolver fontFamilyResolver;
    public int maxLines;
    public int minLines;
    private Function1 onPlaceholderLayout;
    private Function1 onShowTranslation;
    private Function1 onTextLayout;
    public int overflow;
    private ColorProducer overrideColor;
    private List<AnnotatedString.Range> placeholders;
    private SelectionController selectionController;
    private Function1 semanticsTextLayoutResult;
    public boolean softWrap;
    private TextStyle style;
    private AnnotatedString text;
    private TextSubstitutionValue textSubstitution;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TextSubstitutionValue {
        public boolean isShowingSubstitution;
        private MultiParagraphLayoutCache layoutCache;
        private final AnnotatedString original;
        private AnnotatedString substitution;

        public TextSubstitutionValue(AnnotatedString annotatedString, AnnotatedString annotatedString2, boolean z, MultiParagraphLayoutCache multiParagraphLayoutCache) {
            this.original = annotatedString;
            this.substitution = annotatedString2;
            this.isShowingSubstitution = z;
            this.layoutCache = multiParagraphLayoutCache;
        }

        public final AnnotatedString component1() {
            return this.original;
        }

        public final AnnotatedString component2() {
            return this.substitution;
        }

        public final MultiParagraphLayoutCache component4() {
            return this.layoutCache;
        }

        public final TextSubstitutionValue copy(AnnotatedString annotatedString, AnnotatedString annotatedString2, boolean z, MultiParagraphLayoutCache multiParagraphLayoutCache) {
            return new TextSubstitutionValue(annotatedString, annotatedString2, z, multiParagraphLayoutCache);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TextSubstitutionValue)) {
                return false;
            }
            TextSubstitutionValue textSubstitutionValue = (TextSubstitutionValue) obj;
            return Intrinsics.areEqual(this.original, textSubstitutionValue.original) && Intrinsics.areEqual(this.substitution, textSubstitutionValue.substitution) && this.isShowingSubstitution == textSubstitutionValue.isShowingSubstitution && Intrinsics.areEqual(this.layoutCache, textSubstitutionValue.layoutCache);
        }

        public final MultiParagraphLayoutCache getLayoutCache() {
            return this.layoutCache;
        }

        public final AnnotatedString getOriginal() {
            return this.original;
        }

        public final AnnotatedString getSubstitution() {
            return this.substitution;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m((this.substitution.hashCode() + (this.original.hashCode() * 31)) * 31, 31, this.isShowingSubstitution);
            MultiParagraphLayoutCache multiParagraphLayoutCache = this.layoutCache;
            return iM + (multiParagraphLayoutCache == null ? 0 : multiParagraphLayoutCache.hashCode());
        }

        public final void setLayoutCache(MultiParagraphLayoutCache multiParagraphLayoutCache) {
            this.layoutCache = multiParagraphLayoutCache;
        }

        public final void setShowingSubstitution(boolean z) {
            this.isShowingSubstitution = z;
        }

        public final void setSubstitution(AnnotatedString annotatedString) {
            this.substitution = annotatedString;
        }

        public String toString() {
            return "TextSubstitutionValue(original=" + ((Object) this.original) + ", substitution=" + ((Object) this.substitution) + ", isShowingSubstitution=" + this.isShowingSubstitution + ", layoutCache=" + this.layoutCache + ')';
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008a  */
    /* renamed from: $r8$lambda$AKyr4lkmo0pNMgfFkzPCT-RRpUU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m949$r8$lambda$AKyr4lkmo0pNMgfFkzPCTRRpUU(androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r19, java.util.List r20) {
        /*
            r0 = r19
            androidx.compose.foundation.text.modifiers.MultiParagraphLayoutCache r1 = r0.getLayoutCache()
            androidx.compose.ui.text.TextLayoutResult r1 = r1.getLayoutOrNull()
            if (r1 == 0) goto L8a
            androidx.compose.ui.text.TextLayoutInput r2 = new androidx.compose.ui.text.TextLayoutInput
            androidx.compose.ui.text.TextLayoutInput r3 = r1.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r3 = r3.getText()
            androidx.compose.ui.text.TextStyle r4 = r0.style
            androidx.compose.ui.graphics.ColorProducer r0 = r0.overrideColor
            if (r0 == 0) goto L21
            long r5 = r0.mo1245invoke0d7_KjU()
            goto L27
        L21:
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r5 = r0.m3028getUnspecified0d7_KjU()
        L27:
            r16 = 0
            r18 = 16777214(0xfffffe, float:2.3509884E-38)
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            androidx.compose.ui.text.TextStyle r4 = androidx.compose.ui.text.TextStyle.m4230mergedA7vx0o$default(r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18)
            androidx.compose.ui.text.TextLayoutInput r0 = r1.getLayoutInput()
            java.util.List r5 = r0.getPlaceholders()
            androidx.compose.ui.text.TextLayoutInput r0 = r1.getLayoutInput()
            int r6 = r0.getMaxLines()
            androidx.compose.ui.text.TextLayoutInput r0 = r1.getLayoutInput()
            boolean r7 = r0.getSoftWrap()
            androidx.compose.ui.text.TextLayoutInput r0 = r1.getLayoutInput()
            int r8 = r0.m4202getOverflowgIe3tQ8()
            androidx.compose.ui.text.TextLayoutInput r0 = r1.getLayoutInput()
            androidx.compose.ui.unit.Density r9 = r0.getDensity()
            androidx.compose.ui.text.TextLayoutInput r0 = r1.getLayoutInput()
            androidx.compose.ui.unit.LayoutDirection r10 = r0.getLayoutDirection()
            androidx.compose.ui.text.TextLayoutInput r0 = r1.getLayoutInput()
            androidx.compose.ui.text.font.FontFamily$Resolver r12 = r0.getFontFamilyResolver()
            androidx.compose.ui.text.TextLayoutInput r0 = r1.getLayoutInput()
            long r13 = r0.m4201getConstraintsmsEJaDk()
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            long r3 = r1.size
            androidx.compose.ui.text.TextLayoutResult r0 = r1.m4203copyO0kMr_c(r2, r3)
            if (r0 == 0) goto L8a
            r1 = r20
            r1.add(r0)
            goto L8b
        L8a:
            r0 = 0
        L8b:
            if (r0 == 0) goto L8f
            r0 = 1
            return r0
        L8f:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode.m949$r8$lambda$AKyr4lkmo0pNMgfFkzPCTRRpUU(androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode, java.util.List):boolean");
    }

    public static void $r8$lambda$VGIP0oVdMAld68uJpReGf7ov9pQ(TextAnnotatedStringNode textAnnotatedStringNode) {
        textAnnotatedStringNode.textSubstitution = null;
        SemanticsModifierNodeKt.invalidateSemantics(textAnnotatedStringNode);
        LayoutModifierNodeKt.invalidateMeasurement(textAnnotatedStringNode);
        DrawModifierNodeKt.invalidateDraw(textAnnotatedStringNode);
    }

    /* renamed from: $r8$lambda$Zp2T-OZLjgB9d19ba1ILJX5feJY, reason: not valid java name */
    public static void m950$r8$lambda$Zp2TOZLjgB9d19ba1ILJX5feJY(TextAnnotatedStringNode textAnnotatedStringNode, AnnotatedString annotatedString) {
        textAnnotatedStringNode.setSubstitution(annotatedString);
        SemanticsModifierNodeKt.invalidateSemantics(textAnnotatedStringNode);
        LayoutModifierNodeKt.invalidateMeasurement(textAnnotatedStringNode);
        DrawModifierNodeKt.invalidateDraw(textAnnotatedStringNode);
    }

    /* renamed from: $r8$lambda$aH-4IhNuaVEHCFReR8kFa9lDtMc, reason: not valid java name */
    public static boolean m951$r8$lambda$aH4IhNuaVEHCFReR8kFa9lDtMc(TextAnnotatedStringNode textAnnotatedStringNode, boolean z) {
        TextSubstitutionValue textSubstitutionValue = textAnnotatedStringNode.textSubstitution;
        if (textSubstitutionValue == null) {
            return false;
        }
        Function1 function1 = textAnnotatedStringNode.onShowTranslation;
        if (function1 != null) {
            function1.invoke(textSubstitutionValue);
        }
        TextSubstitutionValue textSubstitutionValue2 = textAnnotatedStringNode.textSubstitution;
        if (textSubstitutionValue2 != null) {
            textSubstitutionValue2.setShowingSubstitution(z);
        }
        SemanticsModifierNodeKt.invalidateSemantics(textAnnotatedStringNode);
        LayoutModifierNodeKt.invalidateMeasurement(textAnnotatedStringNode);
        DrawModifierNodeKt.invalidateDraw(textAnnotatedStringNode);
        return true;
    }

    public TextAnnotatedStringNode(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function12, SelectionController selectionController, ColorProducer colorProducer, TextAutoSize textAutoSize, Function1 function13) {
        this.text = annotatedString;
        this.style = textStyle;
        this.fontFamilyResolver = resolver;
        this.onTextLayout = function1;
        this.overflow = i;
        this.softWrap = z;
        this.maxLines = i2;
        this.minLines = i3;
        this.placeholders = list;
        this.onPlaceholderLayout = function12;
        this.selectionController = selectionController;
        this.overrideColor = colorProducer;
        this.autoSize = textAutoSize;
        this.onShowTranslation = function13;
    }

    private static /* synthetic */ void getBaselineCache$annotations() {
    }

    private final MultiParagraphLayoutCache getLayoutCache() {
        if (this._layoutCache == null) {
            this._layoutCache = new MultiParagraphLayoutCache(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, this.autoSize);
        }
        MultiParagraphLayoutCache multiParagraphLayoutCache = this._layoutCache;
        multiParagraphLayoutCache.getClass();
        return multiParagraphLayoutCache;
    }

    private final boolean setSubstitution(AnnotatedString annotatedString) {
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue == null) {
            TextSubstitutionValue textSubstitutionValue2 = new TextSubstitutionValue(this.text, annotatedString, false, null);
            MultiParagraphLayoutCache multiParagraphLayoutCache = new MultiParagraphLayoutCache(annotatedString, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, CollectionsKt__CollectionsKt.emptyList(), this.autoSize);
            multiParagraphLayoutCache.setDensity$foundation(getLayoutCache().getDensity$foundation());
            textSubstitutionValue2.setLayoutCache(multiParagraphLayoutCache);
            this.textSubstitution = textSubstitutionValue2;
            return true;
        }
        if (!Intrinsics.areEqual(annotatedString, textSubstitutionValue.getSubstitution())) {
            textSubstitutionValue.setSubstitution(annotatedString);
            MultiParagraphLayoutCache layoutCache = textSubstitutionValue.getLayoutCache();
            if (layoutCache != null) {
                layoutCache.m933updateJ2qo7bo(annotatedString, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, CollectionsKt__CollectionsKt.emptyList(), this.autoSize);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Function1 function1 = this.semanticsTextLayoutResult;
        Function1 function12 = function1;
        if (function1 == null) {
            TextAnnotatedStringNode$$ExternalSyntheticLambda1 textAnnotatedStringNode$$ExternalSyntheticLambda1 = new TextAnnotatedStringNode$$ExternalSyntheticLambda1(0);
            textAnnotatedStringNode$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.semanticsTextLayoutResult = textAnnotatedStringNode$$ExternalSyntheticLambda1;
            function12 = textAnnotatedStringNode$$ExternalSyntheticLambda1;
        }
        SemanticsPropertiesKt.setText(semanticsPropertyReceiver, this.text);
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null) {
            SemanticsPropertiesKt.setTextSubstitution(semanticsPropertyReceiver, textSubstitutionValue.getSubstitution());
            SemanticsPropertiesKt.setShowingTextSubstitution(semanticsPropertyReceiver, textSubstitutionValue.isShowingSubstitution);
        }
        TextAnnotatedStringNode$$ExternalSyntheticLambda1 textAnnotatedStringNode$$ExternalSyntheticLambda12 = new TextAnnotatedStringNode$$ExternalSyntheticLambda1(1);
        textAnnotatedStringNode$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.setTextSubstitution(semanticsPropertyReceiver, null, textAnnotatedStringNode$$ExternalSyntheticLambda12);
        TextAnnotatedStringNode$$ExternalSyntheticLambda1 textAnnotatedStringNode$$ExternalSyntheticLambda13 = new TextAnnotatedStringNode$$ExternalSyntheticLambda1(2);
        textAnnotatedStringNode$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.showTextSubstitution(semanticsPropertyReceiver, null, textAnnotatedStringNode$$ExternalSyntheticLambda13);
        TextAnnotatedStringNode$$ExternalSyntheticLambda4 textAnnotatedStringNode$$ExternalSyntheticLambda4 = new TextAnnotatedStringNode$$ExternalSyntheticLambda4();
        textAnnotatedStringNode$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.clearTextSubstitution(semanticsPropertyReceiver, null, textAnnotatedStringNode$$ExternalSyntheticLambda4);
        SemanticsPropertiesKt.getTextLayoutResult(semanticsPropertyReceiver, null, function12);
    }

    public final void doInvalidations(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z2 || z3 || z4) {
            getLayoutCache().m933updateJ2qo7bo(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, this.autoSize);
        }
        if (this.isAttached) {
            if (z2 || (z && this.semanticsTextLayoutResult != null)) {
                SemanticsModifierNodeKt.invalidateSemantics(this);
            }
            if (z2 || z3 || z4) {
                LayoutModifierNodeKt.invalidateMeasurement(this);
                DrawModifierNodeKt.invalidateDraw(this);
            }
            if (z) {
                DrawModifierNodeKt.invalidateDraw(this);
            }
        }
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        List<AnnotatedString.Range> list;
        if (this.isAttached) {
            SelectionController selectionController = this.selectionController;
            if (selectionController != null) {
                selectionController.draw(contentDrawScope);
            }
            Canvas canvas = ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getCanvas();
            TextLayoutResult textLayoutResult = getLayoutCache(contentDrawScope).getTextLayoutResult();
            MultiParagraph multiParagraph = textLayoutResult.getMultiParagraph();
            boolean z = textLayoutResult.getHasVisualOverflow() && this.overflow != TextOverflow.Companion.m4488getVisiblegIe3tQ8();
            if (z) {
                Rect rectM2861Recttz77jQw = RectKt.m2861Recttz77jQw(Offset.Companion.m2843getZeroF1C5BW0(), (Float.floatToRawIntBits((int) (textLayoutResult.m4205getSizeYbymL2g() >> 32)) << 32) | (Float.floatToRawIntBits((int) (textLayoutResult.m4205getSizeYbymL2g() & 4294967295L)) & 4294967295L));
                canvas.save();
                canvas.mo2887clipRectmtrdDE(rectM2861Recttz77jQw, ClipOp.Companion.m2993getIntersectrtfAjoo());
            }
            try {
                TextDecoration textDecoration = this.style.getTextDecoration();
                if (textDecoration == null) {
                    textDecoration = TextDecoration.Companion.getNone();
                }
                TextDecoration textDecoration2 = textDecoration;
                Shadow shadow = this.style.getShadow();
                if (shadow == null) {
                    shadow = Shadow.Companion.getNone();
                }
                Shadow shadow2 = shadow;
                DrawStyle drawStyle = this.style.getDrawStyle();
                if (drawStyle == null) {
                    drawStyle = Fill.INSTANCE;
                }
                DrawStyle drawStyle2 = drawStyle;
                Brush brush = this.style.getBrush();
                if (brush != null) {
                    multiParagraph.m4142painthn5TExg(canvas, brush, this.style.getAlpha(), shadow2, textDecoration2, drawStyle2, DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU());
                } else {
                    ColorProducer colorProducer = this.overrideColor;
                    long jMo1245invoke0d7_KjU = colorProducer != null ? colorProducer.mo1245invoke0d7_KjU() : Color.Companion.m3028getUnspecified0d7_KjU();
                    if (jMo1245invoke0d7_KjU == 16) {
                        jMo1245invoke0d7_KjU = this.style.m4235getColor0d7_KjU() != 16 ? this.style.m4235getColor0d7_KjU() : Color.Companion.m3018getBlack0d7_KjU();
                    }
                    MultiParagraph.m4135paintLG529CI$default(multiParagraph, canvas, jMo1245invoke0d7_KjU, shadow2, textDecoration2, drawStyle2, 0, 32);
                }
                if (z) {
                    canvas.restore();
                }
                TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
                if (((textSubstitutionValue == null || !textSubstitutionValue.isShowingSubstitution) ? TextAnnotatedStringNodeKt.hasLinks(this.text) : false) || !((list = this.placeholders) == null || list.isEmpty())) {
                    ((LayoutNodeDrawScope) contentDrawScope).drawContent();
                }
            } catch (Throwable th) {
                if (z) {
                    canvas.restore();
                }
                throw th;
            }
        }
    }

    public final void drawNonExtension(ContentDrawScope contentDrawScope) {
        draw(contentDrawScope);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldMergeDescendantSemantics() {
        return super.getShouldMergeDescendantSemantics();
    }

    public final TextSubstitutionValue getTextSubstitution$foundation() {
        return this.textSubstitution;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return getLayoutCache(intrinsicMeasureScope).intrinsicHeight(i, intrinsicMeasureScope.getLayoutDirection());
    }

    public final int maxIntrinsicHeightNonExtension(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return getLayoutCache(intrinsicMeasureScope).maxIntrinsicWidth(intrinsicMeasureScope.getLayoutDirection());
    }

    public final int maxIntrinsicWidthNonExtension(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            MultiParagraphLayoutCache layoutCache = getLayoutCache(measureScope);
            boolean zM931layoutWithConstraintsK40F9xA = layoutCache.m931layoutWithConstraintsK40F9xA(j, measureScope.getLayoutDirection());
            TextLayoutResult textLayoutResult = layoutCache.getTextLayoutResult();
            textLayoutResult.getMultiParagraph().getIntrinsics().getHasStaleResolvedFonts();
            if (zM931layoutWithConstraintsK40F9xA) {
                LayoutModifierNodeKt.invalidateLayer(this);
                Function1 function1 = this.onTextLayout;
                if (function1 != null) {
                    function1.invoke(textLayoutResult);
                }
                SelectionController selectionController = this.selectionController;
                if (selectionController != null) {
                    selectionController.updateTextLayout(textLayoutResult);
                }
                Map<AlignmentLine, Integer> linkedHashMap = this.baselineCache;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>(2);
                }
                linkedHashMap.put(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(Math.round(textLayoutResult.getFirstBaseline())));
                linkedHashMap.put(AlignmentLineKt.getLastBaseline(), Integer.valueOf(Math.round(textLayoutResult.getLastBaseline())));
                this.baselineCache = linkedHashMap;
            }
            Function1 function12 = this.onPlaceholderLayout;
            if (function12 != null) {
                function12.invoke(textLayoutResult.getPlaceholderRects());
            }
            Constraints.Companion companion = Constraints.Companion;
            int iM4205getSizeYbymL2g = (int) (textLayoutResult.m4205getSizeYbymL2g() >> 32);
            int iM4205getSizeYbymL2g2 = (int) (textLayoutResult.m4205getSizeYbymL2g() >> 32);
            int iM4205getSizeYbymL2g3 = (int) (textLayoutResult.m4205getSizeYbymL2g() & 4294967295L);
            int iM4205getSizeYbymL2g4 = (int) (textLayoutResult.m4205getSizeYbymL2g() & 4294967295L);
            companion.getClass();
            Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.Companion.m4503fitPrioritizingWidthZbe2FdA(iM4205getSizeYbymL2g, iM4205getSizeYbymL2g2, iM4205getSizeYbymL2g3, iM4205getSizeYbymL2g4));
            int iM4205getSizeYbymL2g5 = (int) (textLayoutResult.m4205getSizeYbymL2g() >> 32);
            int iM4205getSizeYbymL2g6 = (int) (textLayoutResult.m4205getSizeYbymL2g() & 4294967295L);
            Map<AlignmentLine, Integer> map = this.baselineCache;
            map.getClass();
            TextAnnotatedStringNode$$ExternalSyntheticLambda1 textAnnotatedStringNode$$ExternalSyntheticLambda1 = new TextAnnotatedStringNode$$ExternalSyntheticLambda1(3);
            textAnnotatedStringNode$$ExternalSyntheticLambda1.f$0 = placeableMo3825measureBRTryo0;
            VarHandle.storeStoreFence();
            return measureScope.layout(iM4205getSizeYbymL2g5, iM4205getSizeYbymL2g6, map, textAnnotatedStringNode$$ExternalSyntheticLambda1);
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: measureNonExtension-3p2s80s, reason: not valid java name */
    public final MeasureResult m952measureNonExtension3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        return mo50measure3p2s80s(measureScope, measurable, j);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return getLayoutCache(intrinsicMeasureScope).intrinsicHeight(i, intrinsicMeasureScope.getLayoutDirection());
    }

    public final int minIntrinsicHeightNonExtension(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return getLayoutCache(intrinsicMeasureScope).minIntrinsicWidth(intrinsicMeasureScope.getLayoutDirection());
    }

    public final int minIntrinsicWidthNonExtension(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    public final void setTextSubstitution$foundation(TextSubstitutionValue textSubstitutionValue) {
        this.textSubstitution = textSubstitutionValue;
    }

    public final boolean updateCallbacks(Function1 function1, Function1 function12, SelectionController selectionController, Function1 function13) {
        boolean z;
        if (this.onTextLayout != function1) {
            this.onTextLayout = function1;
            z = true;
        } else {
            z = false;
        }
        if (this.onPlaceholderLayout != function12) {
            this.onPlaceholderLayout = function12;
            z = true;
        }
        if (!Intrinsics.areEqual(this.selectionController, selectionController)) {
            this.selectionController = selectionController;
            z = true;
        }
        if (this.onShowTranslation == function13) {
            return z;
        }
        this.onShowTranslation = function13;
        return true;
    }

    public final boolean updateDraw(ColorProducer colorProducer, TextStyle textStyle) {
        boolean zAreEqual = Intrinsics.areEqual(colorProducer, this.overrideColor);
        this.overrideColor = colorProducer;
        return (zAreEqual && textStyle.hasSameDrawAffectingAttributes(this.style)) ? false : true;
    }

    /* renamed from: updateLayoutRelatedArgs-y0k-MQk, reason: not valid java name */
    public final boolean m953updateLayoutRelatedArgsy0kMQk(TextStyle textStyle, List<AnnotatedString.Range> list, int i, int i2, boolean z, FontFamily.Resolver resolver, int i3, TextAutoSize textAutoSize) {
        boolean z2 = !this.style.hasSameLayoutAffectingAttributes(textStyle);
        this.style = textStyle;
        if (!Intrinsics.areEqual(this.placeholders, list)) {
            this.placeholders = list;
            z2 = true;
        }
        if (this.minLines != i) {
            this.minLines = i;
            z2 = true;
        }
        if (this.maxLines != i2) {
            this.maxLines = i2;
            z2 = true;
        }
        if (this.softWrap != z) {
            this.softWrap = z;
            z2 = true;
        }
        if (!Intrinsics.areEqual(this.fontFamilyResolver, resolver)) {
            this.fontFamilyResolver = resolver;
            z2 = true;
        }
        if (this.overflow != i3) {
            this.overflow = i3;
            z2 = true;
        }
        if (Intrinsics.areEqual(this.autoSize, textAutoSize)) {
            return z2;
        }
        this.autoSize = textAutoSize;
        return true;
    }

    public final boolean updateText$foundation(AnnotatedString annotatedString) {
        boolean zAreEqual = Intrinsics.areEqual(this.text.getText(), annotatedString.getText());
        boolean z = (zAreEqual && this.text.hasEqualAnnotations(annotatedString)) ? false : true;
        if (z) {
            this.text = annotatedString;
        }
        if (!zAreEqual) {
            this.textSubstitution = null;
        }
        return z;
    }

    public final MultiParagraphLayoutCache getLayoutCache(Density density) {
        MultiParagraphLayoutCache layoutCache;
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null && textSubstitutionValue.isShowingSubstitution && (layoutCache = textSubstitutionValue.getLayoutCache()) != null) {
            layoutCache.setDensity$foundation(density);
            return layoutCache;
        }
        MultiParagraphLayoutCache layoutCache2 = getLayoutCache();
        layoutCache2.setDensity$foundation(density);
        return layoutCache2;
    }
}
