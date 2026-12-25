package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.phone.ui.IconManager;
import com.android.systemui.statusbar.phone.ui.StatusBarIconList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class StatusBarIconControllerEx {
    public OplusStatusIconStateSaver createIconStateSaver() {
        return new OplusStatusIconStateSaver();
    }

    public StatusBarIconView onCreateStatusBarIconView(Context context, String str, boolean z) {
        return new StatusBarIconView(context, str, null, z);
    }

    public void restoreIconInstanceState(List<? extends IconManager> list, Bundle bundle) {
    }

    public Bundle saveIconInstanceState(List<? extends IconManager> list) {
        return new Bundle();
    }

    public void setIcon(Context context, String str, int i, int i2, CharSequence charSequence, StatusBarIconList statusBarIconList) {
    }

    public boolean updateStatusBarIconDrawable(StatusBarIconView statusBarIconView, StatusBarNotification statusBarNotification, StatusBarIcon statusBarIcon, boolean z) {
        return false;
    }

    public void updateStatusBarIconGrayScale(Drawable drawable, StatusBarIconView statusBarIconView, StatusBarNotification statusBarNotification) {
    }
}
