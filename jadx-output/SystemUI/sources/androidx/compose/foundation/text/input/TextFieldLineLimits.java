package androidx.compose.foundation.text.input;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface TextFieldLineLimits {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final TextFieldLineLimits Default;

        static {
            MultiLine multiLine = new MultiLine();
            VarHandle.storeStoreFence();
            Default = multiLine;
        }

        public final TextFieldLineLimits getDefault() {
            return Default;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MultiLine implements TextFieldLineLimits {
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || MultiLine.class != obj.getClass()) {
                return false;
            }
            return true;
        }

        public final int getMaxHeightInLines() {
            return Integer.MAX_VALUE;
        }

        public final int getMinHeightInLines() {
            return 1;
        }

        public final int hashCode() {
            return -2147483618;
        }

        public String toString() {
            return "MultiLine(minHeightInLines=1, maxHeightInLines=2147483647)";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SingleLine implements TextFieldLineLimits {
        public static final SingleLine INSTANCE = new SingleLine();

        public String toString() {
            return "TextFieldLineLimits.SingleLine";
        }
    }
}
