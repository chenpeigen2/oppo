package com.oplus.flashback.settings.guide;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.oplus.flashback.FlashBackModule;
import com.oplus.flashback.manager.ConfigurationManager$$ExternalSyntheticOutline0;
import com.oplus.flashback.utils.LogUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BaseGuidePagerAdapter extends RecyclerView.Adapter {
    public static final Item OPLUS_FLASHBACK_CLICK_BACK;
    public static final Item OPLUS_FLASHBACK_COMBO;
    public static final Item OPLUS_FLASHBACK_HIDE;
    public static final Item OPLUS_FLASHBACK_MOVEMENT;
    public static final Item OPLUS_FLASHBACK_PINNED;
    public GuideAutoPlayListener mAutoPlayListener;
    public int mCurrentPage;
    public boolean mEnablePlayAnim;
    public SparseArray mViews;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashback.settings.guide.BaseGuidePagerAdapter$1, reason: invalid class name */
    public final class AnonymousClass1 extends RecyclerView.ViewHolder {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Item {
        public final int mAnimId;
        public final int mAnimIdInDark;
        public final int mSummary;
        public final int mTextTitle;

        public Item(int i, int i2, int i3, int i4) {
            this.mSummary = i;
            this.mTextTitle = i2;
            this.mAnimId = i3;
            this.mAnimIdInDark = i4;
        }
    }

    static {
        boolean z = FlashBackModule.isTablet;
        OPLUS_FLASHBACK_CLICK_BACK = new Item(R.string.flashback_teach_detail_clickback, R.string.flashback_teach_item_clickback, z ? R.raw.flashback_key_open_tablet : R.raw.flashback_key_open, z ? R.raw.flashback_key_open_dark_tablet : R.raw.flashback_key_open_dark);
        OPLUS_FLASHBACK_COMBO = new Item(R.string.flashback_teach_detail_combo, R.string.flashback_teach_item_combo, z ? R.raw.map_tablet : R.raw.map, z ? R.raw.map_dark_tablet : R.raw.map_dark);
        OPLUS_FLASHBACK_MOVEMENT = new Item(R.string.flashback_teach_detail_movement, R.string.flashback_teach_item_movement, z ? R.raw.flashback_key_move_tablet : R.raw.flashback_key_move, z ? R.raw.flashback_key_move_dark_tablet : R.raw.flashback_key_move_dark);
        OPLUS_FLASHBACK_HIDE = new Item(R.string.flashback_teach_detail_hide, R.string.flashback_teach_item_hide, z ? R.raw.flashback_key_delete_tablet : R.raw.flashback_key_delete, z ? R.raw.flashback_key_delete_dark_tablet : R.raw.flashback_key_delete_dark);
        OPLUS_FLASHBACK_PINNED = new Item(R.string.flashback_teach_detail_pined, R.string.flashback_teach_item_pined, z ? R.raw.flashback_key_first_tablet : R.raw.flashback_key_first, z ? R.raw.flashback_key_first_dark_tablet : R.raw.flashback_key_first_dark);
    }

    private BaseGuideContentView getCurrentPageView() {
        return (BaseGuideContentView) this.mViews.get(this.mCurrentPage);
    }

    public abstract List<Item> getAvailableItems();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getAvailableItems().size();
    }

    public int[] getSummaryTextIds() {
        ArrayList arrayList = new ArrayList();
        Iterator<Item> it = getAvailableItems().iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().mSummary));
        }
        return arrayList.stream().mapToInt(new BaseGuidePagerAdapter$$ExternalSyntheticLambda0()).toArray();
    }

    public int[] getTitleTextIds() {
        ArrayList arrayList = new ArrayList();
        Iterator<Item> it = getAvailableItems().iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().mTextTitle));
        }
        return arrayList.stream().mapToInt(new BaseGuidePagerAdapter$$ExternalSyntheticLambda0()).toArray();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        BaseGuideContentView baseGuideContentView = (BaseGuideContentView) viewHolder.itemView;
        if (baseGuideContentView == null) {
            LogUtils.d("BaseGuidePagerAdapter", "onBindViewHolder: guide is null");
            return;
        }
        if (baseGuideContentView.getContext() != null) {
            z = (baseGuideContentView.getContext().getResources().getConfiguration().uiMode & 32) != 0;
            ConfigurationManager$$ExternalSyntheticOutline0.m("onBindViewHolder: darkMode is ", "BaseGuidePagerAdapter", z);
        }
        baseGuideContentView.setTitleText(getAvailableItems().get(i).mTextTitle);
        baseGuideContentView.setSummaryText(getAvailableItems().get(i).mSummary);
        if (z) {
            int i2 = getAvailableItems().get(i).mAnimIdInDark;
            getAvailableItems().get(i).getClass();
            baseGuideContentView.setAnimResource(i2);
        } else {
            int i3 = getAvailableItems().get(i).mAnimId;
            getAvailableItems().get(i).getClass();
            baseGuideContentView.setAnimResource(i3);
        }
        getAvailableItems().get(i).getClass();
        GuideAutoPlayListener guideAutoPlayListener = this.mAutoPlayListener;
        baseGuideContentView.mAutoRepeatLimit = 3;
        baseGuideContentView.mAutoPlayListener = guideAutoPlayListener;
        baseGuideContentView.setPosition(i);
        this.mViews.put(i, baseGuideContentView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        SettingsGuideContentView settingsGuideContentView = new SettingsGuideContentView(viewGroup.getContext());
        settingsGuideContentView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return new AnonymousClass1(settingsGuideContentView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        BaseGuideContentView baseGuideContentView = (BaseGuideContentView) viewHolder.itemView;
        if (this.mEnablePlayAnim) {
            baseGuideContentView.play();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        ((BaseGuideContentView) viewHolder.itemView).stop();
    }

    public void setAutoPlayListener(GuideAutoPlayListener guideAutoPlayListener) {
        this.mAutoPlayListener = guideAutoPlayListener;
    }

    public void setEnablePlayAnim(boolean z) {
        if (this.mEnablePlayAnim == z) {
            return;
        }
        this.mEnablePlayAnim = z;
        BaseGuideContentView currentPageView = getCurrentPageView();
        if (currentPageView == null) {
            return;
        }
        if (this.mEnablePlayAnim) {
            currentPageView.play();
        } else {
            currentPageView.stop();
        }
    }
}
