package com.oplus.systemui.qs.slider;

import android.os.Handler;
import android.util.Log;
import android.view.View;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.QSVolume;
import com.coui.appcompat.seekbar.COUIVerticalSeekBar;
import com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController;
import com.oplus.systemui.qs.base.util.QsUserContextProvider;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailVolumeSliderController extends OplusQsVolumeSliderController {
    public static final Companion Companion = new Companion();
    private final Handler bgHandler;
    private final OplusQsDetailHookVolumeIconView hookVolumeIconView;
    private final OplusQsDetailToggleSliderLayout layout;
    private final Handler mainHandler;
    public boolean ringModeUpdateChecked;
    public boolean showTrackingPercent;
    private final Function0 stopTrackingCallback;
    private Runnable stopTrackingRunnable;
    public boolean touchFeedbackEnable;
    private final Function1 trackingPercentCallback;
    public boolean updateSeekBarProgressChecked;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static Unit $r8$lambda$CMXlqz_NPURP7tcB6lFEUsXILqA(OplusQsDetailVolumeSliderController oplusQsDetailVolumeSliderController) {
        oplusQsDetailVolumeSliderController.stopTrackingCallback.invoke();
        return Unit.INSTANCE;
    }

    public OplusQsDetailVolumeSliderController(OplusQsDetailToggleSliderLayout oplusQsDetailToggleSliderLayout, QSVolume qSVolume, Handler handler, Handler handler2, QsUserContextProvider qsUserContextProvider, Function1 function1, Function0 function0) {
        super(oplusQsDetailToggleSliderLayout, qSVolume, handler, handler2, qsUserContextProvider);
        this.layout = oplusQsDetailToggleSliderLayout;
        this.mainHandler = handler;
        this.bgHandler = handler2;
        this.trackingPercentCallback = function1;
        this.stopTrackingCallback = function0;
        View hookToggleView = oplusQsDetailToggleSliderLayout != null ? oplusQsDetailToggleSliderLayout.getHookToggleView() : null;
        this.hookVolumeIconView = hookToggleView instanceof OplusQsDetailHookVolumeIconView ? (OplusQsDetailHookVolumeIconView) hookToggleView : null;
        this.touchFeedbackEnable = true;
    }

    public final void destroy() {
        this.mView.removeOnAttachStateChangeListener(this.mOnAttachStateListener);
        OplusQsDetailToggleSliderLayout oplusQsDetailToggleSliderLayout = this.layout;
        if (oplusQsDetailToggleSliderLayout != null) {
            oplusQsDetailToggleSliderLayout.setTouchDelegateEnd(null);
        }
        Runnable runnable = this.stopTrackingRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        this.stopTrackingRunnable = null;
    }

    public final Handler getBgHandler() {
        return this.bgHandler;
    }

    public final boolean getTouchFeedbackEnable() {
        return this.touchFeedbackEnable;
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController
    public final void handleRingModeUpdate() {
        String tag = getTag();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR);
            sbM16m.append("handleRingModeUpdate: ringModeUpdateChecked=" + this.ringModeUpdateChecked + ", isAllowedProgressUpdate=" + getVolumeController().isAllowedProgressUpdate().get());
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        if (!this.ringModeUpdateChecked) {
            this.ringModeUpdateChecked = true;
            if (!getVolumeController().isAllowedProgressUpdate().get().booleanValue()) {
                return;
            }
        }
        super.handleRingModeUpdate();
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController
    public final void handleUpdateVolumeSeekBarProgress(int i, boolean z) {
        String tag = getTag();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(tag, LogUtil.SEPARATOR);
            sbM16m.append("handleUpdateVolumeSeekBarProgress: updateSeekBarProgressChecked=" + this.updateSeekBarProgressChecked + ", isAllowedProgressUpdate=" + getVolumeController().isAllowedProgressUpdate().get());
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        if (!this.updateSeekBarProgressChecked) {
            this.updateSeekBarProgressChecked = true;
            if (!getVolumeController().isAllowedProgressUpdate().get().booleanValue()) {
                return;
            }
        }
        super.handleUpdateVolumeSeekBarProgress(i, z);
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController
    public final boolean isNeedtouchFeedback() {
        return super.isNeedtouchFeedback() && this.touchFeedbackEnable;
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController, com.oplus.systemui.qs.base.util.ViewController
    public final void onInit() {
        super.onInit();
        OplusQsDetailToggleSliderLayout oplusQsDetailToggleSliderLayout = this.layout;
        if (oplusQsDetailToggleSliderLayout != null) {
            OplusQsDetailVolumeSliderController$$ExternalSyntheticLambda0 oplusQsDetailVolumeSliderController$$ExternalSyntheticLambda0 = new OplusQsDetailVolumeSliderController$$ExternalSyntheticLambda0();
            oplusQsDetailVolumeSliderController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            oplusQsDetailToggleSliderLayout.setTouchDelegateEnd(oplusQsDetailVolumeSliderController$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController, com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public void onProgressChanged(COUIVerticalSeekBar cOUIVerticalSeekBar, int i, boolean z) {
        OplusQsDetailToggleSliderLayout oplusQsDetailToggleSliderLayout = this.layout;
        boolean z2 = oplusQsDetailToggleSliderLayout != null ? oplusQsDetailToggleSliderLayout.isTouchDelegate : false;
        if ((this.showTrackingPercent && z) || z2) {
            int progress = cOUIVerticalSeekBar.getProgress();
            this.trackingPercentCallback.invoke(Integer.valueOf(progress != 0 ? RangesKt___RangesKt.coerceIn((progress * 100) / cOUIVerticalSeekBar.getMax(), 1, 100) : 0));
        }
        super.onProgressChanged(cOUIVerticalSeekBar, i, z);
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController, com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar) {
        Runnable runnable = this.stopTrackingRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        this.stopTrackingRunnable = null;
        this.showTrackingPercent = true;
        super.onStartTrackingTouch(cOUIVerticalSeekBar);
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController, com.coui.appcompat.seekbar.COUIVerticalSeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar) {
        this.showTrackingPercent = false;
        this.stopTrackingCallback.invoke();
        super.onStopTrackingTouch(cOUIVerticalSeekBar);
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController
    public void setIconTranslationY(float f) {
        super.setIconTranslationY(f);
        OplusQsDetailHookVolumeIconView oplusQsDetailHookVolumeIconView = this.hookVolumeIconView;
        if (oplusQsDetailHookVolumeIconView != null) {
            oplusQsDetailHookVolumeIconView.setTranslationY(f);
        }
    }

    public final void setTouchFeedbackEnable(boolean z) {
        this.touchFeedbackEnable = z;
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController
    public final void showAdjustPercentFromKey(int i, int i2) {
        Runnable runnable = this.stopTrackingRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        this.stopTrackingRunnable = null;
        this.trackingPercentCallback.invoke(Integer.valueOf(i == 0 ? 0 : RangesKt___RangesKt.coerceIn((i * 100) / i2, 1, 100)));
        OplusQsDetailVolumeSliderController$showAdjustPercentFromKey$runnable$1 oplusQsDetailVolumeSliderController$showAdjustPercentFromKey$runnable$1 = new OplusQsDetailVolumeSliderController$showAdjustPercentFromKey$runnable$1();
        oplusQsDetailVolumeSliderController$showAdjustPercentFromKey$runnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mainHandler.postDelayed(oplusQsDetailVolumeSliderController$showAdjustPercentFromKey$runnable$1, 1000L);
        this.stopTrackingRunnable = oplusQsDetailVolumeSliderController$showAdjustPercentFromKey$runnable$1;
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController
    public final void updateDisableShowVolumeDialog() {
    }

    @Override // com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController
    public void updateIconState(QSVolume.VolumeState volumeState, boolean z) {
        super.updateIconState(volumeState, z);
        OplusQsDetailHookVolumeIconView oplusQsDetailHookVolumeIconView = this.hookVolumeIconView;
        if (oplusQsDetailHookVolumeIconView != null) {
            oplusQsDetailHookVolumeIconView.updateIconState(volumeState, z);
        }
    }
}
