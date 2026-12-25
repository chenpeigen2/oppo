package com.android.systemui.biometrics.domain.interactor;

import android.util.Log;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UdfpsOverlayInteractor$udfpsOverlayParams$1$callback$1 implements AuthController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.biometrics.AuthController.Callback
    public final void onUdfpsLocationChanged(UdfpsOverlayParams udfpsOverlayParams) {
        Log.d("UdfpsOverlayInteractor", "udfpsOverlayParams updated " + udfpsOverlayParams);
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, udfpsOverlayParams, "UdfpsOverlayInteractor", "update udfpsOverlayParams");
    }
}
