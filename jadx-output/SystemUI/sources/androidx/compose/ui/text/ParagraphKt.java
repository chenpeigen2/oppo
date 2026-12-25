package androidx.compose.ui.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.platform.AndroidParagraph_androidKt;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import java.util.List;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ParagraphKt {
    @Deprecated
    public static final Paragraph Paragraph(String str, TextStyle textStyle, float f, Density density, FontFamily.Resolver resolver, List<AnnotatedString.Range> list, List<AnnotatedString.Range> list2, int i, boolean z) {
        TextOverflow.Companion companion = TextOverflow.Companion;
        return AndroidParagraph_androidKt.m4369ActualParagraphXGqx6AY(str, textStyle, list, list2, i, z ? companion.m4485getEllipsisgIe3tQ8() : companion.m4484getClipgIe3tQ8(), ConstraintsKt.Constraints$default(0, ceilToInt(f), 0, 0, 13), density, resolver);
    }

    /* renamed from: Paragraph-Ul8oQg4, reason: not valid java name */
    public static final Paragraph m4146ParagraphUl8oQg4(String str, TextStyle textStyle, long j, Density density, FontFamily.Resolver resolver, List<AnnotatedString.Range> list, List<AnnotatedString.Range> list2, int i, int i2) {
        return AndroidParagraph_androidKt.m4369ActualParagraphXGqx6AY(str, textStyle, list, list2, i, i2, j, density, resolver);
    }

    /* renamed from: Paragraph-czeN-Hc, reason: not valid java name */
    public static final Paragraph m4148ParagraphczeNHc(ParagraphIntrinsics paragraphIntrinsics, long j, int i, int i2) {
        return AndroidParagraph_androidKt.m4368ActualParagraph4FmOz70(paragraphIntrinsics, i, i2, j);
    }

    public static final int ceilToInt(float f) {
        return (int) Math.ceil(f);
    }

    @Deprecated
    public static final Paragraph Paragraph(String str, TextStyle textStyle, List<AnnotatedString.Range> list, List<AnnotatedString.Range> list2, int i, boolean z, float f, Density density, Font.ResourceLoader resourceLoader) {
        return AndroidParagraph_androidKt.ActualParagraph(str, textStyle, list, list2, i, z, f, density, resourceLoader);
    }

    @Deprecated
    public static final Paragraph Paragraph(ParagraphIntrinsics paragraphIntrinsics, int i, boolean z, float f) {
        return AndroidParagraph_androidKt.m4368ActualParagraph4FmOz70(paragraphIntrinsics, i, z ? TextOverflow.Companion.m4485getEllipsisgIe3tQ8() : TextOverflow.Companion.m4484getClipgIe3tQ8(), ConstraintsKt.Constraints$default(0, ceilToInt(f), 0, 0, 13));
    }
}
