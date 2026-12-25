package com.android.systemui.plugins.qs;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import com.android.systemui.plugins.qs.QSTile;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
/* loaded from: classes2.dex */
public abstract class QSIconView extends ViewGroup {
    public static final int VERSION = 1;

    public QSIconView(Context context) {
        super(context);
    }

    public abstract void disableAnimation();

    public void disableTheme(boolean z) {
    }

    public void enableAnimation() {
    }

    public abstract View getIconView();

    public int getTintBgColor(int i) {
        return 0;
    }

    public void onIconDrawableUpdate(boolean z) {
    }

    public void onIconTintUpdate() {
    }

    public void onRecycle() {
    }

    public void onThemeApplied(boolean z) {
    }

    public abstract void setIcon(QSTile.State state, boolean z);

    public void setIconBackgroundColor(int i) {
    }

    public void updateIconColorImmediately() {
    }
}
