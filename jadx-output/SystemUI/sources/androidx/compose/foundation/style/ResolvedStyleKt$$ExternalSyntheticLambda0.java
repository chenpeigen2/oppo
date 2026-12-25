package androidx.compose.foundation.style;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.TextUnitKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ResolvedStyleKt$$ExternalSyntheticLambda0 implements Style {
    @Override // androidx.compose.foundation.style.Style
    public final void applyStyle(StyleScope styleScope) {
        long sp = TextUnitKt.getSp(14);
        ResolvedStyle resolvedStyle = (ResolvedStyle) styleScope;
        resolvedStyle.flags |= 32;
        resolvedStyle.fontSize = sp;
        long sp2 = TextUnitKt.getSp(0);
        resolvedStyle.flags |= 32;
        resolvedStyle.letterSpacing = sp2;
        resolvedStyle.m644contentColor8_81llA(Color.Companion.m3018getBlack0d7_KjU());
        resolvedStyle.fontWeight(FontWeight.Companion.getNormal());
        int iM4279getNormal_LCdwA = FontStyle.Companion.m4279getNormal_LCdwA();
        resolvedStyle.flags |= 32;
        resolvedStyle.textEnums = ((iM4279getNormal_LCdwA | 2) & 3) | (resolvedStyle.textEnums & (-4));
        int iM4282getAllGVVA2EU = FontSynthesis.Companion.m4282getAllGVVA2EU();
        resolvedStyle.flags |= 32;
        resolvedStyle.textEnums = (((iM4282getAllGVVA2EU & 7) | 8) << 10) | resolvedStyle.textEnums;
        resolvedStyle.fontFamily(FontFamily.Companion.getDefault());
        float fM4394getNoney9eOQZs = BaselineShift.Companion.m4394getNoney9eOQZs();
        resolvedStyle.flags |= 32;
        resolvedStyle.baselineShift = fM4394getNoney9eOQZs;
        resolvedStyle.textDecoration(TextDecoration.Companion.getNone());
    }
}
