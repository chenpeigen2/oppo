package com.oplus.systemui.plugins.qs.quickentrance.ui.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.R;
import com.oplus.systemui.plugins.qs.CellAreaConfig$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.OplusQSSpecialModeProvider;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusQSQuickEntranceContainerView extends ConstraintLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SeparateQSQuickEntranceContainerView";
    private final ConstraintSet constraintSet;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public /* synthetic */ OplusQSQuickEntranceContainerView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    private final void setupHorizontalConstraints(ConstraintSet constraintSet) throws Resources.NotFoundException {
        int dimension = (int) getContext().getResources().getDimension(R.dimen.qs_quick_entrance_margin);
        constraintSet.connect(R.id.qs_edit_button, 6, 0, 6, dimension);
        constraintSet.connect(R.id.qs_edit_button, 3, 0, 3);
        constraintSet.connect(R.id.qs_edit_button, 4, 0, 4);
        constraintSet.clear(R.id.qs_edit_button, 7);
        constraintSet.connect(R.id.quicksettings_settings_button, 7, 0, 7, dimension);
        constraintSet.connect(R.id.quicksettings_settings_button, 3, 0, 3, 0);
        constraintSet.connect(R.id.quicksettings_settings_button, 4, 0, 4);
        constraintSet.clear(R.id.quicksettings_settings_button, 6);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.qs_panel_user_margin_end);
        constraintSet.clear(R.id.multi_user_button, 3);
        constraintSet.clear(R.id.multi_user_button, 4);
        constraintSet.clear(R.id.multi_user_button, 6);
        constraintSet.clear(R.id.multi_user_button, 7);
        constraintSet.connect(R.id.multi_user_button, 7, R.id.quicksettings_settings_button, 6, dimensionPixelSize);
        constraintSet.connect(R.id.multi_user_button, 3, 0, 3);
        constraintSet.connect(R.id.multi_user_button, 4, 0, 4);
    }

    private final void setupVerticalConstraints(ConstraintSet constraintSet) throws Resources.NotFoundException {
        getContext().getResources().getDimension(R.dimen.qs_quick_entrance_margin);
        constraintSet.connect(R.id.quicksettings_settings_button, 3, 0, 3);
        constraintSet.connect(R.id.quicksettings_settings_button, 6, 0, 6);
        constraintSet.connect(R.id.quicksettings_settings_button, 7, 0, 7, 0);
        constraintSet.clear(R.id.quicksettings_settings_button, 4);
        constraintSet.connect(R.id.qs_edit_button, 4, 0, 4);
        constraintSet.connect(R.id.qs_edit_button, 6, 0, 6);
        constraintSet.connect(R.id.qs_edit_button, 7, 0, 7);
        constraintSet.clear(R.id.qs_edit_button, 3);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.qs_panel_user_margin_end);
        constraintSet.clear(R.id.multi_user_button, 3);
        constraintSet.clear(R.id.multi_user_button, 4);
        constraintSet.clear(R.id.multi_user_button, 6);
        constraintSet.clear(R.id.multi_user_button, 7);
        constraintSet.connect(R.id.multi_user_button, 3, R.id.quicksettings_settings_button, 4, dimensionPixelSize);
        constraintSet.connect(R.id.multi_user_button, 6, R.id.quicksettings_settings_button, 6);
        constraintSet.connect(R.id.multi_user_button, 7, R.id.quicksettings_settings_button, 7);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view instanceof FrameLayout) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "SeparateQSQuickEntranceContainerView-->".concat("addView p0=" + view + " p1=" + i + " applyViewArrangement"));
            }
            applyViewArrangement(((Boolean) CellAreaConfig$$ExternalSyntheticOutline0.m(OplusQSSpecialModeProvider.Companion)).booleanValue());
        }
    }

    public final void applyViewArrangement(boolean z) {
        this.constraintSet.clone(this);
        ConstraintSet constraintSet = this.constraintSet;
        if (z) {
            setupVerticalConstraints(constraintSet);
        } else {
            setupHorizontalConstraints(constraintSet);
        }
        this.constraintSet.applyTo(this);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public OplusQSQuickEntranceContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public OplusQSQuickEntranceContainerView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public OplusQSQuickEntranceContainerView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    public OplusQSQuickEntranceContainerView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.constraintSet = new ConstraintSet();
    }
}
