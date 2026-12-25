package com.android.systemui.telephony;

import android.telephony.TelephonyManager;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class TelephonyListenerManager {
    public final Executor mExecutor;
    public boolean mListening = false;
    public final TelephonyCallback mTelephonyCallback;
    public final TelephonyManager mTelephonyManager;

    public TelephonyListenerManager(TelephonyManager telephonyManager, Executor executor, TelephonyCallback telephonyCallback) {
        this.mTelephonyManager = telephonyManager;
        this.mExecutor = executor;
        this.mTelephonyCallback = telephonyCallback;
    }

    public final void updateListening() {
        if (!this.mListening) {
            TelephonyCallback telephonyCallback = this.mTelephonyCallback;
            if (!telephonyCallback.mActiveDataSubscriptionIdListeners.isEmpty() || !telephonyCallback.mCallStateListeners.isEmpty() || !telephonyCallback.mServiceStateListeners.isEmpty()) {
                this.mListening = true;
                this.mTelephonyManager.registerTelephonyCallback(this.mExecutor, this.mTelephonyCallback);
                return;
            }
        }
        if (this.mListening) {
            TelephonyCallback telephonyCallback2 = this.mTelephonyCallback;
            if (telephonyCallback2.mActiveDataSubscriptionIdListeners.isEmpty() && telephonyCallback2.mCallStateListeners.isEmpty() && telephonyCallback2.mServiceStateListeners.isEmpty()) {
                this.mTelephonyManager.unregisterTelephonyCallback(this.mTelephonyCallback);
                this.mListening = false;
            }
        }
    }
}
