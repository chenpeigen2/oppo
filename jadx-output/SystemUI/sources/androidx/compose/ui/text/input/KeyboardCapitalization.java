package androidx.compose.ui.text.input;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyboardCapitalization {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getCharacters-IUNYP9k$annotations, reason: not valid java name */
        public static /* synthetic */ void m4327getCharactersIUNYP9k$annotations() {
        }

        /* renamed from: getNone-IUNYP9k$annotations, reason: not valid java name */
        public static /* synthetic */ void m4328getNoneIUNYP9k$annotations() {
        }

        /* renamed from: getSentences-IUNYP9k$annotations, reason: not valid java name */
        public static /* synthetic */ void m4329getSentencesIUNYP9k$annotations() {
        }

        /* renamed from: getUnspecified-IUNYP9k$annotations, reason: not valid java name */
        public static /* synthetic */ void m4330getUnspecifiedIUNYP9k$annotations() {
        }

        /* renamed from: getWords-IUNYP9k$annotations, reason: not valid java name */
        public static /* synthetic */ void m4331getWordsIUNYP9k$annotations() {
        }

        /* renamed from: getCharacters-IUNYP9k, reason: not valid java name */
        public final int m4332getCharactersIUNYP9k() {
            return 1;
        }

        /* renamed from: getNone-IUNYP9k, reason: not valid java name */
        public final int m4333getNoneIUNYP9k() {
            return 0;
        }

        /* renamed from: getSentences-IUNYP9k, reason: not valid java name */
        public final int m4334getSentencesIUNYP9k() {
            return 3;
        }

        /* renamed from: getUnspecified-IUNYP9k, reason: not valid java name */
        public final int m4335getUnspecifiedIUNYP9k() {
            return -1;
        }

        /* renamed from: getWords-IUNYP9k, reason: not valid java name */
        public final int m4336getWordsIUNYP9k() {
            return 2;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4326toStringimpl(int i) {
        return i == -1 ? "Unspecified" : i == 0 ? "None" : i == 1 ? "Characters" : i == 2 ? "Words" : i == 3 ? "Sentences" : "Invalid";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof KeyboardCapitalization) && this.value == ((KeyboardCapitalization) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m4326toStringimpl(this.value);
    }
}
