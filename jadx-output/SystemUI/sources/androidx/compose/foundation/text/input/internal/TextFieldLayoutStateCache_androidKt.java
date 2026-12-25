package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.text.intl.Locale;
import androidx.compose.ui.text.style.TextDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldLayoutStateCache_androidKt {
    public static final int resolveTextDirectionForKeyboardTypePhone(Locale locale) {
        byte bResolve = DigitDirectionalityApi28.INSTANCE.resolve(locale);
        return (bResolve == 1 || bResolve == 2) ? TextDirection.Companion.m4465getRtls_7Xco() : TextDirection.Companion.m4464getLtrs_7Xco();
    }
}
