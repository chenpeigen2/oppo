package com.android.systemui.dagger;

import android.content.Context;
import android.os.Looper;
import com.android.systemui.dagger.GlobalRootComponent;
import com.android.systemui.dagger.ReferenceSysUIComponent;
import com.android.systemui.flags.SystemPropertiesHelper;
import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.util.InitializationChecker;
import com.android.wm.shell.dagger.WMComponent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ReferenceGlobalRootComponent extends GlobalRootComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Builder extends GlobalRootComponent.Builder {
        @Override // com.android.systemui.dagger.GlobalRootComponent.Builder
        /* synthetic */ GlobalRootComponent.Builder context(Context context);

        @Override // com.android.systemui.dagger.GlobalRootComponent.Builder
        /* synthetic */ GlobalRootComponent.Builder instrumentationTest(boolean z);
    }

    @Override // com.android.systemui.dagger.GlobalRootComponent
    /* synthetic */ InitializationChecker getInitializationChecker();

    @Override // com.android.systemui.dagger.GlobalRootComponent
    /* synthetic */ Looper getMainLooper();

    @Override // com.android.systemui.dagger.GlobalRootComponent
    /* synthetic */ ProcessWrapper getProcessWrapper();

    @Override // com.android.systemui.dagger.GlobalRootComponent
    ReferenceSysUIComponent.Builder getSysUIComponent();

    @Override // com.android.systemui.dagger.GlobalRootComponent
    /* synthetic */ SystemPropertiesHelper getSystemPropertiesHelper();

    @Override // com.android.systemui.dagger.GlobalRootComponent
    /* synthetic */ WMComponent.Builder getWMComponentBuilder();
}
