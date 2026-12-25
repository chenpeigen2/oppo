package kotlin.text;

import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class StringsKt__StringBuilderJVMKt extends StringsKt__IndentKt {
    @Deprecated
    public static final Appendable appendln(Appendable appendable) {
        return appendable.append(SystemProperties.LINE_SEPARATOR);
    }

    public static StringBuilder clear(StringBuilder sb) {
        sb.setLength(0);
        return sb;
    }

    @Deprecated
    public static final StringBuilder appendln(StringBuilder sb) {
        sb.append(SystemProperties.LINE_SEPARATOR);
        return sb;
    }
}
