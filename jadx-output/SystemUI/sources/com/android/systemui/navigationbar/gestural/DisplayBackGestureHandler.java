package com.android.systemui.navigationbar.gestural;

import android.graphics.Region;
import android.view.MotionEvent;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DisplayBackGestureHandler {
    void dump(String str, PrintWriter printWriter);

    Region getExcludeRegion();

    void onMotionEvent(MotionEvent motionEvent);

    void setBatchingEnabled(boolean z);

    void setIsLeftPanel(boolean z);
}
