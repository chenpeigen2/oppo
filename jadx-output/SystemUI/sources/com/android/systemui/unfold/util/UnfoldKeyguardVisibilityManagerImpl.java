package com.android.systemui.unfold.util;

import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UnfoldKeyguardVisibilityManagerImpl implements UnfoldKeyguardVisibilityProvider, UnfoldKeyguardVisibilityManager {
    private WeakReference<Function0> delegatedProvider;

    @Override // com.android.systemui.unfold.util.UnfoldKeyguardVisibilityProvider
    public Boolean isKeyguardVisible() {
        Function0 function0;
        WeakReference<Function0> weakReference = this.delegatedProvider;
        if (weakReference == null || (function0 = weakReference.get()) == null) {
            return null;
        }
        return (Boolean) function0.invoke();
    }

    @Override // com.android.systemui.unfold.util.UnfoldKeyguardVisibilityManager
    public void setKeyguardVisibleDelegate(Function0 function0) {
        this.delegatedProvider = new WeakReference<>(function0);
    }
}
