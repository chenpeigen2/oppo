package com.oplus.systemui.seamless.widget;

import android.content.Context;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class StartSideFakeFrame extends StatusBarFakeFrame {
    public int parentWidth;
    public float targetScale;

    public StartSideFakeFrame(Context context) {
        super(context, null, 6, 0);
        this.targetScale = 1.0f;
    }

    @Override // com.oplus.systemui.seamless.widget.StatusBarFakeFrame
    public final void bindRealView() {
        super.bindRealView();
        updateStartSideScale();
    }

    public final void updateStartSideScale() {
        View mView;
        if (this.parentWidth != 0 && (mView = getMView()) != null) {
            setPivotX(isLayoutRtl() ? (getWidth() + r0) - mView.getRight() : -mView.getLeft());
        }
        setScaleX(this.targetScale);
        setScaleY(this.targetScale);
    }
}
