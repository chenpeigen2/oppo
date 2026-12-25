package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.Roundable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MagneticRoundableTarget {
    public static final Companion Companion = new Companion();
    private static final MagneticRoundableTarget Empty = new MagneticRoundableTarget(null, null);
    private final MagneticRowListener magneticRowListener;
    private final Roundable roundable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MagneticRoundableTarget getEmpty() {
            return MagneticRoundableTarget.Empty;
        }
    }

    public MagneticRoundableTarget(Roundable roundable, MagneticRowListener magneticRowListener) {
        this.roundable = roundable;
        this.magneticRowListener = magneticRowListener;
    }

    public final Roundable component1() {
        return this.roundable;
    }

    public final MagneticRowListener component2() {
        return this.magneticRowListener;
    }

    public final MagneticRoundableTarget copy(Roundable roundable, MagneticRowListener magneticRowListener) {
        return new MagneticRoundableTarget(roundable, magneticRowListener);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagneticRoundableTarget)) {
            return false;
        }
        MagneticRoundableTarget magneticRoundableTarget = (MagneticRoundableTarget) obj;
        return Intrinsics.areEqual(this.roundable, magneticRoundableTarget.roundable) && Intrinsics.areEqual(this.magneticRowListener, magneticRoundableTarget.magneticRowListener);
    }

    public final MagneticRowListener getMagneticRowListener() {
        return this.magneticRowListener;
    }

    public final Roundable getRoundable() {
        return this.roundable;
    }

    public final int hashCode() {
        Roundable roundable = this.roundable;
        int iHashCode = (roundable == null ? 0 : roundable.hashCode()) * 31;
        MagneticRowListener magneticRowListener = this.magneticRowListener;
        return iHashCode + (magneticRowListener != null ? magneticRowListener.hashCode() : 0);
    }

    public String toString() {
        return "MagneticRoundableTarget(roundable=" + this.roundable + ", magneticRowListener=" + this.magneticRowListener + ")";
    }
}
