package com.android.systemui.statusbar.notification.domain.model;

import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface TopPinnedState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class NothingPinned implements TopPinnedState {
        public static final NothingPinned INSTANCE = new NothingPinned();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NothingPinned);
        }

        public final int hashCode() {
            return -1049767245;
        }

        public String toString() {
            return "NothingPinned";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Pinned implements TopPinnedState {
        private final String key;
        private final PinnedStatus status;

        public Pinned(String str, PinnedStatus pinnedStatus) {
            this.key = str;
            this.status = pinnedStatus;
            if (pinnedStatus.isPinned()) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            throw null;
        }

        public final String component1() {
            return this.key;
        }

        public final PinnedStatus component2() {
            return this.status;
        }

        public final Pinned copy(String str, PinnedStatus pinnedStatus) {
            return new Pinned(str, pinnedStatus);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pinned)) {
                return false;
            }
            Pinned pinned = (Pinned) obj;
            return Intrinsics.areEqual(this.key, pinned.key) && this.status == pinned.status;
        }

        public final String getKey() {
            return this.key;
        }

        public final PinnedStatus getStatus() {
            return this.status;
        }

        public final int hashCode() {
            return this.status.hashCode() + (this.key.hashCode() * 31);
        }

        public String toString() {
            return "Pinned(key=" + this.key + ", status=" + this.status + ")";
        }
    }
}
