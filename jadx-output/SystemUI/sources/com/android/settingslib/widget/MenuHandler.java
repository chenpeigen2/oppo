package com.android.settingslib.widget;

import android.content.Context;
import android.view.View;
import android.widget.PopupMenu;
import androidx.preference.Preference;
import com.android.settingslib.widget.preference.menu.R;
import com.google.android.material.button.MaterialButton;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface MenuHandler {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnMenuItemClickListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnPostInflateListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.widget.MenuHandler$setupMenuButton$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ Context $context;
        public /* synthetic */ MenuHandler this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MenuHandler menuHandler = this.this$0;
            Context context = this.$context;
            view.getClass();
            menuHandler.showPopupMenu(context, view);
        }
    }

    MaterialButton getMenuButton();

    String getMenuButtonContentDescription();

    OnMenuItemClickListener getMenuItemClickListener();

    int getMenuResId();

    OnPostInflateListener getOnPostInflateListener();

    PopupMenu getPopupMenu();

    Preference getPreference();

    boolean getShowIconsInPopupMenu();

    void setMenuButton(MaterialButton materialButton);

    void setMenuButtonContentDescription(String str);

    void setMenuItemClickListener(OnMenuItemClickListener onMenuItemClickListener);

    void setMenuResId(int i);

    default void setMenuResource(int i) {
        setMenuResId(i);
    }

    default void setOnMenuItemClickListener(OnMenuItemClickListener onMenuItemClickListener) {
        setMenuItemClickListener(onMenuItemClickListener);
    }

    void setOnPostInflateListener(OnPostInflateListener onPostInflateListener);

    void setPopupMenu(PopupMenu popupMenu);

    void setPreference(Preference preference);

    void setShowIconsInPopupMenu(boolean z);

    default void setupMenuButton(Context context) {
        MaterialButton menuButton = getMenuButton();
        if (menuButton != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$context = context;
            VarHandle.storeStoreFence();
            menuButton.setOnClickListener(anonymousClass1);
        }
    }

    default void showPopupMenu(Context context, View view) {
        if (getMenuResId() != 0) {
            PopupMenu popupMenu = new PopupMenu(context, view, 8388613, 0, R.style.SettingslibPopupMenuStyle);
            popupMenu.getMenuInflater().inflate(getMenuResId(), popupMenu.getMenu());
            getOnPostInflateListener();
            MenuHandler$showPopupMenu$1$1 menuHandler$showPopupMenu$1$1 = new MenuHandler$showPopupMenu$1$1();
            menuHandler$showPopupMenu$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            popupMenu.setOnMenuItemClickListener(menuHandler$showPopupMenu$1$1);
            popupMenu.setForceShowIcon(getShowIconsInPopupMenu());
            popupMenu.show();
            setPopupMenu(popupMenu);
        }
    }
}
