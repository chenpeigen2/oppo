package com.oplus.systemui.media.output;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.systemui.media.output.data.BluetoothWrapper;
import com.oplus.systemui.media.output.data.OutputAudioSharingInteractor;
import com.oplus.systemui.qs.res.domain.util.ResourcesUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputShareDevicePage extends OplusMediaOutputPage implements ConfigurationController.ConfigurationListener {
    private BluetoothWrapper bluetoothWrapper;
    public final ConfigurationController configurationController;
    private final List<BluetoothWrapper> deviceList;
    private COUIPageIndicator indicator;
    private Job scanningJob;
    private View view;
    private COUIViewPager2 viewPager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PageViewHolder extends RecyclerView.ViewHolder {
        private final ImageView iconView;
        private final TextView titleView;

        public PageViewHolder(ViewGroup viewGroup) {
            super(OplusLockIconView$$ExternalSyntheticOutline0.m(viewGroup, R.layout.qs_media_output_share_view_page, viewGroup, false));
            this.titleView = (TextView) this.itemView.findViewById(R.id.qs_media_output_share_device_title);
            this.iconView = (ImageView) this.itemView.findViewById(R.id.qs_media_output_share_device_icon);
        }

        public final void bind(Context context, BluetoothWrapper bluetoothWrapper) throws Resources.NotFoundException {
            this.titleView.setText(bluetoothWrapper.getName());
            this.iconView.setImageDrawable(bluetoothWrapper.getIcon());
            updateLayoutParams(context);
        }

        public final void updateLayoutParams(Context context) throws Resources.NotFoundException {
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.oplus_qs_media_bt_connect_page_width);
            if (this.iconView.getLayoutParams().width != dimensionPixelSize) {
                ViewGroup.LayoutParams layoutParams = this.iconView.getLayoutParams();
                layoutParams.width = dimensionPixelSize;
                layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.oplus_qs_media_bt_connect_page_height);
            }
        }
    }

    public OplusMediaOutputShareDevicePage(Context context, OplusMediaOutputPageController oplusMediaOutputPageController, OutputAudioSharingInteractor outputAudioSharingInteractor) {
        super(context, oplusMediaOutputPageController, outputAudioSharingInteractor);
        this.deviceList = new ArrayList();
        this.configurationController = (ConfigurationController) Dependency.sDependency.getDependencyInner(ConfigurationController.class);
    }

    @Override // com.oplus.systemui.media.output.OplusMediaOutputPage, com.oplus.systemui.media.output.page.IOplusPage
    public View getView() {
        View view = this.view;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.qs_media_output_share_device, (ViewGroup) null);
        this.view = viewInflate;
        this.viewPager = (COUIViewPager2) viewInflate.findViewById(R.id.qs_media_output_share_device_viewpager);
        COUIPageIndicator cOUIPageIndicator = (COUIPageIndicator) viewInflate.findViewById(R.id.indicator);
        cOUIPageIndicator.getClass();
        ViewGroup.LayoutParams layoutParams = cOUIPageIndicator.getLayoutParams();
        if (layoutParams == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = ResourcesUtil.lockDpi(cOUIPageIndicator.getContext(), R.dimen.oplus_qs_media_output_indicator_top_margin);
        marginLayoutParams.bottomMargin = ResourcesUtil.lockDpi(cOUIPageIndicator.getContext(), R.dimen.oplus_qs_media_output_indicator_bottom_margin);
        cOUIPageIndicator.setLayoutParams(marginLayoutParams);
        this.indicator = cOUIPageIndicator;
        this.deviceList.addAll((Collection) getAudioSharingInteractor().getScannedDevices().getValue());
        this.scanningJob = BuildersKt.launch$default(getAudioSharingInteractor().getBackgroundScope(), Dispatchers.getMain(), null, new OplusMediaOutputShareDevicePage$initScanningJob$1(this, null), 2);
        COUIViewPager2 cOUIViewPager2 = this.viewPager;
        if (cOUIViewPager2 != null) {
            cOUIViewPager2.setAdapter(new OplusMediaOutputShareDevicePage$createViewPagerAdapter$1(this));
        }
        COUIViewPager2 cOUIViewPager22 = this.viewPager;
        if (cOUIViewPager22 != null) {
            OplusMediaOutputShareDevicePage$initViewPager$1 oplusMediaOutputShareDevicePage$initViewPager$1 = new OplusMediaOutputShareDevicePage$initViewPager$1();
            oplusMediaOutputShareDevicePage$initViewPager$1.this$0 = this;
            VarHandle.storeStoreFence();
            cOUIViewPager22.mExternalPageChangeCallbacks.mCallbacks.add(oplusMediaOutputShareDevicePage$initViewPager$1);
        }
        OplusMediaOutputBottomLayout oplusMediaOutputBottomLayout = (OplusMediaOutputBottomLayout) viewInflate.findViewById(R.id.media_output_bottom_layout);
        if (oplusMediaOutputBottomLayout != null) {
            String string = getContext().getString(R.string.qs_audio_share_title_share_audio);
            OplusMediaOutputShareDevicePage$initBottomLayout$1$1 oplusMediaOutputShareDevicePage$initBottomLayout$1$1 = new OplusMediaOutputShareDevicePage$initBottomLayout$1$1(0);
            oplusMediaOutputShareDevicePage$initBottomLayout$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusMediaOutputBottomLayout.setLeftButton(string, oplusMediaOutputShareDevicePage$initBottomLayout$1$1);
            String string2 = getContext().getString(R.string.qs_audio_share_action_cancel);
            OplusMediaOutputShareDevicePage$initBottomLayout$1$1 oplusMediaOutputShareDevicePage$initBottomLayout$1$12 = new OplusMediaOutputShareDevicePage$initBottomLayout$1$1(1);
            oplusMediaOutputShareDevicePage$initBottomLayout$1$12.this$0 = this;
            VarHandle.storeStoreFence();
            oplusMediaOutputBottomLayout.setRightButton(string2, oplusMediaOutputShareDevicePage$initBottomLayout$1$12);
            oplusMediaOutputBottomLayout.setButtonPadding(getContext().getResources().getDimensionPixelOffset(R.dimen.oplus_qs_media_output_bottom_button_padding));
        }
        return viewInflate;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) {
        COUIViewPager2 cOUIViewPager2 = this.viewPager;
        if (cOUIViewPager2 != null) {
            cOUIViewPager2.setAdapter(new OplusMediaOutputShareDevicePage$createViewPagerAdapter$1(this));
        }
    }

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public final void onDismiss() {
        Job job = this.scanningJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.scanningJob = null;
        this.configurationController.removeCallback(this);
        getAudioSharingInteractor().stopScan();
    }

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public final void onShow() {
        this.configurationController.addCallback(this);
    }
}
