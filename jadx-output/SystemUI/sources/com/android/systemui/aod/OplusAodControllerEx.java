package com.android.systemui.aod;

import android.content.Context;
import android.view.View;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusAodControllerEx {
    public boolean isAodOn;
    public boolean isAodTypePanoramic;

    public Flow getKeyguardTransitionRepositoryTransition() {
        return null;
    }

    public View getNotificationShadeWindowView() {
        return null;
    }

    public boolean isAodOn() {
        return this.isAodOn;
    }

    public boolean isAodTypePanoramic() {
        return this.isAodTypePanoramic;
    }

    public boolean isScreenTurningOnOrTurnedOn() {
        return false;
    }

    public void logAodEvent(String str) {
    }

    public void notifyShutdown(Context context) {
    }

    public void setAodOn(boolean z) {
        this.isAodOn = z;
    }

    public void setAodTypePanoramic(boolean z) {
        this.isAodTypePanoramic = z;
    }
}
