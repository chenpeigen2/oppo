package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureComponentInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ScreenCaptureComponentInteractor$initializeForType$3 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ScreenCaptureComponentInteractor$initializeForType$3 screenCaptureComponentInteractor$initializeForType$3 = new ScreenCaptureComponentInteractor$initializeForType$3(3, (Continuation) obj3);
        screenCaptureComponentInteractor$initializeForType$3.L$0 = (ScreenCaptureUiState) obj;
        screenCaptureComponentInteractor$initializeForType$3.Z$0 = zBooleanValue;
        return screenCaptureComponentInteractor$initializeForType$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenCaptureUiState screenCaptureUiState = (ScreenCaptureUiState) this.L$0;
        boolean z = this.Z$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new ScreenCaptureComponentInteractor.CapturingContext(screenCaptureUiState, z);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
