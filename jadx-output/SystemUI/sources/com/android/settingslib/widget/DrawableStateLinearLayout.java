package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DrawableStateLinearLayout extends LinearLayout implements DrawableStateLayout {
    private int[] extraDrawableState;

    public DrawableStateLinearLayout(Context context) {
        super(context);
    }

    @Override // com.android.settingslib.widget.DrawableStateLayout
    public int[] getExtraDrawableState() {
        return this.extraDrawableState;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] extraDrawableState = getExtraDrawableState();
        return extraDrawableState == null ? super.onCreateDrawableState(i) : LinearLayout.mergeDrawableStates(super.onCreateDrawableState(i + extraDrawableState.length), extraDrawableState);
    }

    @Override // com.android.settingslib.widget.DrawableStateLayout
    public void setExtraDrawableState(int[] iArr) {
        if (Intrinsics.areEqual(this.extraDrawableState, iArr)) {
            return;
        }
        this.extraDrawableState = iArr;
        refreshDrawableState();
    }

    public DrawableStateLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DrawableStateLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public DrawableStateLinearLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
