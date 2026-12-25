package androidx.compose.foundation.text.input.internal;

import android.icu.text.DecimalFormatSymbols;
import androidx.compose.ui.text.intl.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DigitDirectionalityApi28 {
    public static final DigitDirectionalityApi28 INSTANCE = new DigitDirectionalityApi28();

    public final byte resolve(Locale locale) {
        return Character.getDirectionality(CodepointHelpers_jvmAndAndroidKt.codePointAt(DecimalFormatSymbols.getInstance(locale.getPlatformLocale()).getDigitStrings()[0], 0));
    }
}
