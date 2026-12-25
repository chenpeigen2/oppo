package com.android.systemui.statusbar.phone.fragment;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.util.settings.SecureSettings;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class StatusBarIconBlocklistKt {
    public static final List<String> getStatusBarIconBlocklist(Resources resources, SecureSettings secureSettings) {
        List list = ArraysKt___ArraysKt.toList(resources.getStringArray(R.array.config_keyguard_statusbar_icon_blocklist));
        String string = resources.getString(17042168);
        boolean z = secureSettings.getIntForUser("status_bar_show_vibrate_icon", 0, -2) == 0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((String) obj).equals(string) || z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
