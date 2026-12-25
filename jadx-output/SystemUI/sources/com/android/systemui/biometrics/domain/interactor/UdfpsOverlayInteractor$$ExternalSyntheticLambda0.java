package com.android.systemui.biometrics.domain.interactor;

import android.util.Log;
import com.android.systemui.biometrics.ui.viewmodel.UdfpsTouchOverlayViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class UdfpsOverlayInteractor$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ UdfpsTouchOverlayViewModel f$0;
    public /* synthetic */ UdfpsOverlayInteractor f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        UdfpsTouchOverlayViewModel udfpsTouchOverlayViewModel = this.f$0;
        UdfpsOverlayInteractor udfpsOverlayInteractor = this.f$1;
        Log.d("UdfpsOverlayInteractor", udfpsTouchOverlayViewModel + " invokeOnCompletion shouldHandleTouches=false");
        udfpsOverlayInteractor.setHandleTouches(false);
        return Unit.INSTANCE;
    }
}
