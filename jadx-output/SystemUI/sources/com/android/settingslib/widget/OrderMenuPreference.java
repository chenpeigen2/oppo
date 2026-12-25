package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.icu.text.NumberFormat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.MenuHandler;
import com.android.settingslib.widget.preference.menu.R;
import com.google.android.material.button.MaterialButton;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OrderMenuPreference extends Preference implements MenuHandler {
    public boolean isMenuButtonVisible;
    private MaterialButton menuButton;
    private String menuButtonContentDescription;
    private MenuHandler.OnMenuItemClickListener menuItemClickListener;
    public int menuResId;
    public int number;
    private MenuHandler.OnPostInflateListener onPostInflateListener;
    private PopupMenu popupMenu;
    private Preference preference;
    public boolean showIconsInPopupMenu;

    public OrderMenuPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.preference = this;
        this.isMenuButtonVisible = true;
        setLayoutResource(R.layout.settingslib_expressive_preference_ordermenu);
        setWidgetLayoutResource(R.layout.settingslib_expressive_button_menu);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MenuPreference, 0, 0);
            setMenuResId(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MenuPreference_menu, 0));
            setNumber(typedArrayObtainStyledAttributes.getInt(R.styleable.MenuPreference_number, 0));
            setShowIconsInPopupMenu(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MenuPreference_showIconsInPopupMenu, false));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public MaterialButton getMenuButton() {
        return this.menuButton;
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public String getMenuButtonContentDescription() {
        return this.menuButtonContentDescription;
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public MenuHandler.OnMenuItemClickListener getMenuItemClickListener() {
        return null;
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public int getMenuResId() {
        return this.menuResId;
    }

    public final int getNumber() {
        return this.number;
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public MenuHandler.OnPostInflateListener getOnPostInflateListener() {
        return null;
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public PopupMenu getPopupMenu() {
        return this.popupMenu;
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public Preference getPreference() {
        return this.preference;
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public boolean getShowIconsInPopupMenu() {
        return this.showIconsInPopupMenu;
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        MaterialButton menuButton;
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedBelow(false);
        preferenceViewHolder.setDividerAllowedAbove(false);
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.settingslib_menu_button);
        setMenuButton(viewFindViewById instanceof MaterialButton ? (MaterialButton) viewFindViewById : null);
        getMenuButton().setVisibility(this.isMenuButtonVisible ? 0 : 8);
        if (getMenuButtonContentDescription() != null && (menuButton = getMenuButton()) != null) {
            menuButton.setContentDescription(getMenuButtonContentDescription());
        }
        setupMenuButton(getContext());
        View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.number_frame);
        if (viewFindViewById2 != null) {
            int i = this.number;
            viewFindViewById2.setVisibility((1 > i || i >= 100) ? 8 : 0);
        }
        View viewFindViewById3 = preferenceViewHolder.findViewById(R.id.number);
        TextView textView = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
        if (textView != null) {
            textView.setText(NumberFormat.getNumberInstance(Locale.getDefault()).format(Integer.valueOf(this.number)));
        }
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public void setMenuButton(MaterialButton materialButton) {
        this.menuButton = materialButton;
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public void setMenuButtonContentDescription(String str) {
        this.menuButtonContentDescription = str;
        notifyChanged();
    }

    public final void setMenuButtonVisible(boolean z) {
        if (this.isMenuButtonVisible != z) {
            this.isMenuButtonVisible = z;
            notifyChanged();
        }
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public void setMenuItemClickListener(MenuHandler.OnMenuItemClickListener onMenuItemClickListener) {
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public void setMenuResId(int i) {
        this.menuResId = i;
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public void setMenuResource(int i) {
        super.setMenuResource(i);
    }

    public final void setNumber(int i) {
        if (this.number != i) {
            this.number = i;
            notifyChanged();
        }
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public void setOnMenuItemClickListener(MenuHandler.OnMenuItemClickListener onMenuItemClickListener) {
        super.setOnMenuItemClickListener(onMenuItemClickListener);
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public void setOnPostInflateListener(MenuHandler.OnPostInflateListener onPostInflateListener) {
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public void setPopupMenu(PopupMenu popupMenu) {
        this.popupMenu = popupMenu;
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public void setPreference(Preference preference) {
        this.preference = preference;
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public void setShowIconsInPopupMenu(boolean z) {
        this.showIconsInPopupMenu = z;
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public void setupMenuButton(Context context) {
        super.setupMenuButton(context);
    }

    @Override // com.android.settingslib.widget.MenuHandler
    public void showPopupMenu(Context context, View view) {
        super.showPopupMenu(context, view);
    }

    public OrderMenuPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public OrderMenuPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ OrderMenuPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public OrderMenuPreference(Context context) {
        this(context, null, 0, 14, 0);
    }
}
