package androidx.compose.foundation.style;

import androidx.compose.foundation.style.Style;
import java.util.Arrays;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class StyleKt {
    public static final Style Style(Style style, Style style2, Style style3) {
        Style.Companion companion = Style.Companion;
        if (style == companion) {
            return Style(style2, style3);
        }
        if (style2 == companion) {
            return Style(style, style3);
        }
        if (style3 == companion) {
            return Style(style, style2);
        }
        boolean z = style instanceof CombinedStyle;
        if (z && (style2 instanceof CombinedStyle) && (style3 instanceof CombinedStyle)) {
            SpreadBuilder spreadBuilder = new SpreadBuilder(3);
            spreadBuilder.addSpread(((CombinedStyle) style).getStyles());
            spreadBuilder.addSpread(((CombinedStyle) style2).getStyles());
            spreadBuilder.addSpread(((CombinedStyle) style3).getStyles());
            return Style((Style[]) spreadBuilder.list.toArray(new Style[spreadBuilder.list.size()]));
        }
        if (z && (style2 instanceof CombinedStyle)) {
            SpreadBuilder spreadBuilder2 = new SpreadBuilder(3);
            spreadBuilder2.addSpread(((CombinedStyle) style).getStyles());
            spreadBuilder2.addSpread(((CombinedStyle) style2).getStyles());
            spreadBuilder2.add(style3);
            return Style((Style[]) spreadBuilder2.list.toArray(new Style[spreadBuilder2.list.size()]));
        }
        if (z && (style3 instanceof CombinedStyle)) {
            SpreadBuilder spreadBuilder3 = new SpreadBuilder(3);
            spreadBuilder3.addSpread(((CombinedStyle) style).getStyles());
            spreadBuilder3.add(style2);
            spreadBuilder3.addSpread(((CombinedStyle) style3).getStyles());
            return Style((Style[]) spreadBuilder3.list.toArray(new Style[spreadBuilder3.list.size()]));
        }
        boolean z2 = style2 instanceof CombinedStyle;
        if (z2 && (style3 instanceof CombinedStyle)) {
            SpreadBuilder spreadBuilder4 = new SpreadBuilder(3);
            spreadBuilder4.add(style);
            spreadBuilder4.addSpread(((CombinedStyle) style2).getStyles());
            spreadBuilder4.addSpread(((CombinedStyle) style3).getStyles());
            return Style((Style[]) spreadBuilder4.list.toArray(new Style[spreadBuilder4.list.size()]));
        }
        if (z) {
            SpreadBuilder spreadBuilder5 = new SpreadBuilder(3);
            spreadBuilder5.addSpread(((CombinedStyle) style).getStyles());
            spreadBuilder5.add(style2);
            spreadBuilder5.add(style3);
            return Style((Style[]) spreadBuilder5.list.toArray(new Style[spreadBuilder5.list.size()]));
        }
        if (z2) {
            SpreadBuilder spreadBuilder6 = new SpreadBuilder(3);
            spreadBuilder6.add(style);
            spreadBuilder6.addSpread(((CombinedStyle) style2).getStyles());
            spreadBuilder6.add(style3);
            return Style((Style[]) spreadBuilder6.list.toArray(new Style[spreadBuilder6.list.size()]));
        }
        if (!(style3 instanceof CombinedStyle)) {
            return Style(style, style2, style3);
        }
        SpreadBuilder spreadBuilder7 = new SpreadBuilder(3);
        spreadBuilder7.add(style);
        spreadBuilder7.add(style2);
        spreadBuilder7.addSpread(((CombinedStyle) style3).getStyles());
        return Style((Style[]) spreadBuilder7.list.toArray(new Style[spreadBuilder7.list.size()]));
    }

    public static final Style then(Style style, Style style2) {
        return Style(style, style2);
    }

    public static final Style Style(Style style, Style style2) {
        Style.Companion companion = Style.Companion;
        if (style == companion) {
            return style2;
        }
        if (style2 == companion) {
            return style;
        }
        boolean z = style instanceof CombinedStyle;
        if (z && (style2 instanceof CombinedStyle)) {
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.addSpread(((CombinedStyle) style).getStyles());
            spreadBuilder.addSpread(((CombinedStyle) style2).getStyles());
            return Style((Style[]) spreadBuilder.list.toArray(new Style[spreadBuilder.list.size()]));
        }
        if (z) {
            SpreadBuilder spreadBuilder2 = new SpreadBuilder(2);
            spreadBuilder2.addSpread(((CombinedStyle) style).getStyles());
            spreadBuilder2.add(style2);
            return Style((Style[]) spreadBuilder2.list.toArray(new Style[spreadBuilder2.list.size()]));
        }
        if (style2 instanceof CombinedStyle) {
            SpreadBuilder spreadBuilder3 = new SpreadBuilder(2);
            spreadBuilder3.add(style);
            spreadBuilder3.addSpread(((CombinedStyle) style2).getStyles());
            return Style((Style[]) spreadBuilder3.list.toArray(new Style[spreadBuilder3.list.size()]));
        }
        return new CombinedStyle(style, style2);
    }

    public static final Style Style(Style... styleArr) {
        int i = 0;
        for (Style style : styleArr) {
            if (style == Style.Companion) {
                int i2 = 0;
                for (Style style2 : styleArr) {
                    if (style2 != Style.Companion) {
                        i2++;
                    }
                }
                if (i2 == 0) {
                    return Style.Companion;
                }
                if (i2 != 1) {
                    Style[] styleArr2 = new Style[i2];
                    int length = styleArr.length;
                    int i3 = 0;
                    while (i < length) {
                        Style style3 = styleArr[i];
                        if (style3 != Style.Companion) {
                            styleArr2[i3] = style3;
                            i3++;
                        }
                        i++;
                    }
                    return new CombinedStyle((Style[]) Arrays.copyOf(styleArr2, i2));
                }
                int length2 = styleArr.length;
                while (i < length2) {
                    Style style4 = styleArr[i];
                    if (style4 != Style.Companion) {
                        return style4;
                    }
                    i++;
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array contains no element matching the predicate.");
                return null;
            }
        }
        return new CombinedStyle((Style[]) Arrays.copyOf(styleArr, styleArr.length));
    }
}
