package com.oplus.flashback.settings.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.R;
import com.oplus.anim.EffectiveAnimationView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlashBackGuideAdapter extends RecyclerView.Adapter {
    public final Context mContext;
    public final boolean mIsFoldDevice;
    public final boolean mIsTabletDevice;
    public final ArrayList mResDataList;
    public final String mResDir;
    public final List mViews;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GuideViewHolder extends RecyclerView.ViewHolder {
        public EffectiveAnimationView mAnimationView;
        public TextView mTextViewDescription;
        public TextView mTextViewTitle;
    }

    public FlashBackGuideAdapter(Context context) {
        FlashBackGuideItem flashBackGuideItem = new FlashBackGuideItem(R.string.flashback_teach_item_clickback, R.string.flashback_teach_detail_clickback, "flashback_key_open.json");
        FlashBackGuideItem flashBackGuideItem2 = new FlashBackGuideItem(R.string.flashback_teach_item_combo, R.string.flashback_teach_detail_combo, "map.json");
        FlashBackGuideItem flashBackGuideItem3 = new FlashBackGuideItem(R.string.flashback_teach_item_movement, R.string.flashback_teach_detail_movement, "flashback_key_move.json");
        FlashBackGuideItem flashBackGuideItem4 = new FlashBackGuideItem(R.string.flashback_teach_item_hide, R.string.flashback_teach_detail_hide, "flashback_key_delete.json");
        FlashBackGuideItem flashBackGuideItem5 = new FlashBackGuideItem(R.string.flashback_teach_item_pined, R.string.flashback_teach_detail_pined, "flashback_key_first.json");
        FlashBackGuideItem flashBackGuideItem6 = new FlashBackGuideItem(R.string.flashback_teach_item_clickback, R.string.flashback_teach_detail_clickback, "flashback_key_open_folder.json");
        FlashBackGuideItem flashBackGuideItem7 = new FlashBackGuideItem(R.string.flashback_teach_item_combo, R.string.flashback_teach_detail_combo, "map_folder.json");
        FlashBackGuideItem flashBackGuideItem8 = new FlashBackGuideItem(R.string.flashback_teach_item_movement, R.string.flashback_teach_detail_movement, "flashback_key_move_folder.json");
        FlashBackGuideItem flashBackGuideItem9 = new FlashBackGuideItem(R.string.flashback_teach_item_hide, R.string.flashback_teach_detail_hide, "flashback_key_delete_folder.json");
        FlashBackGuideItem flashBackGuideItem10 = new FlashBackGuideItem(R.string.flashback_teach_item_pined, R.string.flashback_teach_detail_pined, "flashback_key_first_folder.json");
        FlashBackGuideItem flashBackGuideItem11 = new FlashBackGuideItem(R.string.flashback_teach_item_clickback, R.string.flashback_teach_detail_clickback, "flashback_key_open_tablet.json");
        FlashBackGuideItem flashBackGuideItem12 = new FlashBackGuideItem(R.string.flashback_teach_item_combo, R.string.flashback_teach_detail_combo, "map_tablet.json");
        FlashBackGuideItem flashBackGuideItem13 = new FlashBackGuideItem(R.string.flashback_teach_item_movement, R.string.flashback_teach_detail_movement, "flashback_key_move_tablet.json");
        FlashBackGuideItem flashBackGuideItem14 = new FlashBackGuideItem(R.string.flashback_teach_item_hide, R.string.flashback_teach_detail_hide, "flashback_key_delete_tablet.json");
        FlashBackGuideItem flashBackGuideItem15 = new FlashBackGuideItem(R.string.flashback_teach_item_pined, R.string.flashback_teach_detail_pined, "flashback_key_first_tablet.json");
        ArrayList arrayList = new ArrayList();
        this.mResDataList = arrayList;
        this.mViews = new ArrayList();
        this.mContext = context;
        boolean zIsFoldDevice = SettingsUtils.isFoldDevice();
        this.mIsFoldDevice = zIsFoldDevice;
        boolean zIsTabletDevice = SettingsUtils.isTabletDevice();
        this.mIsTabletDevice = zIsTabletDevice;
        arrayList.clear();
        if (zIsTabletDevice) {
            arrayList.add(flashBackGuideItem11);
            arrayList.add(flashBackGuideItem12);
            arrayList.add(flashBackGuideItem13);
            arrayList.add(flashBackGuideItem14);
            arrayList.add(flashBackGuideItem15);
        } else if (zIsFoldDevice) {
            arrayList.add(flashBackGuideItem6);
            arrayList.add(flashBackGuideItem7);
            arrayList.add(flashBackGuideItem8);
            arrayList.add(flashBackGuideItem9);
            arrayList.add(flashBackGuideItem10);
        } else {
            arrayList.add(flashBackGuideItem);
            arrayList.add(flashBackGuideItem2);
            arrayList.add(flashBackGuideItem3);
            arrayList.add(flashBackGuideItem4);
            arrayList.add(flashBackGuideItem5);
        }
        if (32 == (context.getResources().getConfiguration().uiMode & 48)) {
            this.mResDir = "flashback_dark";
        } else {
            this.mResDir = "flashback_normal";
        }
    }

    public final View getItem(int i) {
        if (((ArrayList) this.mViews).size() <= 0 || ((ArrayList) this.mViews).size() <= i) {
            return null;
        }
        return (View) ((ArrayList) this.mViews).get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mResDataList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        GuideViewHolder guideViewHolder = (GuideViewHolder) viewHolder;
        FlashBackGuideItem flashBackGuideItem = (FlashBackGuideItem) this.mResDataList.get(i);
        if (flashBackGuideItem != null) {
            EffectiveAnimationView effectiveAnimationView = guideViewHolder.mAnimationView;
            String str = this.mResDir;
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, "/");
            sbM16m.append(flashBackGuideItem.mDataFile);
            effectiveAnimationView.setAnimation(sbM16m.toString());
            effectiveAnimationView.setImageAssetsFolder(str);
            effectiveAnimationView.setRepeatMode(1);
            effectiveAnimationView.setRepeatCount(-1);
            guideViewHolder.mTextViewDescription.setMinHeight(0);
            guideViewHolder.mTextViewTitle.setText(flashBackGuideItem.mTitleDesId);
            guideViewHolder.mTextViewDescription.setText(flashBackGuideItem.mDescriptionDesId);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate;
        if (this.mIsTabletDevice) {
            viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.flashback_page_guide_view_tablet, viewGroup, false);
        } else {
            Context context = this.mContext;
            viewInflate = this.mIsFoldDevice ? LayoutInflater.from(context).inflate(R.layout.flashback_page_guide_view_folder, viewGroup, false) : LayoutInflater.from(context).inflate(R.layout.flashback_page_guide_view, viewGroup, false);
        }
        this.mViews.add(viewInflate);
        GuideViewHolder guideViewHolder = new GuideViewHolder(viewInflate);
        guideViewHolder.mAnimationView = (EffectiveAnimationView) viewInflate.findViewById(R.id.GuidePicture);
        guideViewHolder.mTextViewTitle = (TextView) viewInflate.findViewById(R.id.GuideTitle);
        guideViewHolder.mTextViewDescription = (TextView) viewInflate.findViewById(R.id.GuideDescription);
        return guideViewHolder;
    }
}
