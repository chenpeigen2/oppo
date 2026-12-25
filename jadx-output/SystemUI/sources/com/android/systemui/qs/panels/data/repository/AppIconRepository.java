package com.android.systemui.qs.panels.data.repository;

import android.content.pm.ApplicationInfo;
import com.android.systemui.common.shared.model.Icon;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface AppIconRepository {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AppIconRepository create();
    }

    Icon.Loaded loadIcon(ApplicationInfo applicationInfo);
}
