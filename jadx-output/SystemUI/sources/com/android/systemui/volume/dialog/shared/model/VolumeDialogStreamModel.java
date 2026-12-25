package com.android.systemui.volume.dialog.shared.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.VolumeDialogController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogStreamModel {
    public final boolean isActive;
    public final boolean isDynamic;
    public final int level;
    public final int levelMax;
    public final int levelMin;
    public final boolean muteSupported;
    public final boolean muted;
    public final int name;
    private final String remoteLabel;
    public final boolean routedToBluetooth;
    public final int stream;

    public VolumeDialogStreamModel(int i, boolean z, boolean z2, int i2, int i3, int i4, boolean z3, boolean z4, int i5, String str, boolean z5) {
        this.stream = i;
        this.isDynamic = z;
        this.isActive = z2;
        this.level = i2;
        this.levelMin = i3;
        this.levelMax = i4;
        this.muted = z3;
        this.muteSupported = z4;
        this.name = i5;
        this.remoteLabel = str;
        this.routedToBluetooth = z5;
    }

    public final String component10() {
        return this.remoteLabel;
    }

    public final VolumeDialogStreamModel copy(int i, boolean z, boolean z2, int i2, int i3, int i4, boolean z3, boolean z4, int i5, String str, boolean z5) {
        return new VolumeDialogStreamModel(i, z, z2, i2, i3, i4, z3, z4, i5, str, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeDialogStreamModel)) {
            return false;
        }
        VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) obj;
        return this.stream == volumeDialogStreamModel.stream && this.isDynamic == volumeDialogStreamModel.isDynamic && this.isActive == volumeDialogStreamModel.isActive && this.level == volumeDialogStreamModel.level && this.levelMin == volumeDialogStreamModel.levelMin && this.levelMax == volumeDialogStreamModel.levelMax && this.muted == volumeDialogStreamModel.muted && this.muteSupported == volumeDialogStreamModel.muteSupported && this.name == volumeDialogStreamModel.name && Intrinsics.areEqual(this.remoteLabel, volumeDialogStreamModel.remoteLabel) && this.routedToBluetooth == volumeDialogStreamModel.routedToBluetooth;
    }

    public final int getLevel() {
        return this.level;
    }

    public final int getLevelMax() {
        return this.levelMax;
    }

    public final int getLevelMin() {
        return this.levelMin;
    }

    public final boolean getMuteSupported() {
        return this.muteSupported;
    }

    public final boolean getMuted() {
        return this.muted;
    }

    public final int getName() {
        return this.name;
    }

    public final String getRemoteLabel() {
        return this.remoteLabel;
    }

    public final boolean getRoutedToBluetooth() {
        return this.routedToBluetooth;
    }

    public final int getStream() {
        return this.stream;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.name, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.levelMax, MonoSpline$$ExternalSyntheticOutline0.m(this.levelMin, MonoSpline$$ExternalSyntheticOutline0.m(this.level, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.stream) * 31, 31, this.isDynamic), 31, this.isActive), 31), 31), 31), 31, this.muted), 31, this.muteSupported), 31);
        String str = this.remoteLabel;
        return Boolean.hashCode(this.routedToBluetooth) + ((iM + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        String str = this.remoteLabel;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("VolumeDialogStreamModel(stream=", this.stream, ", isDynamic=", ", isActive=", this.isDynamic);
        PromptIconState$$ExternalSyntheticOutline0.m(this.level, ", level=", ", levelMin=", sbM, this.isActive);
        RectList$$ExternalSyntheticOutline0.m(this.levelMin, this.levelMax, ", levelMax=", ", muted=", sbM);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", muteSupported=", ", name=", sbM, this.muted, this.muteSupported);
        BluetoothUtils$$ExternalSyntheticOutline0.m(this.name, ", remoteLabel=", str, ", routedToBluetooth=", sbM);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, this.routedToBluetooth);
    }

    public VolumeDialogStreamModel(int i, boolean z, VolumeDialogController.StreamState streamState) {
        this(i, streamState.dynamic, z, streamState.level, streamState.levelMin, streamState.levelMax, streamState.muted, streamState.muteSupported, streamState.name, streamState.remoteLabel, streamState.routedToBluetooth);
    }
}
