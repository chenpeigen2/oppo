package com.android.settingslib.volume.shared.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.shared.model.AudioStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AudioStreamModel {
    public final int audioStream;
    public final boolean isAffectedByMute;
    public final boolean isAffectedByRingerMode;
    public final boolean isMuted;
    public final int maxVolume;
    public final int minVolume;
    public final int volume;

    public AudioStreamModel(int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        this.audioStream = i;
        this.volume = i2;
        this.minVolume = i3;
        this.maxVolume = i4;
        this.isAffectedByMute = z;
        this.isAffectedByRingerMode = z2;
        this.isMuted = z3;
    }

    /* renamed from: copy-gJrEJJU, reason: not valid java name */
    public final AudioStreamModel m5397copygJrEJJU(int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        return new AudioStreamModel(i, i2, i3, i4, z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioStreamModel)) {
            return false;
        }
        AudioStreamModel audioStreamModel = (AudioStreamModel) obj;
        int i = audioStreamModel.audioStream;
        AudioStream.Companion companion = AudioStream.Companion;
        return this.audioStream == i && this.volume == audioStreamModel.volume && this.minVolume == audioStreamModel.minVolume && this.maxVolume == audioStreamModel.maxVolume && this.isAffectedByMute == audioStreamModel.isAffectedByMute && this.isAffectedByRingerMode == audioStreamModel.isAffectedByRingerMode && this.isMuted == audioStreamModel.isMuted;
    }

    /* renamed from: getAudioStream-2ffMKO0, reason: not valid java name */
    public final int m5398getAudioStream2ffMKO0() {
        return this.audioStream;
    }

    public final int getMaxVolume() {
        return this.maxVolume;
    }

    public final int getMinVolume() {
        return this.minVolume;
    }

    public final int getVolume() {
        return this.volume;
    }

    public final int hashCode() {
        AudioStream.Companion companion = AudioStream.Companion;
        return Boolean.hashCode(this.isMuted) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.maxVolume, MonoSpline$$ExternalSyntheticOutline0.m(this.minVolume, MonoSpline$$ExternalSyntheticOutline0.m(this.volume, Integer.hashCode(this.audioStream) * 31, 31), 31), 31), 31, this.isAffectedByMute), 31, this.isAffectedByRingerMode);
    }

    public String toString() {
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.volume, "AudioStreamModel(audioStream=", AudioStream.m5396toStringimpl(this.audioStream), ", volume=", ", minVolume=");
        RectList$$ExternalSyntheticOutline0.m(this.minVolume, this.maxVolume, ", maxVolume=", ", isAffectedByMute=", sbM4621m);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isAffectedByRingerMode=", ", isMuted=", sbM4621m, this.isAffectedByMute, this.isAffectedByRingerMode);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM4621m, this.isMuted);
    }
}
