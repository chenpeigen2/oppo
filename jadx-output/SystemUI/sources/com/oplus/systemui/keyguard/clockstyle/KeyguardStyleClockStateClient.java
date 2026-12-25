package com.oplus.systemui.keyguard.clockstyle;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.oplus.uifirst.OplusUIFirstManager;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardStyleClockStateClient {
    public static final Companion Companion = new Companion();
    private static final String EXTRA_LIVE_CLOCK_UNLOCK_PROGRESS = "liveClockUnlockProgress";
    private static final String EXTRA_VEL = "vel";
    private static final String METHOD_UPDATE_LIVE_CLOCK_UNLOCK_PROGRESS = "updateLiveClockUnlockProgress";
    private static final String METHOD_UPDATE_LIVE_CLOCK_UNLOCK_TOUCH_UP = "updateLiveClockUnlockTouchUp";
    private static final String METHOD_UPDATE_SYSTEM_CLOCK_TIME = "updateSystemClockTime";
    private static final String NAME_SYSTEM_CLOCK_TIME = "systemClockTime";
    private static final String TAG = "KeyguardStyleClockStateClient";
    private IOplusKeyguardStyleClockServiceCallback callback;
    private String clientTag;
    private final DeathRecipientImpl deathRecipient;
    private String token;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DeathRecipientImpl implements IBinder.DeathRecipient {
        public /* synthetic */ KeyguardStyleClockStateClient this$0;

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            Object objM10817constructorimpl;
            IOplusKeyguardStyleClockServiceCallback iOplusKeyguardStyleClockServiceCallback = this.this$0.callback;
            Boolean boolValueOf = null;
            IBinder iBinderAsBinder = iOplusKeyguardStyleClockServiceCallback != null ? iOplusKeyguardStyleClockServiceCallback.asBinder() : null;
            if (iBinderAsBinder != null) {
                try {
                    boolValueOf = Boolean.valueOf(iBinderAsBinder.unlinkToDeath(this, 0));
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
            }
            objM10817constructorimpl = Result.m10817constructorimpl(boolValueOf);
            if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
                KgdLogUtil.e(KeyguardStyleClockStateClient.TAG, "setCallBack linkToDeath failed");
            }
            if (this.this$0.callback != null) {
                KgdLogUtil.w(KeyguardStyleClockStateClient.TAG, "callback died!");
                this.this$0.callback = null;
                KeyguardStyleClockStateController.Companion.getInstance().cleanInvalidateClients(this.this$0.token);
            }
        }
    }

    public KeyguardStyleClockStateClient(IOplusKeyguardStyleClockServiceCallback iOplusKeyguardStyleClockServiceCallback, String str) {
        Object objM10817constructorimpl;
        DeathRecipientImpl deathRecipientImpl = new DeathRecipientImpl();
        deathRecipientImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.deathRecipient = deathRecipientImpl;
        this.clientTag = "";
        this.token = str;
        this.callback = iOplusKeyguardStyleClockServiceCallback;
        this.clientTag = iOplusKeyguardStyleClockServiceCallback.toString();
        IOplusKeyguardStyleClockServiceCallback iOplusKeyguardStyleClockServiceCallback2 = this.callback;
        Unit unit = null;
        IBinder iBinderAsBinder = iOplusKeyguardStyleClockServiceCallback2 != null ? iOplusKeyguardStyleClockServiceCallback2.asBinder() : null;
        if (iBinderAsBinder != null) {
            try {
                iBinderAsBinder.linkToDeath(deathRecipientImpl, 0);
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
        }
        objM10817constructorimpl = Result.m10817constructorimpl(unit);
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockStateClient-->setCallBack linkToDeath failed");
        }
    }

    public final String getClientTag() {
        return this.clientTag;
    }

    public final String getToken() {
        return this.token;
    }

    public final IOplusKeyguardStyleClockServiceCallback getcallback() {
        return this.callback;
    }

    public final void notifyLiveClockUnlockProgress(float f) {
        if (this.callback != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putFloat(EXTRA_LIVE_CLOCK_UNLOCK_PROGRESS, RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f));
                KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                try {
                    OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                    IOplusKeyguardStyleClockServiceCallback iOplusKeyguardStyleClockServiceCallback = this.callback;
                    if (iOplusKeyguardStyleClockServiceCallback != null) {
                        iOplusKeyguardStyleClockServiceCallback.onCall(METHOD_UPDATE_LIVE_CLOCK_UNLOCK_PROGRESS, bundle);
                    }
                } finally {
                    OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
                }
            } catch (RemoteException e) {
                KgdLogUtil.e(TAG, "notifyLiveClockUnlockProgress error:" + e);
            }
        }
    }

    public final void notifyLiveClockUnlockTouchUp(float f) {
        IOplusKeyguardStyleClockServiceCallback iOplusKeyguardStyleClockServiceCallback = this.callback;
        if (iOplusKeyguardStyleClockServiceCallback != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("notifyLiveClockUnlockTouchUp vel:", f, "KeyguardStyleClockStateClient-->", "SystemUi--Keyguard");
            }
            Bundle bundle = new Bundle();
            bundle.putFloat(EXTRA_VEL, f);
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            try {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                try {
                    iOplusKeyguardStyleClockServiceCallback.onCall(METHOD_UPDATE_LIVE_CLOCK_UNLOCK_TOUCH_UP, bundle);
                } catch (RemoteException e) {
                    KgdLogUtil.e(TAG, "notifyLiveClockUnlockTouchUp async error:" + e.getMessage());
                }
            } finally {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
            }
        }
    }

    public final void setClientTag(String str) {
        this.clientTag = str;
    }

    public final void updateSystemClockTime() {
        if (this.callback == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockStateClient-->updateSystemClockTime failed: callback null");
                return;
            }
            return;
        }
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockStateClient-->".concat("updateSystemClockTime, currentTimeMillis: " + System.currentTimeMillis()));
            }
            Bundle bundle = new Bundle();
            bundle.putLong(NAME_SYSTEM_CLOCK_TIME, System.currentTimeMillis());
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            try {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                IOplusKeyguardStyleClockServiceCallback iOplusKeyguardStyleClockServiceCallback = this.callback;
                if (iOplusKeyguardStyleClockServiceCallback != null) {
                    iOplusKeyguardStyleClockServiceCallback.onCall(METHOD_UPDATE_SYSTEM_CLOCK_TIME, bundle);
                }
            } finally {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
            }
        } catch (RemoteException e) {
            KgdLogUtil.e(TAG, "updateSystemClockTime error:" + e);
        }
    }
}
