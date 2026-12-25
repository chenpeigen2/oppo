package com.android.systemui.navigationbar;

import android.provider.Settings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NavigationModeController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NavigationModeController f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        Settings.Secure.putString(this.f$0.mCurrentUserContext.getContentResolver(), "navigation_mode", String.valueOf(this.f$1));
    }
}
