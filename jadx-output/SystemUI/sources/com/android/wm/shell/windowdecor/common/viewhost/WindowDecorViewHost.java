package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.res.Configuration;
import android.graphics.Region;
import android.view.SurfaceControl;
import android.view.View;
import android.view.WindowManager;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface WindowDecorViewHost {
    static /* synthetic */ void updateView$default(WindowDecorViewHost windowDecorViewHost, View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region, SurfaceControl.Transaction transaction, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: updateView");
            return;
        }
        if ((i & 8) != 0) {
            region = null;
        }
        if ((i & 16) != 0) {
            transaction = null;
        }
        windowDecorViewHost.updateView(view, layoutParams, configuration, region, transaction);
    }

    static /* synthetic */ void updateViewAsync$default(WindowDecorViewHost windowDecorViewHost, View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: updateViewAsync");
            return;
        }
        if ((i & 8) != 0) {
            region = null;
        }
        windowDecorViewHost.updateViewAsync(view, layoutParams, configuration, region);
    }

    int getDisplayId();

    SurfaceControl getSurfaceControl();

    void release(SurfaceControl.Transaction transaction);

    void reset();

    void updateView(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region, SurfaceControl.Transaction transaction);

    void updateViewAsync(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region);
}
