package com.oplus.systemui.biometrics.finger.udfps;

import android.hardware.display.DisplayManager;
import android.view.Display;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OnScreenFingerprintUiMech$displayListener$1 implements DisplayManager.DisplayListener {
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        Display display;
        OnScreenFingerprintIcon onScreenFingerprintIcon;
        OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
        synchronized (this) {
            DisplayManager displayManager = onScreenFingerprintUiMech.displayMgr;
            if (displayManager != null && (display = displayManager.getDisplay(i)) != null) {
                int state = display.getState();
                OnScreenFingerprintIcon onScreenFingerprintIcon2 = onScreenFingerprintUiMech.fpIcon;
                if (onScreenFingerprintIcon2 != null && onScreenFingerprintIcon2.getVisibility() == 0 && state == 3 && (onScreenFingerprintIcon = onScreenFingerprintUiMech.fpIcon) != null) {
                    onScreenFingerprintIcon.invalidate();
                }
            }
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
