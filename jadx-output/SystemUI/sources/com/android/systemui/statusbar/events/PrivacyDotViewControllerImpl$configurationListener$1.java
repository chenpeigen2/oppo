package com.android.systemui.statusbar.events;

import com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyDotViewControllerImpl$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ PrivacyDotViewControllerImpl this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
        DelayableExecutor uiExecutor = privacyDotViewControllerImpl.getUiExecutor();
        PrivacyDotViewControllerImpl.RunnableC16301 runnableC16301 = new PrivacyDotViewControllerImpl.RunnableC16301(1);
        runnableC16301.this$0 = privacyDotViewControllerImpl;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) uiExecutor).execute(runnableC16301);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLayoutDirectionChanged(boolean z) {
        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
        DelayableExecutor uiExecutor = privacyDotViewControllerImpl.getUiExecutor();
        PrivacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1 privacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1 = new PrivacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1();
        privacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1.this$0 = privacyDotViewControllerImpl;
        privacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1.this$1 = this;
        privacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1.$isRtl = z;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) uiExecutor).execute(privacyDotViewControllerImpl$configurationListener$1$onLayoutDirectionChanged$1);
    }
}
