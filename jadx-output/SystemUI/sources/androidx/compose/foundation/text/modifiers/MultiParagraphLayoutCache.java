package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.AutoSizeStepBased;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.foundation.text.modifiers.MinLinesConstrainer;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MultiParagraphLayoutCache {
    private TextAutoSizeLayoutScopeImpl _textAutoSizeLayoutScope;
    private TextAutoSize autoSize;
    private Density density;
    private FontFamily.Resolver fontFamilyResolver;
    public long historyFlag;
    private LayoutDirection intrinsicsLayoutDirection;
    private TextLayoutResult layoutCache;
    private MinLinesConstrainer mMinLinesConstrainer;
    public int maxLines;
    public int minLines;
    public int overflow;
    private MultiParagraphIntrinsics paragraphIntrinsics;
    private List<AnnotatedString.Range> placeholders;
    public boolean softWrap;
    private TextStyle style;
    private AnnotatedString text;
    public long lastDensity = InlineDensity.Companion.m923getUnspecifiedL26CHvs();
    public int cachedIntrinsicHeightInputWidth = -1;
    public int cachedIntrinsicHeight = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TextAutoSizeLayoutScopeImpl implements TextAutoSizeLayoutScope {
        private TextLayoutResult lastLayoutResult;
        public /* synthetic */ MultiParagraphLayoutCache this$0;

        @Override // androidx.compose.foundation.text.modifiers.TextAutoSizeLayoutScope, androidx.compose.ui.unit.Density
        public float getDensity() {
            Density density$foundation = this.this$0.getDensity$foundation();
            density$foundation.getClass();
            return density$foundation.getDensity();
        }

        @Override // androidx.compose.foundation.text.modifiers.TextAutoSizeLayoutScope, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
        public float getFontScale() {
            Density density$foundation = this.this$0.getDensity$foundation();
            density$foundation.getClass();
            return density$foundation.getFontScale();
        }

        public final TextLayoutResult getLastLayoutResult() {
            return this.lastLayoutResult;
        }

        @Override // androidx.compose.foundation.text.modifiers.TextAutoSizeLayoutScope
        /* renamed from: performLayout-5ZSfY2I, reason: not valid java name */
        public TextLayoutResult mo935performLayout5ZSfY2I(long j, AnnotatedString annotatedString, long j2) {
            long jM934useMinLinesConstrainerOh53vG4;
            MultiParagraphLayoutCache multiParagraphLayoutCache = this.this$0;
            TextStyle textStyle = multiParagraphLayoutCache.style;
            long jM936access$timesNB67dxo = TextUnit.m4586isEmimpl(j2) ? MultiParagraphLayoutCacheKt.m936access$timesNB67dxo(multiParagraphLayoutCache.style.m4236getFontSizeXSAIIZE(), j2) : j2;
            if (!TextUnit.m4583equalsimpl0(jM936access$timesNB67dxo, multiParagraphLayoutCache.style.m4236getFontSizeXSAIIZE())) {
                TextStyle textStyle2 = multiParagraphLayoutCache.style;
                multiParagraphLayoutCache.setStyle(textStyle2.m4232copyp1EtxEg((16645977 & 1) != 0 ? textStyle2.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? textStyle2.spanStyle.m4190getFontSizeXSAIIZE() : jM936access$timesNB67dxo, (16645977 & 4) != 0 ? textStyle2.spanStyle.getFontWeight() : null, textStyle2.spanStyle.m4191getFontStyle4Lr2A7w(), textStyle2.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? textStyle2.spanStyle.getFontFamily() : null, textStyle2.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? textStyle2.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, textStyle2.spanStyle.m4188getBaselineShift5SSeXJ0(), textStyle2.spanStyle.getTextGeometricTransform(), textStyle2.spanStyle.getLocaleList(), textStyle2.spanStyle.m4187getBackground0d7_KjU(), textStyle2.spanStyle.getTextDecoration(), textStyle2.spanStyle.getShadow(), textStyle2.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? textStyle2.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? textStyle2.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? textStyle2.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, textStyle2.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? textStyle2.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? textStyle2.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? textStyle2.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? textStyle2.paragraphStyle.m4156getHyphensvmbZdU8() : 0, textStyle2.paragraphStyle.getTextMotion()));
            }
            if (multiParagraphLayoutCache.minLines > 1) {
                LayoutDirection layoutDirection = multiParagraphLayoutCache.intrinsicsLayoutDirection;
                layoutDirection.getClass();
                jM934useMinLinesConstrainerOh53vG4 = multiParagraphLayoutCache.m934useMinLinesConstrainerOh53vG4(j, layoutDirection);
            } else {
                jM934useMinLinesConstrainerOh53vG4 = j;
            }
            LayoutDirection layoutDirection2 = multiParagraphLayoutCache.intrinsicsLayoutDirection;
            layoutDirection2.getClass();
            MultiParagraph multiParagraphM930layoutTextK40F9xA = multiParagraphLayoutCache.m930layoutTextK40F9xA(jM934useMinLinesConstrainerOh53vG4, layoutDirection2);
            LayoutDirection layoutDirection3 = multiParagraphLayoutCache.intrinsicsLayoutDirection;
            layoutDirection3.getClass();
            TextLayoutResult textLayoutResultM932textLayoutResultVKLhPVY = multiParagraphLayoutCache.m932textLayoutResultVKLhPVY(layoutDirection3, jM934useMinLinesConstrainerOh53vG4, multiParagraphM930layoutTextK40F9xA);
            this.lastLayoutResult = textLayoutResultM932textLayoutResultVKLhPVY;
            multiParagraphLayoutCache.setStyle(textStyle);
            return textLayoutResultM932textLayoutResultVKLhPVY;
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toPx--R2X_6o */
        public final float mo238toPxR2X_6o(long j) {
            MultiParagraphLayoutCache multiParagraphLayoutCache = this.this$0;
            if (!TextUnit.m4586isEmimpl(j)) {
                return getDensity() * mo234toDpGaN1DYA(j);
            }
            if (TextUnit.m4586isEmimpl(multiParagraphLayoutCache.style.m4236getFontSizeXSAIIZE())) {
                Path$$ExternalSyntheticBUOutline0.m$1("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is Em\nDeclare the composable's style.fontSize with Sp units instead.");
                return 0.0f;
            }
            if (TextUnit.m4583equalsimpl0(multiParagraphLayoutCache.style.m4236getFontSizeXSAIIZE(), TextUnit.Companion.m4589getUnspecifiedXSAIIZE())) {
                Path$$ExternalSyntheticBUOutline0.m$1("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is not set. Please specify a font size.");
                return 0.0f;
            }
            return TextUnit.m4585getValueimpl(j) * mo238toPxR2X_6o(multiParagraphLayoutCache.style.m4236getFontSizeXSAIIZE());
        }

        @Override // androidx.compose.foundation.text.modifiers.TextAutoSizeLayoutScope, androidx.compose.ui.unit.Density
        public /* bridge */ /* synthetic */ Rect toRect(DpRect dpRect) {
            return super.toRect(dpRect);
        }
    }

    public MultiParagraphLayoutCache(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3, List list, TextAutoSize textAutoSize) {
        this.text = annotatedString;
        this.fontFamilyResolver = resolver;
        this.overflow = i;
        this.softWrap = z;
        this.maxLines = i2;
        this.minLines = i3;
        this.placeholders = list;
        this.autoSize = textAutoSize;
        this.style = textStyle;
    }

    private final TextAutoSizeLayoutScopeImpl getFontSizeSearchScope() {
        if (this._textAutoSizeLayoutScope == null) {
            TextAutoSizeLayoutScopeImpl textAutoSizeLayoutScopeImpl = new TextAutoSizeLayoutScopeImpl();
            textAutoSizeLayoutScopeImpl.this$0 = this;
            VarHandle.storeStoreFence();
            this._textAutoSizeLayoutScope = textAutoSizeLayoutScopeImpl;
        }
        TextAutoSizeLayoutScopeImpl textAutoSizeLayoutScopeImpl2 = this._textAutoSizeLayoutScope;
        textAutoSizeLayoutScopeImpl2.getClass();
        return textAutoSizeLayoutScopeImpl2;
    }

    public static /* synthetic */ void getHistoryFlag$foundation$annotations() {
    }

    private final MultiParagraphIntrinsics setLayoutDirection(LayoutDirection layoutDirection) {
        MultiParagraphIntrinsics multiParagraphIntrinsics = this.paragraphIntrinsics;
        if (multiParagraphIntrinsics == null || layoutDirection != this.intrinsicsLayoutDirection || multiParagraphIntrinsics.getHasStaleResolvedFonts()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            AnnotatedString annotatedString = this.text;
            TextStyle textStyleResolveDefaults = TextStyleKt.resolveDefaults(this.style, layoutDirection);
            Density density = this.density;
            density.getClass();
            FontFamily.Resolver resolver = this.fontFamilyResolver;
            List<AnnotatedString.Range> listEmptyList = this.placeholders;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            multiParagraphIntrinsics = new MultiParagraphIntrinsics(annotatedString, textStyleResolveDefaults, listEmptyList, density, resolver);
        }
        this.paragraphIntrinsics = multiParagraphIntrinsics;
        return multiParagraphIntrinsics;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStyle(TextStyle textStyle) {
        boolean zHasSameLayoutAffectingAttributes = textStyle.hasSameLayoutAffectingAttributes(this.style);
        this.style = textStyle;
        if (zHasSameLayoutAffectingAttributes) {
            return;
        }
        this.historyFlag = LayoutCacheOperation.Companion.m927getMarkDirtyStyleDEKiAbY() | (this.historyFlag << 2);
        this.paragraphIntrinsics = null;
        this.layoutCache = null;
        this.cachedIntrinsicHeight = -1;
        this.cachedIntrinsicHeightInputWidth = -1;
    }

    public final Density getDensity$foundation() {
        return this.density;
    }

    public final long getHistoryFlag$foundation() {
        return this.historyFlag;
    }

    public final TextLayoutResult getLayoutOrNull() {
        return this.layoutCache;
    }

    public final TextLayoutResult getTextLayoutResult() {
        TextLayoutResult textLayoutResult = this.layoutCache;
        if (textLayoutResult != null) {
            return textLayoutResult;
        }
        Gson$$ExternalSyntheticBUOutline0.m$1(this, "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: ");
        return null;
    }

    public final int intrinsicHeight(int i, LayoutDirection layoutDirection) {
        int i2 = this.cachedIntrinsicHeightInputWidth;
        int i3 = this.cachedIntrinsicHeight;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jConstraints = ConstraintsKt.Constraints(0, i, 0, Integer.MAX_VALUE);
        if (this.minLines > 1) {
            jConstraints = m934useMinLinesConstrainerOh53vG4(jConstraints, layoutDirection);
        }
        int iCeilToIntPx = TextDelegateKt.ceilToIntPx(m930layoutTextK40F9xA(jConstraints, layoutDirection).getHeight());
        int iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(jConstraints);
        if (iCeilToIntPx < iM4499getMinHeightimpl) {
            iCeilToIntPx = iM4499getMinHeightimpl;
        }
        this.cachedIntrinsicHeightInputWidth = i;
        this.cachedIntrinsicHeight = iCeilToIntPx;
        return iCeilToIntPx;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* renamed from: layoutText-K40F9xA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.ui.text.MultiParagraph m930layoutTextK40F9xA(long r7, androidx.compose.ui.unit.LayoutDirection r9) {
        /*
            r6 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r1 = r6.setLayoutDirection(r9)
            androidx.compose.ui.text.MultiParagraph r0 = new androidx.compose.ui.text.MultiParagraph
            boolean r9 = r6.softWrap
            int r2 = r6.overflow
            float r3 = r1.getMaxIntrinsicWidth()
            long r2 = androidx.compose.foundation.text.modifiers.LayoutUtilsKt.m928finalConstraintstfFHcEY(r3, r2, r7, r9)
            boolean r7 = r6.softWrap
            int r8 = r6.overflow
            int r9 = r6.maxLines
            r4 = 1
            if (r7 != 0) goto L32
            androidx.compose.ui.text.style.TextOverflow$Companion r7 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r5 = r7.m4485getEllipsisgIe3tQ8()
            if (r8 != r5) goto L24
            goto L36
        L24:
            int r5 = r7.m4487getStartEllipsisgIe3tQ8()
            if (r8 != r5) goto L2b
            goto L36
        L2b:
            int r7 = r7.m4486getMiddleEllipsisgIe3tQ8()
            if (r8 != r7) goto L32
            goto L36
        L32:
            if (r9 >= r4) goto L35
            goto L36
        L35:
            r4 = r9
        L36:
            int r5 = r6.overflow
            r0.<init>(r1, r2, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.MultiParagraphLayoutCache.m930layoutTextK40F9xA(long, androidx.compose.ui.unit.LayoutDirection):androidx.compose.ui.text.MultiParagraph");
    }

    /* renamed from: layoutWithConstraints-K40F9xA, reason: not valid java name */
    public final boolean m931layoutWithConstraintsK40F9xA(long j, LayoutDirection layoutDirection) {
        this.historyFlag = LayoutCacheOperation.Companion.m924getLayoutWithConstraintsDEKiAbY() | (this.historyFlag << 2);
        long jM934useMinLinesConstrainerOh53vG4 = this.minLines > 1 ? m934useMinLinesConstrainerOh53vG4(j, layoutDirection) : j;
        TextLayoutResult textLayoutResult = this.layoutCache;
        if (textLayoutResult != null && !textLayoutResult.getMultiParagraph().getIntrinsics().getHasStaleResolvedFonts() && layoutDirection == textLayoutResult.getLayoutInput().getLayoutDirection() && (Constraints.m4492equalsimpl0(jM934useMinLinesConstrainerOh53vG4, textLayoutResult.getLayoutInput().m4201getConstraintsmsEJaDk()) || (Constraints.m4498getMaxWidthimpl(jM934useMinLinesConstrainerOh53vG4) == Constraints.m4498getMaxWidthimpl(textLayoutResult.getLayoutInput().m4201getConstraintsmsEJaDk()) && Constraints.m4500getMinWidthimpl(jM934useMinLinesConstrainerOh53vG4) == Constraints.m4500getMinWidthimpl(textLayoutResult.getLayoutInput().m4201getConstraintsmsEJaDk()) && Constraints.m4497getMaxHeightimpl(jM934useMinLinesConstrainerOh53vG4) >= textLayoutResult.getMultiParagraph().getHeight() && !textLayoutResult.getMultiParagraph().getDidExceedMaxLines()))) {
            TextLayoutResult textLayoutResult2 = this.layoutCache;
            textLayoutResult2.getClass();
            if (Constraints.m4492equalsimpl0(jM934useMinLinesConstrainerOh53vG4, textLayoutResult2.getLayoutInput().m4201getConstraintsmsEJaDk())) {
                return false;
            }
            TextLayoutResult textLayoutResult3 = this.layoutCache;
            textLayoutResult3.getClass();
            this.layoutCache = m932textLayoutResultVKLhPVY(layoutDirection, jM934useMinLinesConstrainerOh53vG4, textLayoutResult3.getMultiParagraph());
            return true;
        }
        if (this.autoSize != null) {
            this.intrinsicsLayoutDirection = layoutDirection;
            long jM4236getFontSizeXSAIIZE = this.style.m4236getFontSizeXSAIIZE();
            TextAutoSize textAutoSize = this.autoSize;
            textAutoSize.getClass();
            long jMo674getFontSizeCi0_558 = ((AutoSizeStepBased) textAutoSize).mo674getFontSizeCi0_558(getFontSizeSearchScope(), j, this.text);
            if (TextUnit.m4586isEmimpl(jMo674getFontSizeCi0_558)) {
                jMo674getFontSizeCi0_558 = MultiParagraphLayoutCacheKt.m936access$timesNB67dxo(jM4236getFontSizeXSAIIZE, jMo674getFontSizeCi0_558);
            }
            long j2 = jMo674getFontSizeCi0_558;
            TextLayoutResult lastLayoutResult = getFontSizeSearchScope().getLastLayoutResult();
            if (lastLayoutResult != null && TextUnit.m4583equalsimpl0(j2, lastLayoutResult.getLayoutInput().getStyle().m4236getFontSizeXSAIIZE()) && lastLayoutResult.getLayoutInput().m4202getOverflowgIe3tQ8() == this.overflow) {
                this.layoutCache = lastLayoutResult;
                return true;
            }
            TextStyle textStyle = this.style;
            setStyle(textStyle.m4232copyp1EtxEg((16645977 & 1) != 0 ? textStyle.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? textStyle.spanStyle.m4190getFontSizeXSAIIZE() : j2, (16645977 & 4) != 0 ? textStyle.spanStyle.getFontWeight() : null, textStyle.spanStyle.m4191getFontStyle4Lr2A7w(), textStyle.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? textStyle.spanStyle.getFontFamily() : null, textStyle.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? textStyle.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, textStyle.spanStyle.m4188getBaselineShift5SSeXJ0(), textStyle.spanStyle.getTextGeometricTransform(), textStyle.spanStyle.getLocaleList(), textStyle.spanStyle.m4187getBackground0d7_KjU(), textStyle.spanStyle.getTextDecoration(), textStyle.spanStyle.getShadow(), textStyle.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? textStyle.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? textStyle.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? textStyle.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, textStyle.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? textStyle.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? textStyle.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? textStyle.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? textStyle.paragraphStyle.m4156getHyphensvmbZdU8() : 0, textStyle.paragraphStyle.getTextMotion()));
        }
        this.layoutCache = m932textLayoutResultVKLhPVY(layoutDirection, jM934useMinLinesConstrainerOh53vG4, m930layoutTextK40F9xA(jM934useMinLinesConstrainerOh53vG4, layoutDirection));
        return true;
    }

    public final int maxIntrinsicWidth(LayoutDirection layoutDirection) {
        return TextDelegateKt.ceilToIntPx(setLayoutDirection(layoutDirection).getMaxIntrinsicWidth());
    }

    public final int minIntrinsicWidth(LayoutDirection layoutDirection) {
        return TextDelegateKt.ceilToIntPx(setLayoutDirection(layoutDirection).getMinIntrinsicWidth());
    }

    public final void setDensity$foundation(Density density) {
        Density density2 = this.density;
        long jM921constructorimpl = density != null ? InlineDensity.m921constructorimpl(density) : InlineDensity.Companion.m923getUnspecifiedL26CHvs();
        if (density2 == null) {
            this.density = density;
            this.lastDensity = jM921constructorimpl;
            return;
        }
        if (density == null || this.lastDensity != jM921constructorimpl) {
            this.density = density;
            this.lastDensity = jM921constructorimpl;
            this.historyFlag = LayoutCacheOperation.Companion.m925getMarkDirtyDensityDEKiAbY() | (this.historyFlag << 2);
            this.paragraphIntrinsics = null;
            this.layoutCache = null;
            this.cachedIntrinsicHeight = -1;
            this.cachedIntrinsicHeightInputWidth = -1;
            this._textAutoSizeLayoutScope = null;
        }
    }

    public final void setHistoryFlag$foundation(long j) {
        this.historyFlag = j;
    }

    /* renamed from: textLayoutResult-VKLhPVY, reason: not valid java name */
    public final TextLayoutResult m932textLayoutResultVKLhPVY(LayoutDirection layoutDirection, long j, MultiParagraph multiParagraph) {
        float fMin = Math.min(multiParagraph.getIntrinsics().getMaxIntrinsicWidth(), multiParagraph.getWidth());
        AnnotatedString annotatedString = this.text;
        TextStyle textStyle = this.style;
        List<AnnotatedString.Range> listEmptyList = this.placeholders;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        int i = this.maxLines;
        boolean z = this.softWrap;
        int i2 = this.overflow;
        Density density = this.density;
        density.getClass();
        return new TextLayoutResult(new TextLayoutInput(annotatedString, textStyle, listEmptyList, i, z, i2, density, layoutDirection, null, this.fontFamilyResolver, j), multiParagraph, ConstraintsKt.m4506constrain4WqzIAM(j, (TextDelegateKt.ceilToIntPx(multiParagraph.getHeight()) & 4294967295L) | (TextDelegateKt.ceilToIntPx(fMin) << 32)));
    }

    public String toString() {
        TextLayoutInput layoutInput;
        StringBuilder sb = new StringBuilder("MultiParagraphLayoutCache(textLayoutResult=");
        Object objM4489boximpl = "null";
        sb.append(this.layoutCache != null ? "<TextLayoutResult>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) InlineDensity.m922toStringimpl(this.lastDensity));
        sb.append(", history=");
        sb.append(this.historyFlag);
        sb.append(", constraints=");
        TextLayoutResult textLayoutResult = this.layoutCache;
        if (textLayoutResult != null && (layoutInput = textLayoutResult.getLayoutInput()) != null) {
            objM4489boximpl = Constraints.m4489boximpl(layoutInput.m4201getConstraintsmsEJaDk());
        }
        sb.append(objM4489boximpl);
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: update-J2qo7bo, reason: not valid java name */
    public final void m933updateJ2qo7bo(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3, List<AnnotatedString.Range> list, TextAutoSize textAutoSize) {
        this.text = annotatedString;
        setStyle(textStyle);
        this.fontFamilyResolver = resolver;
        this.overflow = i;
        this.softWrap = z;
        this.maxLines = i2;
        this.minLines = i3;
        this.placeholders = list;
        this.autoSize = textAutoSize;
        this.historyFlag = LayoutCacheOperation.Companion.m926getMarkDirtyNodeDEKiAbY() | (this.historyFlag << 2);
        this.paragraphIntrinsics = null;
        this.layoutCache = null;
        this.cachedIntrinsicHeight = -1;
        this.cachedIntrinsicHeightInputWidth = -1;
        this._textAutoSizeLayoutScope = null;
    }

    /* renamed from: useMinLinesConstrainer-Oh53vG4, reason: not valid java name */
    public final long m934useMinLinesConstrainerOh53vG4(long j, LayoutDirection layoutDirection) {
        MinLinesConstrainer.Companion companion = MinLinesConstrainer.Companion;
        MinLinesConstrainer minLinesConstrainer = this.mMinLinesConstrainer;
        TextStyle textStyle = this.style;
        Density density = this.density;
        density.getClass();
        MinLinesConstrainer minLinesConstrainerFrom = companion.from(minLinesConstrainer, layoutDirection, textStyle, density, this.fontFamilyResolver);
        this.mMinLinesConstrainer = minLinesConstrainerFrom;
        return minLinesConstrainerFrom.m929coerceMinLinesOh53vG4$foundation(this.minLines, j);
    }
}
