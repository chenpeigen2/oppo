package com.android.systemui.statusbar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.internal.statusbar.StatusBarIcon;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface OplusStatusBarIconViewEx {
    default Drawable reloadIconFromContext(int i, Context context, StatusBarIcon statusBarIcon) {
        return null;
    }
}
