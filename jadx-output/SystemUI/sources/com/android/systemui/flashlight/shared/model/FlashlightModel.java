package com.android.systemui.flashlight.shared.model;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FlashlightModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface Available extends FlashlightModel {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Binary implements Available {
            public final boolean enabled;

            public Binary(boolean z) {
                this.enabled = z;
            }

            public final Binary copy(boolean z) {
                return new Binary(z);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Binary) && this.enabled == ((Binary) obj).enabled;
            }

            @Override // com.android.systemui.flashlight.shared.model.FlashlightModel.Available
            public boolean getEnabled() {
                return this.enabled;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.enabled);
            }

            public String toString() {
                return OplusLockIconView$$ExternalSyntheticOutline0.m("Binary(enabled=", ")", this.enabled);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Level implements Available {
            public final boolean enabled;
            public final int level;
            public final int max;

            public Level(int i, int i2, boolean z) {
                this.enabled = z;
                this.level = i;
                this.max = i2;
            }

            public final Level copy(boolean z, int i, int i2) {
                return new Level(i, i2, z);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Level)) {
                    return false;
                }
                Level level = (Level) obj;
                return this.enabled == level.enabled && this.level == level.level && this.max == level.max;
            }

            @Override // com.android.systemui.flashlight.shared.model.FlashlightModel.Available
            public boolean getEnabled() {
                return this.enabled;
            }

            public final int getLevel() {
                return this.level;
            }

            public final int getMax() {
                return this.max;
            }

            public final int hashCode() {
                return Integer.hashCode(this.max) + MonoSpline$$ExternalSyntheticOutline0.m(this.level, Boolean.hashCode(this.enabled) * 31, 31);
            }

            public String toString() {
                return SurfaceContainer$$ExternalSyntheticOutline0.m(this.max, ")", OplusLockIconView$$ExternalSyntheticOutline0.m("Level(enabled=", this.level, ", level=", ", max=", this.enabled));
            }
        }

        boolean getEnabled();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Unavailable extends FlashlightModel {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface Temporarily extends Unavailable {

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* loaded from: classes6.dex */
            public final class CameraInUse implements Temporarily {
                public static final CameraInUse INSTANCE = new CameraInUse();

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof CameraInUse);
                }

                public final int hashCode() {
                    return -579493649;
                }

                public String toString() {
                    return "CameraInUse";
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* loaded from: classes2.dex */
            public final class Loading implements Temporarily {
                public static final Loading INSTANCE = new Loading();

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof Loading);
                }

                public final int hashCode() {
                    return -1746510546;
                }

                public String toString() {
                    return "Loading";
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* loaded from: classes6.dex */
            public final class NotFound implements Temporarily {
                public static final NotFound INSTANCE = new NotFound();

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof NotFound);
                }

                public final int hashCode() {
                    return 1399835325;
                }

                public String toString() {
                    return "NotFound";
                }
            }
        }
    }
}
