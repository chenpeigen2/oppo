package com.android.systemui.dagger;

import android.content.Context;
import android.os.Looper;
import com.android.systemui.dagger.SysUIComponent;
import com.android.systemui.flags.SystemPropertiesHelper;
import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.util.InitializationChecker;
import com.android.wm.shell.dagger.WMComponent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface GlobalRootComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Builder {
        GlobalRootComponent build();

        Builder context(Context context);

        Builder instrumentationTest(boolean z);
    }

    InitializationChecker getInitializationChecker();

    Looper getMainLooper();

    ProcessWrapper getProcessWrapper();

    SysUIComponent.Builder getSysUIComponent();

    SystemPropertiesHelper getSystemPropertiesHelper();

    WMComponent.Builder getWMComponentBuilder();
}
