package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class SettingsSpinnerAdapter extends ArrayAdapter {
    public static boolean sIsExpressive;
    public final LayoutInflater mDefaultInflater;
    public final ColorStateList mDropdownColor;
    public final ColorStateList mDropdownSelectedColor;
    public int mSelectedPosition;

    /* JADX WARN: Illegal instructions before constructor call */
    public SettingsSpinnerAdapter(Context context) throws ClassNotFoundException {
        boolean z = sIsExpressive;
        int i = R.layout.settings_spinner_dropdown_view;
        super(context, z ? R.layout.settings_expressive_spinner_view : R.layout.settings_spinner_dropdown_view);
        this.mSelectedPosition = -1;
        boolean zIsExpressiveTheme = SettingsThemeHelper.isExpressiveTheme(context);
        sIsExpressive = zIsExpressiveTheme;
        setDropDownViewResource(zIsExpressiveTheme ? R.layout.settings_expressive_spinner_dropdown_view : i);
        this.mDefaultInflater = LayoutInflater.from(context);
        if (sIsExpressive) {
            try {
                this.mDropdownColor = context.getColorStateList(R.color.settingslib_materialColorOnSurface);
                this.mDropdownSelectedColor = context.getColorStateList(R.color.settingslib_materialColorOnPrimaryContainer);
            } catch (Resources.NotFoundException unused) {
                this.mDropdownColor = context.getColorStateList(android.R.color.black);
                this.mDropdownSelectedColor = context.getColorStateList(android.R.color.darker_gray);
            }
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(final int i, View view, final ViewGroup viewGroup) {
        if (view == null) {
            LayoutInflater layoutInflater = this.mDefaultInflater;
            getContext();
            view = layoutInflater.inflate(sIsExpressive ? R.layout.settings_expressive_spinner_dropdown_view : R.layout.settings_spinner_dropdown_view, viewGroup, false);
        }
        TextView textView = (TextView) view.findViewById(android.R.id.text1);
        ImageView imageView = (ImageView) view.findViewById(android.R.id.icon);
        final boolean z = i == this.mSelectedPosition;
        if (imageView != null) {
            imageView.setImageTintList(this.mDropdownSelectedColor);
            imageView.setVisibility(z ? 0 : 8);
        }
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: com.android.settingslib.widget.SettingsSpinnerAdapter.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(i, 0, 0, 1, false, false));
                accessibilityNodeInfoCompat.setStateDescription(SettingsSpinnerAdapter.this.getContext().getString(z ? R.string.settingslib_spinner_item_selected : R.string.settingslib_spinner_item_not_selected));
                accessibilityNodeInfoCompat.setClickable(true);
                accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, (CharSequence) null));
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View view2, int i2, Bundle bundle) {
                if (i2 == 16) {
                    ViewGroup viewGroup2 = viewGroup;
                    if (viewGroup2 instanceof AdapterView) {
                        SettingsSpinnerAdapter settingsSpinnerAdapter = SettingsSpinnerAdapter.this;
                        int i3 = i;
                        return ((AdapterView) viewGroup2).performItemClick(view2, i3, settingsSpinnerAdapter.getItemId(i3));
                    }
                }
                return super.performAccessibilityAction(view2, i2, bundle);
            }
        });
        Object item = getItem(i);
        textView.setText(item == null ? "" : item.toString());
        if (sIsExpressive) {
            textView.setTextColor(i == this.mSelectedPosition ? this.mDropdownSelectedColor : this.mDropdownColor);
        }
        return view;
    }

    public void setSelectedPosition(int i) {
        this.mSelectedPosition = i;
    }
}
