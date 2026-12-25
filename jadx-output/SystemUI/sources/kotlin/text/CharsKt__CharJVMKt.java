package kotlin.text;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.util.Locale;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class CharsKt__CharJVMKt {
    public static void checkRadix(int i) {
        if (2 > i || i >= 37) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "radix ", " was not in valid range ");
            sbM.append(new IntRange(2, 36, 1));
            throw new IllegalArgumentException(sbM.toString());
        }
    }

    public static final CharCategory getCategory(char c) {
        return CharCategory.Companion.valueOf(Character.getType(c));
    }

    public static final CharDirectionality getDirectionality(char c) {
        return CharDirectionality.Companion.valueOf(Character.getDirectionality(c));
    }

    public static boolean isWhitespace(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static String lowercase(char c, Locale locale) {
        return String.valueOf(c).toLowerCase(locale);
    }

    public static String titlecase(char c, Locale locale) {
        String strUppercase = uppercase(c, locale);
        if (strUppercase.length() > 1) {
            if (c != 329) {
                return strUppercase.charAt(0) + strUppercase.substring(1).toLowerCase(Locale.ROOT);
            }
        } else if (strUppercase.equals(String.valueOf(c).toUpperCase(Locale.ROOT))) {
            return String.valueOf(Character.toTitleCase(c));
        }
        return strUppercase;
    }

    public static final String uppercase(char c, Locale locale) {
        return String.valueOf(c).toUpperCase(locale);
    }
}
