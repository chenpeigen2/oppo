package androidx.compose.runtime.composer.gapbuffer;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.ComposerKt;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class GapAnchorKt {
    public static final GapAnchor asGapAnchor(Anchor anchor) {
        GapAnchor gapAnchor = anchor instanceof GapAnchor ? (GapAnchor) anchor : null;
        if (gapAnchor != null) {
            return gapAnchor;
        }
        ComposerKt.composeRuntimeError("Inconsistent composition");
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
