package com.android.systemui.lowlightclock;

import android.service.dreams.DreamService;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamServiceDelegateImpl implements DreamServiceDelegate {
    private final DreamService dreamService;
    private final LayoutInflater layoutInflater;

    public DreamServiceDelegateImpl(DreamService dreamService, LayoutInflater layoutInflater) {
        this.dreamService = dreamService;
        this.layoutInflater = layoutInflater;
    }

    @Override // com.android.systemui.lowlightclock.DreamServiceDelegate
    public <T extends View> T findViewById(int i) {
        return (T) this.dreamService.findViewById(i);
    }

    public final void finish() {
        this.dreamService.finish();
    }

    @Override // com.android.systemui.lowlightclock.DreamServiceDelegate
    public void setContentView(int i) {
        this.dreamService.setContentView(this.layoutInflater.inflate(i, (ViewGroup) null));
    }

    @Override // com.android.systemui.lowlightclock.DreamServiceDelegate
    public void setFullscreen(boolean z) {
        this.dreamService.setFullscreen(z);
    }

    @Override // com.android.systemui.lowlightclock.DreamServiceDelegate
    public void setInteractive(boolean z) {
        this.dreamService.setInteractive(z);
    }

    @Override // com.android.systemui.lowlightclock.DreamServiceDelegate
    public void setScreenBrightness(float f) {
        this.dreamService.setScreenBrightness(f);
    }
}
