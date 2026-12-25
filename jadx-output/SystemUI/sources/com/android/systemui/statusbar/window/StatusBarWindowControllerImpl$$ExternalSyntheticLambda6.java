package com.android.systemui.statusbar.window;

import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.unfold.util.JankMonitorTransitionProgressListener;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StatusBarWindowControllerImpl$$ExternalSyntheticLambda6 implements Consumer {
    public /* synthetic */ StatusBarWindowControllerImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        StatusBarWindowControllerImpl statusBarWindowControllerImpl = this.f$0;
        StatusBarWindowControllerImpl$$ExternalSyntheticLambda9 statusBarWindowControllerImpl$$ExternalSyntheticLambda9 = new StatusBarWindowControllerImpl$$ExternalSyntheticLambda9();
        statusBarWindowControllerImpl$$ExternalSyntheticLambda9.f$0 = statusBarWindowControllerImpl;
        VarHandle.storeStoreFence();
        ((UnfoldTransitionProgressProvider) obj).addCallback(new JankMonitorTransitionProgressListener(statusBarWindowControllerImpl$$ExternalSyntheticLambda9));
    }
}
