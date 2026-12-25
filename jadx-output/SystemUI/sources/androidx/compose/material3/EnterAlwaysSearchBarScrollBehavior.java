package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EnterAlwaysSearchBarScrollBehavior implements SearchBarScrollBehavior {
    public static final Companion Companion = new Companion();
    private final MutableFloatState _contentOffset$delegate;
    private final MutableFloatState _scrollOffset$delegate;
    private final MutableFloatState _scrollOffsetLimit$delegate;
    private final Function0 canScroll;
    private final DecayAnimationSpec flingAnimationSpec;
    private final NestedScrollConnection nestedScrollConnection;
    public final boolean reverseLayout;
    private final AnimationSpec snapAnimationSpec;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Saver Saver(Function0 function0, AnimationSpec animationSpec, DecayAnimationSpec decayAnimationSpec) {
            EnterAlwaysSearchBarScrollBehavior$Companion$$ExternalSyntheticLambda0 enterAlwaysSearchBarScrollBehavior$Companion$$ExternalSyntheticLambda0 = new EnterAlwaysSearchBarScrollBehavior$Companion$$ExternalSyntheticLambda0();
            EnterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda0 enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda0 = new EnterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda0(1);
            enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda0.f$0 = function0;
            enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda0.f$2 = animationSpec;
            enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda0.f$1 = decayAnimationSpec;
            VarHandle.storeStoreFence();
            return ListSaverKt.listSaver(enterAlwaysSearchBarScrollBehavior$Companion$$ExternalSyntheticLambda0, enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.EnterAlwaysSearchBarScrollBehavior$searchBarScrollBehavior$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ float F$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            float fFloatValue = ((Number) obj2).floatValue();
            AnonymousClass2 anonymousClass2 = EnterAlwaysSearchBarScrollBehavior.this.new AnonymousClass2((Continuation) obj3);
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
                EnterAlwaysSearchBarScrollBehavior enterAlwaysSearchBarScrollBehavior = EnterAlwaysSearchBarScrollBehavior.this;
                this.label = 1;
                if (EnterAlwaysSearchBarScrollBehavior.m1255access$settleSearchBarOhffZ5M(enterAlwaysSearchBarScrollBehavior, f, this) == coroutine_suspended) {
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

    public EnterAlwaysSearchBarScrollBehavior(float f, float f2, float f3, Function0 function0, boolean z, AnimationSpec animationSpec, DecayAnimationSpec decayAnimationSpec) {
        this.canScroll = function0;
        this.reverseLayout = z;
        this.snapAnimationSpec = animationSpec;
        this.flingAnimationSpec = decayAnimationSpec;
        this._scrollOffset$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f);
        this._scrollOffsetLimit$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f2);
        this._contentOffset$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f3);
        EnterAlwaysSearchBarScrollBehavior$nestedScrollConnection$1 enterAlwaysSearchBarScrollBehavior$nestedScrollConnection$1 = new EnterAlwaysSearchBarScrollBehavior$nestedScrollConnection$1();
        enterAlwaysSearchBarScrollBehavior$nestedScrollConnection$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.nestedScrollConnection = enterAlwaysSearchBarScrollBehavior$nestedScrollConnection$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* renamed from: access$settleSearchBar-OhffZ5M, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m1255access$settleSearchBarOhffZ5M(androidx.compose.material3.EnterAlwaysSearchBarScrollBehavior r10, float r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.EnterAlwaysSearchBarScrollBehavior.m1255access$settleSearchBarOhffZ5M(androidx.compose.material3.EnterAlwaysSearchBarScrollBehavior, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final float get_contentOffset() {
        return this._contentOffset$delegate.getFloatValue();
    }

    private final float get_scrollOffset() {
        return this._scrollOffset$delegate.getFloatValue();
    }

    private final float get_scrollOffsetLimit() {
        return this._scrollOffsetLimit$delegate.getFloatValue();
    }

    private final void set_contentOffset(float f) {
        ((SnapshotMutableFloatStateImpl) this._contentOffset$delegate).setFloatValue(f);
    }

    private final void set_scrollOffset(float f) {
        ((SnapshotMutableFloatStateImpl) this._scrollOffset$delegate).setFloatValue(f);
    }

    private final void set_scrollOffsetLimit(float f) {
        ((SnapshotMutableFloatStateImpl) this._scrollOffsetLimit$delegate).setFloatValue(f);
    }

    public final Function0 getCanScroll() {
        return this.canScroll;
    }

    @Override // androidx.compose.material3.SearchBarScrollBehavior
    public float getContentOffset() {
        return get_contentOffset();
    }

    public final DecayAnimationSpec getFlingAnimationSpec() {
        return this.flingAnimationSpec;
    }

    @Override // androidx.compose.material3.SearchBarScrollBehavior
    public NestedScrollConnection getNestedScrollConnection() {
        return this.nestedScrollConnection;
    }

    public final boolean getReverseLayout() {
        return this.reverseLayout;
    }

    @Override // androidx.compose.material3.SearchBarScrollBehavior
    public float getScrollOffset() {
        return get_scrollOffset();
    }

    @Override // androidx.compose.material3.SearchBarScrollBehavior
    public float getScrollOffsetLimit() {
        return get_scrollOffsetLimit();
    }

    public final AnimationSpec getSnapAnimationSpec() {
        return this.snapAnimationSpec;
    }

    @Override // androidx.compose.material3.SearchBarScrollBehavior
    public Modifier searchBarScrollBehavior(Modifier modifier) {
        Orientation orientation = Orientation.Vertical;
        EnterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda1 enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda1 = new EnterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda1(1);
        enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        Modifier modifierClipToBounds = ClipKt.clipToBounds(DraggableKt.draggable$default(modifier, DraggableKt.DraggableState(enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda1), orientation, ((Boolean) this.canScroll.invoke()).booleanValue(), null, false, new AnonymousClass2(null), false, 184));
        EnterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda3 enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda3 = new EnterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda3();
        enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        Modifier modifierLayout = LayoutModifierKt.layout(modifierClipToBounds, enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda3);
        EnterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda1 enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda12 = new EnterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda1(2);
        enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return OnRemeasuredModifierKt.onSizeChanged(modifierLayout, enterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda12);
    }

    @Override // androidx.compose.material3.SearchBarScrollBehavior
    public void setContentOffset(float f) {
        set_contentOffset(f);
    }

    @Override // androidx.compose.material3.SearchBarScrollBehavior
    public void setScrollOffset(float f) {
        set_scrollOffset(RangesKt___RangesKt.coerceIn(f, getScrollOffsetLimit(), 0.0f));
    }

    @Override // androidx.compose.material3.SearchBarScrollBehavior
    public void setScrollOffsetLimit(float f) {
        set_scrollOffsetLimit(f);
    }
}
