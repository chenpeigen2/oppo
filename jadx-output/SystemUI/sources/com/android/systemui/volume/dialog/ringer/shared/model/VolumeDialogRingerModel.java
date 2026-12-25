package com.android.systemui.volume.dialog.ringer.shared.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.shared.model.RingerMode;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogRingerModel {
    private final List<RingerMode> availableModes;
    public final int currentRingerMode;
    public final boolean isMuted;
    public final boolean isSingleVolume;
    public final int level;
    public final int levelMax;

    public VolumeDialogRingerModel(List list, int i, boolean z, int i2, int i3, boolean z2) {
        this.availableModes = list;
        this.currentRingerMode = i;
        this.isMuted = z;
        this.level = i2;
        this.levelMax = i3;
        this.isSingleVolume = z2;
    }

    public final List<RingerMode> component1() {
        return this.availableModes;
    }

    /* renamed from: copy-4YPhLCQ, reason: not valid java name */
    public final VolumeDialogRingerModel m6905copy4YPhLCQ(List<RingerMode> list, int i, boolean z, int i2, int i3, boolean z2) {
        return new VolumeDialogRingerModel(list, i, z, i2, i3, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeDialogRingerModel)) {
            return false;
        }
        VolumeDialogRingerModel volumeDialogRingerModel = (VolumeDialogRingerModel) obj;
        if (!Intrinsics.areEqual(this.availableModes, volumeDialogRingerModel.availableModes)) {
            return false;
        }
        int i = volumeDialogRingerModel.currentRingerMode;
        int i2 = RingerMode.$r8$clinit;
        return this.currentRingerMode == i && this.isMuted == volumeDialogRingerModel.isMuted && this.level == volumeDialogRingerModel.level && this.levelMax == volumeDialogRingerModel.levelMax && this.isSingleVolume == volumeDialogRingerModel.isSingleVolume;
    }

    public final List<RingerMode> getAvailableModes() {
        return this.availableModes;
    }

    /* renamed from: getCurrentRingerMode-EBv56Hg, reason: not valid java name */
    public final int m6906getCurrentRingerModeEBv56Hg() {
        return this.currentRingerMode;
    }

    public final int getLevel() {
        return this.level;
    }

    public final int getLevelMax() {
        return this.levelMax;
    }

    public final int hashCode() {
        int iHashCode = this.availableModes.hashCode() * 31;
        int i = RingerMode.$r8$clinit;
        return Boolean.hashCode(this.isSingleVolume) + MonoSpline$$ExternalSyntheticOutline0.m(this.levelMax, MonoSpline$$ExternalSyntheticOutline0.m(this.level, ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.currentRingerMode, iHashCode, 31), 31, this.isMuted), 31), 31);
    }

    public String toString() {
        List<RingerMode> list = this.availableModes;
        String strM5401toStringimpl = RingerMode.m5401toStringimpl(this.currentRingerMode);
        StringBuilder sb = new StringBuilder("VolumeDialogRingerModel(availableModes=");
        sb.append(list);
        sb.append(", currentRingerMode=");
        sb.append(strM5401toStringimpl);
        sb.append(", isMuted=");
        PromptIconState$$ExternalSyntheticOutline0.m(this.level, ", level=", ", levelMax=", sb, this.isMuted);
        sb.append(this.levelMax);
        sb.append(", isSingleVolume=");
        sb.append(this.isSingleVolume);
        sb.append(")");
        return sb.toString();
    }
}
