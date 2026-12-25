package com.oplus.systemui.dagger;

import android.content.Context;
import android.os.Looper;
import com.android.systemui.dagger.GlobalRootComponent;
import com.android.systemui.dagger.SysUIComponent;
import com.android.systemui.flags.SystemPropertiesHelper;
import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.util.InitializationChecker;
import com.android.wm.shell.dagger.WMComponent;
import com.oplus.systemui.dagger.OplusReferenceSysUIComponent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusReferenceGlobalRootComponent extends GlobalRootComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Builder extends GlobalRootComponent.Builder {
        @Override // com.android.systemui.dagger.GlobalRootComponent.Builder
        OplusReferenceGlobalRootComponent build();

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
    /* synthetic */ SysUIComponent.Builder getSysUIComponent();

    @Override // com.android.systemui.dagger.GlobalRootComponent
    OplusReferenceSysUIComponent.Builder getSysUIComponent();

    @Override // com.android.systemui.dagger.GlobalRootComponent
    /* synthetic */ SystemPropertiesHelper getSystemPropertiesHelper();

    @Override // com.android.systemui.dagger.GlobalRootComponent
    /* synthetic */ WMComponent.Builder getWMComponentBuilder();
}
