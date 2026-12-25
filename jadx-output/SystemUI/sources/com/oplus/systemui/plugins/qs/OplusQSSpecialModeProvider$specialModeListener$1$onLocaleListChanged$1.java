package com.oplus.systemui.plugins.qs;

import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSSpecialModeProvider$specialModeListener$1$onLocaleListChanged$1 implements Runnable {
    public /* synthetic */ OplusQSSpecialModeProvider this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusSeparateQSPlugin.IStub iStub = this.this$0.proxy;
        if (iStub != null) {
            iStub.onReloadQSRootView();
        }
    }
}
