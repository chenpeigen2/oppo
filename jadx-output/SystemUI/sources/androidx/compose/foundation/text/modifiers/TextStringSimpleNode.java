package androidx.compose.foundation.text.modifiers;

import android.os.Trace;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.Modifier;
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
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Paragraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.TextUnit;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextStringSimpleNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode, SemanticsModifierNode {
    private ParagraphLayoutCache _layoutCache;
    private Map<AlignmentLine, Integer> baselineCache;
    private FontFamily.Resolver fontFamilyResolver;
    public int maxLines;
    public int minLines;
    public int overflow;
    private ColorProducer overrideColor;
    private TextStyle resolvedInheritedStyle;
    private Function1 semanticsTextLayoutResult;
    public boolean softWrap;
    private TextStyle style;
    private String text;
    private TextSubstitutionValue textSubstitution;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TextSubstitutionValue {
        public boolean isShowingSubstitution;
        private ParagraphLayoutCache layoutCache;
        private final String original;
        private String substitution;

        public TextSubstitutionValue(String str, String str2, boolean z, ParagraphLayoutCache paragraphLayoutCache) {
            this.original = str;
            this.substitution = str2;
            this.isShowingSubstitution = z;
            this.layoutCache = paragraphLayoutCache;
        }

        public final String component1() {
            return this.original;
        }

        public final String component2() {
            return this.substitution;
        }

        public final ParagraphLayoutCache component4() {
            return this.layoutCache;
        }

        public final TextSubstitutionValue copy(String str, String str2, boolean z, ParagraphLayoutCache paragraphLayoutCache) {
            return new TextSubstitutionValue(str, str2, z, paragraphLayoutCache);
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

        public final ParagraphLayoutCache getLayoutCache() {
            return this.layoutCache;
        }

        public final String getOriginal() {
            return this.original;
        }

        public final String getSubstitution() {
            return this.substitution;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.original.hashCode() * 31, 31, this.substitution), 31, this.isShowingSubstitution);
            ParagraphLayoutCache paragraphLayoutCache = this.layoutCache;
            return iM + (paragraphLayoutCache == null ? 0 : paragraphLayoutCache.hashCode());
        }

        public final void setLayoutCache(ParagraphLayoutCache paragraphLayoutCache) {
            this.layoutCache = paragraphLayoutCache;
        }

        public final void setShowingSubstitution(boolean z) {
            this.isShowingSubstitution = z;
        }

        public final void setSubstitution(String str) {
            this.substitution = str;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("TextSubstitution(layoutCache=");
            sb.append(this.layoutCache);
            sb.append(", isShowingSubstitution=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.isShowingSubstitution, ')');
        }
    }

    public static boolean $r8$lambda$G7A2WsqaqwhxGSoXSfcPvDQYCYo(TextStringSimpleNode textStringSimpleNode, boolean z) {
        TextSubstitutionValue textSubstitutionValue = textStringSimpleNode.textSubstitution;
        if (textSubstitutionValue == null) {
            return false;
        }
        textSubstitutionValue.setShowingSubstitution(z);
        SemanticsModifierNodeKt.invalidateSemantics(textStringSimpleNode);
        LayoutModifierNodeKt.invalidateMeasurement(textStringSimpleNode);
        DrawModifierNodeKt.invalidateDraw(textStringSimpleNode);
        return true;
    }

    public static void $r8$lambda$SweJzRl1FvPQH5pbTLYKEJsyvns(TextStringSimpleNode textStringSimpleNode) {
        textStringSimpleNode.textSubstitution = null;
        SemanticsModifierNodeKt.invalidateSemantics(textStringSimpleNode);
        LayoutModifierNodeKt.invalidateMeasurement(textStringSimpleNode);
        DrawModifierNodeKt.invalidateDraw(textStringSimpleNode);
    }

    /* renamed from: $r8$lambda$tBv9C3abrInt782H2-RghIuKRV8, reason: not valid java name */
    public static void m954$r8$lambda$tBv9C3abrInt782H2RghIuKRV8(TextStringSimpleNode textStringSimpleNode, AnnotatedString annotatedString) {
        textStringSimpleNode.setSubstitution(annotatedString.getText());
        SemanticsModifierNodeKt.invalidateSemantics(textStringSimpleNode);
        LayoutModifierNodeKt.invalidateMeasurement(textStringSimpleNode);
        DrawModifierNodeKt.invalidateDraw(textStringSimpleNode);
    }

    public static boolean $r8$lambda$tc6s5g_tcHUQ9VnmVaCUhlAqDdo(TextStringSimpleNode textStringSimpleNode, List list) {
        ParagraphLayoutCache layoutCache = textStringSimpleNode.getLayoutCache();
        TextStyle textStyle = textStringSimpleNode.style;
        ColorProducer colorProducer = textStringSimpleNode.overrideColor;
        TextLayoutResult textLayoutResultSlowCreateTextLayoutResultOrNull = layoutCache.slowCreateTextLayoutResultOrNull(textStyle.m4249mergedA7vx0o((16609105 & 1) != 0 ? Color.Companion.m3028getUnspecified0d7_KjU() : colorProducer != null ? colorProducer.mo1245invoke0d7_KjU() : Color.Companion.m3028getUnspecified0d7_KjU(), (16609105 & 2) != 0 ? TextUnit.Companion.m4589getUnspecifiedXSAIIZE() : 0L, (16609105 & 4) != 0 ? null : null, (16609105 & 8) != 0 ? null : null, null, (16609105 & 32) != 0 ? null : null, null, (16609105 & 128) != 0 ? TextUnit.Companion.m4589getUnspecifiedXSAIIZE() : 0L, null, null, null, Color.Companion.m3028getUnspecified0d7_KjU(), (16609105 & 4096) != 0 ? null : null, null, null, (32768 & 16609105) != 0 ? TextAlign.Companion.m4458getUnspecifiede0LSkKk() : 0, TextDirection.Companion.m4466getUnspecifieds_7Xco(), (16609105 & 131072) != 0 ? TextUnit.Companion.m4589getUnspecifiedXSAIIZE() : 0L, null, null, LineBreak.Companion.m4415getUnspecifiedrAG3T2k(), Hyphens.Companion.m4405getUnspecifiedvmbZdU8(), null, null));
        if (textLayoutResultSlowCreateTextLayoutResultOrNull != null) {
            list.add(textLayoutResultSlowCreateTextLayoutResultOrNull);
        } else {
            textLayoutResultSlowCreateTextLayoutResultOrNull = null;
        }
        return textLayoutResultSlowCreateTextLayoutResultOrNull != null;
    }

    public TextStringSimpleNode(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3, ColorProducer colorProducer) {
        this.text = str;
        this.style = textStyle;
        this.fontFamilyResolver = resolver;
        this.overflow = i;
        this.softWrap = z;
        this.maxLines = i2;
        this.minLines = i3;
        this.overrideColor = colorProducer;
    }

    private static /* synthetic */ void getBaselineCache$annotations() {
    }

    private final ParagraphLayoutCache getLayoutCache() {
        TextStyle textStyle = this.resolvedInheritedStyle;
        if (textStyle == null) {
            textStyle = this.style;
        }
        TextStyle textStyle2 = textStyle;
        if (this._layoutCache == null) {
            this._layoutCache = new ParagraphLayoutCache(this.text, textStyle2, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines);
        }
        ParagraphLayoutCache paragraphLayoutCache = this._layoutCache;
        paragraphLayoutCache.getClass();
        return paragraphLayoutCache;
    }

    private final ParagraphLayoutCache getLayoutCacheOrSubstitute() {
        ParagraphLayoutCache layoutCache;
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null) {
            if (!textSubstitutionValue.isShowingSubstitution) {
                textSubstitutionValue = null;
            }
            if (textSubstitutionValue != null && (layoutCache = textSubstitutionValue.getLayoutCache()) != null) {
                return layoutCache;
            }
        }
        return getLayoutCache();
    }

    private final boolean setSubstitution(String str) {
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue == null) {
            TextSubstitutionValue textSubstitutionValue2 = new TextSubstitutionValue(this.text, str, false, null);
            ParagraphLayoutCache paragraphLayoutCache = new ParagraphLayoutCache(str, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines);
            paragraphLayoutCache.setDensity$foundation(getLayoutCache().getDensity$foundation());
            textSubstitutionValue2.setLayoutCache(paragraphLayoutCache);
            this.textSubstitution = textSubstitutionValue2;
            return true;
        }
        if (!Intrinsics.areEqual(str, textSubstitutionValue.getSubstitution())) {
            textSubstitutionValue.setSubstitution(str);
            ParagraphLayoutCache layoutCache = textSubstitutionValue.getLayoutCache();
            if (layoutCache != null) {
                layoutCache.m942updateL6sJoHM(str, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines);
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
            TextStringSimpleNode$$ExternalSyntheticLambda0 textStringSimpleNode$$ExternalSyntheticLambda0 = new TextStringSimpleNode$$ExternalSyntheticLambda0(0);
            textStringSimpleNode$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.semanticsTextLayoutResult = textStringSimpleNode$$ExternalSyntheticLambda0;
            function12 = textStringSimpleNode$$ExternalSyntheticLambda0;
        }
        SemanticsPropertiesKt.setText(semanticsPropertyReceiver, new AnnotatedString(this.text));
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null) {
            SemanticsPropertiesKt.setShowingTextSubstitution(semanticsPropertyReceiver, textSubstitutionValue.isShowingSubstitution);
            SemanticsPropertiesKt.setTextSubstitution(semanticsPropertyReceiver, new AnnotatedString(textSubstitutionValue.getSubstitution()));
        }
        TextStringSimpleNode$$ExternalSyntheticLambda0 textStringSimpleNode$$ExternalSyntheticLambda02 = new TextStringSimpleNode$$ExternalSyntheticLambda0(1);
        textStringSimpleNode$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.setTextSubstitution(semanticsPropertyReceiver, null, textStringSimpleNode$$ExternalSyntheticLambda02);
        TextStringSimpleNode$$ExternalSyntheticLambda0 textStringSimpleNode$$ExternalSyntheticLambda03 = new TextStringSimpleNode$$ExternalSyntheticLambda0(2);
        textStringSimpleNode$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.showTextSubstitution(semanticsPropertyReceiver, null, textStringSimpleNode$$ExternalSyntheticLambda03);
        TextStringSimpleNode$$ExternalSyntheticLambda3 textStringSimpleNode$$ExternalSyntheticLambda3 = new TextStringSimpleNode$$ExternalSyntheticLambda3();
        textStringSimpleNode$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.clearTextSubstitution(semanticsPropertyReceiver, null, textStringSimpleNode$$ExternalSyntheticLambda3);
        SemanticsPropertiesKt.getTextLayoutResult(semanticsPropertyReceiver, null, function12);
    }

    public final void doInvalidations(boolean z, boolean z2, boolean z3) {
        if (z || z2 || z3) {
            this.resolvedInheritedStyle = null;
        }
        if (z2 || z3) {
            getLayoutCache().m942updateL6sJoHM(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines);
        }
        if (this.isAttached) {
            if (z2 || (z && this.semanticsTextLayoutResult != null)) {
                SemanticsModifierNodeKt.invalidateSemantics(this);
            }
            if (z2 || z3) {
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
        if (!this.isAttached) {
            return;
        }
        ParagraphLayoutCache layoutCacheOrSubstitute = getLayoutCacheOrSubstitute();
        Paragraph paragraph$foundation = layoutCacheOrSubstitute.getParagraph$foundation();
        if (paragraph$foundation == null) {
            InlineClassHelperKt.throwIllegalArgumentExceptionForNullCheck("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this._layoutCache + ", textSubstitution=" + this.textSubstitution + ')');
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return;
        }
        Canvas canvas = ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getCanvas();
        boolean didOverflow$foundation = layoutCacheOrSubstitute.getDidOverflow$foundation();
        if (didOverflow$foundation) {
            float fM938getLayoutSizeYbymL2g$foundation = (int) (layoutCacheOrSubstitute.m938getLayoutSizeYbymL2g$foundation() >> 32);
            float fM938getLayoutSizeYbymL2g$foundation2 = (int) (layoutCacheOrSubstitute.m938getLayoutSizeYbymL2g$foundation() & 4294967295L);
            canvas.save();
            canvas.mo2886clipRectN_I0leg(0.0f, 0.0f, fM938getLayoutSizeYbymL2g$foundation, fM938getLayoutSizeYbymL2g$foundation2, ClipOp.Companion.m2993getIntersectrtfAjoo());
        }
        try {
            int iM947getDrawoWBPZag = StylePhase.Companion.m947getDrawoWBPZag();
            TextStyle textStyle = this.resolvedInheritedStyle;
            TextStyle textStyleM956inheritedTextStyleBh5OqGs = TextStyleProviderNodeKt.m956inheritedTextStyleBh5OqGs(this, iM947getDrawoWBPZag, this.style);
            this.resolvedInheritedStyle = textStyleM956inheritedTextStyleBh5OqGs;
            if (textStyle != null) {
                textStyle.equals(textStyleM956inheritedTextStyleBh5OqGs);
            }
            TextStyle textStyle2 = this.resolvedInheritedStyle;
            if (textStyle2 == null) {
                textStyle2 = this.style;
            }
            TextDecoration textDecoration = textStyle2.getTextDecoration();
            if (textDecoration == null) {
                textDecoration = TextDecoration.Companion.getNone();
            }
            TextDecoration textDecoration2 = textDecoration;
            Shadow shadow = textStyle2.getShadow();
            if (shadow == null) {
                shadow = Shadow.Companion.getNone();
            }
            Shadow shadow2 = shadow;
            DrawStyle drawStyle = textStyle2.getDrawStyle();
            if (drawStyle == null) {
                drawStyle = Fill.INSTANCE;
            }
            DrawStyle drawStyle2 = drawStyle;
            Brush brush = textStyle2.getBrush();
            if (brush != null) {
                ((AndroidParagraph) paragraph$foundation).mo4119painthn5TExg(canvas, brush, textStyle2.getAlpha(), shadow2, textDecoration2, drawStyle2, DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU());
            } else {
                ColorProducer colorProducer = this.overrideColor;
                long jMo1245invoke0d7_KjU = colorProducer != null ? colorProducer.mo1245invoke0d7_KjU() : Color.Companion.m3028getUnspecified0d7_KjU();
                if (jMo1245invoke0d7_KjU == 16) {
                    jMo1245invoke0d7_KjU = textStyle2.m4235getColor0d7_KjU() != 16 ? textStyle2.m4235getColor0d7_KjU() : Color.Companion.m3018getBlack0d7_KjU();
                }
                ((AndroidParagraph) paragraph$foundation).mo4117paintLG529CI(canvas, jMo1245invoke0d7_KjU, shadow2, textDecoration2, drawStyle2, DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU());
            }
            if (didOverflow$foundation) {
                canvas.restore();
            }
        } finally {
        }
    }

    public final ParagraphLayoutCache getLayoutCacheForMeasure(IntrinsicMeasureScope intrinsicMeasureScope) {
        int iM948getLayoutoWBPZag = StylePhase.Companion.m948getLayoutoWBPZag();
        TextStyle textStyle = this.resolvedInheritedStyle;
        this.resolvedInheritedStyle = TextStyleProviderNodeKt.m956inheritedTextStyleBh5OqGs(this, iM948getLayoutoWBPZag, this.style);
        if (textStyle == null ? false : !textStyle.equals(r0)) {
            TextStyle textStyle2 = this.resolvedInheritedStyle;
            if (textStyle2 == null) {
                textStyle2 = this.style;
            }
            getLayoutCache().m942updateL6sJoHM(this.text, textStyle2, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines);
        }
        ParagraphLayoutCache layoutCacheOrSubstitute = getLayoutCacheOrSubstitute();
        layoutCacheOrSubstitute.setDensity$foundation(intrinsicMeasureScope);
        return layoutCacheOrSubstitute;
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

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return getLayoutCacheForMeasure(intrinsicMeasureScope).intrinsicHeight(i, intrinsicMeasureScope.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return getLayoutCacheForMeasure(intrinsicMeasureScope).maxIntrinsicWidth(intrinsicMeasureScope.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            ParagraphLayoutCache layoutCacheForMeasure = getLayoutCacheForMeasure(measureScope);
            boolean zM940layoutWithConstraintsK40F9xA = layoutCacheForMeasure.m940layoutWithConstraintsK40F9xA(j, measureScope.getLayoutDirection());
            layoutCacheForMeasure.getObserveFontChanges$foundation();
            Paragraph paragraph$foundation = layoutCacheForMeasure.getParagraph$foundation();
            paragraph$foundation.getClass();
            long jM938getLayoutSizeYbymL2g$foundation = layoutCacheForMeasure.m938getLayoutSizeYbymL2g$foundation();
            if (zM940layoutWithConstraintsK40F9xA) {
                LayoutModifierNodeKt.invalidateLayer(this);
                Map map = this.baselineCache;
                if (map == null) {
                    map = new HashMap(2);
                    this.baselineCache = map;
                }
                AndroidParagraph androidParagraph = (AndroidParagraph) paragraph$foundation;
                map.put(AlignmentLineKt.getFirstBaseline(), Integer.valueOf(Math.round(androidParagraph.getFirstBaseline())));
                map.put(AlignmentLineKt.getLastBaseline(), Integer.valueOf(Math.round(androidParagraph.getLastBaseline())));
            }
            int i = (int) (jM938getLayoutSizeYbymL2g$foundation >> 32);
            int i2 = (int) (jM938getLayoutSizeYbymL2g$foundation & 4294967295L);
            Constraints.Companion.getClass();
            Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.Companion.m4503fitPrioritizingWidthZbe2FdA(i, i, i2, i2));
            Map<AlignmentLine, Integer> map2 = this.baselineCache;
            map2.getClass();
            TextStringSimpleNode$$ExternalSyntheticLambda0 textStringSimpleNode$$ExternalSyntheticLambda0 = new TextStringSimpleNode$$ExternalSyntheticLambda0(3);
            textStringSimpleNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
            VarHandle.storeStoreFence();
            return measureScope.layout(i, i2, map2, textStringSimpleNode$$ExternalSyntheticLambda0);
        } finally {
            Trace.endSection();
        }
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return getLayoutCacheForMeasure(intrinsicMeasureScope).intrinsicHeight(i, intrinsicMeasureScope.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return getLayoutCacheForMeasure(intrinsicMeasureScope).minIntrinsicWidth(intrinsicMeasureScope.getLayoutDirection());
    }

    public final boolean updateDraw(ColorProducer colorProducer, TextStyle textStyle) {
        boolean zAreEqual = Intrinsics.areEqual(colorProducer, this.overrideColor);
        this.overrideColor = colorProducer;
        return (zAreEqual && textStyle.hasSameDrawAffectingAttributes(this.style)) ? false : true;
    }

    /* renamed from: updateLayoutRelatedArgs-HuAbxIM, reason: not valid java name */
    public final boolean m955updateLayoutRelatedArgsHuAbxIM(TextStyle textStyle, int i, int i2, boolean z, FontFamily.Resolver resolver, int i3) {
        boolean z2 = !this.style.hasSameLayoutAffectingAttributes(textStyle);
        this.style = textStyle;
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
        if (this.overflow == i3) {
            return z2;
        }
        this.overflow = i3;
        return true;
    }

    public final boolean updateText(String str) {
        if (Intrinsics.areEqual(this.text, str)) {
            return false;
        }
        this.text = str;
        this.textSubstitution = null;
        return true;
    }
}
