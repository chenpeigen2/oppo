package androidx.compose.ui.text;

import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextIndentKt;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ParagraphStyleKt {
    public static final long DefaultLineHeight = TextUnit.Companion.m4589getUnspecifiedXSAIIZE();

    /* renamed from: fastMerge-j5T8yCg, reason: not valid java name */
    public static final ParagraphStyle m4164fastMergej5T8yCg(ParagraphStyle paragraphStyle, int i, int i2, long j, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i3, int i4, TextMotion textMotion) {
        long j2;
        int iM4161getTextAligne0LSkKk = i;
        int iM4163getTextDirections_7Xco = i2;
        long jM4159getLineHeightXSAIIZE = j;
        TextIndent textIndent2 = textIndent;
        PlatformParagraphStyle platformStyle = platformParagraphStyle;
        LineHeightStyle lineHeightStyle2 = lineHeightStyle;
        int iM4158getLineBreakrAG3T2k = i3;
        int iM4156getHyphensvmbZdU8 = i4;
        TextMotion textMotion2 = textMotion;
        TextAlign.Companion companion = TextAlign.Companion;
        if (iM4161getTextAligne0LSkKk == companion.m4458getUnspecifiede0LSkKk() || iM4161getTextAligne0LSkKk == paragraphStyle.m4161getTextAligne0LSkKk()) {
            TextUnit.Companion companion2 = TextUnit.Companion;
            if ((jM4159getLineHeightXSAIIZE & 1095216660480L) == 0) {
                j2 = 0;
            } else {
                j2 = 0;
                if (TextUnit.m4583equalsimpl0(jM4159getLineHeightXSAIIZE, paragraphStyle.m4159getLineHeightXSAIIZE())) {
                }
            }
            if ((textIndent2 == null || textIndent2.equals(paragraphStyle.getTextIndent())) && ((iM4163getTextDirections_7Xco == TextDirection.Companion.m4466getUnspecifieds_7Xco() || iM4163getTextDirections_7Xco == paragraphStyle.m4163getTextDirections_7Xco()) && ((platformStyle == null || platformStyle.equals(paragraphStyle.getPlatformStyle())) && ((lineHeightStyle2 == null || lineHeightStyle2.equals(paragraphStyle.getLineHeightStyle())) && ((iM4158getLineBreakrAG3T2k == LineBreak.Companion.m4415getUnspecifiedrAG3T2k() || iM4158getLineBreakrAG3T2k == paragraphStyle.m4158getLineBreakrAG3T2k()) && ((iM4156getHyphensvmbZdU8 == Hyphens.Companion.m4405getUnspecifiedvmbZdU8() || iM4156getHyphensvmbZdU8 == paragraphStyle.m4156getHyphensvmbZdU8()) && (textMotion2 == null || textMotion2.equals(paragraphStyle.getTextMotion())))))))) {
                return paragraphStyle;
            }
        } else {
            j2 = 0;
        }
        TextUnit.Companion companion3 = TextUnit.Companion;
        if ((jM4159getLineHeightXSAIIZE & 1095216660480L) == j2) {
            jM4159getLineHeightXSAIIZE = paragraphStyle.m4159getLineHeightXSAIIZE();
        }
        if (textIndent2 == null) {
            textIndent2 = paragraphStyle.getTextIndent();
        }
        if (iM4161getTextAligne0LSkKk == companion.m4458getUnspecifiede0LSkKk()) {
            iM4161getTextAligne0LSkKk = paragraphStyle.m4161getTextAligne0LSkKk();
        }
        if (iM4163getTextDirections_7Xco == TextDirection.Companion.m4466getUnspecifieds_7Xco()) {
            iM4163getTextDirections_7Xco = paragraphStyle.m4163getTextDirections_7Xco();
        }
        if (paragraphStyle.getPlatformStyle() != null) {
            platformStyle = platformStyle == null ? paragraphStyle.getPlatformStyle() : paragraphStyle.getPlatformStyle().merge(platformStyle);
        }
        if (lineHeightStyle2 == null) {
            lineHeightStyle2 = paragraphStyle.getLineHeightStyle();
        }
        if (iM4158getLineBreakrAG3T2k == LineBreak.Companion.m4415getUnspecifiedrAG3T2k()) {
            iM4158getLineBreakrAG3T2k = paragraphStyle.m4158getLineBreakrAG3T2k();
        }
        if (iM4156getHyphensvmbZdU8 == Hyphens.Companion.m4405getUnspecifiedvmbZdU8()) {
            iM4156getHyphensvmbZdU8 = paragraphStyle.m4156getHyphensvmbZdU8();
        }
        if (textMotion2 == null) {
            textMotion2 = paragraphStyle.getTextMotion();
        }
        return new ParagraphStyle(iM4161getTextAligne0LSkKk, iM4163getTextDirections_7Xco, jM4159getLineHeightXSAIIZE, textIndent2, platformStyle, lineHeightStyle2, iM4158getLineBreakrAG3T2k, iM4156getHyphensvmbZdU8, textMotion2);
    }

    public static final ParagraphStyle lerp(ParagraphStyle paragraphStyle, ParagraphStyle paragraphStyle2, float f) {
        PlatformParagraphStyle platformParagraphStyleLerp;
        int i = ((TextAlign) SpanStyleKt.lerpDiscrete(f, TextAlign.m4450boximpl(paragraphStyle.m4161getTextAligne0LSkKk()), TextAlign.m4450boximpl(paragraphStyle2.m4161getTextAligne0LSkKk()))).value;
        int i2 = ((TextDirection) SpanStyleKt.lerpDiscrete(f, TextDirection.m4459boximpl(paragraphStyle.m4163getTextDirections_7Xco()), TextDirection.m4459boximpl(paragraphStyle2.m4163getTextDirections_7Xco()))).value;
        long jM4195lerpTextUnitInheritableC3pnCVY = SpanStyleKt.m4195lerpTextUnitInheritableC3pnCVY(paragraphStyle.m4159getLineHeightXSAIIZE(), paragraphStyle2.m4159getLineHeightXSAIIZE(), f);
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent == null) {
            textIndent = TextIndent.Companion.getNone();
        }
        TextIndent textIndent2 = paragraphStyle2.getTextIndent();
        if (textIndent2 == null) {
            textIndent2 = TextIndent.Companion.getNone();
        }
        TextIndent textIndentLerp = TextIndentKt.lerp(textIndent, textIndent2, f);
        PlatformParagraphStyle platformStyle = paragraphStyle.getPlatformStyle();
        PlatformParagraphStyle platformStyle2 = paragraphStyle2.getPlatformStyle();
        if (platformStyle == null && platformStyle2 == null) {
            platformParagraphStyleLerp = null;
        } else {
            if (platformStyle == null) {
                platformStyle = PlatformParagraphStyle.Companion.getDefault();
            }
            if (platformStyle2 == null) {
                platformStyle2 = PlatformParagraphStyle.Companion.getDefault();
            }
            platformParagraphStyleLerp = AndroidTextStyle_androidKt.lerp(platformStyle, platformStyle2, f);
        }
        return new ParagraphStyle(i, i2, jM4195lerpTextUnitInheritableC3pnCVY, textIndentLerp, platformParagraphStyleLerp, (LineHeightStyle) SpanStyleKt.lerpDiscrete(f, paragraphStyle.getLineHeightStyle(), paragraphStyle2.getLineHeightStyle()), ((LineBreak) SpanStyleKt.lerpDiscrete(f, LineBreak.m4406boximpl(paragraphStyle.m4158getLineBreakrAG3T2k()), LineBreak.m4406boximpl(paragraphStyle2.m4158getLineBreakrAG3T2k()))).mask, ((Hyphens) SpanStyleKt.lerpDiscrete(f, Hyphens.m4401boximpl(paragraphStyle.m4156getHyphensvmbZdU8()), Hyphens.m4401boximpl(paragraphStyle2.m4156getHyphensvmbZdU8()))).value, (TextMotion) SpanStyleKt.lerpDiscrete(f, paragraphStyle.getTextMotion(), paragraphStyle2.getTextMotion()));
    }

    public static final ParagraphStyle resolveParagraphStyleDefaults(ParagraphStyle paragraphStyle, LayoutDirection layoutDirection) {
        int iM4161getTextAligne0LSkKk = paragraphStyle.m4161getTextAligne0LSkKk();
        TextAlign.Companion companion = TextAlign.Companion;
        int iM4457getStarte0LSkKk = iM4161getTextAligne0LSkKk == companion.m4458getUnspecifiede0LSkKk() ? companion.m4457getStarte0LSkKk() : paragraphStyle.m4161getTextAligne0LSkKk();
        int iM4250resolveTextDirectionIhaHGbI = TextStyleKt.m4250resolveTextDirectionIhaHGbI(layoutDirection, paragraphStyle.m4163getTextDirections_7Xco());
        long jM4159getLineHeightXSAIIZE = paragraphStyle.m4159getLineHeightXSAIIZE();
        TextUnit.Companion companion2 = TextUnit.Companion;
        long jM4159getLineHeightXSAIIZE2 = (jM4159getLineHeightXSAIIZE & 1095216660480L) == 0 ? DefaultLineHeight : paragraphStyle.m4159getLineHeightXSAIIZE();
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent == null) {
            textIndent = TextIndent.Companion.getNone();
        }
        TextIndent textIndent2 = textIndent;
        PlatformParagraphStyle platformStyle = paragraphStyle.getPlatformStyle();
        LineHeightStyle lineHeightStyle = paragraphStyle.getLineHeightStyle();
        int iM4158getLineBreakrAG3T2k = paragraphStyle.m4158getLineBreakrAG3T2k();
        LineBreak.Companion companion3 = LineBreak.Companion;
        int iM4414getSimplerAG3T2k = iM4158getLineBreakrAG3T2k == companion3.m4415getUnspecifiedrAG3T2k() ? companion3.m4414getSimplerAG3T2k() : paragraphStyle.m4158getLineBreakrAG3T2k();
        int iM4156getHyphensvmbZdU8 = paragraphStyle.m4156getHyphensvmbZdU8();
        Hyphens.Companion companion4 = Hyphens.Companion;
        int iM4404getNonevmbZdU8 = iM4156getHyphensvmbZdU8 == companion4.m4405getUnspecifiedvmbZdU8() ? companion4.m4404getNonevmbZdU8() : paragraphStyle.m4156getHyphensvmbZdU8();
        TextMotion textMotion = paragraphStyle.getTextMotion();
        if (textMotion == null) {
            textMotion = TextMotion.Companion.getStatic();
        }
        return new ParagraphStyle(iM4457getStarte0LSkKk, iM4250resolveTextDirectionIhaHGbI, jM4159getLineHeightXSAIIZE2, textIndent2, platformStyle, lineHeightStyle, iM4414getSimplerAG3T2k, iM4404getNonevmbZdU8, textMotion);
    }
}
