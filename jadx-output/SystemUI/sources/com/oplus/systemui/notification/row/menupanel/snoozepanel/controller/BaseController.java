package com.oplus.systemui.notification.row.menupanel.snoozepanel.controller;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.row.menupanel.snoozepanel.SettingsPanelModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BaseController {
    void resolveClickEvent(String str);

    void resolveSettingsModel(SettingsPanelModel settingsPanelModel);

    void setRow(ExpandableNotificationRow expandableNotificationRow);
}
