package com.android.systemui.qs.brightness;

import android.content.res.Resources;
import android.util.ArraySet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.R;
import com.android.systemui.qs.brightness.BrightnessSliderController;
import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class BrightnessMirrorController implements MirrorController {
    public FrameLayout mBrightnessMirror;
    public int mBrightnessMirrorBackgroundPadding;
    public final NotificationShadeDepthController mDepthController;
    public final ShadeViewController mNotificationPanel;
    public final NotificationShadeWindowView mStatusBarWindow;
    public final BrightnessSliderController.Factory mToggleSliderFactory;
    public final Consumer mVisibilityCallback;
    public final ArraySet mBrightnessMirrorListeners = new ArraySet();
    public final int[] mInt2Cache = new int[2];
    public final int mLastBrightnessSliderWidth = -1;
    public IBrightnessSliderController mToggleSliderController = setMirrorLayout();

    public BrightnessMirrorController(NotificationShadeWindowView notificationShadeWindowView, ShadeViewController shadeViewController, NotificationShadeDepthController notificationShadeDepthController, BrightnessSliderController.Factory factory, Consumer consumer) throws Resources.NotFoundException {
        this.mStatusBarWindow = notificationShadeWindowView;
        this.mToggleSliderFactory = factory;
        this.mBrightnessMirror = (FrameLayout) notificationShadeWindowView.findViewById(R.id.brightness_mirror_container);
        this.mNotificationPanel = shadeViewController;
        this.mDepthController = notificationShadeDepthController;
        BrightnessMirrorController$$ExternalSyntheticLambda0 brightnessMirrorController$$ExternalSyntheticLambda0 = new BrightnessMirrorController$$ExternalSyntheticLambda0();
        brightnessMirrorController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shadeViewController.setAlphaChangeAnimationEndAction(brightnessMirrorController$$ExternalSyntheticLambda0);
        this.mVisibilityCallback = consumer;
        updateResources();
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        MirrorController.BrightnessMirrorListener brightnessMirrorListener = (MirrorController.BrightnessMirrorListener) obj;
        Objects.requireNonNull(brightnessMirrorListener);
        this.mBrightnessMirrorListeners.add(brightnessMirrorListener);
    }

    public void destroy() {
    }

    public void handleMirrorInvisible() {
        this.mBrightnessMirror.setVisibility(4);
    }

    @Override // com.android.systemui.qs.brightness.MirrorController
    public void hideMirror() {
        this.mBrightnessMirror.setVisibility(4);
        this.mVisibilityCallback.accept(Boolean.FALSE);
        this.mNotificationPanel.setAlpha(255, true);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "BrightnessMirrorController", "hideMirror alpha:255");
        }
        this.mDepthController.setBrightnessMirrorVisible(false);
    }

    public void reinflate() throws Resources.NotFoundException {
        FrameLayout frameLayout = this.mBrightnessMirror;
        NotificationShadeWindowView notificationShadeWindowView = this.mStatusBarWindow;
        int iIndexOfChild = notificationShadeWindowView.indexOfChild(frameLayout);
        notificationShadeWindowView.removeView(this.mBrightnessMirror);
        this.mBrightnessMirror = (FrameLayout) LayoutInflater.from(notificationShadeWindowView.getContext()).inflate(R.layout.brightness_mirror_container, (ViewGroup) notificationShadeWindowView, false);
        this.mToggleSliderController = setMirrorLayout();
        notificationShadeWindowView.addView(this.mBrightnessMirror, iIndexOfChild);
        updateResources();
        for (int i = 0; i < this.mBrightnessMirrorListeners.size(); i++) {
            ((BrightnessMirrorHandler$brightnessMirrorListener$1) ((MirrorController.BrightnessMirrorListener) this.mBrightnessMirrorListeners.valueAt(i))).onBrightnessMirrorReinflated(this.mBrightnessMirror);
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mBrightnessMirrorListeners.remove((MirrorController.BrightnessMirrorListener) obj);
    }

    @Override // com.android.systemui.qs.brightness.MirrorController
    public void setLocationAndSize(View view) {
        int[] iArr = this.mInt2Cache;
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1] - this.mBrightnessMirrorBackgroundPadding;
        this.mBrightnessMirror.setTranslationX(0.0f);
        this.mBrightnessMirror.setTranslationY(0.0f);
        this.mBrightnessMirror.getLocationInWindow(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        this.mBrightnessMirror.setTranslationX((i - r3) - i3);
        this.mBrightnessMirror.setTranslationY(i2 - i4);
        int measuredWidth = (this.mBrightnessMirrorBackgroundPadding * 2) + view.getMeasuredWidth();
        if (measuredWidth != this.mLastBrightnessSliderWidth) {
            ViewGroup.LayoutParams layoutParams = this.mBrightnessMirror.getLayoutParams();
            layoutParams.width = measuredWidth;
            this.mBrightnessMirror.setLayoutParams(layoutParams);
        }
    }

    public IBrightnessSliderController setMirrorLayout() {
        IBrightnessSliderController iBrightnessSliderControllerCreate = this.mToggleSliderFactory.create(this.mBrightnessMirror.getContext(), this.mBrightnessMirror);
        iBrightnessSliderControllerCreate.doInit();
        this.mBrightnessMirror.addView(iBrightnessSliderControllerCreate.getRootView(), -1, -2);
        return iBrightnessSliderControllerCreate;
    }

    @Override // com.android.systemui.qs.brightness.MirrorController
    public void showMirror() {
        this.mBrightnessMirror.setVisibility(0);
        this.mVisibilityCallback.accept(Boolean.TRUE);
        this.mNotificationPanel.setAlpha(0, true);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "BrightnessMirrorController", "showMirror alpha:0");
        }
        this.mDepthController.setBrightnessMirrorVisible(true);
    }

    public void updateResources() throws Resources.NotFoundException {
        int dimensionPixelSize = this.mBrightnessMirror.getResources().getDimensionPixelSize(R.dimen.rounded_slider_background_padding);
        this.mBrightnessMirrorBackgroundPadding = dimensionPixelSize;
        this.mBrightnessMirror.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
    }

    @Override // com.android.systemui.qs.brightness.MirrorController
    public IBrightnessSliderController getToggleSlider() {
        return this.mToggleSliderController;
    }

    @Override // com.android.systemui.qs.brightness.MirrorController
    public /* bridge */ /* synthetic */ void showMirror(View view) {
        super.showMirror(view);
    }
}
