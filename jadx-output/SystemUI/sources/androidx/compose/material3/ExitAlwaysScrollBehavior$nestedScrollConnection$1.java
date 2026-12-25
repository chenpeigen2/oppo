package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ExitAlwaysScrollBehavior$nestedScrollConnection$1 implements NestedScrollConnection {
    public /* synthetic */ ExitAlwaysScrollBehavior this$0;

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a3, code lost:
    
        if (r1 == r2) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo314onPostFlingRZ2iAVY(long r8, long r10, kotlin.coroutines.Continuation r12) {
        /*
            r7 = this;
            androidx.compose.material3.ExitAlwaysScrollBehavior r0 = r7.this$0
            boolean r1 = r12 instanceof androidx.compose.material3.ExitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1
            if (r1 == 0) goto L16
            r1 = r12
            androidx.compose.material3.ExitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1 r1 = (androidx.compose.material3.ExitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r12 = r1
            goto L1c
        L16:
            androidx.compose.material3.ExitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1 r1 = new androidx.compose.material3.ExitAlwaysScrollBehavior$nestedScrollConnection$1$onPostFling$1
            r1.<init>(r7, r12)
            goto L14
        L1c:
            java.lang.Object r1 = r12.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r12.label
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L40
            if (r3 == r5) goto L3a
            if (r3 != r4) goto L33
            long r7 = r12.J$0
            kotlin.ResultKt.throwOnFailure(r1)
            goto La6
        L33:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L3a:
            long r10 = r12.J$0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L87
        L40:
            kotlin.ResultKt.throwOnFailure(r1)
            float r1 = androidx.compose.ui.unit.Velocity.m4603getYimpl(r10)
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L7c
            androidx.compose.material3.BottomAppBarState r1 = r0.getState()
            androidx.compose.material3.BottomAppBarStateImpl r1 = (androidx.compose.material3.BottomAppBarStateImpl) r1
            float r1 = r1.getHeightOffset()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L5b
            goto L73
        L5b:
            androidx.compose.material3.BottomAppBarState r1 = r0.getState()
            androidx.compose.material3.BottomAppBarStateImpl r1 = (androidx.compose.material3.BottomAppBarStateImpl) r1
            float r1 = r1.getHeightOffset()
            androidx.compose.material3.BottomAppBarState r6 = r0.getState()
            androidx.compose.material3.BottomAppBarStateImpl r6 = (androidx.compose.material3.BottomAppBarStateImpl) r6
            float r6 = r6.getHeightOffsetLimit()
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 != 0) goto L7c
        L73:
            androidx.compose.material3.BottomAppBarState r1 = r0.getState()
            androidx.compose.material3.BottomAppBarStateImpl r1 = (androidx.compose.material3.BottomAppBarStateImpl) r1
            r1.setContentOffset(r3)
        L7c:
            r12.J$0 = r10
            r12.label = r5
            java.lang.Object r1 = super.mo314onPostFlingRZ2iAVY(r8, r10, r12)
            if (r1 != r2) goto L87
            goto La5
        L87:
            androidx.compose.ui.unit.Velocity r1 = (androidx.compose.ui.unit.Velocity) r1
            long r7 = r1.packedValue
            androidx.compose.material3.BottomAppBarState r9 = r0.getState()
            float r10 = androidx.compose.ui.unit.Velocity.m4603getYimpl(r10)
            androidx.compose.animation.core.DecayAnimationSpec r11 = r0.getFlingAnimationSpec()
            androidx.compose.animation.core.AnimationSpec r0 = r0.getSnapAnimationSpec()
            r12.J$0 = r7
            r12.label = r4
            java.lang.Object r1 = androidx.compose.material3.AppBarKt.access$settleAppBarBottom(r9, r10, r11, r0, r12)
            if (r1 != r2) goto La6
        La5:
            return r2
        La6:
            androidx.compose.ui.unit.Velocity r1 = (androidx.compose.ui.unit.Velocity) r1
            long r9 = r1.packedValue
            long r7 = androidx.compose.ui.unit.Velocity.m4605plusAH228Gc(r7, r9)
            androidx.compose.ui.unit.Velocity r7 = androidx.compose.ui.unit.Velocity.m4600boximpl(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ExitAlwaysScrollBehavior$nestedScrollConnection$1.mo314onPostFlingRZ2iAVY(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo315onPostScrollDzOQY0M(int i, long j, long j2) {
        ExitAlwaysScrollBehavior exitAlwaysScrollBehavior = this.this$0;
        if (!((Boolean) exitAlwaysScrollBehavior.getCanScroll().invoke()).booleanValue()) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        BottomAppBarStateImpl bottomAppBarStateImpl = (BottomAppBarStateImpl) exitAlwaysScrollBehavior.getState();
        int i2 = (int) (j & 4294967295L);
        bottomAppBarStateImpl.setContentOffset(Float.intBitsToFloat(i2) + bottomAppBarStateImpl.getContentOffset());
        BottomAppBarState state = exitAlwaysScrollBehavior.getState();
        BottomAppBarStateImpl bottomAppBarStateImpl2 = (BottomAppBarStateImpl) state;
        bottomAppBarStateImpl2.setHeightOffset(Float.intBitsToFloat(i2) + ((BottomAppBarStateImpl) exitAlwaysScrollBehavior.getState()).getHeightOffset());
        return Offset.Companion.m2843getZeroF1C5BW0();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public /* bridge */ /* synthetic */ Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
        return super.mo316onPreFlingQWom1Mo(j, continuation);
    }
}
