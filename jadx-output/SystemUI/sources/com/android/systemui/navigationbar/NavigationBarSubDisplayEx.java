package com.android.systemui.navigationbar;

import android.content.Context;
import android.graphics.Rect;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class NavigationBarSubDisplayEx {
    public void createSecondaryRotationWatcher(Context context, EdgeBackGestureHandler edgeBackGestureHandler) {
    }

    public int getSecondaryRotation() {
        return 0;
    }

    public Rect getSubScreenBounds(Context context, int i) {
        return new Rect();
    }

    public boolean isSecondaryDisplay(Context context, int i) {
        return false;
    }

    public boolean isSubDisplayId(Context context, int i) {
        return false;
    }
}
