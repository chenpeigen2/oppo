package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.material3.FloatingToolbarExitDirection;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$BooleanRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ExitAlwaysFloatingToolbarScrollBehavior implements FloatingToolbarScrollBehavior {
    public final int exitDirection;
    private final DecayAnimationSpec flingAnimationSpec;
    private final AnimationSpec snapAnimationSpec;
    private final FloatingToolbarState state;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.ExitAlwaysFloatingToolbarScrollBehavior$floatingScrollBehavior$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ float F$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            float fFloatValue = ((Number) obj2).floatValue();
            AnonymousClass2 anonymousClass2 = ExitAlwaysFloatingToolbarScrollBehavior.this.new AnonymousClass2((Continuation) obj3);
            anonymousClass2.F$0 = fFloatValue;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                float f = this.F$0;
                FloatingToolbarState state = ExitAlwaysFloatingToolbarScrollBehavior.this.getState();
                AnimationSpec snapAnimationSpec = ExitAlwaysFloatingToolbarScrollBehavior.this.getSnapAnimationSpec();
                DecayAnimationSpec flingAnimationSpec = ExitAlwaysFloatingToolbarScrollBehavior.this.getFlingAnimationSpec();
                this.label = 1;
                if (FloatingToolbarKt.access$settleFloatingToolbar(state, f, snapAnimationSpec, flingAnimationSpec, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public ExitAlwaysFloatingToolbarScrollBehavior(int i, FloatingToolbarState floatingToolbarState, AnimationSpec animationSpec, DecayAnimationSpec decayAnimationSpec) {
        this.exitDirection = i;
        this.state = floatingToolbarState;
        this.snapAnimationSpec = animationSpec;
        this.flingAnimationSpec = decayAnimationSpec;
    }

    @Override // androidx.compose.material3.FloatingToolbarScrollBehavior
    public Modifier floatingScrollBehavior(Modifier modifier) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        int iMo1256getExitDirection8LIK8E = mo1256getExitDirection8LIK8E();
        FloatingToolbarExitDirection.Companion companion = FloatingToolbarExitDirection.Companion;
        Orientation orientation = (iMo1256getExitDirection8LIK8E == companion.m1313getStart8LIK8E() || iMo1256getExitDirection8LIK8E == companion.m1312getEnd8LIK8E()) ? Orientation.Horizontal : Orientation.Vertical;
        ExitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda0 exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda0 = new ExitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda0(0);
        exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda0.f$0 = this;
        exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda0.f$1 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        DraggableState DraggableState = DraggableKt.DraggableState(exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda0);
        ExitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda1 exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda1 = new ExitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda1();
        exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda1.f$0 = ref$BooleanRef;
        exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        Modifier modifierDraggable$default = DraggableKt.draggable$default(LayoutModifierKt.layout(modifier, exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda1), DraggableState, orientation, false, null, false, new AnonymousClass2(null), false, 188);
        ExitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda0 exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda02 = new ExitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda0(1);
        exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda02.f$0 = this;
        exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda02.f$1 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        return OnGloballyPositionedModifierKt.onGloballyPositioned(modifierDraggable$default, exitAlwaysFloatingToolbarScrollBehavior$$ExternalSyntheticLambda02);
    }

    @Override // androidx.compose.material3.FloatingToolbarScrollBehavior
    /* renamed from: getExitDirection-8LIK8-E, reason: not valid java name */
    public int mo1256getExitDirection8LIK8E() {
        return this.exitDirection;
    }

    @Override // androidx.compose.material3.FloatingToolbarScrollBehavior
    public DecayAnimationSpec getFlingAnimationSpec() {
        return this.flingAnimationSpec;
    }

    @Override // androidx.compose.material3.FloatingToolbarScrollBehavior
    public AnimationSpec getSnapAnimationSpec() {
        return this.snapAnimationSpec;
    }

    @Override // androidx.compose.material3.FloatingToolbarScrollBehavior
    public FloatingToolbarState getState() {
        return this.state;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // androidx.compose.material3.FloatingToolbarScrollBehavior, androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo314onPostFlingRZ2iAVY(long r7, long r9, kotlin.coroutines.Continuation r11) {
        /*
            r6 = this;
            boolean r0 = r11 instanceof androidx.compose.material3.ExitAlwaysFloatingToolbarScrollBehavior$onPostFling$1
            if (r0 == 0) goto L14
            r0 = r11
            androidx.compose.material3.ExitAlwaysFloatingToolbarScrollBehavior$onPostFling$1 r0 = (androidx.compose.material3.ExitAlwaysFloatingToolbarScrollBehavior$onPostFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r11 = r0
            goto L1a
        L14:
            androidx.compose.material3.ExitAlwaysFloatingToolbarScrollBehavior$onPostFling$1 r0 = new androidx.compose.material3.ExitAlwaysFloatingToolbarScrollBehavior$onPostFling$1
            r0.<init>(r6, r11)
            goto L12
        L1a:
            java.lang.Object r0 = r11.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r11.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L38
            if (r2 != r3) goto L31
            long r6 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r0)
            goto La5
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L38:
            long r9 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r0)
            goto L85
        L3e:
            kotlin.ResultKt.throwOnFailure(r0)
            float r0 = androidx.compose.ui.unit.Velocity.m4603getYimpl(r9)
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L7a
            androidx.compose.material3.FloatingToolbarState r0 = r6.getState()
            androidx.compose.material3.FloatingToolbarStateImpl r0 = (androidx.compose.material3.FloatingToolbarStateImpl) r0
            float r0 = r0.getOffset()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L59
            goto L71
        L59:
            androidx.compose.material3.FloatingToolbarState r0 = r6.getState()
            androidx.compose.material3.FloatingToolbarStateImpl r0 = (androidx.compose.material3.FloatingToolbarStateImpl) r0
            float r0 = r0.getOffset()
            androidx.compose.material3.FloatingToolbarState r5 = r6.getState()
            androidx.compose.material3.FloatingToolbarStateImpl r5 = (androidx.compose.material3.FloatingToolbarStateImpl) r5
            float r5 = r5.getOffsetLimit()
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L7a
        L71:
            androidx.compose.material3.FloatingToolbarState r0 = r6.getState()
            androidx.compose.material3.FloatingToolbarStateImpl r0 = (androidx.compose.material3.FloatingToolbarStateImpl) r0
            r0.setContentOffset(r2)
        L7a:
            r11.J$0 = r9
            r11.label = r4
            java.lang.Object r0 = super.mo314onPostFlingRZ2iAVY(r7, r9, r11)
            if (r0 != r1) goto L85
            goto La3
        L85:
            androidx.compose.ui.unit.Velocity r0 = (androidx.compose.ui.unit.Velocity) r0
            long r7 = r0.packedValue
            androidx.compose.material3.FloatingToolbarState r0 = r6.getState()
            float r9 = androidx.compose.ui.unit.Velocity.m4603getYimpl(r9)
            androidx.compose.animation.core.AnimationSpec r10 = r6.getSnapAnimationSpec()
            androidx.compose.animation.core.DecayAnimationSpec r6 = r6.getFlingAnimationSpec()
            r11.J$0 = r7
            r11.label = r3
            java.lang.Object r0 = androidx.compose.material3.FloatingToolbarKt.access$settleFloatingToolbar(r0, r9, r10, r6, r11)
            if (r0 != r1) goto La4
        La3:
            return r1
        La4:
            r6 = r7
        La5:
            androidx.compose.ui.unit.Velocity r0 = (androidx.compose.ui.unit.Velocity) r0
            long r8 = r0.packedValue
            long r6 = androidx.compose.ui.unit.Velocity.m4605plusAH228Gc(r6, r8)
            androidx.compose.ui.unit.Velocity r6 = androidx.compose.ui.unit.Velocity.m4600boximpl(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ExitAlwaysFloatingToolbarScrollBehavior.mo314onPostFlingRZ2iAVY(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public final long mo315onPostScrollDzOQY0M(int i, long j, long j2) {
        FloatingToolbarStateImpl floatingToolbarStateImpl = (FloatingToolbarStateImpl) getState();
        int i2 = (int) (j & 4294967295L);
        floatingToolbarStateImpl.setContentOffset(Float.intBitsToFloat(i2) + floatingToolbarStateImpl.getContentOffset());
        FloatingToolbarStateImpl floatingToolbarStateImpl2 = (FloatingToolbarStateImpl) getState();
        floatingToolbarStateImpl2.setOffset(Float.intBitsToFloat(i2) + floatingToolbarStateImpl2.getOffset());
        return Offset.Companion.m2843getZeroF1C5BW0();
    }

    @Override // androidx.compose.material3.FloatingToolbarScrollBehavior, androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public /* bridge */ /* synthetic */ Object mo316onPreFlingQWom1Mo(long j, Continuation continuation) {
        return super.mo316onPreFlingQWom1Mo(j, continuation);
    }
}
