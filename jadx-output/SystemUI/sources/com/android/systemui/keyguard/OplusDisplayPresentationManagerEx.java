package com.android.systemui.keyguard;

import android.app.Presentation;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Display;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusDisplayPresentationManagerEx {
    private final StateFlow supportReverseCast = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    public Presentation createPresentation(Display display) {
        return null;
    }

    public boolean getIsSupportReverseCast() {
        return false;
    }

    public StateFlow getSupportReverseCast() {
        return this.supportReverseCast;
    }

    public boolean isKeyguardShowable(Display display) {
        return true;
    }

    public boolean isOplusPcDisplayCast(Integer num) {
        return false;
    }

    public void registerDisplayListener(DisplayManager.DisplayListener displayListener, Handler handler) {
    }

    public void unregisterDisplayListener(DisplayManager.DisplayListener displayListener) {
    }
}
