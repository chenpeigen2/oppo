package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.view.MotionEvent;
import com.android.systemui.statusbar.AutoHideUiElement;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AutoHideController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AutoHideController create(Context context);
    }

    void checkUserAutoHide(MotionEvent motionEvent);

    void dump(PrintWriter printWriter);

    void setNavigationBar(AutoHideUiElement autoHideUiElement);

    void setStatusBar(AutoHideUiElement autoHideUiElement);
}
