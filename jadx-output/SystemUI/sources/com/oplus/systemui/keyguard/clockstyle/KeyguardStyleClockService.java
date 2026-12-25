package com.oplus.systemui.keyguard.clockstyle;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.clockstyle.IOplusKeyguardStyleClockService;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardStyleClockService extends Service {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardStyleClockService";
    private final IOplusKeyguardStyleClockService.Stub binder = new IOplusKeyguardStyleClockService.Stub() { // from class: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockService$binder$1
        @Override // com.oplus.systemui.keyguard.clockstyle.IOplusKeyguardStyleClockService
        public void onCall(String str, Bundle bundle) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onCall ", str, "KeyguardStyleClockService-->", "SystemUi--Keyguard");
            }
        }

        @Override // com.oplus.systemui.keyguard.clockstyle.IOplusKeyguardStyleClockService
        public int registerServiceCallback(IOplusKeyguardStyleClockServiceCallback iOplusKeyguardStyleClockServiceCallback, String str) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockService-->".concat("register OplusKeyguardServiceCallback cb: " + iOplusKeyguardStyleClockServiceCallback + ", token: " + str));
            }
            return KeyguardStyleClockStateController.Companion.getInstance().registerClockStateCallback(iOplusKeyguardStyleClockServiceCallback, str);
        }

        @Override // com.oplus.systemui.keyguard.clockstyle.IOplusKeyguardStyleClockService
        public void unregisterServiceCallback(String str) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("unregister OplusKeyguardServiceCallback token: ", str, "KeyguardStyleClockService-->", "SystemUi--Keyguard");
            }
            KeyguardStyleClockStateController.Companion.getInstance().unregisterClockStateCallback(str);
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockService-->onBind");
        }
        return this.binder;
    }
}
