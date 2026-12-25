package com.oplus.systemui.shade;

import android.widget.FrameLayout;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.oplusos.systemui.keyguard.view.OplusKeyguardTipsView;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ShadeViewProviderModuleExImpl_Companion_ProviderKeyguardTipsViewFactory implements Factory {
    public static OplusKeyguardTipsView providerKeyguardTipsView(FrameLayout frameLayout, NotificationShadeWindowView notificationShadeWindowView) {
        OplusKeyguardTipsView oplusKeyguardTipsViewProviderKeyguardTipsView = ShadeViewProviderModuleExImpl.Companion.providerKeyguardTipsView(frameLayout, notificationShadeWindowView);
        oplusKeyguardTipsViewProviderKeyguardTipsView.getClass();
        return oplusKeyguardTipsViewProviderKeyguardTipsView;
    }
}
