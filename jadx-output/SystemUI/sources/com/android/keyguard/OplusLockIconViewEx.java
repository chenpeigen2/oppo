package com.android.keyguard;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.oplusos.systemui.common.BaseViewBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusLockIconViewEx implements BaseViewBinder {
    private OplusLockIconView view;

    public void addOplusIconView(Context context, AttributeSet attributeSet, FrameLayout frameLayout) {
    }

    public int getLockIconColorWithoutBackground(Context context) {
        return -1;
    }

    public void onColorChanged(int i) {
    }

    public void onDensityOrFontScaleChanged(Context context) {
    }

    public void onKeyguardBouncerStateChanged(boolean z) {
    }

    public void onLayoutDirectionChanged(boolean z) {
    }

    public void onStatusBarStateChanged(int i) {
    }

    public void updateLockIconBackgroundAlpha(int i) {
    }

    public void updateLockIconBackgroundShadow(boolean z, Bitmap bitmap) {
    }

    public void updateLockIconColor(int i) {
    }

    @Override // com.oplusos.systemui.common.BaseViewBinder
    public OplusLockIconView getView() {
        return this.view;
    }

    @Override // com.oplusos.systemui.common.BaseViewBinder
    public void bind(OplusLockIconView oplusLockIconView) {
        super.bind((View) oplusLockIconView);
    }

    @Override // com.oplusos.systemui.common.BaseViewBinder
    public void setView(OplusLockIconView oplusLockIconView) {
        this.view = oplusLockIconView;
    }
}
