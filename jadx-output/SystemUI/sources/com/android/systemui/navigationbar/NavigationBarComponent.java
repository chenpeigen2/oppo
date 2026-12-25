package com.android.systemui.navigationbar;

import android.content.Context;
import android.os.Bundle;
import com.android.systemui.navigationbar.views.NavigationBar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface NavigationBarComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        NavigationBarComponent create(Context context, Bundle bundle);
    }

    NavigationBar getNavigationBar();
}
