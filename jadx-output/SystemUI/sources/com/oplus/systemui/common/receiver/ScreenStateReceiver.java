package com.oplus.systemui.common.receiver;

import android.content.Context;
import android.content.Intent;
import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import com.oplusos.systemui.common.receiver.AbstractReceiver;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ScreenStateReceiver extends AbstractReceiver {
    public static volatile ScreenStateReceiver sInstance;
    public Object mWatchdogInstance;
    public Method mWatchdogNotifyScreenStateChangedMethod;

    public static ScreenStateReceiver getInstance() {
        if (sInstance == null) {
            synchronized (ScreenStateReceiver.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ScreenStateReceiver();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{"android.intent.action.SCREEN_OFF", "android.intent.action.SCREEN_ON"};
    }

    public final void notifyScreenOff(boolean z) {
        if (this.mWatchdogInstance == null || this.mWatchdogNotifyScreenStateChangedMethod == null) {
            try {
                Class<?> cls = Class.forName("android.os.OplusAppWatchdog");
                Class[] clsArr = new Class[0];
                Object objInvoke = cls.getMethod("getInstance", null).invoke(cls, null);
                this.mWatchdogInstance = objInvoke;
                if (objInvoke == null) {
                    return;
                } else {
                    this.mWatchdogNotifyScreenStateChangedMethod = cls.getMethod("notifyScreenStateChanged", Boolean.TYPE);
                }
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                LogUtil.e(LogUtil.TAG, "Keyguard", "notifyScreenOff get method error", e);
            }
        }
        Method method = this.mWatchdogNotifyScreenStateChangedMethod;
        if (method != null) {
            try {
                method.invoke(this.mWatchdogInstance, Boolean.valueOf(z));
            } catch (IllegalAccessException | InvocationTargetException e2) {
                LogUtil.e(LogUtil.TAG, "Keyguard", "notifyScreenOff method invoke error", e2);
            }
        }
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public final void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            OplusUiOffloadThread oplusUiOffloadThread = OplusUiOffloadThread.getInstance();
            ScreenStateReceiver$$ExternalSyntheticLambda0 screenStateReceiver$$ExternalSyntheticLambda0 = new ScreenStateReceiver$$ExternalSyntheticLambda0(0);
            screenStateReceiver$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            oplusUiOffloadThread.runOnSubThread(screenStateReceiver$$ExternalSyntheticLambda0);
            return;
        }
        if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
            OplusUiOffloadThread oplusUiOffloadThread2 = OplusUiOffloadThread.getInstance();
            ScreenStateReceiver$$ExternalSyntheticLambda0 screenStateReceiver$$ExternalSyntheticLambda02 = new ScreenStateReceiver$$ExternalSyntheticLambda0(1);
            screenStateReceiver$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            oplusUiOffloadThread2.runOnSubThread(screenStateReceiver$$ExternalSyntheticLambda02);
        }
    }
}
