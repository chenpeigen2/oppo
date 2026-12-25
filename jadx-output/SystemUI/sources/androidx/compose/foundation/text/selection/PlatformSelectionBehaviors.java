package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.Offset;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PlatformSelectionBehaviors {
    /* renamed from: onShowContextMenu-_2OEclM, reason: not valid java name */
    Object mo966onShowContextMenu_2OEclM(CharSequence charSequence, long j, Offset offset, Continuation continuation);

    /* renamed from: onShowSelectionToolbar-Sb-Bc2M, reason: not valid java name */
    Object mo967onShowSelectionToolbarSbBc2M(CharSequence charSequence, long j, Continuation continuation);

    /* renamed from: suggestSelectionForLongPressOrDoubleClick-pYaCw-w, reason: not valid java name */
    Object mo968suggestSelectionForLongPressOrDoubleClickpYaCww(CharSequence charSequence, long j, Continuation continuation);
}
