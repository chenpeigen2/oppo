package com.android.systemui.media.remedia.shared.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface MediaSessionState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Buffering implements MediaSessionState {
        public static final Buffering INSTANCE = new Buffering();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Buffering);
        }

        public final int hashCode() {
            return 693029931;
        }

        public String toString() {
            return "Buffering";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Paused implements MediaSessionState {
        public static final Paused INSTANCE = new Paused();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Paused);
        }

        public final int hashCode() {
            return 801922373;
        }

        public String toString() {
            return "Paused";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Playing implements MediaSessionState {
        public static final Playing INSTANCE = new Playing();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Playing);
        }

        public final int hashCode() {
            return -613576969;
        }

        public String toString() {
            return "Playing";
        }
    }
}
