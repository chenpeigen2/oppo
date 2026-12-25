package androidx.compose.runtime.tooling;

import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SourceInfoParserState {
    private final String data;
    public int i;

    public SourceInfoParserState(String str) {
        this.data = str;
    }

    public final boolean atEnd() {
        return this.i >= this.data.length();
    }

    public final char current() {
        return this.data.charAt(this.i);
    }

    public final void expect() throws ParseException {
        if (matches(')')) {
            return;
        }
        throwParseError("expected )");
        Regex$$ExternalSyntheticBUOutline0.m$1();
    }

    public final String getData() {
        return this.data;
    }

    public final int getI() {
        return this.i;
    }

    public final boolean matches(char c) {
        return this.i < this.data.length() && this.data.charAt(this.i) == c;
    }

    public final void setI(int i) {
        this.i = i;
    }

    public final void skipUntil(String str) {
        while (this.i < this.data.length() && !StringsKt__StringsKt.contains((CharSequence) str, this.data.charAt(this.i), false)) {
            this.i++;
        }
    }

    public final int takeIntUntil(String str) throws ParseException {
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(takeUntil(str));
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        throwParseError("expected int");
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return 0;
    }

    public final String takeUntil(String str) {
        int i = this.i;
        skipUntil(str);
        int i2 = this.i;
        return i2 > i ? this.data.substring(i, i2) : "";
    }

    public final String takeUntilEnd() {
        String str = this.data;
        return str.substring(this.i, str.length());
    }

    public final Void throwParseError(String str) throws ParseException {
        int iMin = Math.min(this.i, this.data.length());
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Error while parsing source information: ", str, " at ");
        sbM.append(this.data.substring(0, iMin));
        sbM.append('|');
        sbM.append(this.data.substring(iMin));
        throw new ParseException(sbM.toString());
    }
}
