package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.properties.NotNullVar$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MultiParagraphLayoutCacheKt {
    public static final long DefaultFontSize = TextUnitKt.getSp(14);

    /* renamed from: access$times-NB67dxo, reason: not valid java name */
    public static final long m936access$timesNB67dxo(long j, long j2) {
        if (!TextUnit.m4586isEmimpl(j2)) {
            throw new IllegalArgumentException("The multiplier must be in em, but was " + ((Object) TextUnit.m4587toStringimpl(j2)) + '.');
        }
        if (TextUnit.m4586isEmimpl(j)) {
            NotNullVar$$ExternalSyntheticBUOutline0.m("Cannot convert Em to Px when style.fontSize is Em (", TextUnit.m4587toStringimpl(j2), "). Please declare the style.fontSize with Sp units instead.");
            return 0L;
        }
        long j3 = j & 1095216660480L;
        if (j3 != 0) {
            float fM4585getValueimpl = TextUnit.m4585getValueimpl(j2);
            TextUnitKt.m4590checkArithmeticR2X_6o(j);
            return TextUnitKt.pack(TextUnit.m4585getValueimpl(j) * fM4585getValueimpl, j3);
        }
        float fM4585getValueimpl2 = TextUnit.m4585getValueimpl(j2);
        long j4 = DefaultFontSize;
        TextUnitKt.m4590checkArithmeticR2X_6o(j4);
        return TextUnitKt.pack(TextUnit.m4585getValueimpl(j4) * fM4585getValueimpl2, j4 & 1095216660480L);
    }
}
