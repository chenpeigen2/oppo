package com.android.systemui.qs.tiles.dialog;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.settingslib.wifi.WifiUtils;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.wifitrackerlib.WifiEntry;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetAdapter extends RecyclerView.Adapter {
    public final CoroutineScope mCoroutineScope;
    public View mHolderView;
    public final InternetDetailsContentController mInternetDetailsContentController;
    public final Boolean mIsInDetailsView;

    @VisibleForTesting
    protected int mMaxEntriesCount = 3;
    public List mWifiEntries;

    @VisibleForTesting
    protected int mWifiEntriesCount;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InternetViewHolder extends RecyclerView.ViewHolder {
        public Context mContext;
        public CoroutineScope mCoroutineScope;
        public ImageView mFirstWifiEndIcon;
        public InternetDetailsContentController mInternetDetailsContentController;
        public Boolean mIsInDetailsView;
        public Job mJob;
        public ImageView mSecondWifiEndIcon;
        public ImageView mWifiIcon;
        public LinearLayout mWifiListLayout;
        public TextView mWifiSummaryText;
        public TextView mWifiTitleText;

        public final void wifiConnect(WifiEntry wifiEntry, View view) {
            InternetDetailsContentController internetDetailsContentController = this.mInternetDetailsContentController;
            if (wifiEntry.shouldEditBeforeConnect()) {
                Intent wifiDialogIntent = WifiUtils.getWifiDialogIntent(wifiEntry.getKey(), true);
                wifiDialogIntent.addFlags(268435456);
                wifiDialogIntent.addFlags(131072);
                internetDetailsContentController.mActivityStarter.startActivity(wifiDialogIntent, false);
                return;
            }
            if (!wifiEntry.canConnect()) {
                if (wifiEntry.isSaved()) {
                    Log.w("InternetAdapter", "The saved Wi-Fi network does not allow to connect. SSID:" + wifiEntry.getSsid());
                    internetDetailsContentController.launchWifiDetailsSetting(view, wifiEntry.getKey());
                    return;
                }
                return;
            }
            internetDetailsContentController.getClass();
            boolean z = InternetDetailsContentController.DEBUG;
            if (wifiEntry.getWifiConfiguration() != null) {
                if (z) {
                    Fragment$5$$ExternalSyntheticOutline0.m(wifiEntry.getWifiConfiguration().networkId, "InternetDetailsContentController", new StringBuilder("connect networkId="));
                }
            } else if (z) {
                Log.d("InternetDetailsContentController", "connect to unsaved network " + wifiEntry.getTitle());
            }
            ActivityStarter activityStarter = internetDetailsContentController.mActivityStarter;
            InternetDetailsContentController.WifiEntryConnectCallback wifiEntryConnectCallback = new InternetDetailsContentController.WifiEntryConnectCallback();
            wifiEntryConnectCallback.mActivityStarter = activityStarter;
            wifiEntryConnectCallback.mWifiEntry = wifiEntry;
            wifiEntryConnectCallback.mInternetDetailsContentController = internetDetailsContentController;
            VarHandle.storeStoreFence();
            wifiEntry.connect(wifiEntryConnectCallback);
        }
    }

    public InternetAdapter(InternetDetailsContentController internetDetailsContentController, CoroutineScope coroutineScope, boolean z, UserRepository userRepository) {
        this.mInternetDetailsContentController = internetDetailsContentController;
        this.mCoroutineScope = coroutineScope;
        this.mIsInDetailsView = Boolean.valueOf(z);
        Flow hasMultipleFullUsers = userRepository.getHasMultipleFullUsers();
        InternetAdapter$$ExternalSyntheticLambda0 internetAdapter$$ExternalSyntheticLambda0 = new InternetAdapter$$ExternalSyntheticLambda0();
        internetAdapter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(coroutineScope, hasMultipleFullUsers, internetAdapter$$ExternalSyntheticLambda0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mWifiEntriesCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Drawable drawable;
        InternetViewHolder internetViewHolder = (InternetViewHolder) viewHolder;
        List list = this.mWifiEntries;
        if (list == null || i >= this.mWifiEntriesCount) {
            return;
        }
        WifiEntry wifiEntry = (WifiEntry) list.get(i);
        Boolean bool = internetViewHolder.mIsInDetailsView;
        ImageView imageView = internetViewHolder.mWifiIcon;
        Drawable wifiDrawable = internetViewHolder.mInternetDetailsContentController.getWifiDrawable(wifiEntry);
        int i2 = 0;
        if (wifiDrawable == null) {
            drawable = null;
        } else {
            wifiDrawable.setTint(Utils.getColorAttrDefaultColor(R.attr.textColorTertiary, 0, internetViewHolder.mContext));
            AtomicReference atomicReference = new AtomicReference();
            atomicReference.set(wifiDrawable);
            drawable = (Drawable) atomicReference.get();
        }
        imageView.setImageDrawable(drawable);
        String title = wifiEntry.getTitle();
        Spanned spannedFromHtml = Html.fromHtml(wifiEntry.getSummary(false), 0);
        internetViewHolder.mWifiTitleText.setText(title);
        boolean zIsEmpty = TextUtils.isEmpty(spannedFromHtml);
        TextView textView = internetViewHolder.mWifiSummaryText;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            internetViewHolder.mWifiSummaryText.setText(spannedFromHtml);
        }
        int i3 = 1;
        boolean z = wifiEntry.getConnectedState() != 0;
        boolean z2 = (wifiEntry.getSecurity() == 0 || wifiEntry.getSecurity() == 4) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(Integer.valueOf(com.android.systemui.R.drawable.ic_settings_24dp));
        } else if (z2) {
            arrayList.add(Integer.valueOf(com.android.systemui.R.drawable.ic_friction_lock_closed));
        }
        ImageView[] imageViewArr = {internetViewHolder.mFirstWifiEndIcon, internetViewHolder.mSecondWifiEndIcon};
        for (int i4 = 0; i4 < 2; i4++) {
            ImageView imageView2 = imageViewArr[i4];
            if (i4 < arrayList.size()) {
                imageView2.setImageDrawable(internetViewHolder.mContext.getDrawable(((Integer) arrayList.get(i4)).intValue()));
                imageView2.setVisibility(0);
                if (bool.booleanValue()) {
                    imageView2.setColorFilter(internetViewHolder.mContext.getColor(R.color.primary_text_holo_light));
                }
            } else {
                imageView2.setVisibility(8);
            }
        }
        internetViewHolder.mWifiListLayout.setEnabled(wifiEntry.canConnect() || wifiEntry.canDisconnect() || wifiEntry.isSaved());
        if (bool.booleanValue()) {
            internetViewHolder.mWifiTitleText.setTextAppearance(com.android.systemui.R.style.TextAppearance_TileDetailsEntryTitle);
            internetViewHolder.mWifiSummaryText.setTextAppearance(com.android.systemui.R.style.TextAppearance_TileDetailsEntrySubTitle);
            if (internetViewHolder.mWifiIcon.getDrawable() != null) {
                internetViewHolder.mWifiIcon.setColorFilter(internetViewHolder.mContext.getColor(R.color.primary_text_holo_light));
            }
        }
        int connectedState = wifiEntry.getConnectedState();
        LinearLayout linearLayout = internetViewHolder.mWifiListLayout;
        if (connectedState != 0) {
            InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda0 internetAdapter$InternetViewHolder$$ExternalSyntheticLambda0 = new InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda0(i2);
            internetAdapter$InternetViewHolder$$ExternalSyntheticLambda0.f$0 = internetViewHolder;
            internetAdapter$InternetViewHolder$$ExternalSyntheticLambda0.f$1 = wifiEntry;
            VarHandle.storeStoreFence();
            linearLayout.setOnClickListener(internetAdapter$InternetViewHolder$$ExternalSyntheticLambda0);
            return;
        }
        InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda0 internetAdapter$InternetViewHolder$$ExternalSyntheticLambda02 = new InternetAdapter$InternetViewHolder$$ExternalSyntheticLambda0(i3);
        internetAdapter$InternetViewHolder$$ExternalSyntheticLambda02.f$0 = internetViewHolder;
        internetAdapter$InternetViewHolder$$ExternalSyntheticLambda02.f$1 = wifiEntry;
        VarHandle.storeStoreFence();
        linearLayout.setOnClickListener(internetAdapter$InternetViewHolder$$ExternalSyntheticLambda02);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        this.mHolderView = OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, com.android.systemui.R.layout.internet_list_item, viewGroup, false);
        Boolean bool = this.mIsInDetailsView;
        if (bool.booleanValue()) {
            LinearLayout linearLayout = (LinearLayout) this.mHolderView.findViewById(com.android.systemui.R.id.wifi_list);
            Resources resources = this.mHolderView.getContext().getResources();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams.height = resources.getDimensionPixelSize(com.android.systemui.R.dimen.tile_details_entry_height);
            int dimensionPixelSize = resources.getDimensionPixelSize(com.android.systemui.R.dimen.tile_details_entry_horizontal_margin);
            layoutParams.setMarginStart(dimensionPixelSize);
            layoutParams.setMarginEnd(dimensionPixelSize);
            linearLayout.setLayoutParams(layoutParams);
            LinearLayout linearLayout2 = (LinearLayout) this.mHolderView.findViewById(com.android.systemui.R.id.wifi_network_layout);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) linearLayout2.getLayoutParams();
            layoutParams2.height = layoutParams.height;
            linearLayout2.setLayoutParams(layoutParams2);
            View view = (View) ((ImageView) this.mHolderView.findViewById(com.android.systemui.R.id.wifi_icon)).getParent();
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            int dimensionPixelSize2 = resources.getDimensionPixelSize(com.android.systemui.R.dimen.tile_details_entry_icon_size);
            layoutParams3.width = dimensionPixelSize2;
            layoutParams3.height = dimensionPixelSize2;
            view.setLayoutParams(layoutParams3);
            ImageView[] imageViewArr = {(ImageView) this.mHolderView.findViewById(com.android.systemui.R.id.first_wifi_end_icon), (ImageView) this.mHolderView.findViewById(com.android.systemui.R.id.second_wifi_end_icon)};
            for (int i2 = 0; i2 < 2; i2++) {
                ImageView imageView = imageViewArr[i2];
                ViewGroup.LayoutParams layoutParams4 = imageView.getLayoutParams();
                layoutParams4.width = dimensionPixelSize2;
                layoutParams4.height = -1;
                imageView.setLayoutParams(layoutParams4);
            }
            View viewFindViewById = this.mHolderView.findViewById(com.android.systemui.R.id.wifi_end_icon_container);
            ViewGroup.LayoutParams layoutParams5 = viewFindViewById.getLayoutParams();
            layoutParams5.width = -2;
            layoutParams5.height = dimensionPixelSize2;
            viewFindViewById.setLayoutParams(layoutParams5);
        }
        View view2 = this.mHolderView;
        InternetViewHolder internetViewHolder = new InternetViewHolder(view2);
        internetViewHolder.mContext = view2.getContext();
        internetViewHolder.mInternetDetailsContentController = this.mInternetDetailsContentController;
        internetViewHolder.mCoroutineScope = this.mCoroutineScope;
        internetViewHolder.mIsInDetailsView = bool;
        internetViewHolder.mWifiListLayout = (LinearLayout) view2.requireViewById(com.android.systemui.R.id.wifi_list);
        internetViewHolder.mWifiIcon = (ImageView) view2.requireViewById(com.android.systemui.R.id.wifi_icon);
        internetViewHolder.mWifiTitleText = (TextView) view2.requireViewById(com.android.systemui.R.id.wifi_title);
        internetViewHolder.mWifiSummaryText = (TextView) view2.requireViewById(com.android.systemui.R.id.wifi_summary);
        internetViewHolder.mFirstWifiEndIcon = (ImageView) view2.requireViewById(com.android.systemui.R.id.first_wifi_end_icon);
        internetViewHolder.mSecondWifiEndIcon = (ImageView) view2.requireViewById(com.android.systemui.R.id.second_wifi_end_icon);
        VarHandle.storeStoreFence();
        return internetViewHolder;
    }

    public void setMaxEntriesCount(int i) {
        if (i < 0 || this.mMaxEntriesCount == i) {
            return;
        }
        this.mMaxEntriesCount = i;
        if (this.mWifiEntriesCount > i) {
            this.mWifiEntriesCount = i;
            notifyDataSetChanged();
        }
    }
}
