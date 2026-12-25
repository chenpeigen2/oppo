package com.oplus.systemui.view.orientation;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.oplus.systemui.view.orientation.OrientationHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OrientationLinearLayout extends LinearLayout implements OrientationHelper.OrientationWidget {
    public OrientationHelper mHelper;

    public OrientationLinearLayout(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.view.orientation.OrientationHelper.OrientationWidget
    public final void bindHelper(OrientationHelper orientationHelper) {
        this.mHelper = orientationHelper;
    }

    @Override // android.view.View
    public final void getLocationInWindow(int[] iArr) {
        super.getLocationInWindow(iArr);
        OrientationHelper orientationHelper = this.mHelper;
        if (orientationHelper != null) {
            orientationHelper.convertChildLocationInWindow(this, iArr);
        }
    }

    @Override // com.oplus.systemui.view.orientation.OrientationHelper.OrientationWidget
    public Rect getOrientationLocationRectOnScreen() {
        OrientationHelper orientationHelper = this.mHelper;
        if (orientationHelper != null) {
            return orientationHelper.getOrientationLocationRectOnScreen(this);
        }
        return null;
    }

    public OrientationLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public OrientationLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public OrientationLinearLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
