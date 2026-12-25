package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.R$styleable;
import com.android.systemui.R;
import com.google.android.material.button.MaterialButton;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class ButtonPreference extends Preference {
    public Button mButton;
    public View.OnClickListener mClickListener;
    public int mGravity;
    public Drawable mIcon;
    public CharSequence mTitle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    enum ButtonStyle {
        /* JADX INFO: Fake field, exist only in values array */
        FILLED_NORMAL(0, 0, R.layout.settingslib_expressive_button_filled),
        /* JADX INFO: Fake field, exist only in values array */
        FILLED_LARGE(0, 1, R.layout.settingslib_expressive_button_filled_large),
        /* JADX INFO: Fake field, exist only in values array */
        FILLED_EXTRA(0, 2, R.layout.settingslib_expressive_button_filled_extra),
        /* JADX INFO: Fake field, exist only in values array */
        TONAL_NORMAL(1, 0, R.layout.settingslib_expressive_button_tonal),
        /* JADX INFO: Fake field, exist only in values array */
        TONAL_LARGE(1, 1, R.layout.settingslib_expressive_button_tonal_large),
        /* JADX INFO: Fake field, exist only in values array */
        TONAL_EXTRA(1, 2, R.layout.settingslib_expressive_button_tonal_extra),
        /* JADX INFO: Fake field, exist only in values array */
        OUTLINE_NORMAL(2, 0, R.layout.settingslib_expressive_button_outline),
        /* JADX INFO: Fake field, exist only in values array */
        OUTLINE_LARGE(2, 1, R.layout.settingslib_expressive_button_outline_large),
        /* JADX INFO: Fake field, exist only in values array */
        OUTLINE_EXTRA(2, 2, R.layout.settingslib_expressive_button_outline_extra);

        private final int mLayoutId;
        private final int mSize;
        private final int mType;

        ButtonStyle(int i, int i2, int i3) {
            this.mType = i;
            this.mSize = i2;
            this.mLayoutId = i3;
        }

        public static int getLayoutId(int i, int i2) {
            for (ButtonStyle buttonStyle : values()) {
                if (buttonStyle.mType == i && buttonStyle.mSize == i2) {
                    return buttonStyle.mLayoutId;
                }
            }
            Path$$ExternalSyntheticBUOutline0.m$1();
            return 0;
        }
    }

    public ButtonPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int layoutId = R.layout.settingslib_button_layout;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Preference, i, 0);
            this.mTitle = typedArrayObtainStyledAttributes.getText(4);
            this.mIcon = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.android.settingslib.widget.preference.button.R$styleable.ButtonPreference, i, 0);
            this.mGravity = typedArrayObtainStyledAttributes2.getInt(0, 8388611);
            layoutId = SettingsThemeHelper.isExpressiveTheme(context) ? ButtonStyle.getLayoutId(typedArrayObtainStyledAttributes2.getInt(2, 0), typedArrayObtainStyledAttributes2.getInt(1, 0)) : layoutId;
            typedArrayObtainStyledAttributes2.recycle();
        }
        setLayoutResource(layoutId);
    }

    public Button getButton() {
        return this.mButton;
    }

    @Override // androidx.preference.Preference
    public CharSequence getTitle() {
        return this.mTitle;
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        this.mButton = (Button) preferenceViewHolder.findViewById(R.id.settingslib_button);
        setTitle(this.mTitle);
        setIcon(this.mIcon);
        setGravity(this.mGravity);
        setOnClickListener(this.mClickListener);
        Button button = this.mButton;
        if (button != null) {
            boolean z = this.mSelectable;
            button.setFocusable(z);
            this.mButton.setClickable(z);
            this.mButton.setEnabled(isEnabled());
        }
        preferenceViewHolder.setDividerAllowedAbove(false);
        preferenceViewHolder.setDividerAllowedBelow(false);
    }

    @Override // androidx.preference.Preference
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        Button button = this.mButton;
        if (button != null) {
            button.setEnabled(z);
        }
    }

    public void setGravity(int i) {
        if (i == 1 || i == 16 || i == 17) {
            this.mGravity = 1;
        } else {
            this.mGravity = 8388611;
        }
        Button button = this.mButton;
        if (button != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
            layoutParams.gravity = this.mGravity;
            this.mButton.setLayoutParams(layoutParams);
        }
    }

    @Override // androidx.preference.Preference
    public void setIcon(Drawable drawable) {
        this.mIcon = drawable;
        Button button = this.mButton;
        if (button == null || drawable == null) {
            return;
        }
        if (button instanceof MaterialButton) {
            ((MaterialButton) button).setIcon(drawable);
            return;
        }
        int iApplyDimension = (int) TypedValue.applyDimension(1, 24.0f, getContext().getResources().getDisplayMetrics());
        drawable.setBounds(0, 0, iApplyDimension, iApplyDimension);
        this.mButton.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mClickListener = onClickListener;
        Button button = this.mButton;
        if (button != null) {
            button.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.preference.Preference
    public void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        Button button = this.mButton;
        if (button != null) {
            button.setText(charSequence);
        }
    }

    public ButtonPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ButtonPreference(Context context) {
        this(context, null);
    }
}
