package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.support.preference.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUICheckBoxPreferenceCategory extends COUIPreferenceCategory {
    public final int mDefaultCheckboxState;
    public COUICheckBox.OnStateChangeListener mOnStateChangeListener;

    public COUICheckBoxPreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDefaultCheckboxState = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICheckBoxPreferenceCategory, 0, 0);
        this.mDefaultCheckboxState = typedArrayObtainStyledAttributes.getInteger(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceCategory, androidx.preference.PreferenceCategory, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        setWidgetLayoutRes(R.layout.coui_preference_category_widget_layout_checkbox);
        super.onBindViewHolder(preferenceViewHolder);
        COUICheckBox cOUICheckBox = (COUICheckBox) getWidgetLayout().findViewById(android.R.id.checkbox);
        if (cOUICheckBox != null) {
            int i = this.mDefaultCheckboxState;
            if (i != 0) {
                cOUICheckBox.setState(i);
            }
            COUICheckBox.OnStateChangeListener onStateChangeListener = this.mOnStateChangeListener;
            if (onStateChangeListener != null) {
                cOUICheckBox.setOnStateChangeListener(onStateChangeListener);
            }
            cOUICheckBox.setVisibility(0);
        }
    }

    public void setOnStateChangeListener(COUICheckBox.OnStateChangeListener onStateChangeListener) {
        this.mOnStateChangeListener = onStateChangeListener;
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceCategory
    public void setWidgetLayoutClickListener(View.OnClickListener onClickListener) {
        Log.e("CheckBoxCategory", "set Widget Layout Click Listener does not take effect in the COUICheckBoxPreferenceCategory setting, please set setOnStateChangeListener");
    }
}
