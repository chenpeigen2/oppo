package com.android.systemui.clipboardoverlay;

import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayWindow$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ClipboardOverlayWindow f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ClipboardOverlayWindow clipboardOverlayWindow = this.f$0;
        clipboardOverlayWindow.mKeyboardVisible = clipboardOverlayWindow.mWindowManager.getCurrentWindowMetrics().getWindowInsets().isVisible(WindowInsets.Type.ime());
        ViewTreeObserver viewTreeObserver = clipboardOverlayWindow.peekDecorView().getViewTreeObserver();
        ClipboardOverlayWindow$$ExternalSyntheticLambda1 clipboardOverlayWindow$$ExternalSyntheticLambda1 = new ClipboardOverlayWindow$$ExternalSyntheticLambda1();
        clipboardOverlayWindow$$ExternalSyntheticLambda1.f$0 = clipboardOverlayWindow;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnGlobalLayoutListener(clipboardOverlayWindow$$ExternalSyntheticLambda1);
        clipboardOverlayWindow.peekDecorView().getViewRootImpl().setActivityConfigCallback(clipboardOverlayWindow);
    }
}
