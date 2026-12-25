package com.android.systemui;

import com.android.systemui.decor.DecorProvider;
import com.android.systemui.decor.OverlayWindow;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ScreenDecorations$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ ScreenDecorations f$0;
    public /* synthetic */ OverlayWindow f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ScreenDecorations screenDecorations = this.f$0;
        OverlayWindow overlayWindow = this.f$1;
        DecorProvider decorProvider = (DecorProvider) obj;
        boolean z = ScreenDecorations.DEBUG_DISABLE_SCREEN_DECORATIONS;
        if (overlayWindow.getView(decorProvider.getViewId()) != null) {
            return;
        }
        int viewId = decorProvider.getViewId();
        OverlayWindow[] overlayWindowArr = screenDecorations.mOverlays;
        if (overlayWindowArr != null) {
            for (OverlayWindow overlayWindow2 : overlayWindowArr) {
                if (overlayWindow2 != null) {
                    overlayWindow2.removeView(viewId);
                }
            }
        }
        overlayWindow.addDecorProvider(decorProvider, screenDecorations.mRotation, screenDecorations.mTintColor);
    }
}
