package com.android.settingslib.notification.modes;

import android.annotation.Nullable;
import android.app.AutomaticZenRule;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.service.notification.ZenModeConfig;
import android.util.Log;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.systemui.R;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ZenModesBackend {
    public static ZenModesBackend sInstance;
    public final Context mContext;
    public final NotificationManager mNotificationManager;

    public ZenModesBackend(Context context, NotificationManager notificationManager) {
        this.mContext = context;
        this.mNotificationManager = notificationManager;
    }

    public static void setInstance(@Nullable ZenModesBackend zenModesBackend) {
        sInstance = zenModesBackend;
    }

    public List<ZenMode> getModes() {
        Map<String, AutomaticZenRule> automaticZenRules = this.mNotificationManager.getAutomaticZenRules();
        ZenModeConfig zenModeConfig = this.mNotificationManager.getZenModeConfig();
        ArrayList arrayList = new ArrayList();
        ZenModeConfig.ZenRule zenRule = zenModeConfig.manualRule;
        AutomaticZenRule automaticZenRuleBuild = new AutomaticZenRule.Builder(this.mContext.getString(R.string.zen_mode_do_not_disturb_name), zenRule.conditionId).setPackage("android").setType(0).setZenPolicy(zenRule.zenPolicy).setDeviceEffects(zenRule.zenDeviceEffects).setManualInvocationAllowed(true).setConfigurationActivity((ComponentName) null).setInterruptionFilter(zenModeConfig.isManualActive() ? NotificationManager.zenModeToInterruptionFilter(zenRule.zenMode) : 2).build();
        boolean zIsManualActive = zenModeConfig.isManualActive();
        Instant instant = zenRule.lastManualActivation;
        ZenMode.Status status = ZenMode.Status.ENABLED;
        ZenMode.Status status2 = ZenMode.Status.ENABLED_AND_ACTIVE;
        arrayList.add(new ZenMode("MANUAL_RULE", automaticZenRuleBuild, ZenMode.Kind.MANUAL_DND, zIsManualActive ? status2 : status, instant));
        for (Map.Entry<String, AutomaticZenRule> entry : automaticZenRules.entrySet()) {
            String key = entry.getKey();
            ZenModeConfig.ZenRule zenRule2 = (ZenModeConfig.ZenRule) zenModeConfig.automaticRules.get(key);
            if (zenRule2 != null) {
                arrayList.add(new ZenMode(key, entry.getValue(), ZenModeConfig.isImplicitRuleId(key) ? ZenMode.Kind.IMPLICIT : ZenMode.Kind.NORMAL, zenRule2.enabled ? zenRule2.isActive() ? status2 : status : zenRule2.disabledOrigin == 3 ? ZenMode.Status.DISABLED_BY_USER : ZenMode.Status.DISABLED_BY_OTHER, zenRule2.lastManualActivation));
            } else {
                Log.w("ZenModeBackend", "Found AZR " + entry.getValue() + " but no corresponding entry in ZenModeConfig (" + zenModeConfig + "). Skipping");
            }
        }
        arrayList.sort(ZenMode.PRIORITIZING_COMPARATOR);
        return arrayList;
    }
}
