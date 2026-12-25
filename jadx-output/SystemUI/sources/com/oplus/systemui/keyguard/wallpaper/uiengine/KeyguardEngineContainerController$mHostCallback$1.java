package com.oplus.systemui.keyguard.wallpaper.uiengine;

import android.app.PendingIntent;
import android.content.Intent;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.ViewMediatorCallback;
import com.android.keyguard.base.HostCallback;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardEngineContainerController$mHostCallback$1 implements HostCallback {
    public Intent mIntent;
    public /* synthetic */ KeyguardEngineContainerController this$0;

    @Override // com.android.keyguard.base.HostCallback
    public final void deliverIntent(Intent intent, PendingIntent pendingIntent) {
        KgdLogUtil.i("KeyguardEngineContainer", "intent = " + intent);
        this.mIntent = intent;
    }

    @Override // com.android.keyguard.base.HostCallback
    public final void keyguardDone(boolean z, int i) {
        KeyguardEngineContainerController keyguardEngineContainerController = this.this$0;
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "keyguardDone actionAfterKeyguardDone = ", "KeyguardEngineContainer");
        Intent intentCreateOplusKeyguardIntent = i == 100 ? this.mIntent : KeyguardUtils.Companion.createOplusKeyguardIntent(keyguardEngineContainerController.getMContext(), i);
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("keyguardDone intent = ", "KeyguardEngineContainer", intentCreateOplusKeyguardIntent != null);
        if (intentCreateOplusKeyguardIntent != null) {
            keyguardEngineContainerController.getMActivityStarter().startActivity(intentCreateOplusKeyguardIntent, true);
            return;
        }
        ViewMediatorCallback viewMediatorCallback = ((KeyguardViewMediator) keyguardEngineContainerController.getKeyguardViewMediator().get()).getViewMediatorCallback();
        if (viewMediatorCallback != null) {
            KgdLogUtil.i("KeyguardViewMediator", "dismissKeyguard callback");
            ((KeyguardViewMediator.AnonymousClass5) viewMediatorCallback).this$0.dismiss(null, null);
        }
    }

    @Override // com.android.keyguard.base.HostCallback
    public final void userActivity() {
    }
}
