package com.android.systemui.wallpapers.ui.presentation;

import android.app.Presentation;
import android.content.Context;
import android.os.Bundle;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import com.android.systemui.R;
import com.oplus.transition.ShellContinuousTransitionController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ConnectedDisplayWallpaperPresentation extends Presentation {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        ConnectedDisplayWallpaperPresentation create(Display display);
    }

    public ConnectedDisplayWallpaperPresentation(Display display, Context context) {
        super(context, display, R.style.Theme_SystemUI_WallpaperPresentation, 2037);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.flags |= ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE;
        window.setAttributes(attributes);
    }
}
