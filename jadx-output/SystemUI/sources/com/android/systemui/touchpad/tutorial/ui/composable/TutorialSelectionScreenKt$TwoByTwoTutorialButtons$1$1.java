package com.android.systemui.touchpad.tutorial.ui.composable;

import androidx.compose.ui.focus.FocusRequester;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.Screen;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class TutorialSelectionScreenKt$TwoByTwoTutorialButtons$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ FocusRequester $backFocusRequester;
    final /* synthetic */ FocusRequester $homeFocusRequester;
    final /* synthetic */ Screen $lastSelectedScreen;
    final /* synthetic */ FocusRequester $recentAppsFocusRequester;
    final /* synthetic */ FocusRequester $switchAppsFocusRequester;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TutorialSelectionScreenKt$TwoByTwoTutorialButtons$1$1(Screen screen, FocusRequester focusRequester, FocusRequester focusRequester2, FocusRequester focusRequester3, FocusRequester focusRequester4, Continuation continuation) {
        super(2, continuation);
        this.$lastSelectedScreen = screen;
        this.$homeFocusRequester = focusRequester;
        this.$backFocusRequester = focusRequester2;
        this.$recentAppsFocusRequester = focusRequester3;
        this.$switchAppsFocusRequester = focusRequester4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TutorialSelectionScreenKt$TwoByTwoTutorialButtons$1$1(this.$lastSelectedScreen, this.$homeFocusRequester, this.$backFocusRequester, this.$recentAppsFocusRequester, this.$switchAppsFocusRequester, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TutorialSelectionScreenKt$TwoByTwoTutorialButtons$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int iOrdinal = this.$lastSelectedScreen.ordinal();
        if (iOrdinal == 1) {
            Boxing.boxBoolean(FocusRequester.m2779requestFocus3ESFkO8$default(this.$backFocusRequester));
        } else if (iOrdinal == 2) {
            Boxing.boxBoolean(FocusRequester.m2779requestFocus3ESFkO8$default(this.$homeFocusRequester));
        } else if (iOrdinal == 3) {
            Boxing.boxBoolean(FocusRequester.m2779requestFocus3ESFkO8$default(this.$recentAppsFocusRequester));
        } else if (iOrdinal == 4) {
            Boxing.boxBoolean(FocusRequester.m2779requestFocus3ESFkO8$default(this.$switchAppsFocusRequester));
        }
        return Unit.INSTANCE;
    }
}
