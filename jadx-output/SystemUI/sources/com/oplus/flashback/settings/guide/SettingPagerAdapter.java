package com.oplus.flashback.settings.guide;

import android.content.Context;
import android.util.SparseArray;
import com.oplus.flashback.settings.guide.BaseGuidePagerAdapter;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class SettingPagerAdapter extends BaseGuidePagerAdapter {
    public final List mItems;

    public SettingPagerAdapter(Context context) {
        this.mViews = new SparseArray();
        this.mAutoPlayListener = null;
        this.mEnablePlayAnim = true;
        this.mCurrentPage = 0;
        ArrayList arrayList = new ArrayList();
        this.mItems = arrayList;
        arrayList.add(BaseGuidePagerAdapter.OPLUS_FLASHBACK_CLICK_BACK);
        arrayList.add(BaseGuidePagerAdapter.OPLUS_FLASHBACK_COMBO);
        arrayList.add(BaseGuidePagerAdapter.OPLUS_FLASHBACK_MOVEMENT);
        arrayList.add(BaseGuidePagerAdapter.OPLUS_FLASHBACK_HIDE);
        arrayList.add(BaseGuidePagerAdapter.OPLUS_FLASHBACK_PINNED);
    }

    @Override // com.oplus.flashback.settings.guide.BaseGuidePagerAdapter
    public List<BaseGuidePagerAdapter.Item> getAvailableItems() {
        return this.mItems;
    }
}
