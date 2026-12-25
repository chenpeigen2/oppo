package com.android.systemui.authentication.shared.model;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AuthenticationWipeModel {
    public final int failedAttempts;
    public final int remainingAttempts;
    private final WipeTarget wipeTarget;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class WipeTarget {
        public final int messageIdForAlmostWipe;
        public final int messageIdForWipe;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ManagedProfile extends WipeTarget {
            public static final ManagedProfile INSTANCE = new ManagedProfile(R.string.kg_failed_attempts_almost_at_erase_profile, R.string.kg_failed_attempts_now_erasing_profile);

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof ManagedProfile);
            }

            public final int hashCode() {
                return -1539762587;
            }

            public String toString() {
                return "ManagedProfile";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class User extends WipeTarget {
            public static final User INSTANCE = new User(R.string.kg_failed_attempts_almost_at_erase_user, R.string.kg_failed_attempts_now_erasing_user);

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof User);
            }

            public final int hashCode() {
                return -1642015002;
            }

            public String toString() {
                return "User";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class WholeDevice extends WipeTarget {
            public static final WholeDevice INSTANCE = new WholeDevice(R.string.kg_failed_attempts_almost_at_wipe, R.string.kg_failed_attempts_now_wiping);

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof WholeDevice);
            }

            public final int hashCode() {
                return 744290162;
            }

            public String toString() {
                return "WholeDevice";
            }
        }

        public WipeTarget(int i, int i2) {
            this.messageIdForAlmostWipe = i;
            this.messageIdForWipe = i2;
        }

        public final int getMessageIdForAlmostWipe() {
            return this.messageIdForAlmostWipe;
        }

        public final int getMessageIdForWipe() {
            return this.messageIdForWipe;
        }
    }

    public AuthenticationWipeModel(WipeTarget wipeTarget, int i, int i2) {
        this.wipeTarget = wipeTarget;
        this.failedAttempts = i;
        this.remainingAttempts = i2;
    }

    public final WipeTarget component1() {
        return this.wipeTarget;
    }

    public final AuthenticationWipeModel copy(WipeTarget wipeTarget, int i, int i2) {
        return new AuthenticationWipeModel(wipeTarget, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationWipeModel)) {
            return false;
        }
        AuthenticationWipeModel authenticationWipeModel = (AuthenticationWipeModel) obj;
        return Intrinsics.areEqual(this.wipeTarget, authenticationWipeModel.wipeTarget) && this.failedAttempts == authenticationWipeModel.failedAttempts && this.remainingAttempts == authenticationWipeModel.remainingAttempts;
    }

    public final int getFailedAttempts() {
        return this.failedAttempts;
    }

    public final int getRemainingAttempts() {
        return this.remainingAttempts;
    }

    public final WipeTarget getWipeTarget() {
        return this.wipeTarget;
    }

    public final int hashCode() {
        return Integer.hashCode(this.remainingAttempts) + MonoSpline$$ExternalSyntheticOutline0.m(this.failedAttempts, this.wipeTarget.hashCode() * 31, 31);
    }

    public String toString() {
        WipeTarget wipeTarget = this.wipeTarget;
        StringBuilder sb = new StringBuilder("AuthenticationWipeModel(wipeTarget=");
        sb.append(wipeTarget);
        sb.append(", failedAttempts=");
        sb.append(this.failedAttempts);
        sb.append(", remainingAttempts=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.remainingAttempts, ")", sb);
    }
}
