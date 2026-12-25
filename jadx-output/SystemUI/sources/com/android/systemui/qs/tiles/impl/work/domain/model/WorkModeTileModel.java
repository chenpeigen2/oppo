package com.android.systemui.qs.tiles.impl.work.domain.model;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface WorkModeTileModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HasActiveProfile implements WorkModeTileModel {
        public final boolean isEnabled;

        public HasActiveProfile(boolean z) {
            this.isEnabled = z;
        }

        public final HasActiveProfile copy(boolean z) {
            return new HasActiveProfile(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof HasActiveProfile) && this.isEnabled == ((HasActiveProfile) obj).isEnabled;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isEnabled);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("HasActiveProfile(isEnabled=", ")", this.isEnabled);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoActiveProfile implements WorkModeTileModel {
        public static final NoActiveProfile INSTANCE = new NoActiveProfile();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NoActiveProfile);
        }

        public final int hashCode() {
            return -872501935;
        }

        public String toString() {
            return "NoActiveProfile";
        }
    }
}
