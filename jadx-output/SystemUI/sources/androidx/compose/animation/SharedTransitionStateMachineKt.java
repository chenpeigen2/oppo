package androidx.compose.animation;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.Size;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SharedTransitionStateMachineKt {
    public static final Rect access$obtainBoundsFromLastTarget(SharedElement sharedElement, BoundsProvider boundsProvider) {
        if (boundsProvider == null) {
            return null;
        }
        List<SharedElementEntry> allEntries = sharedElement.getAllEntries();
        int size = allEntries.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(allEntries.get(i).getBoundsProvider(), boundsProvider)) {
                return boundsProvider.getLastBoundsInSharedTransitionScope();
            }
        }
        return null;
    }

    /* renamed from: access$updateTargetData-BGTQxF0, reason: not valid java name */
    public static final void m72access$updateTargetDataBGTQxF0(TargetData targetData, long j, long j2, long j3, boolean z) {
        if (!Offset.m2831equalsimpl0(targetData.m83getTargetStructuralOffsetF1C5BW0(), j3) || !Size.m2872equalsimpl0(targetData.m82getSizeNHjbRc(), j) || z) {
            targetData.m86setSizeuvyYCjk(j);
            targetData.m87setTargetStructuralOffsetk4lQ0M(j3);
            if (z) {
                targetData.m85setInitialMfrOffsetk4lQ0M(Offset.m2834minusMKHz9U(Offset.m2834minusMKHz9U(j2, j3), Offset.m2834minusMKHz9U(targetData.m80getCurrentMfrOffsetF1C5BW0(), targetData.m81getInitialMfrOffsetF1C5BW0())));
            }
        }
        targetData.m84setCurrentMfrOffsetk4lQ0M(Offset.m2834minusMKHz9U(j2, j3));
    }

    public static final long calculateOffsetFromDirectManipulation(TargetData targetData, Rect rect) {
        return Offset.m2835plusMKHz9U(Offset.m2834minusMKHz9U(rect.m2856getTopLeftF1C5BW0(), targetData.m81getInitialMfrOffsetF1C5BW0()), targetData.m80getCurrentMfrOffsetF1C5BW0());
    }

    public static final Rect getTargetBounds(TargetData targetData) {
        return RectKt.m2861Recttz77jQw(Offset.m2835plusMKHz9U(targetData.m81getInitialMfrOffsetF1C5BW0(), targetData.m83getTargetStructuralOffsetF1C5BW0()), targetData.m82getSizeNHjbRc());
    }

    public static final void sharedTransitionDebug(Function0 function0) {
    }
}
