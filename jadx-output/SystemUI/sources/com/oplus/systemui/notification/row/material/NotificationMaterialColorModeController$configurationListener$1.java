package com.oplus.systemui.notification.row.material;

import android.util.Log;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationMaterialColorModeController$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ NotificationMaterialColorModeController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        NotificationMaterialColorConfig.INSTANCE.onConfigurationChanged("onThemeChanged");
        NotificationMaterialColorModeController notificationMaterialColorModeController = this.this$0;
        BuildersKt.launch$default(notificationMaterialColorModeController.coroutineScope, Dispatchers.getIO(), null, new NotificationMaterialColorModeController$configurationListener$1$onThemeChanged$1(notificationMaterialColorModeController, null), 2);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        NotificationMaterialColorModeController notificationMaterialColorModeController = this.this$0;
        boolean zIsNightMode = OplusDarkModeUtil.isNightMode(notificationMaterialColorModeController.context);
        if (((Boolean) notificationMaterialColorModeController.getDarkMode().getValue()).booleanValue() != zIsNightMode) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "MaterialColorController-->".concat("onUiModeChanged: darkMode new=" + zIsNightMode + ", last=" + notificationMaterialColorModeController.getDarkMode().getValue()));
            }
            NotificationMaterialColorConfig.INSTANCE.onConfigurationChanged("onUiModeChanged");
            notificationMaterialColorModeController._darkMode.setValue(Boolean.valueOf(zIsNightMode));
        }
    }
}
