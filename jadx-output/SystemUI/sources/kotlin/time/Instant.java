package kotlin.time;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Instant implements Comparable<Instant>, Serializable {
    private final long epochSeconds;
    private final int nanosecondsOfSecond;
    public static final Companion Companion = new Companion();
    private static final Instant MIN = new Instant(0, -31557014167219200L);
    private static final Instant MAX = new Instant(999999999, 31556889864403199L);

    public Instant(int i, long j) {
        this.epochSeconds = j;
        this.nanosecondsOfSecond = i;
        if (-31557014167219200L > j || j >= 31556889864403200L) {
            Path$$ExternalSyntheticBUOutline0.m("Instant exceeds minimum or maximum instant");
            throw null;
        }
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return InstantJvmKt.serializedInstant(this);
    }

    @Override // java.lang.Comparable
    public int compareTo(Instant instant) {
        int iCompare = Intrinsics.compare(this.epochSeconds, instant.epochSeconds);
        return iCompare != 0 ? iCompare : Intrinsics.compare(this.nanosecondsOfSecond, instant.nanosecondsOfSecond);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Instant)) {
            return false;
        }
        Instant instant = (Instant) obj;
        return this.epochSeconds == instant.epochSeconds && this.nanosecondsOfSecond == instant.nanosecondsOfSecond;
    }

    public final long getEpochSeconds() {
        return this.epochSeconds;
    }

    public final int getNanosecondsOfSecond() {
        return this.nanosecondsOfSecond;
    }

    public final int hashCode() {
        return (this.nanosecondsOfSecond * 51) + Long.hashCode(this.epochSeconds);
    }

    /* renamed from: minus-LRDsOJo, reason: not valid java name */
    public final Instant m11116minusLRDsOJo(long j) {
        return m11118plusLRDsOJo(Duration.m11108unaryMinusUwyO8pc(j));
    }

    /* renamed from: minus-UwyO8pc, reason: not valid java name */
    public final long m11117minusUwyO8pc(Instant instant) {
        Duration.Companion companion = Duration.Companion;
        return Duration.m11094plusLRDsOJo(DurationKt.toDuration(this.epochSeconds - instant.epochSeconds, DurationUnit.SECONDS), DurationKt.toDuration(this.nanosecondsOfSecond - instant.nanosecondsOfSecond, DurationUnit.NANOSECONDS));
    }

    /* renamed from: plus-LRDsOJo, reason: not valid java name */
    public final Instant m11118plusLRDsOJo(long j) {
        Duration.Companion companion = Duration.Companion;
        long jM11104toLongimpl = Duration.m11104toLongimpl(j, DurationUnit.SECONDS);
        int iM11086getNanosecondsComponentimpl = Duration.m11086getNanosecondsComponentimpl(j);
        if (jM11104toLongimpl == 0 && iM11086getNanosecondsComponentimpl == 0) {
            return this;
        }
        long j2 = this.epochSeconds;
        long j3 = j2 + jM11104toLongimpl;
        if ((j2 ^ j3) >= 0 || (jM11104toLongimpl ^ j2) < 0) {
            return Companion.fromEpochSeconds(j3, this.nanosecondsOfSecond + iM11086getNanosecondsComponentimpl);
        }
        return Duration.m11092isPositiveimpl(j) ? MAX : MIN;
    }

    public String toString() {
        return InstantKt.access$formatIso(this);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Instant fromEpochMilliseconds(long j) {
            long j2 = j / 1000;
            if ((j ^ 1000) < 0 && j2 * 1000 != j) {
                j2--;
            }
            long j3 = j % 1000;
            return j2 < -31557014167219200L ? getMIN$kotlin_stdlib() : j2 > 31556889864403199L ? getMAX$kotlin_stdlib() : fromEpochSeconds(j2, (int) ((j3 + (1000 & (((j3 ^ 1000) & ((-j3) | j3)) >> 63))) * 1000000));
        }

        public final Instant fromEpochSeconds(long j, long j2) {
            long j3 = j2 / 1000000000;
            if ((j2 ^ 1000000000) < 0 && j3 * 1000000000 != j2) {
                j3--;
            }
            long j4 = j + j3;
            if ((j ^ j4) < 0 && (j3 ^ j) >= 0) {
                return j > 0 ? Instant.Companion.getMAX$kotlin_stdlib() : Instant.Companion.getMIN$kotlin_stdlib();
            }
            if (j4 < -31557014167219200L) {
                return getMIN$kotlin_stdlib();
            }
            if (j4 > 31556889864403199L) {
                return getMAX$kotlin_stdlib();
            }
            long j5 = j2 % 1000000000;
            return new Instant((int) (j5 + ((((j5 ^ 1000000000) & ((-j5) | j5)) >> 63) & 1000000000)), j4);
        }

        public final Instant getDISTANT_FUTURE() {
            return fromEpochSeconds(3093527980800L, 0);
        }

        public final Instant getDISTANT_PAST() {
            return fromEpochSeconds(-3217862419201L, 999999999);
        }

        public final Instant getMAX$kotlin_stdlib() {
            return Instant.MAX;
        }

        public final Instant getMIN$kotlin_stdlib() {
            return Instant.MIN;
        }

        @Deprecated
        public final Instant now() {
            throw new NotImplementedError();
        }

        public final Instant parse(CharSequence charSequence) {
            return InstantKt.access$parseIso(charSequence).toInstant();
        }

        public final Instant parseOrNull(CharSequence charSequence) {
            return InstantKt.access$parseIso(charSequence).toInstantOrNull();
        }

        public final Instant fromEpochSeconds(long j, int i) {
            return fromEpochSeconds(j, i);
        }
    }
}
