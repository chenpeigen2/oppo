package com.android.systemui.dreams.ui.viewmodel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface DreamSetupEvent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Dismiss implements DreamSetupEvent {
        public static final Dismiss INSTANCE = new Dismiss();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Dismiss);
        }

        public final int hashCode() {
            return 452755735;
        }

        public String toString() {
            return "Dismiss";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotNow implements DreamSetupEvent {
        public static final NotNow INSTANCE = new NotNow();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NotNow);
        }

        public final int hashCode() {
            return 306437846;
        }

        public String toString() {
            return "NotNow";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SetUp implements DreamSetupEvent {
        public static final SetUp INSTANCE = new SetUp();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SetUp);
        }

        public final int hashCode() {
            return 1122583658;
        }

        public String toString() {
            return "SetUp";
        }
    }
}
