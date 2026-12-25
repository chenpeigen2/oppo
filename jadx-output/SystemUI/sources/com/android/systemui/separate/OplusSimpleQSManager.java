package com.android.systemui.separate;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusSimpleQSManager {
    public boolean getFirstElementShowingStatus() {
        return false;
    }

    public ViewGroup getHeader() {
        return null;
    }

    public ViewGroup getQSContainer() {
        return null;
    }

    public float getQSOffsetHeight() {
        return 0.0f;
    }

    public ViewGroup getStatusBarContainer() {
        return null;
    }

    public float getTopMargin() {
        return 0.0f;
    }

    public abstract void onAZoneHeightChanged(int i);

    public abstract void onDestroy();

    public void onViewCreated(View view) {
    }

    public void setListening(boolean z) {
    }

    public void setQsVisible(boolean z) {
    }

    public abstract void updateFakeLocation();

    public void updateTopMargin(String str) {
    }
}
