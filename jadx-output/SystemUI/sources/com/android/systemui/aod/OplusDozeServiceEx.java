package com.android.systemui.aod;

import android.content.res.Configuration;
import android.view.KeyEvent;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.doze.DozeService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusDozeServiceEx {
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return false;
    }

    public float getDozeScreenBrightness() {
        return 0.0f;
    }

    public int getDozeScreenState() {
        return 0;
    }

    public boolean isDozing() {
        return false;
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onCreate(DozeService dozeService, FalsingCollector falsingCollector) {
    }

    public void onDestroy() {
    }

    public void onDreamingStarted(boolean z) {
    }

    public void onDreamingStopped() {
    }

    public void onSmallFoldAodChange() {
    }

    public void onZenAodChange() {
    }

    public int setBrightnessBeforeDozing() {
        return 0;
    }

    public void setBrightnessForFallbackStrategy(float f) {
    }

    public void setDozeScreenBrightness(float f) {
    }

    public void setDozeScreenState(int i) {
    }

    public void startShow(boolean z) {
    }

    public void updateAodIsShow(boolean z) {
    }
}
