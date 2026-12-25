package com.oplus.systemui.shade;

import android.widget.FrameLayout;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMessageView;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ShadeViewProviderModuleExImpl_Companion_ProvideGLPictorialMessageViewFactory implements Factory {
    public static PictorialMessageView provideGLPictorialMessageView(FrameLayout frameLayout, NotificationShadeWindowView notificationShadeWindowView, PictorialMediator pictorialMediator) {
        PictorialMessageView pictorialMessageViewProvideGLPictorialMessageView = ShadeViewProviderModuleExImpl.Companion.provideGLPictorialMessageView(frameLayout, notificationShadeWindowView, pictorialMediator);
        pictorialMessageViewProvideGLPictorialMessageView.getClass();
        return pictorialMessageViewProvideGLPictorialMessageView;
    }
}
