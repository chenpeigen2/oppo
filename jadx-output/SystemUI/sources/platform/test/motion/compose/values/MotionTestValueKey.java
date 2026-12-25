package platform.test.motion.compose.values;

import androidx.compose.ui.semantics.SemanticsPropertyKey;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MotionTestValueKey {
    private final SemanticsPropertyKey semanticsPropertyKey;

    public MotionTestValueKey(String str) {
        this.semanticsPropertyKey = new SemanticsPropertyKey(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MotionTestValueKey) {
            return Intrinsics.areEqual(this.semanticsPropertyKey, ((MotionTestValueKey) obj).semanticsPropertyKey);
        }
        return false;
    }

    public final SemanticsPropertyKey getSemanticsPropertyKey() {
        return this.semanticsPropertyKey;
    }

    public final int hashCode() {
        return this.semanticsPropertyKey.hashCode();
    }
}
