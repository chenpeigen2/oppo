package com.android.systemui.dreams.homecontrols.service;

import com.android.systemui.dreams.DreamLogger;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.util.service.ObservableServiceConnection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteHomeControlsDataSourceDelegator$callback$1 implements ObservableServiceConnection.Callback {
    public /* synthetic */ RemoteHomeControlsDataSourceDelegator this$0;

    @Override // com.android.systemui.util.service.ObservableServiceConnection.Callback
    public final void onConnected(Object obj) {
        RemoteHomeControlsDataSourceDelegator remoteHomeControlsDataSourceDelegator = this.this$0;
        Logger.d$default(remoteHomeControlsDataSourceDelegator.logger, "Service connected", null, 2, null);
        remoteHomeControlsDataSourceDelegator.proxyState.setValue((HomeControlsRemoteProxy) obj);
    }

    @Override // com.android.systemui.util.service.ObservableServiceConnection.Callback
    public final void onDisconnected(int i) {
        RemoteHomeControlsDataSourceDelegator remoteHomeControlsDataSourceDelegator = this.this$0;
        DreamLogger dreamLogger = remoteHomeControlsDataSourceDelegator.logger;
        RemoteHomeControlsDataSourceDelegator$callback$1$$ExternalSyntheticLambda0 remoteHomeControlsDataSourceDelegator$callback$1$$ExternalSyntheticLambda0 = new RemoteHomeControlsDataSourceDelegator$callback$1$$ExternalSyntheticLambda0(0);
        LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, remoteHomeControlsDataSourceDelegator$callback$1$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        dreamLogger.getBuffer().commit(logMessageObtain);
        remoteHomeControlsDataSourceDelegator.proxyState.setValue(null);
    }
}
