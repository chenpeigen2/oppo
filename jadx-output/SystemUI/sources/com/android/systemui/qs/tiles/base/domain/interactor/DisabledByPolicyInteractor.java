package com.android.systemui.qs.tiles.base.domain.interactor;

import android.os.UserHandle;
import com.android.settingslib.RestrictedLockUtils;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface DisabledByPolicyInteractor {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PolicyResult {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class TileDisabled implements PolicyResult {
            private final RestrictedLockUtils.EnforcedAdmin admin;

            public TileDisabled(RestrictedLockUtils.EnforcedAdmin enforcedAdmin) {
                this.admin = enforcedAdmin;
            }

            public final RestrictedLockUtils.EnforcedAdmin component1() {
                return this.admin;
            }

            public final TileDisabled copy(RestrictedLockUtils.EnforcedAdmin enforcedAdmin) {
                return new TileDisabled(enforcedAdmin);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof TileDisabled) && Intrinsics.areEqual(this.admin, ((TileDisabled) obj).admin);
            }

            public final RestrictedLockUtils.EnforcedAdmin getAdmin() {
                return this.admin;
            }

            public final int hashCode() {
                return this.admin.hashCode();
            }

            public String toString() {
                return "TileDisabled(admin=" + this.admin + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class TileEnabled implements PolicyResult {
            public static final TileEnabled INSTANCE = new TileEnabled();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof TileEnabled);
            }

            public final int hashCode() {
                return -1667683822;
            }

            public String toString() {
                return "TileEnabled";
            }
        }
    }

    boolean handlePolicyResult(PolicyResult policyResult);

    Object isDisabled(UserHandle userHandle, String str, Continuation continuation);
}
