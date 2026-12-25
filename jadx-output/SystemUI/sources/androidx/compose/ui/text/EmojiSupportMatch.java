package androidx.compose.ui.text;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EmojiSupportMatch {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getAll-_3YsG6Y, reason: not valid java name */
        public final int m4132getAll_3YsG6Y() {
            return 2;
        }

        /* renamed from: getDefault-_3YsG6Y, reason: not valid java name */
        public final int m4133getDefault_3YsG6Y() {
            return 0;
        }

        /* renamed from: getNone-_3YsG6Y, reason: not valid java name */
        public final int m4134getNone_3YsG6Y() {
            return 1;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ EmojiSupportMatch m4130boximpl(int i) {
        EmojiSupportMatch emojiSupportMatch = new EmojiSupportMatch();
        emojiSupportMatch.value = i;
        VarHandle.storeStoreFence();
        return emojiSupportMatch;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4131toStringimpl(int i) {
        return i == 0 ? "EmojiSupportMatch.Default" : i == 1 ? "EmojiSupportMatch.None" : i == 2 ? "EmojiSupportMatch.All" : TransferableContent$Source$$ExternalSyntheticOutline0.m("Invalid(value=", i, ')');
    }

    public final boolean equals(Object obj) {
        return (obj instanceof EmojiSupportMatch) && this.value == ((EmojiSupportMatch) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m4131toStringimpl(this.value);
    }
}
