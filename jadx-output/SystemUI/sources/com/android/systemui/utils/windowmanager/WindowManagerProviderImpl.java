package com.android.systemui.utils.windowmanager;

import android.content.Context;
import android.view.WindowManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowManagerProviderImpl implements WindowManagerProvider {
    @Override // com.android.systemui.utils.windowmanager.WindowManagerProvider
    public WindowManager getWindowManager(Context context) {
        return WindowManagerUtils.getWindowManager(context);
    }
}
