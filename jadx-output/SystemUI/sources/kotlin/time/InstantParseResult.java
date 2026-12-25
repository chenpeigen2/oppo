package kotlin.time;

import kotlin.time.Instant;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface InstantParseResult {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Failure implements InstantParseResult {
        private final String error;
        private final CharSequence input;

        public Failure(String str, CharSequence charSequence) {
            this.error = str;
            this.input = charSequence;
        }

        public final String getError() {
            return this.error;
        }

        public final CharSequence getInput() {
            return this.input;
        }

        @Override // kotlin.time.InstantParseResult
        public Instant toInstant() {
            throw new InstantFormatException(this.error + " when parsing an Instant from \"" + InstantKt.truncateForErrorMessage(64, this.input) + '\"');
        }

        @Override // kotlin.time.InstantParseResult
        public Instant toInstantOrNull() {
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Success implements InstantParseResult {
        public long epochSeconds;
        public int nanosecondsOfSecond;

        public final long getEpochSeconds() {
            return this.epochSeconds;
        }

        public final int getNanosecondsOfSecond() {
            return this.nanosecondsOfSecond;
        }

        @Override // kotlin.time.InstantParseResult
        public Instant toInstant() {
            long j = this.epochSeconds;
            Instant.Companion companion = Instant.Companion;
            if (j >= companion.getMIN$kotlin_stdlib().getEpochSeconds() && j <= companion.getMAX$kotlin_stdlib().getEpochSeconds()) {
                return companion.fromEpochSeconds(j, this.nanosecondsOfSecond);
            }
            throw new InstantFormatException("The parsed date is outside the range representable by Instant (Unix epoch second " + j + ')');
        }

        @Override // kotlin.time.InstantParseResult
        public Instant toInstantOrNull() {
            long j = this.epochSeconds;
            Instant.Companion companion = Instant.Companion;
            if (j < companion.getMIN$kotlin_stdlib().getEpochSeconds() || j > companion.getMAX$kotlin_stdlib().getEpochSeconds()) {
                return null;
            }
            return companion.fromEpochSeconds(j, this.nanosecondsOfSecond);
        }
    }

    Instant toInstant();

    Instant toInstantOrNull();
}
