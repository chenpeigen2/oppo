package android.view;

import android.view.WindowManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusBaseLayoutParamsAddon {
    public static final OplusBaseLayoutParamsAddon INSTANCE = new OplusBaseLayoutParamsAddon();

    public static final void setBackGestureRestriction(WindowManager.LayoutParams layoutParams, int i) {
        if (layoutParams != null) {
            layoutParams.backGestureRestriction = i;
        }
    }

    public static final void setDropSysAnimation(WindowManager.LayoutParams layoutParams, boolean z) {
        setOplusFlags(layoutParams, z ? 8192 : 0);
    }

    public static final void setOplusFlags(WindowManager.LayoutParams layoutParams, int i) {
        if (layoutParams != null) {
            layoutParams.oplusFlags = i;
        }
    }
}
