package com.android.systemui.log.echo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface Outcome {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Failure implements Outcome {
        private final String message;

        public Failure(String str) {
            this.message = str;
        }

        public final String getMessage() {
            return this.message;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Success implements Outcome {
        public final ParsedOverride value;

        public Success(ParsedOverride parsedOverride) {
            this.value = parsedOverride;
        }

        public final Object getValue() {
            return this.value;
        }
    }
}
