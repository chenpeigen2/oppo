package com.oplus.systemui.statusbar.util;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StatusBarViewUtil {
    public static final StatusBarViewUtil INSTANCE = new StatusBarViewUtil();

    public static final void setContentDescription(View view, String str, String str2, String str3) {
        if (view == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        view.setContentDescription(str + " " + str2 + " " + str3);
    }
}
