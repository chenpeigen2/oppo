package com.android.systemui.util.policy;

import com.android.settingslib.RestrictedLockUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface PolicyRestriction {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NoRestriction implements PolicyRestriction {
        public static final NoRestriction INSTANCE = new NoRestriction();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NoRestriction);
        }

        public final int hashCode() {
            return 1496833288;
        }

        public String toString() {
            return "NoRestriction";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Restricted implements PolicyRestriction {
        private final RestrictedLockUtils.EnforcedAdmin admin;

        public Restricted(RestrictedLockUtils.EnforcedAdmin enforcedAdmin) {
            this.admin = enforcedAdmin;
        }

        public final RestrictedLockUtils.EnforcedAdmin component1() {
            return this.admin;
        }

        public final Restricted copy(RestrictedLockUtils.EnforcedAdmin enforcedAdmin) {
            return new Restricted(enforcedAdmin);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Restricted) && Intrinsics.areEqual(this.admin, ((Restricted) obj).admin);
        }

        public final RestrictedLockUtils.EnforcedAdmin getAdmin() {
            return this.admin;
        }

        public final int hashCode() {
            return this.admin.hashCode();
        }

        public String toString() {
            return "Restricted(admin=" + this.admin + ")";
        }
    }
}
