package com.android.systemui.settings;

import android.os.Bundle;
import android.os.IRemoteCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ IRemoteCallback f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        IRemoteCallback iRemoteCallback = this.f$0;
        if (iRemoteCallback != null) {
            iRemoteCallback.sendResult((Bundle) null);
        }
        return Unit.INSTANCE;
    }
}
