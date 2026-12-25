package androidx.compose.ui.text;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.font.DelegatingFontLoaderForDeprecatedUsage_androidKt;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.internal.InlineClassHelperKt;
import androidx.compose.ui.text.platform.AndroidMultiParagraphDraw_androidKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MultiParagraph {
    public final boolean didExceedMaxLines;
    public final float height;
    private final MultiParagraphIntrinsics intrinsics;
    public final int lineCount;
    public final int maxLines;
    private final List<ParagraphInfo> paragraphInfoList;
    private final List<Rect> placeholderRects;
    public final float width;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.util.List] */
    public MultiParagraph(MultiParagraphIntrinsics multiParagraphIntrinsics, long j, int i, int i2) {
        boolean z;
        int iM4497getMaxHeightimpl;
        this.intrinsics = multiParagraphIntrinsics;
        this.maxLines = i;
        if (Constraints.m4500getMinWidthimpl(j) != 0 || Constraints.m4499getMinHeightimpl(j) != 0) {
            InlineClassHelperKt.throwIllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        List<ParagraphIntrinsicInfo> infoList$ui_text = multiParagraphIntrinsics.getInfoList$ui_text();
        int size = infoList$ui_text.size();
        int i3 = 0;
        float f = 0.0f;
        int i4 = 0;
        while (i4 < size) {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo = infoList$ui_text.get(i4);
            ParagraphIntrinsics intrinsics = paragraphIntrinsicInfo.getIntrinsics();
            int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
            if (Constraints.m4493getHasBoundedHeightimpl(j)) {
                iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j) - ParagraphKt.ceilToInt(f);
                if (iM4497getMaxHeightimpl < 0) {
                    iM4497getMaxHeightimpl = 0;
                }
            } else {
                iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
            }
            AndroidParagraph androidParagraph = (AndroidParagraph) ParagraphKt.m4148ParagraphczeNHc(intrinsics, ConstraintsKt.Constraints$default(0, iM4498getMaxWidthimpl, 0, iM4497getMaxHeightimpl, 5), this.maxLines - i3, i2);
            float height = androidParagraph.getHeight() + f;
            int lineCount = androidParagraph.getLineCount() + i3;
            arrayList.add(new ParagraphInfo(androidParagraph, paragraphIntrinsicInfo.getStartIndex(), paragraphIntrinsicInfo.getEndIndex(), i3, lineCount, f, height));
            if (androidParagraph.getDidExceedMaxLines() || (lineCount == this.maxLines && i4 != CollectionsKt__CollectionsKt.getLastIndex(this.intrinsics.getInfoList$ui_text()))) {
                z = true;
                i3 = lineCount;
                f = height;
                break;
            } else {
                i4++;
                i3 = lineCount;
                f = height;
            }
        }
        z = false;
        this.height = f;
        this.lineCount = i3;
        this.didExceedMaxLines = z;
        this.paragraphInfoList = arrayList;
        this.width = Constraints.m4498getMaxWidthimpl(j);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) arrayList.get(i5);
            List<Rect> placeholderRects = ((AndroidParagraph) paragraphInfo.getParagraph()).getPlaceholderRects();
            ArrayList arrayList3 = new ArrayList(placeholderRects.size());
            int size3 = placeholderRects.size();
            for (int i6 = 0; i6 < size3; i6++) {
                Rect rect = placeholderRects.get(i6);
                arrayList3.add(rect != null ? paragraphInfo.toGlobal(rect) : null);
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayList3);
        }
        int size4 = arrayList2.size();
        ArrayList arrayListPlus = arrayList2;
        if (size4 < this.intrinsics.getPlaceholders().size()) {
            int size5 = this.intrinsics.getPlaceholders().size() - arrayList2.size();
            ArrayList arrayList4 = new ArrayList(size5);
            for (int i7 = 0; i7 < size5; i7++) {
                arrayList4.add(null);
            }
            arrayListPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList4);
        }
        this.placeholderRects = arrayListPlus;
    }

    private final AnnotatedString getAnnotatedString() {
        return this.intrinsics.getAnnotatedString();
    }

    /* renamed from: paint-LG529CI$default, reason: not valid java name */
    public static /* synthetic */ void m4135paintLG529CI$default(MultiParagraph multiParagraph, Canvas canvas, long j, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = Color.Companion.m3028getUnspecified0d7_KjU();
        }
        multiParagraph.m4141paintLG529CI(canvas, j, (i2 & 4) != 0 ? null : shadow, (i2 & 8) != 0 ? null : textDecoration, (i2 & 16) != 0 ? null : drawStyle, (i2 & 32) != 0 ? DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU() : i);
    }

    /* renamed from: fillBoundingBoxes-8ffj60Q, reason: not valid java name */
    public final float[] m4137fillBoundingBoxes8ffj60Q(long j, float[] fArr, int i) {
        requireIndexInRange(TextRange.m4218getMinimpl(j));
        requireIndexInRangeInclusiveEnd(TextRange.m4217getMaximpl(j));
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = i;
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        List<ParagraphInfo> list = this.paragraphInfoList;
        MultiParagraph$$ExternalSyntheticLambda0 multiParagraph$$ExternalSyntheticLambda0 = new MultiParagraph$$ExternalSyntheticLambda0();
        multiParagraph$$ExternalSyntheticLambda0.f$0 = j;
        multiParagraph$$ExternalSyntheticLambda0.f$1 = fArr;
        multiParagraph$$ExternalSyntheticLambda0.f$2 = ref$IntRef;
        multiParagraph$$ExternalSyntheticLambda0.f$3 = ref$FloatRef;
        VarHandle.storeStoreFence();
        MultiParagraphKt.m4144findParagraphsByRangeSbBc2M(list, j, multiParagraph$$ExternalSyntheticLambda0);
        return fArr;
    }

    public final ResolvedTextDirection getBidiRunDirection(int i) {
        requireIndexInRangeInclusiveEnd(i);
        int length = getAnnotatedString().getLength();
        List<ParagraphInfo> list = this.paragraphInfoList;
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(i == length ? CollectionsKt__CollectionsKt.getLastIndex(list) : MultiParagraphKt.findParagraphByIndex(list, i));
        return ((AndroidParagraph) paragraphInfo.getParagraph()).getBidiRunDirection(paragraphInfo.toLocalIndex(i));
    }

    public final Rect getBoundingBox(int i) {
        requireIndexInRange(i);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(MultiParagraphKt.findParagraphByIndex(this.paragraphInfoList, i));
        return paragraphInfo.toGlobal(((AndroidParagraph) paragraphInfo.getParagraph()).getBoundingBox(paragraphInfo.toLocalIndex(i)));
    }

    public final Rect getCursorRect(int i) {
        requireIndexInRangeInclusiveEnd(i);
        int length = getAnnotatedString().getLength();
        List<ParagraphInfo> list = this.paragraphInfoList;
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(i == length ? CollectionsKt__CollectionsKt.getLastIndex(list) : MultiParagraphKt.findParagraphByIndex(list, i));
        return paragraphInfo.toGlobal(((AndroidParagraph) paragraphInfo.getParagraph()).getCursorRect(paragraphInfo.toLocalIndex(i)));
    }

    public final boolean getDidExceedMaxLines() {
        return this.didExceedMaxLines;
    }

    public final float getFirstBaseline() {
        if (this.paragraphInfoList.isEmpty()) {
            return 0.0f;
        }
        return ((AndroidParagraph) this.paragraphInfoList.get(0).getParagraph()).getFirstBaseline();
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getHorizontalPosition(int i, boolean z) {
        requireIndexInRangeInclusiveEnd(i);
        int length = getAnnotatedString().getLength();
        List<ParagraphInfo> list = this.paragraphInfoList;
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(i == length ? CollectionsKt__CollectionsKt.getLastIndex(list) : MultiParagraphKt.findParagraphByIndex(list, i));
        return ((AndroidParagraph) paragraphInfo.getParagraph()).getHorizontalPosition(paragraphInfo.toLocalIndex(i), z);
    }

    public final MultiParagraphIntrinsics getIntrinsics() {
        return this.intrinsics;
    }

    public final float getLastBaseline() {
        if (this.paragraphInfoList.isEmpty()) {
            return 0.0f;
        }
        ParagraphInfo paragraphInfo = (ParagraphInfo) CollectionsKt___CollectionsKt.last((List) this.paragraphInfoList);
        return ((AndroidParagraph) paragraphInfo.getParagraph()).getLastBaseline() + paragraphInfo.top;
    }

    public final float getLineBottom(int i) {
        requireLineIndexInRange(i);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(MultiParagraphKt.findParagraphByLineIndex(this.paragraphInfoList, i));
        return ((AndroidParagraph) paragraphInfo.getParagraph()).getLineBottom(i - paragraphInfo.startLineIndex) + paragraphInfo.top;
    }

    public final int getLineCount() {
        return this.lineCount;
    }

    public final int getLineEnd(int i, boolean z) {
        requireLineIndexInRange(i);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(MultiParagraphKt.findParagraphByLineIndex(this.paragraphInfoList, i));
        return ((AndroidParagraph) paragraphInfo.getParagraph()).getLineEnd(i - paragraphInfo.startLineIndex, z) + paragraphInfo.startIndex;
    }

    public final int getLineForOffset(int i) {
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(i >= getAnnotatedString().getLength() ? CollectionsKt__CollectionsKt.getLastIndex(this.paragraphInfoList) : i < 0 ? 0 : MultiParagraphKt.findParagraphByIndex(this.paragraphInfoList, i));
        return ((AndroidParagraph) paragraphInfo.getParagraph()).getLineForOffset(paragraphInfo.toLocalIndex(i)) + paragraphInfo.startLineIndex;
    }

    public final int getLineForVerticalPosition(float f) {
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(MultiParagraphKt.findParagraphByY(this.paragraphInfoList, f));
        if (paragraphInfo.getLength() == 0) {
            return paragraphInfo.getStartLineIndex();
        }
        return ((AndroidParagraph) paragraphInfo.getParagraph()).getLineForVerticalPosition(f - paragraphInfo.top) + paragraphInfo.startLineIndex;
    }

    public final float getLineHeight(int i) {
        requireLineIndexInRange(i);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(MultiParagraphKt.findParagraphByLineIndex(this.paragraphInfoList, i));
        return ((AndroidParagraph) paragraphInfo.getParagraph()).getLineHeight(i - paragraphInfo.startLineIndex);
    }

    public final float getLineLeft(int i) {
        requireLineIndexInRange(i);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(MultiParagraphKt.findParagraphByLineIndex(this.paragraphInfoList, i));
        return ((AndroidParagraph) paragraphInfo.getParagraph()).getLineLeft(i - paragraphInfo.startLineIndex);
    }

    public final float getLineRight(int i) {
        requireLineIndexInRange(i);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(MultiParagraphKt.findParagraphByLineIndex(this.paragraphInfoList, i));
        return ((AndroidParagraph) paragraphInfo.getParagraph()).getLineRight(i - paragraphInfo.startLineIndex);
    }

    public final int getLineStart(int i) {
        requireLineIndexInRange(i);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(MultiParagraphKt.findParagraphByLineIndex(this.paragraphInfoList, i));
        return ((AndroidParagraph) paragraphInfo.getParagraph()).getLineStart(i - paragraphInfo.startLineIndex) + paragraphInfo.startIndex;
    }

    public final float getLineTop(int i) {
        requireLineIndexInRange(i);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(MultiParagraphKt.findParagraphByLineIndex(this.paragraphInfoList, i));
        return ((AndroidParagraph) paragraphInfo.getParagraph()).getLineTop(i - paragraphInfo.startLineIndex) + paragraphInfo.top;
    }

    public final float getMaxIntrinsicWidth() {
        return this.intrinsics.getMaxIntrinsicWidth();
    }

    public final int getMaxLines() {
        return this.maxLines;
    }

    public final float getMinIntrinsicWidth() {
        return this.intrinsics.getMinIntrinsicWidth();
    }

    /* renamed from: getOffsetForPosition-k-4lQ0M, reason: not valid java name */
    public final int m4138getOffsetForPositionk4lQ0M(long j) {
        int i = (int) (j & 4294967295L);
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(MultiParagraphKt.findParagraphByY(this.paragraphInfoList, Float.intBitsToFloat(i)));
        if (paragraphInfo.getLength() == 0) {
            return paragraphInfo.getStartIndex();
        }
        Paragraph paragraph = paragraphInfo.getParagraph();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) - paragraphInfo.top;
        return ((AndroidParagraph) paragraph).m4113getOffsetForPositionk4lQ0M((Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)) + paragraphInfo.startIndex;
    }

    public final ResolvedTextDirection getParagraphDirection(int i) {
        requireIndexInRangeInclusiveEnd(i);
        int length = getAnnotatedString().getLength();
        List<ParagraphInfo> list = this.paragraphInfoList;
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(i == length ? CollectionsKt__CollectionsKt.getLastIndex(list) : MultiParagraphKt.findParagraphByIndex(list, i));
        return ((AndroidParagraph) paragraphInfo.getParagraph()).getParagraphDirection(paragraphInfo.toLocalIndex(i));
    }

    public final List<ParagraphInfo> getParagraphInfoList$ui_text() {
        return this.paragraphInfoList;
    }

    public final Path getPathForRange(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= getAnnotatedString().getText().length())) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Start(", i, i2, ") or End(", ") is out of range [0..");
            sbM.append(getAnnotatedString().getText().length());
            sbM.append("), or start > end!");
            InlineClassHelperKt.throwIllegalArgumentException(sbM.toString());
        }
        if (i == i2) {
            return AndroidPath_androidKt.Path();
        }
        Path Path = AndroidPath_androidKt.Path();
        List<ParagraphInfo> list = this.paragraphInfoList;
        long jTextRange = TextRangeKt.TextRange(i, i2);
        MultiParagraph$$ExternalSyntheticLambda1 multiParagraph$$ExternalSyntheticLambda1 = new MultiParagraph$$ExternalSyntheticLambda1();
        multiParagraph$$ExternalSyntheticLambda1.f$0 = Path;
        multiParagraph$$ExternalSyntheticLambda1.f$1 = i;
        multiParagraph$$ExternalSyntheticLambda1.f$2 = i2;
        VarHandle.storeStoreFence();
        MultiParagraphKt.m4144findParagraphsByRangeSbBc2M(list, jTextRange, multiParagraph$$ExternalSyntheticLambda1);
        return Path;
    }

    public final List<Rect> getPlaceholderRects() {
        return this.placeholderRects;
    }

    /* renamed from: getRangeForRect-8-6BmAI, reason: not valid java name */
    public final long m4139getRangeForRect86BmAI(Rect rect, int i, TextInclusionStrategy textInclusionStrategy) {
        TextRange.Companion companion;
        TextRange.Companion companion2;
        int iFindParagraphByY = MultiParagraphKt.findParagraphByY(this.paragraphInfoList, rect.getTop());
        if (this.paragraphInfoList.get(iFindParagraphByY).getBottom() >= rect.getBottom() || iFindParagraphByY == CollectionsKt__CollectionsKt.getLastIndex(this.paragraphInfoList)) {
            ParagraphInfo paragraphInfo = this.paragraphInfoList.get(iFindParagraphByY);
            return paragraphInfo.m4145toGlobalxdX6G0(((AndroidParagraph) paragraphInfo.getParagraph()).mo4115getRangeForRect86BmAI(paragraphInfo.toLocal(rect), i, textInclusionStrategy), true);
        }
        int iFindParagraphByY2 = MultiParagraphKt.findParagraphByY(this.paragraphInfoList, rect.getBottom());
        long jM4221getZerod9O1mEE = TextRange.Companion.m4221getZerod9O1mEE();
        while (true) {
            companion = TextRange.Companion;
            if (!TextRange.m4214equalsimpl0(jM4221getZerod9O1mEE, companion.m4221getZerod9O1mEE()) || iFindParagraphByY > iFindParagraphByY2) {
                break;
            }
            ParagraphInfo paragraphInfo2 = this.paragraphInfoList.get(iFindParagraphByY);
            jM4221getZerod9O1mEE = paragraphInfo2.m4145toGlobalxdX6G0(((AndroidParagraph) paragraphInfo2.getParagraph()).mo4115getRangeForRect86BmAI(paragraphInfo2.toLocal(rect), i, textInclusionStrategy), true);
            iFindParagraphByY++;
        }
        if (TextRange.m4214equalsimpl0(jM4221getZerod9O1mEE, companion.m4221getZerod9O1mEE())) {
            return companion.m4221getZerod9O1mEE();
        }
        long jM4221getZerod9O1mEE2 = companion.m4221getZerod9O1mEE();
        while (true) {
            companion2 = TextRange.Companion;
            if (!TextRange.m4214equalsimpl0(jM4221getZerod9O1mEE2, companion2.m4221getZerod9O1mEE()) || iFindParagraphByY > iFindParagraphByY2) {
                break;
            }
            ParagraphInfo paragraphInfo3 = this.paragraphInfoList.get(iFindParagraphByY2);
            jM4221getZerod9O1mEE2 = paragraphInfo3.m4145toGlobalxdX6G0(((AndroidParagraph) paragraphInfo3.getParagraph()).mo4115getRangeForRect86BmAI(paragraphInfo3.toLocal(rect), i, textInclusionStrategy), true);
            iFindParagraphByY2--;
        }
        return TextRange.m4214equalsimpl0(jM4221getZerod9O1mEE2, companion2.m4221getZerod9O1mEE()) ? jM4221getZerod9O1mEE : TextRangeKt.TextRange((int) (jM4221getZerod9O1mEE >> 32), (int) (4294967295L & jM4221getZerod9O1mEE2));
    }

    public final float getWidth() {
        return this.width;
    }

    /* renamed from: getWordBoundary--jx7JFs, reason: not valid java name */
    public final long m4140getWordBoundaryjx7JFs(int i) {
        requireIndexInRangeInclusiveEnd(i);
        int length = getAnnotatedString().getLength();
        List<ParagraphInfo> list = this.paragraphInfoList;
        ParagraphInfo paragraphInfo = this.paragraphInfoList.get(i == length ? CollectionsKt__CollectionsKt.getLastIndex(list) : MultiParagraphKt.findParagraphByIndex(list, i));
        return paragraphInfo.m4145toGlobalxdX6G0(((AndroidParagraph) paragraphInfo.getParagraph()).m4116getWordBoundaryjx7JFs(paragraphInfo.toLocalIndex(i)), false);
    }

    public final boolean isLineEllipsized(int i) {
        requireLineIndexInRange(i);
        return ((AndroidParagraph) this.paragraphInfoList.get(MultiParagraphKt.findParagraphByLineIndex(this.paragraphInfoList, i)).getParagraph()).isLineEllipsized(i);
    }

    /* renamed from: paint-LG529CI, reason: not valid java name */
    public final void m4141paintLG529CI(Canvas canvas, long j, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int i) {
        canvas.save();
        List<ParagraphInfo> list = this.paragraphInfoList;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            ParagraphInfo paragraphInfo = list.get(i2);
            ((AndroidParagraph) paragraphInfo.getParagraph()).mo4117paintLG529CI(canvas, j, shadow, textDecoration, drawStyle, i);
            canvas.translate(0.0f, ((AndroidParagraph) paragraphInfo.getParagraph()).getHeight());
        }
        canvas.restore();
    }

    /* renamed from: paint-hn5TExg, reason: not valid java name */
    public final void m4142painthn5TExg(Canvas canvas, Brush brush, float f, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle, int i) {
        AndroidMultiParagraphDraw_androidKt.m4365drawMultiParagraph7AXcY_I(this, canvas, brush, f, shadow, textDecoration, drawStyle, i);
    }

    public final void requireIndexInRange(int i) {
        boolean z = false;
        if (i >= 0 && i < getAnnotatedString().getText().length()) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "offset(", ") is out of bounds [0, ");
        sbM.append(getAnnotatedString().getLength());
        sbM.append(')');
        InlineClassHelperKt.throwIllegalArgumentException(sbM.toString());
    }

    public final void requireIndexInRangeInclusiveEnd(int i) {
        boolean z = false;
        if (i >= 0 && i <= getAnnotatedString().getText().length()) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "offset(", ") is out of bounds [0, ");
        sbM.append(getAnnotatedString().getLength());
        sbM.append(']');
        InlineClassHelperKt.throwIllegalArgumentException(sbM.toString());
    }

    public final void requireLineIndexInRange(int i) {
        boolean z = false;
        int i2 = this.lineCount;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("lineIndex(" + i + ") is out of bounds [0, " + i2 + ')');
    }

    @Deprecated
    public MultiParagraph(MultiParagraphIntrinsics multiParagraphIntrinsics, int i, boolean z, float f) {
        this(multiParagraphIntrinsics, ConstraintsKt.Constraints$default(0, ParagraphKt.ceilToInt(f), 0, 0, 13), i, z ? TextOverflow.Companion.m4485getEllipsisgIe3tQ8() : TextOverflow.Companion.m4484getClipgIe3tQ8());
    }

    @Deprecated
    public MultiParagraph(AnnotatedString annotatedString, TextStyle textStyle, List<AnnotatedString.Range> list, int i, boolean z, float f, Density density, Font.ResourceLoader resourceLoader) {
        MultiParagraphIntrinsics multiParagraphIntrinsics = new MultiParagraphIntrinsics(annotatedString, textStyle, list, density, DelegatingFontLoaderForDeprecatedUsage_androidKt.createFontFamilyResolver(resourceLoader));
        TextOverflow.Companion companion = TextOverflow.Companion;
        this(multiParagraphIntrinsics, ConstraintsKt.Constraints$default(0, ParagraphKt.ceilToInt(f), 0, 0, 13), i, z ? companion.m4485getEllipsisgIe3tQ8() : companion.m4484getClipgIe3tQ8());
    }

    @Deprecated
    public MultiParagraph(AnnotatedString annotatedString, TextStyle textStyle, float f, Density density, FontFamily.Resolver resolver, List<AnnotatedString.Range> list, int i, boolean z) {
        MultiParagraphIntrinsics multiParagraphIntrinsics = new MultiParagraphIntrinsics(annotatedString, textStyle, list, density, resolver);
        TextOverflow.Companion companion = TextOverflow.Companion;
        this(multiParagraphIntrinsics, ConstraintsKt.Constraints$default(0, ParagraphKt.ceilToInt(f), 0, 0, 13), i, z ? companion.m4485getEllipsisgIe3tQ8() : companion.m4484getClipgIe3tQ8());
    }
}
