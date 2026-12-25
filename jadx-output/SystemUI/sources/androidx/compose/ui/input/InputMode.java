package androidx.compose.ui.input;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class InputMode {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        /* renamed from: getKeyboard-aOaMEAU, reason: not valid java name */
        public final int m3380getKeyboardaOaMEAU() {
            return 2;
        }

        /* renamed from: getTouch-aOaMEAU, reason: not valid java name */
        public final int m3381getTouchaOaMEAU() {
            return 1;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3379toStringimpl(int i) {
        return i == 1 ? "Touch" : i == 2 ? "Keyboard" : "Error";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof InputMode) && this.value == ((InputMode) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m3379toStringimpl(this.value);
    }
}
