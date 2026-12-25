package com.android.systemui.statusbar.pipeline.audio.domain.interactor;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WiredAudioDevice {
    public final boolean hasMic;

    public WiredAudioDevice(boolean z) {
        this.hasMic = z;
    }

    public final WiredAudioDevice copy(boolean z) {
        return new WiredAudioDevice(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WiredAudioDevice) && this.hasMic == ((WiredAudioDevice) obj).hasMic;
    }

    public final boolean getHasMic() {
        return this.hasMic;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasMic);
    }

    public String toString() {
        return OplusLockIconView$$ExternalSyntheticOutline0.m("WiredAudioDevice(hasMic=", ")", this.hasMic);
    }
}
