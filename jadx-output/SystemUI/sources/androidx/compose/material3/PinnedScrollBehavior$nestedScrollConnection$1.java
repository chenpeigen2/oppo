package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Velocity;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PinnedScrollBehavior$nestedScrollConnection$1 implements NestedScrollConnection {
    public /* synthetic */ PinnedScrollBehavior this$0;

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public final Object mo314onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        if (Velocity.m4603getYimpl(j2) > 0.0f) {
            this.this$0.getState().setContentOffset(0.0f);
        }
        return super.mo314onPostFlingRZ2iAVY(j, j2, continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo315onPostScrollDzOQY0M(int i, long j, long j2) {
        PinnedScrollBehavior pinnedScrollBehavior = this.this$0;
        if (!((Boolean) pinnedScrollBehavior.getCanScroll().invoke()).booleanValue()) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        TopAppBarState state = pinnedScrollBehavior.getState();
        state.setContentOffset(Float.intBitsToFloat((int) (j & 4294967295L)) + state.getContentOffset());
        return Offset.Companion.m2843getZeroF1C5BW0();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public /* bridge */ /* synthetic */ Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
        return super.mo316onPreFlingQWom1Mo(j, continuation);
    }
}
