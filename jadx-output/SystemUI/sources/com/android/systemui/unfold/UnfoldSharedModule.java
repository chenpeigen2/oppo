package com.android.systemui.unfold;

import com.android.systemui.unfold.util.UnfoldKeyguardVisibilityManager;
import com.android.systemui.unfold.util.UnfoldKeyguardVisibilityManagerImpl;
import com.android.systemui.unfold.util.UnfoldKeyguardVisibilityProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UnfoldSharedModule {
    public final UnfoldKeyguardVisibilityManager unfoldKeyguardVisibilityManager(UnfoldKeyguardVisibilityManagerImpl unfoldKeyguardVisibilityManagerImpl) {
        return unfoldKeyguardVisibilityManagerImpl;
    }

    public final UnfoldKeyguardVisibilityProvider unfoldKeyguardVisibilityProvider(UnfoldKeyguardVisibilityManagerImpl unfoldKeyguardVisibilityManagerImpl) {
        return unfoldKeyguardVisibilityManagerImpl;
    }
}
