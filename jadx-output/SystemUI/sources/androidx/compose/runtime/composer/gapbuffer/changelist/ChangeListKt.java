package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.Changes;
import androidx.compose.runtime.ComposerKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ChangeListKt {
    public static final ChangeList asGapBufferChangeList(Changes changes) {
        ChangeList changeList = changes instanceof ChangeList ? (ChangeList) changes : null;
        if (changeList != null) {
            return changeList;
        }
        ComposerKt.composeRuntimeError("Inconsistent composition");
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
