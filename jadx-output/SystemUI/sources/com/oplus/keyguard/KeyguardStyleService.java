package com.oplus.keyguard;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.keyguard.IOplusKeyguardStyleService;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class KeyguardStyleService extends Service {
    public final IOplusKeyguardStyleService.Stub mBinder = new AnonymousClass1();
    public KeyguardStyleService mContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.KeyguardStyleService$1, reason: invalid class name */
    class AnonymousClass1 extends IOplusKeyguardStyleService.Stub {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCall$0(String str, Bundle bundle) {
            if ("requestScreenState".equals(str)) {
                int i = bundle.getInt("state");
                int i2 = bundle.getInt("duration");
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d("Keyguard", "KeyguardStyleService", TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "requestScreenState, state ", ", duration "));
                }
                SmoothTransitionController.getInstance(KeyguardStyleService.this.mContext).requestScreenStateForKeyguardStyleComponent(Binder.getCallingPid() + "#" + KeyguardStyleService.this.mBinder.hashCode(), i2);
            }
            if ("OpenSmoothTransition".equals(str)) {
                SmoothTransitionController.getInstance(KeyguardStyleService.this.mContext).setEnableSmoothTransitionState(bundle.getBoolean("open"));
            }
            if ("EnablePanoramicAllDay".equals(str)) {
                SmoothTransitionController.getInstance(KeyguardStyleService.this.mContext).setPanoramicSupportedByRemote();
            }
        }

        @Override // com.oplus.keyguard.IOplusKeyguardStyleService
        public void onCall(String str, Bundle bundle) {
            if (LogUtil.getNormalDebug()) {
                FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("onCall ", str, "Keyguard", "KeyguardStyleService");
            }
            KeyguardStyleService$1$$ExternalSyntheticLambda0 keyguardStyleService$1$$ExternalSyntheticLambda0 = new KeyguardStyleService$1$$ExternalSyntheticLambda0();
            keyguardStyleService$1$$ExternalSyntheticLambda0.f$0 = this;
            keyguardStyleService$1$$ExternalSyntheticLambda0.f$1 = str;
            keyguardStyleService$1$$ExternalSyntheticLambda0.f$2 = bundle;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThreadAtFront(keyguardStyleService$1$$ExternalSyntheticLambda0);
        }

        @Override // com.oplus.keyguard.IOplusKeyguardStyleService
        public int registerOplusKeyguardServiceCallback(IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d("Keyguard", "KeyguardStyleService", "register OplusKeyguardServiceCallback:" + iOplusKeyguardStyleServiceCallback);
            }
            return SmoothTransitionController.getInstance(KeyguardStyleService.this.mContext).registerSmoothTransitionCallback(iOplusKeyguardStyleServiceCallback, false, false);
        }

        @Override // com.oplus.keyguard.IOplusKeyguardStyleService
        public void unregisterOplusKeyguardServiceCallback(IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d("Keyguard", "KeyguardStyleService", "unregister OplusKeyguardServiceCallback");
            }
            SmoothTransitionController.getInstance(KeyguardStyleService.this.mContext).unregisterSmoothTransitionCallback(iOplusKeyguardStyleServiceCallback);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d("Keyguard", "KeyguardStyleService", "onBind");
        }
        return this.mBinder;
    }

    @Override // android.app.Service
    public final void onCreate() {
        this.mContext = this;
    }
}
