package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupMenu;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.MenuHandler;
import com.android.systemui.R;
import com.google.android.material.button.MaterialButton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MenuPreference extends Preference implements MenuHandler {
    private MaterialButton menuButton;
    private String menuButtonContentDescription;
    private MenuHandler.OnMenuItemClickListener menuItemClickListener;
    public int menuResId;
    private MenuHandler.OnPostInflateListener onPostInflateListener;
    private PopupMenu popupMenu;
    private Preference preference;
    public boolean showIconsInPopupMenu;

    public MenuPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.preference = this;
        setLayoutResource(SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.settingslib_expressive_preference : R.layout.settingslib_preference);
        setWidgetLayoutResource(com.android.settingslib.widget.preference.menu.R.layout.settingslib_expressive_button_menu);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.android.settingslib.widget.preference.menu.R.styleable.MenuPreference, 0, 0);
            setMenuResId(typedArrayObtainStyledAttributes.getResourceId(com.android.settingslib.widget.preference.menu.R.styleable.MenuPreference_menu, 0));
            setShowIconsInPopupMenu(typedArrayObtainStyledAttributes.getBoolean(com.android.settingslib.widget.preference.menu.R.styleable.MenuPreference_showIconsInPopupMenu, false));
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
        setMenuButton((MaterialButton) preferenceViewHolder.findViewById(com.android.settingslib.widget.preference.menu.R.id.settingslib_menu_button));
        if (getMenuButtonContentDescription() != null && (menuButton = getMenuButton()) != null) {
            menuButton.setContentDescription(getMenuButtonContentDescription());
        }
        setupMenuButton(getContext());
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

    public MenuPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public MenuPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ MenuPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public MenuPreference(Context context) {
        this(context, null, 0, 14, 0);
    }
}
