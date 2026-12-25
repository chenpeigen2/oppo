package com.android.systemui.statusbar.phone;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import java.util.Objects;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemUIDialog$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ SystemUIDialog f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        View decorView;
        SystemUIDialog systemUIDialog = this.f$0;
        Configuration configuration = (Configuration) obj;
        Window window = systemUIDialog.getWindow();
        if (window == null) {
            return;
        }
        int i = systemUIDialog.mLastConfigurationWidthDp;
        int i2 = configuration.screenWidthDp;
        if (i != i2 || systemUIDialog.mLastConfigurationHeightDp != configuration.screenHeightDp) {
            systemUIDialog.mLastConfigurationWidthDp = i2;
            systemUIDialog.mLastConfigurationHeightDp = configuration.screenHeightDp;
            int width = systemUIDialog.getWidth();
            int height = systemUIDialog.getHeight();
            if (width != systemUIDialog.mLastWidth || height != systemUIDialog.mLastHeight) {
                systemUIDialog.mLastWidth = width;
                systemUIDialog.mLastHeight = height;
                window.setLayout(width, height);
            }
        }
        int i3 = configuration.uiMode & 48;
        if (systemUIDialog.mLastNightMode != i3) {
            systemUIDialog.mLastNightMode = i3;
            if (systemUIDialog.mRefreshBackgroundOnThemeChange) {
                Window window2 = systemUIDialog.getWindow();
                if (window2 == null) {
                    decorView = null;
                } else {
                    decorView = window2.getDecorView();
                    Objects.requireNonNull(decorView, "DecorView should not be null");
                    View viewFindViewByPredicate = decorView.findViewByPredicate(new SystemUIDialog$$ExternalSyntheticLambda4());
                    if (viewFindViewByPredicate != null) {
                        decorView = viewFindViewByPredicate;
                    }
                }
                if (decorView != null) {
                    Context context = window.getContext();
                    TypedValue typedValue = new TypedValue();
                    context.getTheme().resolveAttribute(R.attr.windowBackground, typedValue, true);
                    decorView.setBackground(context.getDrawable(typedValue.resourceId));
                }
            }
        }
        systemUIDialog.mDelegate.onConfigurationChanged(systemUIDialog, configuration);
    }
}
