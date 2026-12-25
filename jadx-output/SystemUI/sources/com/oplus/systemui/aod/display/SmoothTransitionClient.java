package com.oplus.systemui.aod.display;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.keyguard.IOplusKeyguardStyleServiceCallback;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplus.uifirst.OplusUIFirstManager;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmoothTransitionClient {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SmoothTransitionClient";
    private IOplusKeyguardStyleServiceCallback callback;
    private String clientTag;
    private final Context context;
    private final DeathRecipientImpl deathRecipient;
    public final boolean isSysUiComponent;
    public final boolean receiveSameUiState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class DeathRecipientImpl implements IBinder.DeathRecipient {
        public /* synthetic */ SmoothTransitionClient this$0;

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            Boolean boolValueOf;
            Object objM10817constructorimpl;
            IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback = this.this$0.callback;
            IBinder iBinderAsBinder = iOplusKeyguardStyleServiceCallback != null ? iOplusKeyguardStyleServiceCallback.asBinder() : null;
            if (iBinderAsBinder != null) {
                try {
                    boolValueOf = Boolean.valueOf(iBinderAsBinder.unlinkToDeath(this, 0));
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
            } else {
                boolValueOf = null;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(boolValueOf);
            if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
                LogUtil.e$default(LogUtil.TAG_AOD, "SmoothTransitionClient", "setCallBack linkToDeath failed", null, 8);
            }
            if (this.this$0.callback != null) {
                LogUtil.w$default(LogUtil.TAG_AOD, "SmoothTransitionClient", "callback died!", null, 8);
                this.this$0.callback = null;
                SmoothTransitionController.Companion.getInstance(this.this$0.getContext()).cleanInvalidateClients();
            }
        }
    }

    public SmoothTransitionClient(IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback, Context context, boolean z, boolean z2) {
        this.context = context;
        this.receiveSameUiState = z;
        this.isSysUiComponent = z2;
        DeathRecipientImpl deathRecipientImpl = new DeathRecipientImpl();
        deathRecipientImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.deathRecipient = deathRecipientImpl;
        this.clientTag = "";
        setCallBack(iOplusKeyguardStyleServiceCallback);
    }

    private final void setCallBack(IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback) {
        Unit unit;
        Object objM10817constructorimpl;
        this.callback = iOplusKeyguardStyleServiceCallback;
        this.clientTag = iOplusKeyguardStyleServiceCallback.toString();
        IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback2 = this.callback;
        IBinder iBinderAsBinder = iOplusKeyguardStyleServiceCallback2 != null ? iOplusKeyguardStyleServiceCallback2.asBinder() : null;
        if (iBinderAsBinder != null) {
            try {
                iBinderAsBinder.linkToDeath(this.deathRecipient, 0);
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            unit = null;
        }
        objM10817constructorimpl = Result.m10817constructorimpl(unit);
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) == null) {
            return;
        }
        LogUtil.e$default(LogUtil.TAG_AOD, "SmoothTransitionClient", "setCallBack linkToDeath failed", null, 8);
    }

    public final String getClientTag() {
        return this.clientTag;
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean getReceiveSameUiState() {
        return this.receiveSameUiState;
    }

    public final IOplusKeyguardStyleServiceCallback getcallback() {
        return this.callback;
    }

    public final void onAODUiStateChanged(boolean z) {
        if (this.callback == null) {
            LogUtil.e$default(LogUtil.TAG_AOD, "SmoothTransitionClient", "onAODUiStateChanged failed: callback null", null, 8);
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("shouldUpdateUi", z);
            if (this.isSysUiComponent) {
                IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback = this.callback;
                if (iOplusKeyguardStyleServiceCallback != null) {
                    iOplusKeyguardStyleServiceCallback.onCall("onAODUiStateChanged", bundle);
                    return;
                }
                return;
            }
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            try {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback2 = this.callback;
                if (iOplusKeyguardStyleServiceCallback2 != null) {
                    iOplusKeyguardStyleServiceCallback2.onCall("onAODUiStateChanged", bundle);
                }
            } finally {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
            }
        } catch (RemoteException e) {
            LogUtil.e$default(LogUtil.TAG_AOD, "SmoothTransitionClient", "onAODUiStateChanged error:" + e, null, 8);
        }
    }

    public final void onSameUiStateChanged(int i, boolean z) {
        if (!this.receiveSameUiState || this.callback == null) {
            return;
        }
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "SmoothTransitionClient-->".concat("onSameUiStateChanged, state:" + i + " anim:" + z));
            }
            Bundle bundle = new Bundle();
            bundle.putInt(LauncherMessenger.KEY_UI_STATE, i);
            bundle.putBoolean("anim", z);
            if (this.isSysUiComponent) {
                IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback = this.callback;
                if (iOplusKeyguardStyleServiceCallback != null) {
                    iOplusKeyguardStyleServiceCallback.onCall("onSameUiStateChanged", bundle);
                    return;
                }
                return;
            }
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            try {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback2 = this.callback;
                if (iOplusKeyguardStyleServiceCallback2 != null) {
                    iOplusKeyguardStyleServiceCallback2.onCall("onSameUiStateChanged", bundle);
                }
            } finally {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
            }
        } catch (RemoteException e) {
            LogUtil.e$default(LogUtil.TAG_AOD, "SmoothTransitionClient", "onSameUiStateChanged error:" + e, null, 8);
        }
    }

    public final void onUiStateChanged(int i, boolean z) {
        if (this.callback == null) {
            LogUtil.e$default(LogUtil.TAG_AOD, "SmoothTransitionClient", "onUiStateChanged failed: callback null", null, 8);
            return;
        }
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "SmoothTransitionClient-->".concat("onUiStateChanged, state:" + i + " anim:" + z));
            }
            Bundle bundle = new Bundle();
            bundle.putInt(LauncherMessenger.KEY_UI_STATE, i);
            bundle.putBoolean("anim", z);
            if (this.isSysUiComponent) {
                IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback = this.callback;
                if (iOplusKeyguardStyleServiceCallback != null) {
                    iOplusKeyguardStyleServiceCallback.onCall("onUiStateChanged", bundle);
                    return;
                }
                return;
            }
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            try {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback2 = this.callback;
                if (iOplusKeyguardStyleServiceCallback2 != null) {
                    iOplusKeyguardStyleServiceCallback2.onCall("onUiStateChanged", bundle);
                }
            } finally {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
            }
        } catch (RemoteException e) {
            LogUtil.e$default(LogUtil.TAG_AOD, "SmoothTransitionClient", "onUiStateChanged error:" + e, null, 8);
        }
    }

    public final void requestUiDeBurnin(int i, int i2) {
        if (this.callback == null) {
            LogUtil.e$default(LogUtil.TAG_AOD, "SmoothTransitionClient", "requestUiDeBurnin failed: callback null", null, 8);
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt(MultiAnimViewDelegate.PROPERTY_TRANSLATION_X, 0);
            bundle.putInt(MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, i);
            bundle.putInt("duration", i2);
            if (this.isSysUiComponent) {
                IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback = this.callback;
                if (iOplusKeyguardStyleServiceCallback != null) {
                    iOplusKeyguardStyleServiceCallback.onCall("requestUiDeBurnin", bundle);
                    return;
                }
                return;
            }
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            try {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback2 = this.callback;
                if (iOplusKeyguardStyleServiceCallback2 != null) {
                    iOplusKeyguardStyleServiceCallback2.onCall("requestUiDeBurnin", bundle);
                }
            } finally {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
            }
        } catch (RemoteException e) {
            LogUtil.e$default(LogUtil.TAG_AOD, "SmoothTransitionClient", "requestUiDeBurnin error:" + e, null, 8);
        }
    }

    public final void setClientTag(String str) {
        this.clientTag = str;
    }

    public final void updateAODType(int i) {
        if (this.callback == null) {
            LogUtil.e$default(LogUtil.TAG_AOD, "SmoothTransitionClient", "updateAODType failed: callback null", null, 8);
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("aodType", i);
            if (this.isSysUiComponent) {
                IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback = this.callback;
                if (iOplusKeyguardStyleServiceCallback != null) {
                    iOplusKeyguardStyleServiceCallback.onCall("updateAODType", bundle);
                    return;
                }
                return;
            }
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            try {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                IOplusKeyguardStyleServiceCallback iOplusKeyguardStyleServiceCallback2 = this.callback;
                if (iOplusKeyguardStyleServiceCallback2 != null) {
                    iOplusKeyguardStyleServiceCallback2.onCall("updateAODType", bundle);
                }
            } finally {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
            }
        } catch (RemoteException e) {
            LogUtil.e$default(LogUtil.TAG_AOD, "SmoothTransitionClient", "updateAODType error:" + e, null, 8);
        }
    }
}
