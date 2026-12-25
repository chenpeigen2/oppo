package com.android.systemui.qs.deprecated.brightness;

import android.net.Uri;
import android.provider.Settings;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class BrightnessController$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ BrightnessController f$0;
    public /* synthetic */ Uri f$1;

    @Override // java.lang.Runnable
    public final void run() {
        BrightnessController brightnessController = this.f$0;
        Uri uri = this.f$1;
        brightnessController.mAutomatic = Settings.System.getIntForUser(brightnessController.mContext.getContentResolver(), QsSettingsValueProxy.KEY_BRIGHTNESS_MODE, 0, brightnessController.mUserTracker.getUserId()) != 0;
        if (BrightnessController.SCREEN_BRIGHTNESS_DURATION_URI.equals(uri) && brightnessController.mAutomatic) {
            brightnessController.mUpdateSliderAnimationRunnable.run();
        } else {
            if (brightnessController.mAutomatic && brightnessController.mIsScreenBrightnessAnimationSupport) {
                return;
            }
            brightnessController.mUpdateSliderRunnable.run();
        }
    }
}
