package com.android.systemui.unfold;

import android.os.Handler;
import com.android.systemui.unfold.updates.RotationChangeProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UnfoldRotationProviderInternalModule {
    public final RotationChangeProvider provideBgRotationChangeProvider(RotationChangeProvider.Factory factory, Handler handler) {
        return factory.create(handler);
    }

    public final RotationChangeProvider provideRotationChangeProvider(RotationChangeProvider.Factory factory, Handler handler) {
        return factory.create(handler);
    }
}
