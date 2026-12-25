package androidx.compose.foundation.text.modifiers;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.foundation.text.modifiers.MinLinesConstrainer;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.text.Paragraph;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.ParagraphIntrinsicsKt;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ParagraphLayoutCache {
    public int cachedIntrinsicHeight;
    public int cachedIntrinsicHeightInputWidth;
    private Density density;
    public boolean didOverflow;
    private FontFamily.Resolver fontFamilyResolver;
    public long historyFlag;
    private LayoutDirection intrinsicsLayoutDirection;
    public long lastDensity = InlineDensity.Companion.m923getUnspecifiedL26CHvs();
    public long layoutSize = 0;
    private MinLinesConstrainer mMinLinesConstrainer;
    public int maxLines;
    public int minLines;
    public int overflow;
    private Paragraph paragraph;
    private ParagraphIntrinsics paragraphIntrinsics;
    public long prevConstraints;
    public boolean softWrap;
    private TextStyle style;
    private String text;

    public ParagraphLayoutCache(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3) {
        this.text = str;
        this.style = textStyle;
        this.fontFamilyResolver = resolver;
        this.overflow = i;
        this.softWrap = z;
        this.maxLines = i2;
        this.minLines = i3;
        Constraints.Companion.getClass();
        this.prevConstraints = Constraints.Companion.m4504fixedJhjzzOo(0, 0);
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
    }

    public static /* synthetic */ void getHistoryFlag$foundation$annotations() {
    }

    private final ParagraphIntrinsics setLayoutDirection(LayoutDirection layoutDirection) {
        ParagraphIntrinsics ParagraphIntrinsics = this.paragraphIntrinsics;
        if (ParagraphIntrinsics == null || layoutDirection != this.intrinsicsLayoutDirection || ParagraphIntrinsics.getHasStaleResolvedFonts()) {
            this.intrinsicsLayoutDirection = layoutDirection;
            String str = this.text;
            TextStyle textStyleResolveDefaults = TextStyleKt.resolveDefaults(this.style, layoutDirection);
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            Density density = this.density;
            density.getClass();
            ParagraphIntrinsics = ParagraphIntrinsicsKt.ParagraphIntrinsics(str, textStyleResolveDefaults, (List<? extends AnnotatedString.Range>) listEmptyList, density, this.fontFamilyResolver, (List<AnnotatedString.Range>) CollectionsKt__CollectionsKt.emptyList());
        }
        this.paragraphIntrinsics = ParagraphIntrinsics;
        return ParagraphIntrinsics;
    }

    /* renamed from: useMinLinesConstrainer-euUD3Qg$default, reason: not valid java name */
    public static long m937useMinLinesConstrainereuUD3Qg$default(ParagraphLayoutCache paragraphLayoutCache, long j, LayoutDirection layoutDirection) {
        TextStyle textStyle = paragraphLayoutCache.style;
        MinLinesConstrainer.Companion companion = MinLinesConstrainer.Companion;
        MinLinesConstrainer minLinesConstrainer = paragraphLayoutCache.mMinLinesConstrainer;
        Density density = paragraphLayoutCache.density;
        density.getClass();
        MinLinesConstrainer minLinesConstrainerFrom = companion.from(minLinesConstrainer, layoutDirection, textStyle, density, paragraphLayoutCache.fontFamilyResolver);
        paragraphLayoutCache.mMinLinesConstrainer = minLinesConstrainerFrom;
        return minLinesConstrainerFrom.m929coerceMinLinesOh53vG4$foundation(paragraphLayoutCache.minLines, j);
    }

    public final Density getDensity$foundation() {
        return this.density;
    }

    public final boolean getDidOverflow$foundation() {
        return this.didOverflow;
    }

    public final long getHistoryFlag$foundation() {
        return this.historyFlag;
    }

    /* renamed from: getLayoutSize-YbymL2g$foundation, reason: not valid java name */
    public final long m938getLayoutSizeYbymL2g$foundation() {
        return this.layoutSize;
    }

    public final Unit getObserveFontChanges$foundation() {
        ParagraphIntrinsics paragraphIntrinsics = this.paragraphIntrinsics;
        if (paragraphIntrinsics != null) {
            paragraphIntrinsics.getHasStaleResolvedFonts();
        }
        return Unit.INSTANCE;
    }

    public final Paragraph getParagraph$foundation() {
        return this.paragraph;
    }

    public final int intrinsicHeight(int i, LayoutDirection layoutDirection) {
        int i2 = this.cachedIntrinsicHeightInputWidth;
        int i3 = this.cachedIntrinsicHeight;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long jConstraints = ConstraintsKt.Constraints(0, i, 0, Integer.MAX_VALUE);
        if (this.minLines > 1) {
            jConstraints = m937useMinLinesConstrainereuUD3Qg$default(this, jConstraints, layoutDirection);
        }
        int iCeilToIntPx = TextDelegateKt.ceilToIntPx(((AndroidParagraph) m939layoutTextK40F9xA$foundation(jConstraints, layoutDirection)).getHeight());
        int iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(jConstraints);
        if (iCeilToIntPx < iM4499getMinHeightimpl) {
            iCeilToIntPx = iM4499getMinHeightimpl;
        }
        this.cachedIntrinsicHeightInputWidth = i;
        this.cachedIntrinsicHeight = iCeilToIntPx;
        return iCeilToIntPx;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* renamed from: layoutText-K40F9xA$foundation, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.ui.text.Paragraph m939layoutTextK40F9xA$foundation(long r6, androidx.compose.ui.unit.LayoutDirection r8) {
        /*
            r5 = this;
            androidx.compose.ui.text.ParagraphIntrinsics r8 = r5.setLayoutDirection(r8)
            boolean r0 = r5.softWrap
            int r1 = r5.overflow
            float r2 = r8.getMaxIntrinsicWidth()
            long r6 = androidx.compose.foundation.text.modifiers.LayoutUtilsKt.m928finalConstraintstfFHcEY(r2, r1, r6, r0)
            boolean r0 = r5.softWrap
            int r1 = r5.overflow
            int r2 = r5.maxLines
            r3 = 1
            if (r0 != 0) goto L31
            androidx.compose.ui.text.style.TextOverflow$Companion r0 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r4 = r0.m4485getEllipsisgIe3tQ8()
            if (r1 != r4) goto L22
            goto L2f
        L22:
            int r4 = r0.m4487getStartEllipsisgIe3tQ8()
            if (r1 != r4) goto L29
            goto L2f
        L29:
            int r0 = r0.m4486getMiddleEllipsisgIe3tQ8()
            if (r1 != r0) goto L31
        L2f:
            r2 = r3
            goto L34
        L31:
            if (r2 >= r3) goto L34
            goto L2f
        L34:
            int r5 = r5.overflow
            androidx.compose.ui.text.Paragraph r5 = androidx.compose.ui.text.ParagraphKt.m4148ParagraphczeNHc(r8, r6, r2, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.ParagraphLayoutCache.m939layoutTextK40F9xA$foundation(long, androidx.compose.ui.unit.LayoutDirection):androidx.compose.ui.text.Paragraph");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        if (r0.getDidExceedMaxLines() == false) goto L31;
     */
    /* renamed from: layoutWithConstraints-K40F9xA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m940layoutWithConstraintsK40F9xA(long r12, androidx.compose.ui.unit.LayoutDirection r14) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.ParagraphLayoutCache.m940layoutWithConstraintsK40F9xA(long, androidx.compose.ui.unit.LayoutDirection):boolean");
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
            this.paragraph = null;
            this.paragraphIntrinsics = null;
            this.intrinsicsLayoutDirection = null;
            this.cachedIntrinsicHeightInputWidth = -1;
            this.cachedIntrinsicHeight = -1;
            Constraints.Companion.getClass();
            this.prevConstraints = Constraints.Companion.m4504fixedJhjzzOo(0, 0);
            this.layoutSize = 0L;
            this.didOverflow = false;
        }
    }

    public final void setDidOverflow$foundation(boolean z) {
        this.didOverflow = z;
    }

    public final void setHistoryFlag$foundation(long j) {
        this.historyFlag = j;
    }

    /* renamed from: setLayoutSize-ozmzZPI$foundation, reason: not valid java name */
    public final void m941setLayoutSizeozmzZPI$foundation(long j) {
        this.layoutSize = j;
    }

    public final void setParagraph$foundation(Paragraph paragraph) {
        this.paragraph = paragraph;
    }

    public final TextLayoutResult slowCreateTextLayoutResultOrNull(TextStyle textStyle) {
        Density density;
        LayoutDirection layoutDirection = this.intrinsicsLayoutDirection;
        if (layoutDirection == null || (density = this.density) == null) {
            return null;
        }
        AnnotatedString annotatedString = new AnnotatedString(this.text);
        if (this.paragraph == null || this.paragraphIntrinsics == null) {
            return null;
        }
        long j = this.prevConstraints & (-8589934589L);
        return new TextLayoutResult(new TextLayoutInput(annotatedString, textStyle, CollectionsKt__CollectionsKt.emptyList(), this.maxLines, this.softWrap, this.overflow, density, layoutDirection, null, this.fontFamilyResolver, j), new MultiParagraph(new MultiParagraphIntrinsics(annotatedString, textStyle, (List<AnnotatedString.Range>) CollectionsKt__CollectionsKt.emptyList(), density, this.fontFamilyResolver), j, this.maxLines, this.overflow), this.layoutSize);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.paragraph != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) InlineDensity.m922toStringimpl(this.lastDensity));
        sb.append(", history=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.historyFlag, ", constraints=$)", sb);
    }

    /* renamed from: update-L6sJoHM, reason: not valid java name */
    public final void m942updateL6sJoHM(String str, TextStyle textStyle, FontFamily.Resolver resolver, int i, boolean z, int i2, int i3) {
        this.text = str;
        this.style = textStyle;
        this.fontFamilyResolver = resolver;
        this.overflow = i;
        this.softWrap = z;
        this.maxLines = i2;
        this.minLines = i3;
        this.historyFlag = LayoutCacheOperation.Companion.m926getMarkDirtyNodeDEKiAbY() | (this.historyFlag << 2);
        this.paragraph = null;
        this.paragraphIntrinsics = null;
        this.intrinsicsLayoutDirection = null;
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
        Constraints.Companion.getClass();
        this.prevConstraints = Constraints.Companion.m4504fixedJhjzzOo(0, 0);
        this.layoutSize = 0L;
        this.didOverflow = false;
    }
}
