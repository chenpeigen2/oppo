package com.oplus.systemui.notification.extbutton.mcs;

import com.oplus.systemui.notification.extbutton.model.ExtButtonInfo;
import java.util.Map;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface McsExtButtonCallback {
    Pair<String, String> getGroupAppAndChannelName(String str);

    void onGroupButtonAdd(String str, ExtButtonInfo extButtonInfo, ExtButtonInfo extButtonInfo2, String str2);

    void onGroupButtonRemove(String str);

    void onMcsDataReport(String str, String str2, Map<String, String> map);

    void onMcsLog(int i, String str, String str2);

    void onSilentDialogShow(String str, String str2, String str3);
}
