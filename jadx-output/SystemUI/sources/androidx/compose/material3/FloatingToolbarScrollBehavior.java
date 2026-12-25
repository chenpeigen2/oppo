package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface FloatingToolbarScrollBehavior extends NestedScrollConnection {
    Modifier floatingScrollBehavior(Modifier modifier);

    /* renamed from: getExitDirection-8LIK8-E */
    int mo1256getExitDirection8LIK8E();

    DecayAnimationSpec getFlingAnimationSpec();

    AnimationSpec getSnapAnimationSpec();

    FloatingToolbarState getState();

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    /* bridge */ /* synthetic */ default Object mo314onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        return super.mo314onPostFlingRZ2iAVY(j, j2, continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    /* bridge */ /* synthetic */ default Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
        return super.mo316onPreFlingQWom1Mo(j, continuation);
    }
}
