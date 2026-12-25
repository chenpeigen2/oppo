package com.android.systemui.navigationbar.gestural;

import android.util.Log;
import android.view.Display;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.OplusSystemUIApplicationUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda11 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EdgeBackGestureHandler f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ EdgeBackGestureHandler$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        switch (this.$r8$classId) {
            case 0:
                DisplayBackGestureHandler displayBackGestureHandler = (DisplayBackGestureHandler) this.f$0.mDisplayBackGestureHandlers.remove(Integer.valueOf(this.f$1));
                if (displayBackGestureHandler != null) {
                    ((DisplayBackGestureHandlerImpl) displayBackGestureHandler).dispose();
                    break;
                }
                break;
            default:
                EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
                int i = this.f$1;
                edgeBackGestureHandler.getClass();
                if (!OplusSystemUIApplicationUtils.isMainSystemUiThread()) {
                    Log.w("EdgeBackGestureHandler", "onDisplayAddSystemDecorations non-system foreground user");
                    break;
                } else if (i != 0) {
                    Display display = edgeBackGestureHandler.mDisplayManager.getDisplay(i);
                    if (display == null) {
                        str = "onDisplayAddSystemDecorations: can't find display with id=";
                    } else if (edgeBackGestureHandler.mDesktopState.isDesktopModeSupportedOnDisplay(display)) {
                        DisplayBackGestureHandler displayBackGestureHandler2 = (DisplayBackGestureHandler) edgeBackGestureHandler.mDisplayBackGestureHandlers.remove(Integer.valueOf(i));
                        if (displayBackGestureHandler2 != null) {
                            ((DisplayBackGestureHandlerImpl) displayBackGestureHandler2).dispose();
                        }
                        try {
                            edgeBackGestureHandler.mDisplayBackGestureHandlers.put(Integer.valueOf(i), edgeBackGestureHandler.createDisplayBackGestureHandler(display));
                            break;
                        } catch (IllegalArgumentException e) {
                            Log.w("EdgeBackGestureHandler", "Failed to initialize DisplayBackGestureHandler - display " + i + " already removed?", e);
                        }
                    } else {
                        str = "onDisplayAddSystemDecorations: desktop mode not supported on display with id=";
                    }
                    RecordingInputConnection$$ExternalSyntheticOutline0.m(i, str, "EdgeBackGestureHandler");
                    break;
                } else {
                    Log.w("EdgeBackGestureHandler", "onDisplayAddSystemDecorations called for main display");
                    break;
                }
        }
    }
}
