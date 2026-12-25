package com.android.systemui.qs.deprecated.brightness;

import android.database.ContentObserver;
import android.os.HandlerExecutor;
import com.android.systemui.qs.deprecated.brightness.BrightnessController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class BrightnessController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BrightnessController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                BrightnessController.BrightnessObserver brightnessObserver = (BrightnessController.BrightnessObserver) obj;
                BrightnessController.this.mSecureSettings.unregisterContentObserverAsync(brightnessObserver);
                brightnessObserver.mObserving = false;
                if (!BrightnessController.this.getOplusBrightnessControllerEx().isMultiBits()) {
                    BrightnessController brightnessController = BrightnessController.this;
                    brightnessController.mDisplayTracker.removeCallback(brightnessController.mBrightnessListener);
                    break;
                }
                break;
            case 1:
                BrightnessController.BrightnessObserver brightnessObserver2 = (BrightnessController.BrightnessObserver) obj;
                if (!brightnessObserver2.mObserving) {
                    brightnessObserver2.mObserving = true;
                    BrightnessController.this.mSecureSettings.registerContentObserverForUserAsync(BrightnessController.BRIGHTNESS_MODE_URI, false, (ContentObserver) brightnessObserver2, -1);
                }
                boolean zIsMultiBits = BrightnessController.this.getOplusBrightnessControllerEx().isMultiBits();
                BrightnessController brightnessController2 = BrightnessController.this;
                if (!zIsMultiBits) {
                    brightnessController2.mDisplayTracker.addBrightnessChangeCallback(brightnessController2.mBrightnessListener, new HandlerExecutor(BrightnessController.this.mMainHandler));
                    break;
                } else {
                    brightnessController2.mSecureSettings.registerContentObserverForUserSync(BrightnessController.BRIGHTNESS_URI, false, (ContentObserver) brightnessObserver2, -1);
                    BrightnessController brightnessController3 = BrightnessController.this;
                    if (brightnessController3.mIsScreenBrightnessAnimationSupport) {
                        brightnessController3.mSecureSettings.registerContentObserverForUserSync(BrightnessController.SCREEN_BRIGHTNESS_DURATION_URI, false, (ContentObserver) brightnessObserver2, -1);
                    }
                    BrightnessController.this.mSecureSettings.registerContentObserverForUserSync(BrightnessController.SCREEN_BRIGHTNESS_RANGE_URI, false, (ContentObserver) brightnessObserver2, -1);
                    BrightnessController.m6410$$Nest$mupdateBrightnessRangeIfNeed(BrightnessController.this);
                    break;
                }
            default:
                BrightnessController brightnessController4 = ((BrightnessController.AnonymousClass2) obj).this$0;
                brightnessController4.mControl.setAutoBrightness(brightnessController4.mAutomatic);
                break;
        }
    }
}
