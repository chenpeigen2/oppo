package com.android.systemui.globalactions;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.Utils;
import com.android.systemui.HardwareBgDrawable;
import com.android.systemui.MultiListLayout;
import com.android.systemui.R;
import com.android.systemui.util.leak.RotationUtils;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class GlobalActionsLayout extends MultiListLayout {
    public boolean mBackgroundsSet;
    public Boolean mIsBlurSupported;

    public GlobalActionsLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.mIsBlurSupported = null;
        context.getResources().getBoolean(R.bool.config_translucentStandalonePowerMenu);
    }

    public void addToListView(View view, boolean z) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        if (z) {
            getListView().addView(view, 0);
        } else {
            getListView().addView(view);
        }
    }

    public HardwareBgDrawable getBackgroundDrawable(int i) {
        Context context = getContext();
        Drawable drawableMutate = context.getDrawable(R.drawable.rounded_bg_full).mutate();
        Drawable[] drawableArr = {context.getDrawable(R.drawable.rounded_bg_full).mutate(), drawableMutate};
        drawableMutate.setTintList(Utils.getColorAttr(android.R.attr.colorPrimary, context));
        HardwareBgDrawable hardwareBgDrawable = new HardwareBgDrawable(drawableArr);
        hardwareBgDrawable.mPaint = new Paint();
        if (drawableArr.length != 2) {
            Path$$ExternalSyntheticBUOutline0.m("Need 2 layers");
            return null;
        }
        hardwareBgDrawable.mRoundTop = true;
        hardwareBgDrawable.mLayers = drawableArr;
        VarHandle.storeStoreFence();
        hardwareBgDrawable.setTint(i);
        return hardwareBgDrawable;
    }

    @VisibleForTesting
    public int getCurrentLayoutDirection() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault());
    }

    @VisibleForTesting
    public int getCurrentRotation() {
        return RotationUtils.getRotation(((LinearLayout) this).mContext);
    }

    @Override // com.android.systemui.MultiListLayout
    public ViewGroup getListView() {
        return (ViewGroup) findViewById(android.R.id.list);
    }

    @Override // com.android.systemui.MultiListLayout
    public ViewGroup getSeparatedView() {
        return (ViewGroup) findViewById(R.id.separated_button);
    }

    public View getWrapper() {
        return getChildAt(0);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        HardwareBgDrawable backgroundDrawable;
        super.onMeasure(i, i2);
        if (getListView() == null || this.mBackgroundsSet) {
            return;
        }
        ViewGroup listView = getListView();
        HardwareBgDrawable backgroundDrawable2 = getBackgroundDrawable(getResources().getColor(R.color.global_actions_grid_background, null));
        if (backgroundDrawable2 != null) {
            listView.setBackground(backgroundDrawable2);
        }
        if (getSeparatedView() != null && (backgroundDrawable = getBackgroundDrawable(getResources().getColor(R.color.global_actions_separated_background, null))) != null) {
            getSeparatedView().setBackground(backgroundDrawable);
        }
        this.mBackgroundsSet = true;
    }

    @Override // com.android.systemui.MultiListLayout
    public void onUpdateList() {
        super.onUpdateList();
        ViewGroup separatedView = getSeparatedView();
        ViewGroup listView = getListView();
        for (int i = 0; i < this.mAdapter.getCount(); i++) {
            boolean zShouldBeSeparated = this.mAdapter.shouldBeSeparated(i);
            MultiListLayout.MultiListAdapter multiListAdapter = this.mAdapter;
            View view = zShouldBeSeparated ? multiListAdapter.getView(i, null, separatedView) : multiListAdapter.getView(i, null, listView);
            if (zShouldBeSeparated) {
                ViewGroup separatedView2 = getSeparatedView();
                if (separatedView2 != null) {
                    separatedView2.addView(view);
                } else {
                    addToListView(view, false);
                }
            } else {
                addToListView(view, shouldReverseListItems());
            }
        }
    }

    @Override // com.android.systemui.MultiListLayout
    public void setDivisionView(View view) {
    }

    public void setIsBlurSupported(boolean z) {
        Boolean bool = this.mIsBlurSupported;
        if (bool == null || z != bool.booleanValue()) {
            this.mIsBlurSupported = Boolean.valueOf(z);
        }
    }

    public abstract boolean shouldReverseListItems();
}
