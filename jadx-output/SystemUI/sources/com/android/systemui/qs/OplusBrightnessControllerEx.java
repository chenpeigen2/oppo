package com.android.systemui.qs;

import android.content.Context;
import android.hardware.display.DisplayManager;
import com.android.systemui.qs.brightness.IBrightnessSliderController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusBrightnessControllerEx {
    public boolean automatic;
    public int brightness;
    public int brightnessMin;
    public boolean isMultiBits;
    public boolean needUpdateWhenFirstListen;
    public int brightnessMax = 1;
    public int brightnessSecMax = 1;

    public OplusBrightnessControllerEx(Context context) {
    }

    public boolean getAutomatic() {
        return this.automatic;
    }

    public int getBrightness() {
        return this.brightness;
    }

    public int getBrightnessMax() {
        return this.brightnessMax;
    }

    public int getBrightnessMin() {
        return this.brightnessMin;
    }

    public int getBrightnessSecMax() {
        return this.brightnessSecMax;
    }

    public int getMaxBrightness() {
        return getBrightnessMax();
    }

    public boolean getNeedUpdateWhenFirstListen() {
        return this.needUpdateWhenFirstListen;
    }

    public void init(DisplayManager displayManager) {
    }

    public void initControl(IBrightnessSliderController iBrightnessSliderController) {
    }

    public boolean isHighBrightness(int i) {
        return false;
    }

    public boolean isLongLanguage() {
        return false;
    }

    public boolean isMultiBits() {
        return this.isMultiBits;
    }

    public void registerIncreaseBrightnessObserver() {
    }

    public void setAutomatic(boolean z) {
        this.automatic = z;
    }

    public void setBrightness(int i) {
        this.brightness = i;
    }

    public void setBrightnessMax(int i) {
        this.brightnessMax = i;
    }

    public void setBrightnessMin(int i) {
        this.brightnessMin = i;
    }

    public void setBrightnessSecMax(int i) {
        this.brightnessSecMax = i;
    }

    public void setMultiBits(boolean z) {
        this.isMultiBits = z;
    }

    public void setNeedUpdateWhenFirstListen(boolean z) {
        this.needUpdateWhenFirstListen = z;
    }

    public void setTemporaryBrightness(int i, int i2, boolean z) {
    }

    public void unregisterIncreaseBrightnessObserver() {
    }

    public void updateMinMaxBrightness() {
    }
}
