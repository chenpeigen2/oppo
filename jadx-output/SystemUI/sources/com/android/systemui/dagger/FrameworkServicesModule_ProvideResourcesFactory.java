package com.android.systemui.dagger;

import android.content.Context;
import android.content.res.Resources;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class FrameworkServicesModule_ProvideResourcesFactory implements Factory {
    public static Resources provideResources(Context context) {
        Resources resourcesProvideResources = FrameworkServicesModule.provideResources(context);
        resourcesProvideResources.getClass();
        return resourcesProvideResources;
    }
}
