package com.android.personalcontext.ace.visualizer.embeddedscroll;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Velocity;
import com.android.personalcontext.ace.common.EmbeddedScrollEvent;
import com.android.personalcontext.ace.common.EmbeddedScrollEventType;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmbeddedScrollConnectionKt$rememberEmbeddedScrollConnection$1$1 implements NestedScrollConnection {
    public /* synthetic */ int $availableAxes;
    public /* synthetic */ Function1 $onScrollEvent;
    public LockedAxis lockedAxis;
    public LockedAxis reportedAxis;

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public final Object mo314onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        long jM5300clampToAxissFctU = EmbeddedScrollConnectionKt.m5300clampToAxissFctU(j2, this.lockedAxis);
        this.$onScrollEvent.invoke(new EmbeddedScrollEvent(EmbeddedScrollEventType.SCROLL_STOP, 0, Velocity.m4602getXimpl(jM5300clampToAxissFctU), Velocity.m4603getYimpl(jM5300clampToAxissFctU), 2));
        this.lockedAxis = LockedAxis.Undecided;
        this.reportedAxis = null;
        return Velocity.m4600boximpl(jM5300clampToAxissFctU);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo315onPostScrollDzOQY0M(int i, long j, long j2) {
        Function1 function1 = this.$onScrollEvent;
        if (this.lockedAxis == LockedAxis.Undecided) {
            LockedAxis lockedAxisM5301getPrimaryAxis3MmeM6k = EmbeddedScrollConnectionKt.m5301getPrimaryAxis3MmeM6k(this.$availableAxes, j2);
            this.lockedAxis = lockedAxisM5301getPrimaryAxis3MmeM6k;
            if (this.reportedAxis != lockedAxisM5301getPrimaryAxis3MmeM6k) {
                function1.invoke(new EmbeddedScrollEvent(EmbeddedScrollEventType.SCROLL_START, lockedAxisM5301getPrimaryAxis3MmeM6k.getAxis(), 0.0f, 0.0f, 12));
                this.reportedAxis = this.lockedAxis;
            }
        }
        long jM5299clampToAxis3MmeM6k = EmbeddedScrollConnectionKt.m5299clampToAxis3MmeM6k(j2, this.lockedAxis);
        if (!EmbeddedScrollConnectionKt.m5302isEmptyk4lQ0M(jM5299clampToAxis3MmeM6k)) {
            function1.invoke(new EmbeddedScrollEvent(EmbeddedScrollEventType.SCROLL_DELTA, 0, Float.intBitsToFloat((int) (jM5299clampToAxis3MmeM6k >> 32)), Float.intBitsToFloat((int) (4294967295L & jM5299clampToAxis3MmeM6k)), 2));
        }
        return jM5299clampToAxis3MmeM6k;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public final long mo605onPreScrollOzD1aCk(int i, long j) {
        return Offset.Companion.m2843getZeroF1C5BW0();
    }
}
