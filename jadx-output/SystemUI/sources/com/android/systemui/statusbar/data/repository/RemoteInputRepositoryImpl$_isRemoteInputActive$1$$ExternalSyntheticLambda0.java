package com.android.systemui.statusbar.data.repository;

import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.RemoteInputController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class RemoteInputRepositoryImpl$_isRemoteInputActive$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ RemoteInputRepositoryImpl f$0;
    public /* synthetic */ RemoteInputRepositoryImpl$_isRemoteInputActive$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RemoteInputRepositoryImpl remoteInputRepositoryImpl = this.f$0;
        RemoteInputRepositoryImpl$_isRemoteInputActive$1$callback$1 remoteInputRepositoryImpl$_isRemoteInputActive$1$callback$1 = this.f$1;
        NotificationRemoteInputManager notificationRemoteInputManager = remoteInputRepositoryImpl.notificationRemoteInputManager;
        RemoteInputController remoteInputController = notificationRemoteInputManager.mRemoteInputController;
        if (remoteInputController != null) {
            remoteInputController.mCallbacks.remove(remoteInputRepositoryImpl$_isRemoteInputActive$1$callback$1);
        } else {
            notificationRemoteInputManager.mControllerCallbacks.remove(remoteInputRepositoryImpl$_isRemoteInputActive$1$callback$1);
        }
        return Unit.INSTANCE;
    }
}
