package com.android.systemui.statusbar.window;

import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StatusBarWindowControllerImpl$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ StatusBarWindowControllerImpl f$0;
    public /* synthetic */ StatusBarWindowControllerImpl.State f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StatusBarWindowControllerImpl statusBarWindowControllerImpl = this.f$0;
        StatusBarWindowControllerImpl.State state = this.f$1;
        LogMessage logMessage = (LogMessage) obj;
        logMessage.setInt1(statusBarWindowControllerImpl.mDisplayId);
        logMessage.setBool1(state.mForceStatusBarVisible);
        logMessage.setBool2(state.mIsLaunchAnimationRunning);
        logMessage.setBool3(state.mOngoingProcessRequiresStatusBarVisible);
        return Unit.INSTANCE;
    }
}
