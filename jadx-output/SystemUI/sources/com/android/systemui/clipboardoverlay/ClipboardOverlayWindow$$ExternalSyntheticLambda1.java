package com.android.systemui.clipboardoverlay;

import android.view.ViewTreeObserver;
import android.view.WindowInsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayWindow$$ExternalSyntheticLambda1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ ClipboardOverlayWindow f$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ClipboardOverlayWindow clipboardOverlayWindow = this.f$0;
        WindowInsets windowInsets = clipboardOverlayWindow.mWindowManager.getCurrentWindowMetrics().getWindowInsets();
        boolean zIsVisible = windowInsets.isVisible(WindowInsets.Type.ime());
        if (zIsVisible != clipboardOverlayWindow.mKeyboardVisible) {
            clipboardOverlayWindow.mKeyboardVisible = zIsVisible;
            clipboardOverlayWindow.mOnKeyboardChangeListener.accept(windowInsets, Integer.valueOf(clipboardOverlayWindow.mOrientation));
        }
    }
}
