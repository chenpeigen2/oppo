package com.android.systemui.accessibility.data.model;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CaptioningModel {
    public final boolean isSystemAudioCaptioningEnabled;
    public final boolean isSystemAudioCaptioningUiEnabled;

    public CaptioningModel(boolean z, boolean z2) {
        this.isSystemAudioCaptioningUiEnabled = z;
        this.isSystemAudioCaptioningEnabled = z2;
    }

    public final CaptioningModel copy(boolean z, boolean z2) {
        return new CaptioningModel(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CaptioningModel)) {
            return false;
        }
        CaptioningModel captioningModel = (CaptioningModel) obj;
        return this.isSystemAudioCaptioningUiEnabled == captioningModel.isSystemAudioCaptioningUiEnabled && this.isSystemAudioCaptioningEnabled == captioningModel.isSystemAudioCaptioningEnabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isSystemAudioCaptioningEnabled) + (Boolean.hashCode(this.isSystemAudioCaptioningUiEnabled) * 31);
    }

    public String toString() {
        return IconProvider$$ExternalSyntheticOutline0.m("CaptioningModel(isSystemAudioCaptioningUiEnabled=", ", isSystemAudioCaptioningEnabled=", ")", this.isSystemAudioCaptioningUiEnabled, this.isSystemAudioCaptioningEnabled);
    }
}
