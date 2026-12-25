package com.oplus.flashback.settings.utils;

import android.content.Context;
import android.util.Log;
import com.android.systemui.R;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.flashback.FlashBackModule;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GuideSettingsHelper {
    public static Context mContext;
    public static ArrayList mTeachItems = new ArrayList();
    public static volatile GuideSettingsHelper sInstance;
    public int mIndex;
    public boolean mUpdate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TeachItem {
        public final String preferenceKey;
        public final int resId;
        public final int summary;
        public final int title;

        public TeachItem(int i, int i2, int i3, String str) {
            this.title = i;
            this.summary = i2;
            this.resId = i3;
            this.preferenceKey = str;
        }
    }

    public static GuideSettingsHelper getInstance(Context context) {
        if (sInstance == null) {
            synchronized (GuideSettingsHelper.class) {
                try {
                    if (sInstance == null) {
                        GuideSettingsHelper guideSettingsHelper = new GuideSettingsHelper();
                        guideSettingsHelper.mIndex = 0;
                        guideSettingsHelper.mUpdate = false;
                        mContext = context;
                        initTeachItems();
                        sInstance = guideSettingsHelper;
                    }
                } finally {
                }
            }
        } else {
            mContext = context;
            sInstance.mUpdate = true;
        }
        return sInstance;
    }

    public static void initTeachItems() {
        if (mContext == null) {
            Log.e("GuideSettingsHelper", "initTeachItems fail.");
            return;
        }
        mTeachItems = new ArrayList();
        boolean zIsNightMode = COUIDarkModeUtil.isNightMode(mContext);
        mTeachItems.add(new TeachItem(R.string.flashback_teach_item_clickback, R.string.flashback_teach_detail_clickback, zIsNightMode ? FlashBackModule.isTablet ? R.drawable.flashback_clickback_dark_tablet : R.drawable.flashback_clickback_dark : FlashBackModule.isTablet ? R.drawable.flashback_clickback_tablet : R.drawable.flashback_clickback, "teach_0"));
        mTeachItems.add(new TeachItem(R.string.flashback_teach_item_combo, R.string.flashback_teach_detail_combo, zIsNightMode ? FlashBackModule.isTablet ? R.drawable.flashback_combo_dark_new_tablet : R.drawable.flashback_combo_dark_new : FlashBackModule.isTablet ? R.drawable.flashback_combo_new_tablet : R.drawable.flashback_combo_new, "teach_1"));
        mTeachItems.add(new TeachItem(R.string.flashback_teach_item_movement, R.string.flashback_teach_detail_movement, zIsNightMode ? FlashBackModule.isTablet ? R.drawable.flashback_movement_dark_tablet : R.drawable.flashback_movement_dark : FlashBackModule.isTablet ? R.drawable.flashback_movement_tablet : R.drawable.flashback_movement, "teach_2"));
        mTeachItems.add(new TeachItem(R.string.flashback_teach_item_hide, R.string.flashback_teach_detail_hide, zIsNightMode ? FlashBackModule.isTablet ? R.drawable.flashback_hide_dark_tablet : R.drawable.flashback_hide_dark : FlashBackModule.isTablet ? R.drawable.flashback_hide_tablet : R.drawable.flashback_hide, "teach_3"));
        mTeachItems.add(new TeachItem(R.string.flashback_teach_item_pined, R.string.flashback_teach_detail_pined, zIsNightMode ? FlashBackModule.isTablet ? R.drawable.flashback_pinned_dark_new_tablet : R.drawable.flashback_pinned_dark_new : FlashBackModule.isTablet ? R.drawable.flashback_pinned_new_tablet : R.drawable.flashback_pinned_new, "teach_4"));
    }

    public int getIndex() {
        return this.mIndex;
    }

    public List<TeachItem> getTeachItems() {
        if (this.mUpdate) {
            initTeachItems();
        }
        this.mUpdate = false;
        return mTeachItems;
    }

    public void setIndex(int i) {
        if (i < 0 || i >= mTeachItems.size()) {
            this.mIndex = 0;
        } else {
            this.mIndex = i;
        }
    }
}
