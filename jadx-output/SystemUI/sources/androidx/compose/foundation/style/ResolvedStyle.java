package androidx.compose.foundation.style;

import androidx.collection.MutableIntList;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.shadow.Shadow;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.InspectableValue;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.text.ParagraphStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.TextUnit;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.util.ArrayList;
import java.util.List;
import kotlin.ULong;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ResolvedStyle implements StyleScope, InspectableValue {
    public float alpha;
    public boolean animating;
    private Brush backgroundBrush;
    public long backgroundColor;
    public float baselineShift;
    private Brush borderBrush;
    public long borderColor;
    public float borderWidth;
    public float cameraDistance;
    public boolean clip;
    public int compositeHash;
    private Brush contentBrush;
    public long contentColor;
    public float contentPaddingBottom;
    public float contentPaddingEnd;
    public float contentPaddingStart;
    public float contentPaddingTop;
    public int currentIndex;
    private Object dropShadow;
    public float externalPaddingBottom;
    public float externalPaddingEnd;
    public float externalPaddingStart;
    public float externalPaddingTop;
    public int flags;
    private FontFamily fontFamily;
    public long fontSize;
    private Brush foregroundBrush;
    public long foregroundColor;
    private MutableIntList indexStack;
    private Object innerShadow;
    public long letterSpacing;
    public int lineBreak;
    public long lineHeight;
    private StyleOuterNode node;
    public float rotationX;
    public float rotationY;
    public float rotationZ;
    public float scaleX;
    public float scaleY;
    private Shape shape;
    public int textEnums;
    private TextIndent textIndent;
    public long transformOrigin;
    public float translationX;
    public float translationY;
    public float zIndex;
    public float _density = 1.0f;
    public float width = Float.NaN;
    public float height = Float.NaN;
    public float widthFraction = Float.NaN;
    public float heightFraction = Float.NaN;
    public float left = Float.NaN;
    public float top = Float.NaN;
    public float right = Float.NaN;
    public float bottom = Float.NaN;
    public float minHeight = Float.NaN;
    public float maxHeight = Float.NaN;
    public float minWidth = Float.NaN;
    public float maxWidth = Float.NaN;

    public ResolvedStyle() {
        Color.Companion companion = Color.Companion;
        this.borderColor = companion.m3018getBlack0d7_KjU();
        this.backgroundColor = companion.m3027getTransparent0d7_KjU();
        this.foregroundColor = companion.m3028getUnspecified0d7_KjU();
        this.shape = RectangleShapeKt.getRectangleShape();
        this.alpha = 1.0f;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.transformOrigin = TransformOrigin.Companion.m3184getCenterSzJe1aQ();
        this.cameraDistance = 1.0f;
        this.contentColor = companion.m3028getUnspecified0d7_KjU();
        TextUnit.Companion companion2 = TextUnit.Companion;
        this.fontSize = companion2.m4589getUnspecifiedXSAIIZE();
        this.lineHeight = companion2.m4589getUnspecifiedXSAIIZE();
        this.letterSpacing = companion2.m4589getUnspecifiedXSAIIZE();
        this.baselineShift = BaselineShift.Companion.m4397getUnspecifiedy9eOQZs();
        this.lineBreak = LineBreak.Companion.m4415getUnspecifiedrAG3T2k();
    }

    private final int getCurrentCompositeHash() {
        return this.currentIndex ^ this.compositeHash;
    }

    public static final void valueElements$lambda$0$add(List list, String str, Object obj) {
        list.add(new ValueElement(str, obj));
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void animate(AnimationSpec animationSpec, AnimationSpec animationSpec2, Style style) {
        this.flags |= 16;
        int i = this.currentIndex;
        int i2 = 1318433304 ^ i;
        int i3 = this.compositeHash;
        int i4 = ResolvedStyleKt.$r8$clinit;
        this.compositeHash = Integer.rotateLeft(i3, 3) ^ i2;
        MutableIntList mutableIntList = this.indexStack;
        if (mutableIntList == null) {
            mutableIntList = new MutableIntList();
            this.indexStack = mutableIntList;
        }
        mutableIntList.add(i);
        this.currentIndex = 0;
        if (this.animating) {
            StyleScopeKt.apply(this, style);
        } else {
            StyleOuterNode styleOuterNode = this.node;
            styleOuterNode.getClass();
            StyleAnimations animations$foundation = styleOuterNode.getAnimations$foundation();
            if (animations$foundation == null) {
                animations$foundation = new StyleAnimations(styleOuterNode);
                styleOuterNode.setAnimations$foundation(animations$foundation);
            }
            animations$foundation.record(this.compositeHash ^ this.currentIndex, style, animationSpec, animationSpec2);
        }
        this.currentIndex = mutableIntList.removeAt(mutableIntList._size - 1) + 1;
        this.compositeHash = Integer.rotateRight(this.compositeHash ^ i2, 3);
    }

    public final void applyInheritableStyles$foundation(ResolvedStyle resolvedStyle) {
        int i = resolvedStyle.flags & 96;
        if (i == 0) {
            return;
        }
        this.flags = i | this.flags;
        long j = resolvedStyle.contentColor;
        long j2 = this.contentColor;
        if (j == 16) {
            j = j2;
        }
        this.contentColor = j;
        Brush brush = resolvedStyle.contentBrush;
        if (brush == null) {
            brush = this.contentBrush;
        }
        this.contentBrush = brush;
        FontFamily fontFamily = resolvedStyle.fontFamily;
        if (fontFamily == null) {
            fontFamily = this.fontFamily;
        }
        this.fontFamily = fontFamily;
        TextIndent textIndent = resolvedStyle.textIndent;
        if (textIndent == null) {
            textIndent = this.textIndent;
        }
        this.textIndent = textIndent;
        long j3 = resolvedStyle.fontSize;
        long j4 = this.fontSize;
        TextUnit.Companion companion = TextUnit.Companion;
        if ((j3 & 1095216660480L) == 0) {
            j3 = j4;
        }
        this.fontSize = j3;
        long j5 = resolvedStyle.lineHeight;
        long j6 = this.lineHeight;
        if ((j5 & 1095216660480L) == 0) {
            j5 = j6;
        }
        this.lineHeight = j5;
        long j7 = resolvedStyle.letterSpacing;
        long j8 = this.letterSpacing;
        if ((1095216660480L & j7) == 0) {
            j7 = j8;
        }
        this.letterSpacing = j7;
        float f = resolvedStyle.baselineShift;
        float f2 = this.baselineShift;
        if (Float.compare(f, BaselineShift.Companion.m4397getUnspecifiedy9eOQZs()) != 0) {
            f = f2;
        }
        this.baselineShift = f;
        int i2 = resolvedStyle.lineBreak;
        int i3 = this.lineBreak;
        if (i2 == LineBreak.Companion.m4415getUnspecifiedrAG3T2k()) {
            i2 = i3;
        }
        this.lineBreak = i2;
        int i4 = this.textEnums;
        int i5 = resolvedStyle.textEnums;
        int i6 = i5 & 3;
        int i7 = i4 & (-4);
        if (i6 != 0) {
            i4 = i6;
        }
        int i8 = i4 | i7;
        int i9 = i5 & 28;
        int i10 = i8 & (-29);
        if (i9 != 0) {
            i8 = i9;
        }
        int i11 = i8 | i10;
        int i12 = i5 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        int i13 = i11 & (-113);
        if (i12 != 0) {
            i11 = i12;
        }
        int i14 = i11 | i13;
        int i15 = i5 & 768;
        int i16 = i14 & (-769);
        if (i15 != 0) {
            i14 = i15;
        }
        int i17 = i14 | i16;
        int i18 = i5 & 15360;
        int i19 = i17 & (-15361);
        if (i18 != 0) {
            i17 = i18;
        }
        int i20 = i17 | i19;
        int i21 = i5 & 134086656;
        int i22 = (-134086657) & i20;
        if (i21 != 0) {
            i20 = i21;
        }
        this.textEnums = i22 | i20;
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void background(Brush brush) {
        this.flags |= 2;
        this.backgroundBrush = brush;
        this.backgroundColor = Color.Companion.m3028getUnspecified0d7_KjU();
    }

    /* renamed from: background-8_81llA, reason: not valid java name */
    public final void m640background8_81llA(long j) {
        this.flags |= 2;
        this.backgroundColor = j;
        this.backgroundBrush = null;
    }

    @Override // androidx.compose.foundation.style.StyleScope
    /* renamed from: border-D5KLDUw, reason: not valid java name */
    public void mo641borderD5KLDUw(float f, Brush brush) {
        m643borderWidth0680j_4(f);
        borderBrush(brush);
    }

    /* renamed from: border-cXLIe8U, reason: not valid java name */
    public final void m642bordercXLIe8U(float f, long j) {
        m643borderWidth0680j_4(f);
        this.flags |= 2;
        this.borderColor = j;
        this.borderBrush = null;
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void borderBrush(Brush brush) {
        this.flags |= 2;
        this.borderBrush = brush;
        this.borderColor = Color.Companion.m3028getUnspecified0d7_KjU();
    }

    /* renamed from: borderWidth-0680j_4, reason: not valid java name */
    public final void m643borderWidth0680j_4(float f) {
        this.flags |= 3;
        Dp.Companion companion = Dp.Companion;
        this.borderWidth = Dp.m4515equalsimpl0(f, companion.m4522getUnspecifiedD9Ej5fM()) ? 0.0f : Dp.m4515equalsimpl0(f, companion.m4520getHairlineD9Ej5fM()) ? 1.0f : (float) Math.ceil(f * this._density);
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void contentBrush(Brush brush) {
        this.flags |= 64;
        this.contentBrush = brush;
        this.contentColor = Color.Companion.m3028getUnspecified0d7_KjU();
    }

    /* renamed from: contentColor-8_81llA, reason: not valid java name */
    public final void m644contentColor8_81llA(long j) {
        this.flags |= 64;
        this.contentColor = j;
        this.contentBrush = null;
    }

    public final ResolvedStyle copy$foundation() {
        ResolvedStyle resolvedStyle = new ResolvedStyle();
        copyInto$foundation(resolvedStyle);
        return resolvedStyle;
    }

    public final ResolvedStyle copyInheritedStyles$foundation() {
        ResolvedStyle resolvedStyle = new ResolvedStyle();
        copyInheritedStylesInto$foundation(resolvedStyle);
        return resolvedStyle;
    }

    public final void copyInheritedStylesInto$foundation(ResolvedStyle resolvedStyle) {
        resolvedStyle.contentColor = this.contentColor;
        resolvedStyle.contentBrush = this.contentBrush;
        resolvedStyle.fontFamily = this.fontFamily;
        resolvedStyle.textIndent = this.textIndent;
        resolvedStyle.fontSize = this.fontSize;
        resolvedStyle.lineHeight = this.lineHeight;
        resolvedStyle.letterSpacing = this.letterSpacing;
        resolvedStyle.baselineShift = this.baselineShift;
        resolvedStyle.lineBreak = this.lineBreak;
        resolvedStyle.textEnums = this.textEnums;
    }

    public final void copyInto$foundation(ResolvedStyle resolvedStyle) {
        resolvedStyle.flags = this.flags;
        resolvedStyle.left = this.left;
        resolvedStyle.top = this.top;
        resolvedStyle.right = this.right;
        resolvedStyle.bottom = this.bottom;
        resolvedStyle.minHeight = this.minHeight;
        resolvedStyle.maxHeight = this.maxHeight;
        resolvedStyle.minWidth = this.minWidth;
        resolvedStyle.maxWidth = this.maxWidth;
        resolvedStyle.contentPaddingStart = this.contentPaddingStart;
        resolvedStyle.contentPaddingEnd = this.contentPaddingEnd;
        resolvedStyle.contentPaddingTop = this.contentPaddingTop;
        resolvedStyle.contentPaddingBottom = this.contentPaddingBottom;
        resolvedStyle.externalPaddingStart = this.externalPaddingStart;
        resolvedStyle.externalPaddingEnd = this.externalPaddingEnd;
        resolvedStyle.externalPaddingTop = this.externalPaddingTop;
        resolvedStyle.externalPaddingBottom = this.externalPaddingBottom;
        resolvedStyle.borderWidth = this.borderWidth;
        resolvedStyle.shape = this.shape;
        resolvedStyle.alpha = this.alpha;
        resolvedStyle.scaleX = this.scaleX;
        resolvedStyle.scaleY = this.scaleY;
        resolvedStyle.translationX = this.translationX;
        resolvedStyle.translationY = this.translationY;
        resolvedStyle.rotationX = this.rotationX;
        resolvedStyle.rotationY = this.rotationY;
        resolvedStyle.rotationZ = this.rotationZ;
        resolvedStyle.transformOrigin = this.transformOrigin;
        resolvedStyle.zIndex = this.zIndex;
        resolvedStyle.cameraDistance = this.cameraDistance;
        resolvedStyle.borderColor = this.borderColor;
        resolvedStyle.borderBrush = this.borderBrush;
        resolvedStyle.backgroundColor = this.backgroundColor;
        resolvedStyle.backgroundBrush = this.backgroundBrush;
        resolvedStyle.foregroundBrush = this.foregroundBrush;
        resolvedStyle.dropShadow = this.dropShadow;
        resolvedStyle.innerShadow = this.innerShadow;
        resolvedStyle.clip = this.clip;
        resolvedStyle.width = this.width;
        resolvedStyle.height = this.height;
        resolvedStyle.widthFraction = this.widthFraction;
        resolvedStyle.heightFraction = this.heightFraction;
        copyInheritedStylesInto$foundation(resolvedStyle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0217, code lost:
    
        if (r6.textEnums == r7.textEnums) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int diff$foundation(androidx.compose.foundation.style.ResolvedStyle r7, int r8) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.style.ResolvedStyle.diff$foundation(androidx.compose.foundation.style.ResolvedStyle, int):int");
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void dropShadow(Shadow shadow) {
        this.dropShadow = shadow;
        this.flags |= 2;
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void fontFamily(FontFamily fontFamily) {
        this.flags |= 32;
        this.fontFamily = fontFamily;
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void fontWeight(FontWeight fontWeight) {
        this.flags |= 32;
        this.textEnums = ((fontWeight.getWeight() << 17) & 134086656) | (this.textEnums & (-134086657));
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void foreground(Brush brush) {
        this.flags |= 2;
        this.foregroundBrush = brush;
        this.foregroundColor = Color.Companion.m3028getUnspecified0d7_KjU();
    }

    public final float getAlpha$foundation() {
        return this.alpha;
    }

    public final Brush getBackgroundBrush$foundation() {
        return this.backgroundBrush;
    }

    /* renamed from: getBackgroundColor-0d7_KjU$foundation, reason: not valid java name */
    public final long m645getBackgroundColor0d7_KjU$foundation() {
        return this.backgroundColor;
    }

    /* renamed from: getBaselineShift-y9eOQZs$foundation, reason: not valid java name */
    public final float m646getBaselineShifty9eOQZs$foundation() {
        return this.baselineShift;
    }

    public final Brush getBorderBrush$foundation() {
        return this.borderBrush;
    }

    /* renamed from: getBorderColor-0d7_KjU$foundation, reason: not valid java name */
    public final long m647getBorderColor0d7_KjU$foundation() {
        return this.borderColor;
    }

    public final float getBorderWidth$foundation() {
        return this.borderWidth;
    }

    public final float getBottom$foundation() {
        return this.bottom;
    }

    public final float getCameraDistance$foundation() {
        return this.cameraDistance;
    }

    public final boolean getClip$foundation() {
        return this.clip;
    }

    public final Brush getContentBrush$foundation() {
        return this.contentBrush;
    }

    /* renamed from: getContentColor-0d7_KjU$foundation, reason: not valid java name */
    public final long m648getContentColor0d7_KjU$foundation() {
        return this.contentColor;
    }

    public final float getContentPaddingBottom$foundation() {
        return this.contentPaddingBottom;
    }

    public final float getContentPaddingEnd$foundation() {
        return this.contentPaddingEnd;
    }

    public final float getContentPaddingStart$foundation() {
        return this.contentPaddingStart;
    }

    public final float getContentPaddingTop$foundation() {
        return this.contentPaddingTop;
    }

    @Override // androidx.compose.foundation.style.StyleScope, androidx.compose.runtime.CompositionLocalAccessorScope
    public <T> T getCurrentValue(CompositionLocal compositionLocal) {
        StyleOuterNode styleOuterNode = this.node;
        styleOuterNode.getClass();
        return (T) CompositionLocalConsumerModifierNodeKt.currentValueOf(styleOuterNode, compositionLocal);
    }

    @Override // androidx.compose.foundation.style.StyleScope, androidx.compose.ui.unit.Density
    public float getDensity() {
        return this._density;
    }

    public final Object getDropShadow$foundation() {
        return this.dropShadow;
    }

    public final float getExternalPaddingBottom$foundation() {
        return this.externalPaddingBottom;
    }

    public final float getExternalPaddingEnd$foundation() {
        return this.externalPaddingEnd;
    }

    public final float getExternalPaddingStart$foundation() {
        return this.externalPaddingStart;
    }

    public final float getExternalPaddingTop$foundation() {
        return this.externalPaddingTop;
    }

    public final FontFamily getFontFamily$foundation() {
        return this.fontFamily;
    }

    @Override // androidx.compose.foundation.style.StyleScope, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
        return 1.0f;
    }

    /* renamed from: getFontSize-XSAIIZE$foundation, reason: not valid java name */
    public final long m649getFontSizeXSAIIZE$foundation() {
        return this.fontSize;
    }

    /* renamed from: getFontStyle-_-LCdwA$foundation, reason: not valid java name */
    public final int m650getFontStyle_LCdwA$foundation() {
        return (this.textEnums & 1) == 1 ? FontStyle.Companion.m4278getItalic_LCdwA() : FontStyle.Companion.m4279getNormal_LCdwA();
    }

    /* renamed from: getFontSynthesis-GVVA2EU$foundation, reason: not valid java name */
    public final int m651getFontSynthesisGVVA2EU$foundation() {
        FontSynthesis.Companion companion = FontSynthesis.Companion;
        int i = ((this.textEnums & 15360) >> 10) & 7;
        companion.getClass();
        if (i != 0 && i != 1 && i != 2 && i != 65535) {
            InlineClassHelperKt.throwIllegalArgumentException("The given value=" + i + " is not recognized by FontSynthesis.");
        }
        return i;
    }

    public final FontWeight getFontWeight$foundation() {
        return new FontWeight((this.textEnums & 134086656) >> 17);
    }

    public final Brush getForegroundBrush$foundation() {
        return this.foregroundBrush;
    }

    /* renamed from: getForegroundColor-0d7_KjU$foundation, reason: not valid java name */
    public final long m652getForegroundColor0d7_KjU$foundation() {
        return this.foregroundColor;
    }

    public final float getHeight$foundation() {
        return this.height;
    }

    public final float getHeightFraction$foundation() {
        return this.heightFraction;
    }

    /* renamed from: getHyphens-vmbZdU8$foundation, reason: not valid java name */
    public final int m653getHyphensvmbZdU8$foundation() {
        Hyphens.Companion companion = Hyphens.Companion;
        int i = (this.textEnums & 768) >> 8;
        companion.getClass();
        if (i >= 0 && i < 3) {
            return i;
        }
        InlineClassHelperKt.throwIllegalArgumentException("The given value=" + i + " is not recognized by Hyphens.");
        return i;
    }

    public final Object getInnerShadow$foundation() {
        return this.innerShadow;
    }

    @Override // androidx.compose.ui.platform.InspectableValue
    public Sequence getInspectableElements() {
        ArrayList arrayList = new ArrayList();
        ResolvedStyle resolvedStyle = ResolvedStyleKt.EmptyResolvedStyle;
        float f = resolvedStyle.contentPaddingStart;
        float f2 = this.contentPaddingStart;
        if (f != f2) {
            valueElements$lambda$0$add(arrayList, "contentPaddingStart", Float.valueOf(f2));
        }
        float f3 = resolvedStyle.contentPaddingEnd;
        float f4 = this.contentPaddingEnd;
        if (f3 != f4) {
            valueElements$lambda$0$add(arrayList, "contentPaddingEnd", Float.valueOf(f4));
        }
        float f5 = resolvedStyle.contentPaddingTop;
        float f6 = this.contentPaddingTop;
        if (f5 != f6) {
            valueElements$lambda$0$add(arrayList, "contentPaddingTop", Float.valueOf(f6));
        }
        float f7 = resolvedStyle.contentPaddingBottom;
        float f8 = this.contentPaddingBottom;
        if (f7 != f8) {
            valueElements$lambda$0$add(arrayList, "contentPaddingBottom", Float.valueOf(f8));
        }
        float f9 = resolvedStyle.externalPaddingStart;
        float f10 = this.externalPaddingStart;
        if (f9 != f10) {
            valueElements$lambda$0$add(arrayList, "externalPaddingStart", Float.valueOf(f10));
        }
        float f11 = resolvedStyle.externalPaddingEnd;
        float f12 = this.externalPaddingEnd;
        if (f11 != f12) {
            valueElements$lambda$0$add(arrayList, "externalPaddingEnd", Float.valueOf(f12));
        }
        float f13 = resolvedStyle.externalPaddingTop;
        float f14 = this.externalPaddingTop;
        if (f13 != f14) {
            valueElements$lambda$0$add(arrayList, "externalPaddingTop", Float.valueOf(f14));
        }
        float f15 = resolvedStyle.externalPaddingBottom;
        float f16 = this.externalPaddingBottom;
        if (f15 != f16) {
            valueElements$lambda$0$add(arrayList, "externalPaddingBottom", Float.valueOf(f16));
        }
        float f17 = resolvedStyle.borderWidth;
        float f18 = this.borderWidth;
        if (f17 != f18) {
            valueElements$lambda$0$add(arrayList, "borderWidth", Float.valueOf(f18));
        }
        float f19 = resolvedStyle.width;
        float f20 = this.width;
        if (f19 != f20) {
            valueElements$lambda$0$add(arrayList, "width", Float.valueOf(f20));
        }
        float f21 = resolvedStyle.height;
        float f22 = this.height;
        if (f21 != f22) {
            valueElements$lambda$0$add(arrayList, "height", Float.valueOf(f22));
        }
        if (Float.floatToRawIntBits(resolvedStyle.widthFraction) != Float.floatToRawIntBits(this.widthFraction)) {
            valueElements$lambda$0$add(arrayList, "widthFraction", Float.valueOf(this.widthFraction));
        }
        if (Float.floatToRawIntBits(resolvedStyle.heightFraction) != Float.floatToRawIntBits(this.heightFraction)) {
            valueElements$lambda$0$add(arrayList, "heightFraction", Float.valueOf(this.heightFraction));
        }
        float f23 = resolvedStyle.alpha;
        float f24 = this.alpha;
        if (f23 != f24) {
            valueElements$lambda$0$add(arrayList, "alpha", Float.valueOf(f24));
        }
        float f25 = resolvedStyle.scaleX;
        float f26 = this.scaleX;
        if (f25 != f26) {
            valueElements$lambda$0$add(arrayList, MultiAnimViewDelegate.PROPERTY_SCALE_X, Float.valueOf(f26));
        }
        float f27 = resolvedStyle.scaleY;
        float f28 = this.scaleY;
        if (f27 != f28) {
            valueElements$lambda$0$add(arrayList, MultiAnimViewDelegate.PROPERTY_SCALE_Y, Float.valueOf(f28));
        }
        float f29 = resolvedStyle.translationX;
        float f30 = this.translationX;
        if (f29 != f30) {
            valueElements$lambda$0$add(arrayList, MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, Float.valueOf(f30));
        }
        float f31 = resolvedStyle.translationY;
        float f32 = this.translationY;
        if (f31 != f32) {
            valueElements$lambda$0$add(arrayList, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, Float.valueOf(f32));
        }
        float f33 = resolvedStyle.rotationX;
        float f34 = this.rotationX;
        if (f33 != f34) {
            valueElements$lambda$0$add(arrayList, "rotationX", Float.valueOf(f34));
        }
        float f35 = resolvedStyle.rotationY;
        float f36 = this.rotationY;
        if (f35 != f36) {
            valueElements$lambda$0$add(arrayList, "rotationY", Float.valueOf(f36));
        }
        float f37 = resolvedStyle.rotationZ;
        float f38 = this.rotationZ;
        if (f37 != f38) {
            valueElements$lambda$0$add(arrayList, "rotationZ", Float.valueOf(f38));
        }
        if (!TransformOrigin.m3180equalsimpl0(resolvedStyle.transformOrigin, this.transformOrigin)) {
            valueElements$lambda$0$add(arrayList, "transformOrigin", TransformOrigin.m3179boximpl(this.transformOrigin));
        }
        float f39 = resolvedStyle.zIndex;
        float f40 = this.zIndex;
        if (f39 != f40) {
            valueElements$lambda$0$add(arrayList, "zIndex", Float.valueOf(f40));
        }
        float f41 = resolvedStyle.cameraDistance;
        float f42 = this.cameraDistance;
        if (f41 != f42) {
            valueElements$lambda$0$add(arrayList, "cameraDistance", Float.valueOf(f42));
        }
        if (!ULong.m10838equalsimpl0(resolvedStyle.borderColor, this.borderColor)) {
            valueElements$lambda$0$add(arrayList, "borderColor", Color.m2994boximpl(this.borderColor));
        }
        if (!Intrinsics.areEqual(resolvedStyle.borderBrush, this.borderBrush)) {
            valueElements$lambda$0$add(arrayList, "borderBrush", this.borderBrush);
        }
        if (!ULong.m10838equalsimpl0(resolvedStyle.backgroundColor, this.backgroundColor)) {
            valueElements$lambda$0$add(arrayList, "backgroundColor", Color.m2994boximpl(this.backgroundColor));
        }
        if (!Intrinsics.areEqual(resolvedStyle.backgroundBrush, this.backgroundBrush)) {
            valueElements$lambda$0$add(arrayList, "backgroundBrush", this.backgroundBrush);
        }
        if (!Intrinsics.areEqual(resolvedStyle.foregroundBrush, this.foregroundBrush)) {
            valueElements$lambda$0$add(arrayList, "foregroundBrush", this.foregroundBrush);
        }
        boolean z = resolvedStyle.clip;
        boolean z2 = this.clip;
        if (z != z2) {
            valueElements$lambda$0$add(arrayList, "clip", Boolean.valueOf(z2));
        }
        if (!Intrinsics.areEqual(resolvedStyle.shape, this.shape)) {
            valueElements$lambda$0$add(arrayList, "shape", this.shape);
        }
        if (resolvedStyle.contentColor != 16) {
            valueElements$lambda$0$add(arrayList, "contentColor", Color.m2994boximpl(this.contentColor));
        }
        if (!Intrinsics.areEqual(resolvedStyle.contentBrush, this.backgroundBrush)) {
            valueElements$lambda$0$add(arrayList, "contentBrush", this.contentBrush);
        }
        if (!Intrinsics.areEqual(resolvedStyle.fontFamily, this.fontFamily)) {
            valueElements$lambda$0$add(arrayList, "fontFamily", this.fontFamily);
        }
        if (!Intrinsics.areEqual(resolvedStyle.textIndent, this.textIndent)) {
            valueElements$lambda$0$add(arrayList, "textIndent", this.textIndent);
        }
        if (!TextUnit.m4583equalsimpl0(resolvedStyle.fontSize, this.fontSize)) {
            valueElements$lambda$0$add(arrayList, "fontSize", TextUnit.m4582boximpl(this.fontSize));
        }
        if (!TextUnit.m4583equalsimpl0(resolvedStyle.lineHeight, this.lineHeight)) {
            valueElements$lambda$0$add(arrayList, "lineHeight", TextUnit.m4582boximpl(this.lineHeight));
        }
        if (!TextUnit.m4583equalsimpl0(resolvedStyle.letterSpacing, this.letterSpacing)) {
            valueElements$lambda$0$add(arrayList, "letterSpacing", TextUnit.m4582boximpl(this.letterSpacing));
        }
        if (Float.compare(resolvedStyle.baselineShift, this.baselineShift) != 0) {
            valueElements$lambda$0$add(arrayList, "baselineShift", BaselineShift.m4389boximpl(this.baselineShift));
        }
        int i = resolvedStyle.lineBreak;
        int i2 = this.lineBreak;
        if (i != i2) {
            valueElements$lambda$0$add(arrayList, "lineBreak", LineBreak.m4406boximpl(i2));
        }
        if (resolvedStyle.m657getTextAligne0LSkKk$foundation() != m657getTextAligne0LSkKk$foundation()) {
            valueElements$lambda$0$add(arrayList, "textAlign", TextAlign.m4450boximpl(m657getTextAligne0LSkKk$foundation()));
        }
        if (resolvedStyle.m658getTextDirections_7Xco$foundation() != m658getTextDirections_7Xco$foundation()) {
            valueElements$lambda$0$add(arrayList, "textDirection", TextDirection.m4459boximpl(m658getTextDirections_7Xco$foundation()));
        }
        if (resolvedStyle.m653getHyphensvmbZdU8$foundation() != m653getHyphensvmbZdU8$foundation()) {
            valueElements$lambda$0$add(arrayList, "hyphens", Hyphens.m4401boximpl(m653getHyphensvmbZdU8$foundation()));
        }
        if (resolvedStyle.m650getFontStyle_LCdwA$foundation() != m650getFontStyle_LCdwA$foundation()) {
            valueElements$lambda$0$add(arrayList, "fontStyle", FontStyle.m4274boximpl(m650getFontStyle_LCdwA$foundation()));
        }
        if (!Intrinsics.areEqual(resolvedStyle.getFontWeight$foundation(), getFontWeight$foundation())) {
            valueElements$lambda$0$add(arrayList, "fontWeight", getFontWeight$foundation());
        }
        if (resolvedStyle.m651getFontSynthesisGVVA2EU$foundation() != m651getFontSynthesisGVVA2EU$foundation()) {
            valueElements$lambda$0$add(arrayList, "fontSynthesis", FontSynthesis.m4280boximpl(m651getFontSynthesisGVVA2EU$foundation()));
        }
        if (!Intrinsics.areEqual(resolvedStyle.getTextDecoration$foundation(), getTextDecoration$foundation())) {
            valueElements$lambda$0$add(arrayList, "textDecoration", getTextDecoration$foundation());
        }
        return CollectionsKt___CollectionsKt.asSequence(arrayList);
    }

    public final float getLeft$foundation() {
        return this.left;
    }

    /* renamed from: getLetterSpacing-XSAIIZE$foundation, reason: not valid java name */
    public final long m654getLetterSpacingXSAIIZE$foundation() {
        return this.letterSpacing;
    }

    /* renamed from: getLineBreak-rAG3T2k$foundation, reason: not valid java name */
    public final int m655getLineBreakrAG3T2k$foundation() {
        return this.lineBreak;
    }

    /* renamed from: getLineHeight-XSAIIZE$foundation, reason: not valid java name */
    public final long m656getLineHeightXSAIIZE$foundation() {
        return this.lineHeight;
    }

    public final float getMaxHeight$foundation() {
        return this.maxHeight;
    }

    public final float getMaxWidth$foundation() {
        return this.maxWidth;
    }

    public final float getMinHeight$foundation() {
        return this.minHeight;
    }

    public final float getMinWidth$foundation() {
        return this.minWidth;
    }

    @Override // androidx.compose.ui.platform.InspectableValue
    public /* bridge */ /* synthetic */ String getNameFallback() {
        return super.getNameFallback();
    }

    public final float getRight$foundation() {
        return this.right;
    }

    public final float getRotationX$foundation() {
        return this.rotationX;
    }

    public final float getRotationY$foundation() {
        return this.rotationY;
    }

    public final float getRotationZ$foundation() {
        return this.rotationZ;
    }

    public final float getScaleX$foundation() {
        return this.scaleX;
    }

    public final float getScaleY$foundation() {
        return this.scaleY;
    }

    public final Shape getShape$foundation() {
        return this.shape;
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public StyleState getState() {
        StyleOuterNode styleOuterNode = this.node;
        styleOuterNode.getClass();
        return styleOuterNode.getState$foundation();
    }

    /* renamed from: getTextAlign-e0LSkKk$foundation, reason: not valid java name */
    public final int m657getTextAligne0LSkKk$foundation() {
        TextAlign.Companion companion = TextAlign.Companion;
        int i = (this.textEnums & 28) >> 2;
        companion.getClass();
        if (i >= 0 && i < 7) {
            return i;
        }
        InlineClassHelperKt.throwIllegalArgumentException("The given value=" + i + " is not recognized by TextAlign.");
        return i;
    }

    public final TextDecoration getTextDecoration$foundation() {
        return TextDecoration.Companion.valueOf(((this.textEnums & 114688) >> 14) & 3);
    }

    /* renamed from: getTextDirection-s_7X-co$foundation, reason: not valid java name */
    public final int m658getTextDirections_7Xco$foundation() {
        TextDirection.Companion companion = TextDirection.Companion;
        int i = (this.textEnums & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) >> 4;
        companion.getClass();
        if (i >= 0 && i < 6) {
            return i;
        }
        InlineClassHelperKt.throwIllegalArgumentException("The given value=" + i + " is not recognized by TextDirection.");
        return i;
    }

    public final int getTextEnums$foundation() {
        return this.textEnums;
    }

    public final TextIndent getTextIndent$foundation() {
        return this.textIndent;
    }

    public final float getTop$foundation() {
        return this.top;
    }

    /* renamed from: getTransformOrigin-SzJe1aQ$foundation, reason: not valid java name */
    public final long m659getTransformOriginSzJe1aQ$foundation() {
        return this.transformOrigin;
    }

    public final float getTranslationX$foundation() {
        return this.translationX;
    }

    public final float getTranslationY$foundation() {
        return this.translationY;
    }

    @Override // androidx.compose.ui.platform.InspectableValue
    public /* bridge */ /* synthetic */ Object getValueOverride() {
        return super.getValueOverride();
    }

    public final float getWidth$foundation() {
        return this.width;
    }

    public final float getWidthFraction$foundation() {
        return this.widthFraction;
    }

    public final float getZIndex$foundation() {
        return this.zIndex;
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void innerShadow(Shadow shadow) {
        this.innerShadow = shadow;
        this.flags |= 2;
    }

    public final void resolve$foundation(Style style, StyleOuterNode styleOuterNode, Density density, boolean z) {
        startResolve$foundation(styleOuterNode, density, z);
        style.applyStyle(this);
        this.node = null;
        this.animating = false;
    }

    public final void resolveForTesting$foundation(Style style, Density density, boolean z, StyleState styleState) {
        this.currentIndex = 0;
        this.compositeHash = 0;
        this.node = new StyleOuterNode(styleState, style);
        this._density = density.getDensity();
        this.animating = z;
        style.applyStyle(this);
        this.node = null;
        this.animating = false;
    }

    public final void setAlpha$foundation(float f) {
        this.alpha = f;
    }

    public final void setBackgroundBrush$foundation(Brush brush) {
        this.backgroundBrush = brush;
    }

    /* renamed from: setBackgroundColor-8_81llA$foundation, reason: not valid java name */
    public final void m660setBackgroundColor8_81llA$foundation(long j) {
        this.backgroundColor = j;
    }

    /* renamed from: setBaselineShift-4Dl_Bck$foundation, reason: not valid java name */
    public final void m661setBaselineShift4Dl_Bck$foundation(float f) {
        this.baselineShift = f;
    }

    public final void setBorderBrush$foundation(Brush brush) {
        this.borderBrush = brush;
    }

    /* renamed from: setBorderColor-8_81llA$foundation, reason: not valid java name */
    public final void m662setBorderColor8_81llA$foundation(long j) {
        this.borderColor = j;
    }

    public final void setBorderWidth$foundation(float f) {
        this.borderWidth = f;
    }

    public final void setBottom$foundation(float f) {
        this.bottom = f;
    }

    public final void setCameraDistance$foundation(float f) {
        this.cameraDistance = f;
    }

    public final void setClip$foundation(boolean z) {
        this.clip = z;
    }

    public final void setContentBrush$foundation(Brush brush) {
        this.contentBrush = brush;
    }

    /* renamed from: setContentColor-8_81llA$foundation, reason: not valid java name */
    public final void m663setContentColor8_81llA$foundation(long j) {
        this.contentColor = j;
    }

    public final void setContentPaddingBottom$foundation(float f) {
        this.contentPaddingBottom = f;
    }

    public final void setContentPaddingEnd$foundation(float f) {
        this.contentPaddingEnd = f;
    }

    public final void setContentPaddingStart$foundation(float f) {
        this.contentPaddingStart = f;
    }

    public final void setContentPaddingTop$foundation(float f) {
        this.contentPaddingTop = f;
    }

    public final void setDropShadow$foundation(Object obj) {
        this.dropShadow = obj;
    }

    public final void setExternalPaddingBottom$foundation(float f) {
        this.externalPaddingBottom = f;
    }

    public final void setExternalPaddingEnd$foundation(float f) {
        this.externalPaddingEnd = f;
    }

    public final void setExternalPaddingStart$foundation(float f) {
        this.externalPaddingStart = f;
    }

    public final void setExternalPaddingTop$foundation(float f) {
        this.externalPaddingTop = f;
    }

    public final void setFontFamily$foundation(FontFamily fontFamily) {
        this.fontFamily = fontFamily;
    }

    /* renamed from: setFontSize--R2X_6o$foundation, reason: not valid java name */
    public final void m664setFontSizeR2X_6o$foundation(long j) {
        this.fontSize = j;
    }

    public final void setForegroundBrush$foundation(Brush brush) {
        this.foregroundBrush = brush;
    }

    /* renamed from: setForegroundColor-8_81llA$foundation, reason: not valid java name */
    public final void m665setForegroundColor8_81llA$foundation(long j) {
        this.foregroundColor = j;
    }

    public final void setHeight$foundation(float f) {
        this.height = f;
    }

    public final void setHeightFraction$foundation(float f) {
        this.heightFraction = f;
    }

    public final void setInnerShadow$foundation(Object obj) {
        this.innerShadow = obj;
    }

    public final void setLeft$foundation(float f) {
        this.left = f;
    }

    /* renamed from: setLetterSpacing--R2X_6o$foundation, reason: not valid java name */
    public final void m666setLetterSpacingR2X_6o$foundation(long j) {
        this.letterSpacing = j;
    }

    /* renamed from: setLineBreak-CZqVlQI$foundation, reason: not valid java name */
    public final void m667setLineBreakCZqVlQI$foundation(int i) {
        this.lineBreak = i;
    }

    /* renamed from: setLineHeight--R2X_6o$foundation, reason: not valid java name */
    public final void m668setLineHeightR2X_6o$foundation(long j) {
        this.lineHeight = j;
    }

    public final void setMaxHeight$foundation(float f) {
        this.maxHeight = f;
    }

    public final void setMaxWidth$foundation(float f) {
        this.maxWidth = f;
    }

    public final void setMinHeight$foundation(float f) {
        this.minHeight = f;
    }

    public final void setMinWidth$foundation(float f) {
        this.minWidth = f;
    }

    public final void setRight$foundation(float f) {
        this.right = f;
    }

    public final void setRotationX$foundation(float f) {
        this.rotationX = f;
    }

    public final void setRotationY$foundation(float f) {
        this.rotationY = f;
    }

    public final void setRotationZ$foundation(float f) {
        this.rotationZ = f;
    }

    public final void setScaleX$foundation(float f) {
        this.scaleX = f;
    }

    public final void setScaleY$foundation(float f) {
        this.scaleY = f;
    }

    public final void setShape$foundation(Shape shape) {
        this.shape = shape;
    }

    public final void setTextEnums$foundation(int i) {
        this.textEnums = i;
    }

    public final void setTextIndent$foundation(TextIndent textIndent) {
        this.textIndent = textIndent;
    }

    public final void setTop$foundation(float f) {
        this.top = f;
    }

    /* renamed from: setTransformOrigin-__ExYCQ$foundation, reason: not valid java name */
    public final void m669setTransformOrigin__ExYCQ$foundation(long j) {
        this.transformOrigin = j;
    }

    public final void setTranslationX$foundation(float f) {
        this.translationX = f;
    }

    public final void setTranslationY$foundation(float f) {
        this.translationY = f;
    }

    public final void setWidth$foundation(float f) {
        this.width = f;
    }

    public final void setWidthFraction$foundation(float f) {
        this.widthFraction = f;
    }

    public final void setZIndex$foundation(float f) {
        this.zIndex = f;
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void shape(Shape shape) {
        this.flags |= 6;
        this.shape = shape;
    }

    public final void startResolve$foundation(StyleOuterNode styleOuterNode, Density density, boolean z) {
        this.currentIndex = 0;
        this.compositeHash = 0;
        this.node = styleOuterNode;
        this._density = density.getDensity();
        this.animating = z;
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public <T> void state(StyleStateKey styleStateKey, Style style, Function2 function2) {
        int iHashCode = styleStateKey.hashCode();
        boolean zBooleanValue = ((Boolean) function2.invoke(styleStateKey, getState())).booleanValue();
        int i = this.currentIndex;
        if (!zBooleanValue) {
            this.currentIndex = i + 1;
            return;
        }
        int i2 = iHashCode ^ i;
        int i3 = this.compositeHash;
        int i4 = ResolvedStyleKt.$r8$clinit;
        this.compositeHash = Integer.rotateLeft(i3, 3) ^ i2;
        MutableIntList mutableIntList = this.indexStack;
        if (mutableIntList == null) {
            mutableIntList = new MutableIntList();
            this.indexStack = mutableIntList;
        }
        mutableIntList.add(i);
        this.currentIndex = 0;
        style.applyStyle(this);
        this.currentIndex = mutableIntList.removeAt(mutableIntList._size - 1) + 1;
        this.compositeHash = Integer.rotateRight(i2 ^ this.compositeHash, 3);
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void textDecoration(TextDecoration textDecoration) {
        this.flags |= 64;
        this.textEnums = ((textDecoration.getMask() | 4) << 14) | this.textEnums;
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void textIndent(TextIndent textIndent) {
        this.flags |= 32;
        this.textIndent = textIndent;
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void textStyle(TextStyle textStyle) {
        SpanStyle spanStyle = textStyle.toSpanStyle();
        if (spanStyle.m4189getColor0d7_KjU() != 16) {
            m644contentColor8_81llA(spanStyle.m4189getColor0d7_KjU());
        }
        long jM4190getFontSizeXSAIIZE = spanStyle.m4190getFontSizeXSAIIZE();
        TextUnit.Companion companion = TextUnit.Companion;
        if ((jM4190getFontSizeXSAIIZE & 1095216660480L) != 0) {
            long jM4190getFontSizeXSAIIZE2 = spanStyle.m4190getFontSizeXSAIIZE();
            this.flags |= 32;
            this.fontSize = jM4190getFontSizeXSAIIZE2;
        }
        if ((spanStyle.m4193getLetterSpacingXSAIIZE() & 1095216660480L) != 0) {
            long jM4193getLetterSpacingXSAIIZE = spanStyle.m4193getLetterSpacingXSAIIZE();
            this.flags |= 32;
            this.letterSpacing = jM4193getLetterSpacingXSAIIZE;
        }
        Brush brush = spanStyle.getBrush();
        if (brush != null) {
            contentBrush(brush);
        }
        FontStyle fontStyleM4191getFontStyle4Lr2A7w = spanStyle.m4191getFontStyle4Lr2A7w();
        if (fontStyleM4191getFontStyle4Lr2A7w != null) {
            int i = fontStyleM4191getFontStyle4Lr2A7w.value;
            this.flags |= 32;
            this.textEnums = ((i | 2) & 3) | (this.textEnums & (-4));
        }
        BaselineShift baselineShiftM4188getBaselineShift5SSeXJ0 = spanStyle.m4188getBaselineShift5SSeXJ0();
        if (baselineShiftM4188getBaselineShift5SSeXJ0 != null) {
            float f = baselineShiftM4188getBaselineShift5SSeXJ0.multiplier;
            if (!Float.isNaN(f)) {
                this.flags |= 32;
                this.baselineShift = f;
            }
        }
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight != null) {
            fontWeight(fontWeight);
        }
        TextDecoration textDecoration = spanStyle.getTextDecoration();
        if (textDecoration != null) {
            textDecoration(textDecoration);
        }
        FontSynthesis fontSynthesisM4192getFontSynthesisZQGJjVo = spanStyle.m4192getFontSynthesisZQGJjVo();
        if (fontSynthesisM4192getFontSynthesisZQGJjVo != null) {
            int i2 = fontSynthesisM4192getFontSynthesisZQGJjVo.value;
            this.flags |= 32;
            this.textEnums = (((i2 & 7) | 8) << 10) | this.textEnums;
        }
        ParagraphStyle paragraphStyle = textStyle.toParagraphStyle();
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent != null) {
            textIndent(textIndent);
        }
        if ((paragraphStyle.m4159getLineHeightXSAIIZE() & 1095216660480L) != 0) {
            long jM4159getLineHeightXSAIIZE = paragraphStyle.m4159getLineHeightXSAIIZE();
            this.flags |= 32;
            this.lineHeight = jM4159getLineHeightXSAIIZE;
        }
        if (paragraphStyle.m4158getLineBreakrAG3T2k() != LineBreak.Companion.m4415getUnspecifiedrAG3T2k()) {
            int iM4158getLineBreakrAG3T2k = paragraphStyle.m4158getLineBreakrAG3T2k();
            this.flags |= 32;
            this.lineBreak = iM4158getLineBreakrAG3T2k;
        }
        if (paragraphStyle.m4156getHyphensvmbZdU8() != 0) {
            int iM4156getHyphensvmbZdU8 = paragraphStyle.m4156getHyphensvmbZdU8();
            this.flags |= 32;
            this.textEnums = ((iM4156getHyphensvmbZdU8 << 8) & 768) | (this.textEnums & (-769));
        }
        if (paragraphStyle.m4163getTextDirections_7Xco() != 0) {
            int iM4163getTextDirections_7Xco = paragraphStyle.m4163getTextDirections_7Xco();
            this.flags |= 32;
            this.textEnums = ((iM4163getTextDirections_7Xco << 4) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (this.textEnums & (-113));
        }
        if (paragraphStyle.m4161getTextAligne0LSkKk() != 0) {
            int iM4161getTextAligne0LSkKk = paragraphStyle.m4161getTextAligne0LSkKk();
            this.flags |= 32;
            this.textEnums = ((iM4161getTextAligne0LSkKk << 2) & 28) | (this.textEnums & (-29));
        }
    }

    @Override // androidx.compose.foundation.style.StyleScope, androidx.compose.ui.unit.Density
    public /* bridge */ /* synthetic */ Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }

    public final TextStyle toTextStyle$foundation(TextStyle textStyle) {
        ResolvedStyle resolvedStyle = ResolvedStyleKt.EmptyResolvedStyle;
        long jM4235getColor0d7_KjU = this.contentColor;
        if (jM4235getColor0d7_KjU == 16) {
            jM4235getColor0d7_KjU = textStyle.m4235getColor0d7_KjU();
        }
        long j = jM4235getColor0d7_KjU;
        long j2 = this.fontSize;
        long jM4236getFontSizeXSAIIZE = textStyle.m4236getFontSizeXSAIIZE();
        if ((j2 & 1095216660480L) != 0) {
            jM4236getFontSizeXSAIIZE = j2;
        }
        FontWeight fontWeight$foundation = ((this.textEnums & 134086656) >> 17) != 0 ? getFontWeight$foundation() : textStyle.getFontWeight();
        FontStyle fontStyleM4237getFontStyle4Lr2A7w = m650getFontStyle_LCdwA$foundation() == resolvedStyle.m650getFontStyle_LCdwA$foundation() ? textStyle.m4237getFontStyle4Lr2A7w() : FontStyle.m4274boximpl(m650getFontStyle_LCdwA$foundation());
        FontSynthesis fontSynthesisM4238getFontSynthesisZQGJjVo = m651getFontSynthesisGVVA2EU$foundation() == resolvedStyle.m651getFontSynthesisGVVA2EU$foundation() ? textStyle.m4238getFontSynthesisZQGJjVo() : FontSynthesis.m4280boximpl(m651getFontSynthesisGVVA2EU$foundation());
        FontFamily fontFamily = this.fontFamily;
        if (fontFamily == null) {
            fontFamily = textStyle.getFontFamily();
        }
        FontFamily fontFamily2 = fontFamily;
        String fontFeatureSettings = textStyle.getFontFeatureSettings();
        long j3 = this.letterSpacing;
        long jM4241getLetterSpacingXSAIIZE = textStyle.m4241getLetterSpacingXSAIIZE();
        if ((j3 & 1095216660480L) == 0) {
            j3 = jM4241getLetterSpacingXSAIIZE;
        }
        BaselineShift baselineShiftM4389boximpl = !Float.isNaN(this.baselineShift) ? BaselineShift.m4389boximpl(this.baselineShift) : textStyle.m4234getBaselineShift5SSeXJ0();
        TextGeometricTransform textGeometricTransform = textStyle.getTextGeometricTransform();
        LocaleList localeList = textStyle.getLocaleList();
        long jM4233getBackground0d7_KjU = textStyle.m4233getBackground0d7_KjU();
        TextDecoration textDecoration$foundation = !Intrinsics.areEqual(getTextDecoration$foundation(), resolvedStyle.getTextDecoration$foundation()) ? getTextDecoration$foundation() : textStyle.getTextDecoration();
        androidx.compose.ui.graphics.Shadow shadow = textStyle.getShadow();
        DrawStyle drawStyle = textStyle.getDrawStyle();
        int iM4246getTextAligne0LSkKk = m657getTextAligne0LSkKk$foundation() == resolvedStyle.m657getTextAligne0LSkKk$foundation() ? textStyle.m4246getTextAligne0LSkKk() : m657getTextAligne0LSkKk$foundation();
        int iM4248getTextDirections_7Xco = m658getTextDirections_7Xco$foundation() == resolvedStyle.m658getTextDirections_7Xco$foundation() ? textStyle.m4248getTextDirections_7Xco() : m658getTextDirections_7Xco$foundation();
        FontWeight fontWeight = fontWeight$foundation;
        long j4 = this.lineHeight;
        long jM4244getLineHeightXSAIIZE = (j4 & 1095216660480L) == 0 ? textStyle.m4244getLineHeightXSAIIZE() : j4;
        TextIndent textIndent = this.textIndent;
        if (textIndent == null) {
            textIndent = textStyle.getTextIndent();
        }
        PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
        LineHeightStyle lineHeightStyle = textStyle.getLineHeightStyle();
        int i = this.lineBreak;
        int iM4243getLineBreakrAG3T2k = textStyle.m4243getLineBreakrAG3T2k();
        TextIndent textIndent2 = textIndent;
        if (i == LineBreak.Companion.m4415getUnspecifiedrAG3T2k()) {
            i = iM4243getLineBreakrAG3T2k;
        }
        FontStyle fontStyle = fontStyleM4237getFontStyle4Lr2A7w;
        TextStyle textStyle2 = new TextStyle(j, jM4236getFontSizeXSAIIZE, fontWeight, fontStyle, fontSynthesisM4238getFontSynthesisZQGJjVo, fontFamily2, fontFeatureSettings, j3, baselineShiftM4389boximpl, textGeometricTransform, localeList, jM4233getBackground0d7_KjU, textDecoration$foundation, shadow, drawStyle, iM4246getTextAligne0LSkKk, iM4248getTextDirections_7Xco, jM4244getLineHeightXSAIIZE, textIndent2, platformStyle, lineHeightStyle, i, m653getHyphensvmbZdU8$foundation() == resolvedStyle.m653getHyphensvmbZdU8$foundation() ? textStyle.m4240getHyphensvmbZdU8() : m653getHyphensvmbZdU8$foundation(), textStyle.getTextMotion());
        Brush brush = this.contentBrush;
        return brush != null ? textStyle2.m4231copyNs73l9s(brush, textStyle2.spanStyle.getAlpha(), textStyle2.spanStyle.m4190getFontSizeXSAIIZE(), textStyle2.spanStyle.getFontWeight(), textStyle2.spanStyle.m4191getFontStyle4Lr2A7w(), textStyle2.spanStyle.m4192getFontSynthesisZQGJjVo(), textStyle2.spanStyle.getFontFamily(), textStyle2.spanStyle.getFontFeatureSettings(), textStyle2.spanStyle.m4193getLetterSpacingXSAIIZE(), textStyle2.spanStyle.m4188getBaselineShift5SSeXJ0(), textStyle2.spanStyle.getTextGeometricTransform(), textStyle2.spanStyle.getLocaleList(), textStyle2.spanStyle.m4187getBackground0d7_KjU(), textStyle2.spanStyle.getTextDecoration(), textStyle2.spanStyle.getShadow(), textStyle2.spanStyle.getDrawStyle(), textStyle2.paragraphStyle.m4161getTextAligne0LSkKk(), textStyle2.paragraphStyle.m4163getTextDirections_7Xco(), textStyle2.paragraphStyle.m4159getLineHeightXSAIIZE(), textStyle2.paragraphStyle.getTextIndent(), textStyle2.platformStyle, textStyle2.paragraphStyle.getLineHeightStyle(), textStyle2.paragraphStyle.m4158getLineBreakrAG3T2k(), textStyle2.paragraphStyle.m4156getHyphensvmbZdU8(), textStyle2.paragraphStyle.getTextMotion()) : textStyle2;
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void dropShadow(Shadow... shadowArr) {
        this.dropShadow = shadowArr;
        this.flags |= 2;
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void innerShadow(Shadow... shadowArr) {
        this.innerShadow = shadowArr;
        this.flags |= 2;
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void animate(AnimationSpec animationSpec, Style style) {
        animate(animationSpec, animationSpec, style);
    }

    @Override // androidx.compose.foundation.style.StyleScope
    public void animate(Style style) {
        animate(ResolvedStyleKt.DefaultSpringSpec, ResolvedStyleKt.DefaultSpringSpec, style);
    }
}
