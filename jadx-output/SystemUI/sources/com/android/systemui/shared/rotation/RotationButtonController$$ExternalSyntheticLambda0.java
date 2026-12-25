package com.android.systemui.shared.rotation;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.RemoteException;
import android.util.Log;
import android.view.WindowManagerGlobal;
import com.android.systemui.shared.rotation.RotationButtonController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RotationButtonController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RotationButtonController f$0;

    public /* synthetic */ RotationButtonController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        RotationButtonController rotationButtonController = this.f$0;
        switch (i) {
            case 0:
                RotationButtonController.RotationWatcher rotationWatcher = rotationButtonController.mRotationWatcher;
                try {
                    rotationButtonController.mContext.unregisterReceiver(rotationButtonController.mDockedReceiver);
                } catch (IllegalArgumentException e) {
                    Log.e("RotationButtonController", "Docked receiver already unregistered", e);
                }
                if (rotationButtonController.mRotationWatcherRegistered) {
                    try {
                        WindowManagerGlobal.getWindowManagerService().removeRotationWatcher(rotationWatcher);
                        rotationWatcher.clearHost();
                        break;
                    } catch (RemoteException e2) {
                        Log.e("RotationButtonController", "UnregisterListeners caught a RemoteException", e2);
                        return;
                    }
                }
                break;
            case 1:
                rotationButtonController.setRotateSuggestionButtonState(false);
                break;
            case 2:
                rotationButtonController.mPendingRotationSuggestion = false;
                break;
            default:
                rotationButtonController.getClass();
                Intent intentRegisterReceiver = rotationButtonController.mContext.registerReceiver(rotationButtonController.mDockedReceiver, new IntentFilter("android.intent.action.DOCK_EVENT"), null, rotationButtonController.mUiHandler);
                Executor executor = rotationButtonController.mUiExecutor;
                RotationButtonController$$ExternalSyntheticLambda6 rotationButtonController$$ExternalSyntheticLambda6 = new RotationButtonController$$ExternalSyntheticLambda6();
                rotationButtonController$$ExternalSyntheticLambda6.f$0 = rotationButtonController;
                rotationButtonController$$ExternalSyntheticLambda6.f$1 = intentRegisterReceiver;
                VarHandle.storeStoreFence();
                executor.execute(rotationButtonController$$ExternalSyntheticLambda6);
                break;
        }
    }
}
