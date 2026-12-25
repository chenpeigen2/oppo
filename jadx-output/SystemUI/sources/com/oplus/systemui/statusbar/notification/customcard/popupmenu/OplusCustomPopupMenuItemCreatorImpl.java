package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.text.BidiFormatter;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.plugins.custom.CustomRowMenuData;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomPopupMenu;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCustomPopupMenuItemCreatorImpl implements OplusCustomPopupMenuItemCreator {
    public static final String ACTION_CUSTOM_NOTIFICATION_ACTION_SETTING_CLICK = "oppo.intent.action.NOTIFICATION_CUSTOM_ACTION_SETTING_CLICK";
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusCustomPopupMenuItemCreator";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomPopupMenuItemCreator
    public List<PopupListItem> createMenuList(Context context, CustomRowEntry customRowEntry) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        String popupMenuTitle = customRowEntry.getPopupMenuTitle();
        if (popupMenuTitle == null || popupMenuTitle.length() <= 0) {
            popupMenuTitle = context.getResources().getString(R.string.fluid_seeding_settings_main_title_v2);
        }
        if (popupMenuTitle != null) {
            String str = String.format(context.getString(R.string.seedling_popup_menu_title), Arrays.copyOf(new Object[]{BidiFormatter.getInstance().unicodeWrap(popupMenuTitle)}, 1));
            PopupListItem.Builder builder = new PopupListItem.Builder();
            builder.setTitle(str);
            builder.setItemType(3);
            arrayList.add(builder.build());
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("getItemFromPlugin: serviceId = ", customRowEntry.getKey(), "OplusCustomPopupMenuItemCreator-->", "SystemUi--Notification");
            }
            ArrayList arrayList2 = new ArrayList();
            List<CustomRowMenuData> popupMenuList = customRowEntry.getPopupMenuList();
            if (popupMenuList != null) {
                for (CustomRowMenuData customRowMenuData : popupMenuList) {
                    String itemTitle = customRowMenuData.getItemTitle();
                    boolean zEquals = ACTION_CUSTOM_NOTIFICATION_ACTION_SETTING_CLICK.equals(customRowMenuData.getItemClickIntent().getIntent().getAction());
                    Icon itemIcon = customRowMenuData.getItemIcon();
                    arrayList2.add(new OplusCustomPopupMenu.MenuItem(itemTitle, itemIcon != null ? itemIcon.loadDrawable(context) : null, false, false, -1, true, zEquals));
                }
            }
            int size = arrayList2.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList.add((OplusCustomPopupMenu.MenuItem) obj);
                z = true;
            }
            if (!z) {
                arrayList.clear();
            }
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, "createMenuList: items=" + arrayList, null, 8);
        }
        return arrayList;
    }
}
