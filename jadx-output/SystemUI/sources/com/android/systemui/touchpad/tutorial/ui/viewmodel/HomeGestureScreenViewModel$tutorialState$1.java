package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.touchpad.tutorial.ui.gesture.GestureState;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class HomeGestureScreenViewModel$tutorialState$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ HomeGestureScreenViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeGestureScreenViewModel$tutorialState$1(HomeGestureScreenViewModel homeGestureScreenViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = homeGestureScreenViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HomeGestureScreenViewModel$tutorialState$1 homeGestureScreenViewModel$tutorialState$1 = new HomeGestureScreenViewModel$tutorialState$1(this.this$0, (Continuation) obj3);
        homeGestureScreenViewModel$tutorialState$1.L$0 = (GestureState) obj;
        homeGestureScreenViewModel$tutorialState$1.L$1 = (GestureState) obj2;
        return homeGestureScreenViewModel$tutorialState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GestureState gestureState = (GestureState) this.L$0;
        GestureState gestureState2 = (GestureState) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (gestureState instanceof GestureState.NotStarted) {
            this.this$0.hasPartialSuccessOccurred = false;
        }
        if (gestureState2 instanceof GestureState.PartialSuccess) {
            this.this$0.hasPartialSuccessOccurred = true;
        }
        return TuplesKt.to(gestureState2, new TutorialAnimationProperties(this.this$0.hasPartialSuccessOccurred ? "drag with gesture 2" : "drag with gesture 1", "release playback realtime", R.raw.trackpad_recent_then_home_success));
    }
}
