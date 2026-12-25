package androidx.sqlite.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SQLStatementParserKt {
    public static final String getStatementPrefix(String str) {
        int i;
        int length = str.length() - 2;
        int i2 = -1;
        if (length >= 0) {
            int iIndexOf$default = 0;
            loop0: while (iIndexOf$default < length) {
                char cCharAt = str.charAt(iIndexOf$default);
                if (Intrinsics.compare((int) cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iIndexOf$default2 = iIndexOf$default + 1;
                            if (str.charAt(iIndexOf$default2) == '*') {
                                do {
                                    iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, '*', iIndexOf$default2 + 1, false, 4);
                                    if (iIndexOf$default2 >= 0) {
                                        i = iIndexOf$default2 + 1;
                                        if (i >= length) {
                                            break;
                                        }
                                    } else {
                                        break loop0;
                                    }
                                } while (str.charAt(i) != '/');
                                iIndexOf$default = iIndexOf$default2 + 2;
                            }
                        }
                        i2 = iIndexOf$default;
                        break;
                    }
                    if (str.charAt(iIndexOf$default + 1) == '-') {
                        iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '\n', iIndexOf$default + 2, false, 4);
                        if (iIndexOf$default < 0) {
                            break;
                        }
                    } else {
                        i2 = iIndexOf$default;
                        break;
                    }
                }
                iIndexOf$default++;
            }
        }
        if (i2 < 0 || i2 > str.length()) {
            return null;
        }
        return str.substring(i2, Math.min(i2 + 3, str.length()));
    }
}
