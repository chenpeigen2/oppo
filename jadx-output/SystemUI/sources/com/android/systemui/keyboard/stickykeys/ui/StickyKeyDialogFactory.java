package com.android.systemui.keyboard.stickykeys.ui;

import android.app.Dialog;
import android.content.Context;
import android.view.Display;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.activity.ComponentDialog;
import com.android.systemui.R;
import com.android.systemui.keyboard.stickykeys.ui.view.StickyKeysIndicatorKt;
import com.android.systemui.keyboard.stickykeys.ui.viewmodel.StickyKeysIndicatorViewModel;
import com.oplus.flexibletask.utils.FlexibleUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StickyKeyDialogFactory {
    private final Context context;

    public StickyKeyDialogFactory(Context context) {
        this.context = context;
    }

    private final void setStickyKeyWindowAttributes(Window window) {
        window.requestFeature(1);
        window.setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
        window.addFlags(24);
        window.clearFlags(2);
        window.setGravity(8388661);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(window.getAttributes());
        layoutParams.receiveInsetsIgnoringZOrder = true;
        layoutParams.setFitInsetsTypes(WindowInsets.Type.systemBars());
        layoutParams.setTitle("StickyKeysIndicator");
        window.setAttributes(layoutParams);
    }

    public final Dialog create(Display display, StickyKeysIndicatorViewModel stickyKeysIndicatorViewModel) {
        ComponentDialog componentDialog = new ComponentDialog(this.context.createDisplayContext(display), R.style.Theme_SystemUI_Dialog_StickyKeys);
        Window window = componentDialog.getWindow();
        if (window != null) {
            setStickyKeyWindowAttributes(window);
        }
        componentDialog.setContentView(StickyKeysIndicatorKt.createStickyKeyIndicatorView(componentDialog.getContext(), stickyKeysIndicatorViewModel));
        return componentDialog;
    }

    public final Context getContext() {
        return this.context;
    }
}
