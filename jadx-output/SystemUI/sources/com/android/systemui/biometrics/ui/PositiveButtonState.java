package com.android.systemui.biometrics.ui;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PositiveButtonState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Confirm extends PositiveButtonState {
        public static final Confirm INSTANCE = new Confirm();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Confirm);
        }

        public final int hashCode() {
            return -850621998;
        }

        public String toString() {
            return "Confirm";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Gone extends PositiveButtonState {
        public static final Gone INSTANCE = new Gone();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Gone);
        }

        public final int hashCode() {
            return 364119757;
        }

        public String toString() {
            return "Gone";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TryAgain extends PositiveButtonState {
        public static final TryAgain INSTANCE = new TryAgain();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof TryAgain);
        }

        public final int hashCode() {
            return 1906711955;
        }

        public String toString() {
            return "TryAgain";
        }
    }
}
