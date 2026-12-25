package com.oplus.systemui.statusbar.notification.collection;

import android.content.res.Configuration;
import android.content.res.OplusBaseConfigurationAddon;
import android.util.Log;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ThreadManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationResolverExImpl$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ NotificationResolverExImpl this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        NotificationResolverExImpl notificationResolverExImpl = this.this$0;
        long uxIconConfig = OplusBaseConfigurationAddon.getUxIconConfig(configuration);
        long themeChanged = OplusBaseConfigurationAddon.getThemeChanged(configuration);
        long themeChangedFlags = OplusBaseConfigurationAddon.getThemeChangedFlags(configuration);
        if (notificationResolverExImpl.mLastIconConfiguration == uxIconConfig && notificationResolverExImpl.mLastThemeChangeFlag == themeChangedFlags && notificationResolverExImpl.mLastThemeChange == themeChanged) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(uxIconConfig, "onConfigChanged update package icon, currentIconConfiguration:", ",currentThemeChangeFlag:");
            sbM.append(themeChangedFlags);
            sbM.append(", currentThemeChange:");
            sbM.append(themeChanged);
            Log.d("SystemUi--Notification", "NotificationResolverExImpl-->".concat(sbM.toString()));
        }
        notificationResolverExImpl.mLastIconConfiguration = uxIconConfig;
        notificationResolverExImpl.mLastThemeChangeFlag = themeChangedFlags;
        notificationResolverExImpl.mLastThemeChange = themeChanged;
        notificationResolverExImpl.clearAllPackageIcons();
        notificationResolverExImpl.appIconGroupColorManager.clearAll();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLocaleListChanged() {
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "NotificationResolverExImpl", null, NotificationResolverExImpl$configurationListener$1$onLocaleListChanged$1.INSTANCE, 4);
        ThreadManager companion = ThreadManager.Companion.getInstance();
        NotificationResolverExImpl notificationResolverExImpl = this.this$0;
        NotificationResolverExImpl$configurationListener$1$$ExternalSyntheticLambda0 notificationResolverExImpl$configurationListener$1$$ExternalSyntheticLambda0 = new NotificationResolverExImpl$configurationListener$1$$ExternalSyntheticLambda0();
        notificationResolverExImpl$configurationListener$1$$ExternalSyntheticLambda0.f$0 = notificationResolverExImpl;
        VarHandle.storeStoreFence();
        companion.postInThread(notificationResolverExImpl$configurationListener$1$$ExternalSyntheticLambda0);
        notificationResolverExImpl.appIconGroupColorManager.clearAll();
    }
}
