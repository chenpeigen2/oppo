package com.android.systemui.statusbar.phone;

import com.android.systemui.plugins.ActivityStartOptions;
import com.android.systemui.plugins.ActivityStarter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$cancelRunnable$1 implements Runnable {
    public /* synthetic */ ActivityStartOptions $options;

    @Override // java.lang.Runnable
    public final void run() {
        ActivityStarter.Callback callback = this.$options.getCallback();
        if (callback != null) {
            callback.onActivityStarted(-96);
        }
    }
}
