package com.oplus.systemui.qs.slider;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.qs.brightness.IBrightnessSliderController;
import com.android.systemui.qs.brightness.ToggleSlider;
import com.android.systemui.qs.deprecated.brightness.BrightnessController;
import com.oplus.systemui.qs.base.seek.ClipBrightnessView;
import com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoManager;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.observer.VisualComfortSwitchObserver;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsStatisticUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsBrightnessSliderController$toggleClickListener$1 implements View.OnClickListener {
    public /* synthetic */ OplusQsBrightnessSliderController this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        OplusQsBrightnessSliderController oplusQsBrightnessSliderController = this.this$0;
        String str = oplusQsBrightnessSliderController.tag;
        boolean z = false;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, LogUtil.SEPARATOR);
            sbM16m.append("toggleClickListener onClick mMirror=" + (oplusQsBrightnessSliderController.mMirror != null) + " mListener=" + (oplusQsBrightnessSliderController.mListener != null));
            Log.d("SystemUi--QuickSettings", sbM16m.toString());
        }
        if (((Boolean) this.this$0.isAutoModeDisabled.get()).booleanValue()) {
            return;
        }
        OplusQsBrightnessSliderController oplusQsBrightnessSliderController2 = this.this$0;
        if (oplusQsBrightnessSliderController2.mCheckChangeFromInner) {
            return;
        }
        oplusQsBrightnessSliderController2.stopPhysicsMove();
        ClipBrightnessView brightnessIcon = this.this$0.getBrightnessIcon();
        if (brightnessIcon != null && brightnessIcon.getAutoMode()) {
            z = true;
        }
        String string = null;
        if (this.this$0.mListener != null) {
            ToggleSlider toggleSlider = this.this$0.mMirror;
            IBrightnessSliderController iBrightnessSliderController = toggleSlider instanceof IBrightnessSliderController ? (IBrightnessSliderController) toggleSlider : null;
            if (iBrightnessSliderController != null) {
                iBrightnessSliderController.setAutoBrightness(!z);
            }
            ToggleSlider.Listener listener = this.this$0.mListener;
            if (listener != null) {
                ((BrightnessController) listener).onAutoChanged(!z);
            }
        }
        ClipBrightnessView brightnessIcon2 = this.this$0.getBrightnessIcon();
        if (brightnessIcon2 != null) {
            OplusQsBrightnessSliderController oplusQsBrightnessSliderController3 = this.this$0;
            brightnessIcon2.setContentDescription(!z ? oplusQsBrightnessSliderController3.getContext().getResources().getString(R.string.state_button_brightness_content_description_open) : oplusQsBrightnessSliderController3.getContext().getResources().getString(R.string.state_button_brightness_content_description_close));
        }
        String str2 = z ? "open" : KeyBaseController.VALUE_START_RESULT_CLOSE;
        boolean zBooleanValue = ((Boolean) this.this$0.separateStateManager.getEnableSeparateNotificationAndQS().getValue()).booleanValue();
        QsStatisticUtil.collectBrightnessAutoTypeEvent(this.this$0.getContext(), "brightness_auto_click", str2, zBooleanValue);
        OplusQsBrightnessSliderController oplusQsBrightnessSliderController4 = this.this$0;
        Context context = oplusQsBrightnessSliderController4.getContext();
        String string2 = this.this$0.getContext().getResources().getString(R.string.state_button_brightness);
        String string3 = z ? context.getResources().getString(R.string.oplus_separate_qs_tile_close_message, string2) : context.getResources().getString(R.string.oplus_separate_qs_tile_open_message, string2);
        string3.getClass();
        if (zBooleanValue) {
            QsColorUtil.INSTANCE.getClass();
            if (!QsColorUtil.isSuperPowerSaveState && z && VisualComfortSwitchObserver.Companion.getInstance().getVisualComfortSwitchOpen()) {
                string = context.getResources().getString(R.string.oplus_qs_visual_comfort_setting_will_sync_off);
            }
        }
        TemporarilyInfoManager.InfoShowStyle infoShowStyle = zBooleanValue ? new TemporarilyInfoManager.InfoShowStyle(QsColorUtil.isTextNeedUseLightColorWhenLight(context, QsColorUtil.getQsColorState()) ? -1 : context.getColor(R.color.status_bar_qs_tile_label_color), 11) : new TemporarilyInfoManager.InfoShowStyle(14.0f, 2, QsColorUtil.getFooterTextColor(context), 1500L, true);
        String str3 = oplusQsBrightnessSliderController4.tag;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sbM16m2 = Bundler$$ExternalSyntheticOutline0.m16m(str3, LogUtil.SEPARATOR);
            sbM16m2.append("show temporarily info text = ".concat(string3));
            Log.d("SystemUi--QuickSettings", sbM16m2.toString());
        }
        TemporarilyInfoManager.Companion.getInstance().show(string3, string, string2, infoShowStyle);
    }
}
