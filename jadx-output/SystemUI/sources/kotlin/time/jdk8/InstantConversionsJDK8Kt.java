package kotlin.time.jdk8;

import java.time.Instant;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class InstantConversionsJDK8Kt {
    public static final Instant toJavaInstant(kotlin.time.Instant instant) {
        return Instant.ofEpochSecond(instant.getEpochSeconds(), instant.getNanosecondsOfSecond());
    }

    public static final kotlin.time.Instant toKotlinInstant(Instant instant) {
        return kotlin.time.Instant.Companion.fromEpochSeconds(instant.getEpochSecond(), instant.getNano());
    }
}
