package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.R$styleable;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class LayoutPreference extends Preference {
    public boolean mAllowDividerAbove;
    public boolean mAllowDividerBelow;
    public final View.OnClickListener mClickListener;
    public View mRootView;

    public LayoutPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutPreference$$ExternalSyntheticLambda0 layoutPreference$$ExternalSyntheticLambda0 = new LayoutPreference$$ExternalSyntheticLambda0();
        layoutPreference$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mClickListener = layoutPreference$$ExternalSyntheticLambda0;
        init$1(context, attributeSet, 0);
    }

    private void setView(View view) {
        setLayoutResource(R.layout.layout_preference_frame);
        this.mRootView = view;
        setShouldDisableView(false);
    }

    public final void init$1(Context context, AttributeSet attributeSet, int i) {
        int[] iArr = R$styleable.Preference;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        this.mAllowDividerAbove = typedArrayObtainStyledAttributes.getBoolean(16, typedArrayObtainStyledAttributes.getBoolean(16, false));
        this.mAllowDividerBelow = typedArrayObtainStyledAttributes.getBoolean(17, typedArrayObtainStyledAttributes.getBoolean(17, false));
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(3, 0);
        if (resourceId == 0) {
            Path$$ExternalSyntheticBUOutline0.m("LayoutPreference requires a layout to be defined");
        } else {
            typedArrayObtainStyledAttributes2.recycle();
            setView(LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) null, false));
        }
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        preferenceViewHolder.itemView.setOnClickListener(this.mClickListener);
        boolean z = this.mSelectable;
        preferenceViewHolder.itemView.setFocusable(z);
        preferenceViewHolder.itemView.setClickable(z);
        preferenceViewHolder.setDividerAllowedAbove(this.mAllowDividerAbove);
        preferenceViewHolder.setDividerAllowedBelow(this.mAllowDividerBelow);
        FrameLayout frameLayout = (FrameLayout) preferenceViewHolder.itemView;
        frameLayout.removeAllViews();
        ViewGroup viewGroup = (ViewGroup) this.mRootView.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.mRootView);
        }
        frameLayout.addView(this.mRootView);
    }

    public void setAllowDividerBelow(boolean z) {
        this.mAllowDividerBelow = z;
    }

    public LayoutPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutPreference$$ExternalSyntheticLambda0 layoutPreference$$ExternalSyntheticLambda0 = new LayoutPreference$$ExternalSyntheticLambda0();
        layoutPreference$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mClickListener = layoutPreference$$ExternalSyntheticLambda0;
        init$1(context, attributeSet, i);
    }
}
