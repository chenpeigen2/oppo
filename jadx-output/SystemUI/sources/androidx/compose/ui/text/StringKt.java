package androidx.compose.ui.text;

import androidx.compose.ui.text.intl.Locale;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.platform.AndroidStringDelegate;
import androidx.compose.ui.text.platform.AndroidStringDelegate_androidKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class StringKt {
    private static final PlatformStringDelegate stringDelegate = AndroidStringDelegate_androidKt.ActualStringDelegate();

    public static final String capitalize(String str, LocaleList localeList) {
        return capitalize(str, localeList.isEmpty() ? Locale.Companion.getCurrent() : localeList.get(0));
    }

    public static final String decapitalize(String str, LocaleList localeList) {
        return decapitalize(str, localeList.isEmpty() ? Locale.Companion.getCurrent() : localeList.get(0));
    }

    public static final String toLowerCase(String str, LocaleList localeList) {
        return toLowerCase(str, localeList.isEmpty() ? Locale.Companion.getCurrent() : localeList.get(0));
    }

    public static final String toUpperCase(String str, LocaleList localeList) {
        return toUpperCase(str, localeList.isEmpty() ? Locale.Companion.getCurrent() : localeList.get(0));
    }

    public static final String capitalize(String str, Locale locale) {
        return ((AndroidStringDelegate) stringDelegate).capitalize(str, locale);
    }

    public static final String decapitalize(String str, Locale locale) {
        return ((AndroidStringDelegate) stringDelegate).decapitalize(str, locale);
    }

    public static final String toLowerCase(String str, Locale locale) {
        return ((AndroidStringDelegate) stringDelegate).toLowerCase(str, locale);
    }

    public static final String toUpperCase(String str, Locale locale) {
        return ((AndroidStringDelegate) stringDelegate).toUpperCase(str, locale);
    }
}
