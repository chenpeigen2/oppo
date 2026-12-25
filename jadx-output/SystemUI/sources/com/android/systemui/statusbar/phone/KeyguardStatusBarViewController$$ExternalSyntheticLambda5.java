package com.android.systemui.statusbar.phone;

import android.view.View;
import android.view.WindowInsets;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda5 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ KeyguardStatusBarViewController f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        int i = KeyguardStatusBarViewController.$r8$clinit;
        return ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).updateWindowInsets(windowInsets, ((SystemUIDisplaySubcomponent) ((PerDisplayInstanceRepositoryImpl) keyguardStatusBarViewController.mPerDisplaySubcomponentRepo).getOrDefault(keyguardStatusBarViewController.mContext.getDisplayId())).getStatusBarContentInsetsProvider());
    }
}
