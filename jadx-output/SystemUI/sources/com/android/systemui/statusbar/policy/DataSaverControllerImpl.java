package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.net.INetworkPolicyListener;
import android.net.NetworkPolicyManager;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.android.systemui.statusbar.policy.DataSaverController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DataSaverControllerImpl implements DataSaverController {
    public final Handler mHandler = new Handler(Looper.getMainLooper());
    public final ArrayList mListeners = new ArrayList();
    public final INetworkPolicyListener mPolicyListener = new NetworkPolicyManager.Listener() { // from class: com.android.systemui.statusbar.policy.DataSaverControllerImpl.1

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.policy.DataSaverControllerImpl$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes7.dex */
        public final class RunnableC05661 implements Runnable {
            public /* synthetic */ AnonymousClass1 this$1;
            public /* synthetic */ boolean val$isDataSaving;

            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList;
                DataSaverControllerImpl dataSaverControllerImpl = DataSaverControllerImpl.this;
                boolean z = this.val$isDataSaving;
                synchronized (dataSaverControllerImpl.mListeners) {
                    arrayList = new ArrayList(dataSaverControllerImpl.mListeners);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((DataSaverController.Listener) arrayList.get(i)).onDataSaverChanged(z);
                }
            }
        }

        public void onRestrictBackgroundChanged(boolean z) {
            Handler handler = DataSaverControllerImpl.this.mHandler;
            RunnableC05661 runnableC05661 = new RunnableC05661();
            runnableC05661.this$1 = this;
            runnableC05661.val$isDataSaving = z;
            VarHandle.storeStoreFence();
            handler.post(runnableC05661);
        }
    };
    public final NetworkPolicyManager mPolicyManager;

    public DataSaverControllerImpl(Context context) {
        this.mPolicyManager = NetworkPolicyManager.from(context);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        DataSaverController.Listener listener = (DataSaverController.Listener) obj;
        synchronized (this.mListeners) {
            try {
                this.mListeners.add(listener);
                if (this.mListeners.size() == 1) {
                    this.mPolicyManager.registerListener(this.mPolicyListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        listener.onDataSaverChanged(this.mPolicyManager.getRestrictBackground());
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        DataSaverController.Listener listener = (DataSaverController.Listener) obj;
        synchronized (this.mListeners) {
            try {
                this.mListeners.remove(listener);
                if (this.mListeners.size() == 0) {
                    this.mPolicyManager.unregisterListener(this.mPolicyListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.DataSaverController
    public void setDataSaverEnabled(boolean z) {
        this.mPolicyManager.setRestrictBackground(z);
        try {
            this.mPolicyListener.onRestrictBackgroundChanged(z);
        } catch (RemoteException unused) {
        }
    }
}
