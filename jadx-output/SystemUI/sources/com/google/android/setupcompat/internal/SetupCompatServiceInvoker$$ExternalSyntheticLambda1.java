package com.google.android.setupcompat.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.setupcompat.ISetupCompatService;
import com.google.android.setupcompat.util.Logger;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SetupCompatServiceInvoker$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ SetupCompatServiceInvoker f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Bundle f$2;

    @Override // java.lang.Runnable
    public final void run() {
        SetupCompatServiceInvoker setupCompatServiceInvoker = this.f$0;
        String str = this.f$1;
        Bundle bundle = this.f$2;
        setupCompatServiceInvoker.getClass();
        Logger logger = SetupCompatServiceInvoker.LOG;
        try {
            ISetupCompatService service = SetupCompatServiceProvider.getInstance(setupCompatServiceInvoker.context).getService(setupCompatServiceInvoker.waitTimeInMillisForServiceConnection, TimeUnit.MILLISECONDS);
            if (service != null) {
                service.onFocusStatusChanged(bundle);
            } else {
                logger.w("Report focusChange failed since service reference is null. Are the permission valid?");
            }
        } catch (RemoteException | InterruptedException | UnsupportedOperationException | TimeoutException e) {
            logger.e("Exception occurred while " + str + " trying report windowFocusChange to SetupWizard.", e);
        }
    }
}
