package com.android.systemui.statusbar.policy.data.repository;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DeviceProvisioningRepository {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ProvisionedTimestamp {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class AtInstant extends ProvisionedTimestamp {
            private final Instant instant;

            public AtInstant(Instant instant) {
                this.instant = instant;
            }

            public final Instant component1() {
                return this.instant;
            }

            public final AtInstant copy(Instant instant) {
                return new AtInstant(instant);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof AtInstant) && Intrinsics.areEqual(this.instant, ((AtInstant) obj).instant);
            }

            public final Instant getInstant() {
                return this.instant;
            }

            public final int hashCode() {
                return this.instant.hashCode();
            }

            public String toString() {
                return "AtInstant(instant=" + this.instant + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class NotProvisioned extends ProvisionedTimestamp {
            public static final NotProvisioned INSTANCE = new NotProvisioned();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Unknown extends ProvisionedTimestamp {
            public static final Unknown INSTANCE = new Unknown();
        }
    }

    ProvisionedTimestamp getProvisionedTimestamp();

    Flow isDeviceProvisioned();
}
