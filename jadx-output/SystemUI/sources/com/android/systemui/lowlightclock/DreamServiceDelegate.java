package com.android.systemui.lowlightclock;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface DreamServiceDelegate {
    <T extends View> T findViewById(int i);

    void setContentView(int i);

    void setFullscreen(boolean z);

    void setInteractive(boolean z);

    void setScreenBrightness(float f);
}
