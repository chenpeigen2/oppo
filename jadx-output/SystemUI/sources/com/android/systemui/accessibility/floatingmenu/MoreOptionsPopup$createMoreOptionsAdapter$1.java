package com.android.systemui.accessibility.floatingmenu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.systemui.R;
import com.android.systemui.accessibility.floatingmenu.MoreOptionsPopup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MoreOptionsPopup$createMoreOptionsAdapter$1 extends ArrayAdapter {
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.floating_menu_item, viewGroup, false);
        }
        Object item = getItem(i);
        item.getClass();
        MoreOptionsPopup.MoreOptionsItem moreOptionsItem = (MoreOptionsPopup.MoreOptionsItem) item;
        ImageView imageView = (ImageView) view.findViewById(R.id.menu_item_icon);
        TextView textView = (TextView) view.findViewById(R.id.menu_item_text);
        imageView.setImageResource(moreOptionsItem.getIconResId());
        textView.setText(moreOptionsItem.getText());
        if (moreOptionsItem.getCustomActionLabel() != null) {
            ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, moreOptionsItem.getCustomActionLabel(), null);
            return view;
        }
        ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, null, null);
        return view;
    }
}
