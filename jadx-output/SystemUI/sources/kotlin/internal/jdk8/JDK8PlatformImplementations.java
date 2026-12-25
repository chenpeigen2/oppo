package kotlin.internal.jdk8;

import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.internal.jdk7.JDK7PlatformImplementations;
import kotlin.random.Random;
import kotlin.random.jdk8.PlatformThreadLocalRandom;
import kotlin.ranges.IntRange;
import kotlin.text.MatchGroup;
import kotlin.time.Clock;
import kotlin.time.Instant;
import kotlin.time.jdk8.InstantConversionsJDK8Kt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class JDK8PlatformImplementations extends JDK7PlatformImplementations {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReflectSdkVersion {
        public static final ReflectSdkVersion INSTANCE = new ReflectSdkVersion();
        public static final Integer sdkVersion;

        static {
            Object obj;
            Integer num = null;
            try {
                obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Throwable unused) {
            }
            Integer num2 = obj instanceof Integer ? (Integer) obj : null;
            if (num2 != null && num2.intValue() > 0) {
                num = num2;
            }
            sdkVersion = num;
        }
    }

    @Override // kotlin.internal.PlatformImplementations
    public Random defaultPlatformRandom() {
        Integer num = ReflectSdkVersion.sdkVersion;
        return (num == null || num.intValue() >= 34) ? new PlatformThreadLocalRandom() : super.defaultPlatformRandom();
    }

    @Override // kotlin.internal.PlatformImplementations
    public MatchGroup getMatchResultNamedGroup(MatchResult matchResult, String str) {
        Matcher matcher = matchResult instanceof Matcher ? (Matcher) matchResult : null;
        if (matcher == null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Retrieving groups by name is not supported on this platform.");
            return null;
        }
        IntRange intRange = new IntRange(matcher.start(str), matcher.end(str) - 1, 1);
        if (intRange.getStart().intValue() >= 0) {
            return new MatchGroup(matcher.group(str), intRange);
        }
        return null;
    }

    @Override // kotlin.internal.PlatformImplementations
    public Clock getSystemClock() {
        Integer num = ReflectSdkVersion.sdkVersion;
        if (num == null || num.intValue() >= 26) {
            final int i = 0;
            return new Clock() { // from class: kotlin.internal.jdk8.JDK8PlatformImplementations.getSystemClock.1
                @Override // kotlin.time.Clock
                public final Instant now() {
                    switch (i) {
                        case 0:
                            return InstantConversionsJDK8Kt.toKotlinInstant(java.time.Instant.now());
                        default:
                            return Instant.Companion.fromEpochMilliseconds(System.currentTimeMillis());
                    }
                }
            };
        }
        final int i2 = 1;
        return new Clock() { // from class: kotlin.internal.jdk8.JDK8PlatformImplementations.getSystemClock.1
            @Override // kotlin.time.Clock
            public final Instant now() {
                switch (i2) {
                    case 0:
                        return InstantConversionsJDK8Kt.toKotlinInstant(java.time.Instant.now());
                    default:
                        return Instant.Companion.fromEpochMilliseconds(System.currentTimeMillis());
                }
            }
        };
    }
}
