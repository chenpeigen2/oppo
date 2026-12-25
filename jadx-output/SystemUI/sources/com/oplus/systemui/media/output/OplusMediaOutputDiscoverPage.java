package com.oplus.systemui.media.output;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.SimpleColorFilter;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieValueCallback;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.log.table.TableChange;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.systemui.media.output.data.OutputAudioSharingInteractor;
import com.oplus.systemui.media.output.page.IconSwitchManager;
import com.oplus.systemui.qs.res.domain.util.ResourcesUtil;
import com.oplus.util.OplusContextUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputDiscoverPage extends OplusMediaOutputPage implements ConfigurationController.ConfigurationListener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusMediaOutputDiscoverPage";
    private OplusMediaOutputBottomLayout bottomLayout;
    public final ConfigurationController configurationController;
    private ImageView currentImageView;
    public int currentIndex;
    private Job job;
    private LottieAnimationView lottieAnimation;
    private ImageView nextImageView;
    private FrameLayout viewGroup;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BluetoothData {
        public final int mResId;

        public BluetoothData(int i) {
            this.mResId = i;
        }

        public final BluetoothData copy(int i) {
            return new BluetoothData(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof BluetoothData) && this.mResId == ((BluetoothData) obj).mResId;
        }

        public final int getMResId() {
            return this.mResId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.mResId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.mResId, "BluetoothData(mResId=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$bSHcf85-_nkbcaFujjV0JdEzRp8, reason: not valid java name */
    public static Unit m10269$r8$lambda$bSHcf85_nkbcaFujjV0JdEzRp8(OplusMediaOutputDiscoverPage oplusMediaOutputDiscoverPage, List list) {
        oplusMediaOutputDiscoverPage.currentIndex = (oplusMediaOutputDiscoverPage.currentIndex + 1) % list.size();
        ImageView imageView = oplusMediaOutputDiscoverPage.currentImageView;
        if (Intrinsics.areEqual(imageView != null ? Float.valueOf(imageView.getAlpha()) : null, 0.0f)) {
            oplusMediaOutputDiscoverPage.updateView(oplusMediaOutputDiscoverPage.currentImageView);
        } else {
            oplusMediaOutputDiscoverPage.updateView(oplusMediaOutputDiscoverPage.nextImageView);
        }
        return Unit.INSTANCE;
    }

    public OplusMediaOutputDiscoverPage(Context context, OplusMediaOutputPageController oplusMediaOutputPageController, OutputAudioSharingInteractor outputAudioSharingInteractor) {
        super(context, oplusMediaOutputPageController, outputAudioSharingInteractor);
        this.viewGroup = new FrameLayout(context);
        this.configurationController = (ConfigurationController) Dependency.sDependency.getDependencyInner(ConfigurationController.class);
    }

    private final List<BluetoothData> getBluetoothData() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new BluetoothData[]{new BluetoothData(R.drawable.qs_media_output_wireless_headset), new BluetoothData(R.drawable.qs_media_output_neckband_headset), new BluetoothData(R.drawable.qs_media_output_headband_headset), new BluetoothData(R.drawable.qs_media_output_ear_clip_headset)});
    }

    private final void setImageColorFilter(ImageView imageView) {
        int attrColor = OplusContextUtil.getAttrColor(getContext(), R.attr.couiColorLabelPrimary);
        if (imageView != null) {
            imageView.setColorFilter(ColorUtils.setAlphaComponent(attrColor, 255), PorterDuff.Mode.SRC_IN);
        }
    }

    private final void setLottieColorFilter(LottieAnimationView lottieAnimationView) {
        LottieValueCallback lottieValueCallback = new LottieValueCallback(new SimpleColorFilter(ColorUtils.setAlphaComponent(OplusContextUtil.getAttrColor(getContext(), R.attr.couiColorLabelPrimary), 255)));
        if (lottieAnimationView != null) {
            lottieAnimationView.addValueCallback(new KeyPath(TableChange.IS_INITIAL_PREFIX), (KeyPath) LottieProperty.COLOR_FILTER, lottieValueCallback);
        }
    }

    public final View createDiscoverView() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.qs_media_output_discoverpage, (ViewGroup) null);
        viewInflate.getClass();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewInflate.findViewById(R.id.lottieAnimation);
        this.lottieAnimation = lottieAnimationView;
        setLottieColorFilter(lottieAnimationView);
        OplusMediaOutputBottomLayout oplusMediaOutputBottomLayout = (OplusMediaOutputBottomLayout) viewInflate.findViewById(R.id.media_output_bottom_layout);
        this.bottomLayout = oplusMediaOutputBottomLayout;
        if (oplusMediaOutputBottomLayout != null) {
            String string = oplusMediaOutputBottomLayout.getContext().getString(R.string.qs_audio_share_action_cancel);
            OplusMediaOutputDiscoverPage$initView$1$1 oplusMediaOutputDiscoverPage$initView$1$1 = new OplusMediaOutputDiscoverPage$initView$1$1();
            oplusMediaOutputDiscoverPage$initView$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            oplusMediaOutputBottomLayout.setRightButton(string, oplusMediaOutputDiscoverPage$initView$1$1);
        }
        List<BluetoothData> bluetoothData = getBluetoothData();
        BluetoothData bluetoothData2 = bluetoothData.get(this.currentIndex);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.currentImage);
        this.currentImageView = imageView;
        if (imageView != null) {
            imageView.setImageResource(bluetoothData2.getMResId());
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams == null) {
                ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                return null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = ResourcesUtil.lockDpi(imageView.getContext(), R.dimen.oplus_media_output_image_view_margin_bottom);
            imageView.setLayoutParams(marginLayoutParams);
        }
        setImageColorFilter(this.currentImageView);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.nextImage);
        this.nextImageView = imageView2;
        if (imageView2 != null) {
            imageView2.setAlpha(0.0f);
        }
        setImageColorFilter(this.nextImageView);
        IconSwitchManager iconSwitchManager = IconSwitchManager.INSTANCE;
        ImageView imageView3 = this.currentImageView;
        ImageView imageView4 = this.nextImageView;
        OplusMediaOutputDiscoverPage$$ExternalSyntheticLambda0 oplusMediaOutputDiscoverPage$$ExternalSyntheticLambda0 = new OplusMediaOutputDiscoverPage$$ExternalSyntheticLambda0();
        oplusMediaOutputDiscoverPage$$ExternalSyntheticLambda0.f$0 = this;
        oplusMediaOutputDiscoverPage$$ExternalSyntheticLambda0.f$1 = bluetoothData;
        VarHandle.storeStoreFence();
        iconSwitchManager.setAnimation(imageView3, imageView4, oplusMediaOutputDiscoverPage$$ExternalSyntheticLambda0);
        updateView(this.nextImageView);
        return viewInflate;
    }

    @Override // com.oplus.systemui.media.output.OplusMediaOutputPage, com.oplus.systemui.media.output.page.IOplusPage
    public View getView() {
        if (this.viewGroup.getChildCount() == 0) {
            this.viewGroup.addView(createDiscoverView(), new ViewGroup.LayoutParams(-1, -1));
        }
        return this.viewGroup;
    }

    @Override // com.oplus.systemui.media.output.OplusMediaOutputPage, com.oplus.systemui.media.output.page.IOplusPage
    public final void onBack() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusMediaOutputDiscoverPage-->onBack");
        }
        getAudioSharingInteractor().stopScan();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) {
        this.viewGroup.removeAllViews();
        this.viewGroup.addView(createDiscoverView(), new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public final void onDismiss() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusMediaOutputDiscoverPage-->onDismiss");
        }
        IconSwitchManager.INSTANCE.getClass();
        IconSwitchManager.release();
        this.configurationController.removeCallback(this);
        Job job = this.job;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.job = null;
    }

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public final void onShow() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusMediaOutputDiscoverPage-->onShow");
        }
        this.job = BuildersKt.launch$default(getAudioSharingInteractor().getBackgroundScope(), Dispatchers.getMain(), null, new OplusMediaOutputDiscoverPage$startScanningJob$1(this, System.currentTimeMillis(), null), 2);
        getAudioSharingInteractor().startScan();
        this.configurationController.addCallback(this);
    }

    public final void updateView(ImageView imageView) {
        List<BluetoothData> bluetoothData = getBluetoothData();
        BluetoothData bluetoothData2 = bluetoothData.get((this.currentIndex + 1) % bluetoothData.size());
        if (imageView != null) {
            imageView.setImageResource(bluetoothData2.getMResId());
        }
    }
}
