package com.android.systemui.qs.external;

import android.content.ComponentName;
import android.graphics.drawable.Icon;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import com.android.internal.statusbar.IAddTileResultCallback;
import com.android.systemui.statusbar.CommandQueue;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TileServiceRequestController$commandQueueCallback$1 implements CommandQueue.Callbacks {
    public /* synthetic */ TileServiceRequestController this$0;

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void cancelRequestAddTile(String str) {
        Function1 function1 = this.this$0.dialogCanceller;
        if (function1 != null) {
            function1.invoke(str);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void requestAddTile(int i, ComponentName componentName, CharSequence charSequence, CharSequence charSequence2, Icon icon, IAddTileResultCallback iAddTileResultCallback) {
        TileServiceRequestController tileServiceRequestController = this.this$0;
        TileServiceRequestController$commandQueueCallback$1$requestAddTile$1 tileServiceRequestController$commandQueueCallback$1$requestAddTile$1 = new TileServiceRequestController$commandQueueCallback$1$requestAddTile$1();
        tileServiceRequestController$commandQueueCallback$1$requestAddTile$1.$callback = iAddTileResultCallback;
        VarHandle.storeStoreFence();
        tileServiceRequestController.requestTileAdd(i, componentName, charSequence, charSequence2, icon, tileServiceRequestController$commandQueueCallback$1$requestAddTile$1);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }
}
