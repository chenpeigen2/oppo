package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 implements NestedScrollConnection {
    public /* synthetic */ ExitUntilCollapsedScrollBehavior this$0;

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        if (r1 == r2) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo314onPostFlingRZ2iAVY(long r7, long r9, kotlin.coroutines.Continuation r11) {
        /*
            r6 = this;
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r0 = r6.this$0
            boolean r1 = r11 instanceof androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1
            if (r1 == 0) goto L16
            r1 = r11
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 r1 = (androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r11 = r1
            goto L1c
        L16:
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 r1 = new androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1
            r1.<init>(r6, r11)
            goto L14
        L1c:
            java.lang.Object r1 = r11.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r11.label
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L3f
            if (r3 == r5) goto L39
            if (r3 != r4) goto L32
            long r6 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L7c
        L32:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L39:
            long r9 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L5d
        L3f:
            kotlin.ResultKt.throwOnFailure(r1)
            float r1 = androidx.compose.ui.unit.Velocity.m4603getYimpl(r9)
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L52
            androidx.compose.material3.TopAppBarState r1 = r0.getState()
            r1.setContentOffset(r3)
        L52:
            r11.J$0 = r9
            r11.label = r5
            java.lang.Object r1 = super.mo314onPostFlingRZ2iAVY(r7, r9, r11)
            if (r1 != r2) goto L5d
            goto L7b
        L5d:
            androidx.compose.ui.unit.Velocity r1 = (androidx.compose.ui.unit.Velocity) r1
            long r6 = r1.packedValue
            androidx.compose.material3.TopAppBarState r8 = r0.getState()
            float r9 = androidx.compose.ui.unit.Velocity.m4603getYimpl(r9)
            androidx.compose.animation.core.DecayAnimationSpec r10 = r0.getFlingAnimationSpec()
            androidx.compose.animation.core.AnimationSpec r0 = r0.getSnapAnimationSpec()
            r11.J$0 = r6
            r11.label = r4
            java.lang.Object r1 = androidx.compose.material3.AppBarKt.access$settleAppBar(r8, r9, r10, r0, r11)
            if (r1 != r2) goto L7c
        L7b:
            return r2
        L7c:
            androidx.compose.ui.unit.Velocity r1 = (androidx.compose.ui.unit.Velocity) r1
            long r8 = r1.packedValue
            long r6 = androidx.compose.ui.unit.Velocity.m4605plusAH228Gc(r6, r8)
            androidx.compose.ui.unit.Velocity r6 = androidx.compose.ui.unit.Velocity.m4600boximpl(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1.mo314onPostFlingRZ2iAVY(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo315onPostScrollDzOQY0M(int i, long j, long j2) {
        ExitUntilCollapsedScrollBehavior exitUntilCollapsedScrollBehavior = this.this$0;
        if (!((Boolean) exitUntilCollapsedScrollBehavior.getCanScroll().invoke()).booleanValue()) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        TopAppBarState state = exitUntilCollapsedScrollBehavior.getState();
        int i2 = (int) (j & 4294967295L);
        state.setContentOffset(Float.intBitsToFloat(i2) + state.getContentOffset());
        int i3 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i3) < 0.0f || Float.intBitsToFloat(i2) < 0.0f) {
            float heightOffset = exitUntilCollapsedScrollBehavior.getState().getHeightOffset();
            exitUntilCollapsedScrollBehavior.getState().setHeightOffset(Float.intBitsToFloat(i2) + exitUntilCollapsedScrollBehavior.getState().getHeightOffset());
            float heightOffset2 = exitUntilCollapsedScrollBehavior.getState().getHeightOffset() - heightOffset;
            return (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(heightOffset2) & 4294967295L);
        }
        if (Float.intBitsToFloat(i3) <= 0.0f) {
            return Offset.Companion.m2843getZeroF1C5BW0();
        }
        float heightOffset3 = exitUntilCollapsedScrollBehavior.getState().getHeightOffset();
        exitUntilCollapsedScrollBehavior.getState().setHeightOffset(Float.intBitsToFloat(i3) + exitUntilCollapsedScrollBehavior.getState().getHeightOffset());
        float heightOffset4 = exitUntilCollapsedScrollBehavior.getState().getHeightOffset() - heightOffset3;
        return (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(heightOffset4) & 4294967295L);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public /* bridge */ /* synthetic */ Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
        return super.mo316onPreFlingQWom1Mo(j, continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public final long mo605onPreScrollOzD1aCk(int i, long j) {
        ExitUntilCollapsedScrollBehavior exitUntilCollapsedScrollBehavior = this.this$0;
        if (((Boolean) exitUntilCollapsedScrollBehavior.getCanScroll().invoke()).booleanValue()) {
            int i2 = (int) (4294967295L & j);
            if (Float.intBitsToFloat(i2) <= 0.0f) {
                float heightOffset = exitUntilCollapsedScrollBehavior.getState().getHeightOffset();
                exitUntilCollapsedScrollBehavior.getState().setHeightOffset(Float.intBitsToFloat(i2) + exitUntilCollapsedScrollBehavior.getState().getHeightOffset());
                return heightOffset == exitUntilCollapsedScrollBehavior.getState().getHeightOffset() ? Offset.Companion.m2843getZeroF1C5BW0() : Offset.m2829copydBAh8RU$default(2, 0.0f, 0.0f, j);
            }
        }
        return Offset.Companion.m2843getZeroF1C5BW0();
    }
}
