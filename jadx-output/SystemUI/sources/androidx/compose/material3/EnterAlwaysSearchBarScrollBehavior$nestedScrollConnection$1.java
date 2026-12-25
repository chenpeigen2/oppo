package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Velocity;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EnterAlwaysSearchBarScrollBehavior$nestedScrollConnection$1 implements NestedScrollConnection {
    public /* synthetic */ EnterAlwaysSearchBarScrollBehavior this$0;

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public final Object mo314onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        EnterAlwaysSearchBarScrollBehavior enterAlwaysSearchBarScrollBehavior = this.this$0;
        return !((Boolean) enterAlwaysSearchBarScrollBehavior.getCanScroll().invoke()).booleanValue() ? Velocity.m4600boximpl(Velocity.Companion.m4609getZero9UxMQ8M()) : EnterAlwaysSearchBarScrollBehavior.m1255access$settleSearchBarOhffZ5M(enterAlwaysSearchBarScrollBehavior, Velocity.m4603getYimpl(j2), continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo315onPostScrollDzOQY0M(int i, long j, long j2) {
        EnterAlwaysSearchBarScrollBehavior enterAlwaysSearchBarScrollBehavior = this.this$0;
        if (!((Boolean) enterAlwaysSearchBarScrollBehavior.getCanScroll().invoke()).booleanValue()) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        if (enterAlwaysSearchBarScrollBehavior.getReverseLayout()) {
            int i2 = (int) (j2 & 4294967295L);
            if (Float.intBitsToFloat(i2) > 0.0f) {
                enterAlwaysSearchBarScrollBehavior.setScrollOffset(Float.intBitsToFloat(i2) + enterAlwaysSearchBarScrollBehavior.getScrollOffset());
                enterAlwaysSearchBarScrollBehavior.setContentOffset(Float.intBitsToFloat(i2) + enterAlwaysSearchBarScrollBehavior.getContentOffset());
                return Offset.m2829copydBAh8RU$default(2, 0.0f, 0.0f, j2);
            }
        }
        if (!enterAlwaysSearchBarScrollBehavior.getReverseLayout()) {
            int i3 = (int) (j & 4294967295L);
            enterAlwaysSearchBarScrollBehavior.setScrollOffset(Float.intBitsToFloat(i3) + enterAlwaysSearchBarScrollBehavior.getScrollOffset());
            enterAlwaysSearchBarScrollBehavior.setContentOffset(Float.intBitsToFloat(i3) + enterAlwaysSearchBarScrollBehavior.getContentOffset());
        }
        return Offset.Companion.m2843getZeroF1C5BW0();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public /* bridge */ /* synthetic */ Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
        return super.mo316onPreFlingQWom1Mo(j, continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public final long mo605onPreScrollOzD1aCk(int i, long j) {
        EnterAlwaysSearchBarScrollBehavior enterAlwaysSearchBarScrollBehavior = this.this$0;
        if (!((Boolean) enterAlwaysSearchBarScrollBehavior.getCanScroll().invoke()).booleanValue()) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        float scrollOffset = enterAlwaysSearchBarScrollBehavior.getScrollOffset();
        enterAlwaysSearchBarScrollBehavior.setScrollOffset(Float.intBitsToFloat((int) (4294967295L & j)) + enterAlwaysSearchBarScrollBehavior.getScrollOffset());
        return (enterAlwaysSearchBarScrollBehavior.getReverseLayout() || scrollOffset == enterAlwaysSearchBarScrollBehavior.getScrollOffset()) ? Offset.Companion.m2843getZeroF1C5BW0() : Offset.m2829copydBAh8RU$default(2, 0.0f, 0.0f, j);
    }
}
