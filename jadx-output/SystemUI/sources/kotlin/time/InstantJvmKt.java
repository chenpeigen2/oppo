package kotlin.time;

import kotlin.internal.PlatformImplementationsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class InstantJvmKt {
    private static final Clock systemClock = PlatformImplementationsKt.IMPLEMENTATIONS.getSystemClock();

    private static /* synthetic */ void getSystemClock$annotations() {
    }

    public static final Object serializedInstant(Instant instant) {
        return new InstantSerialized(instant.getNanosecondsOfSecond(), instant.getEpochSeconds());
    }

    public static final Instant systemClockNow() {
        return systemClock.now();
    }
}
