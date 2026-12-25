package com.android.systemui.volume.dialog.shared.model;

import android.content.ComponentName;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogStateModel {
    public static final Companion Companion = new Companion();
    public final int activeStream;
    public final boolean disallowAlarms;
    public final boolean disallowMedia;
    public final boolean disallowRinger;
    public final boolean disallowSystem;
    private final ComponentName effectsSuppressor;
    private final String effectsSuppressorName;
    public final boolean isHovering;
    private final VolumeDialogCsdWarningModel isShowingCsdWarning;
    private final VolumeDialogSafetyWarningModel isShowingSafetyWarning;
    public final int ringerModeExternal;
    public final int ringerModeInternal;
    public final boolean shouldShowA11ySlider;
    private final Map<Integer, VolumeDialogStreamModel> streamModels;
    public final int zenMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public VolumeDialogStateModel(boolean z, VolumeDialogSafetyWarningModel volumeDialogSafetyWarningModel, VolumeDialogCsdWarningModel volumeDialogCsdWarningModel, boolean z2, Map<Integer, VolumeDialogStreamModel> map, int i, int i2, int i3, ComponentName componentName, String str, int i4, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.shouldShowA11ySlider = z;
        this.isShowingSafetyWarning = volumeDialogSafetyWarningModel;
        this.isShowingCsdWarning = volumeDialogCsdWarningModel;
        this.isHovering = z2;
        this.streamModels = map;
        this.ringerModeInternal = i;
        this.ringerModeExternal = i2;
        this.zenMode = i3;
        this.effectsSuppressor = componentName;
        this.effectsSuppressorName = str;
        this.activeStream = i4;
        this.disallowAlarms = z3;
        this.disallowMedia = z4;
        this.disallowSystem = z5;
        this.disallowRinger = z6;
    }

    public final String component10() {
        return this.effectsSuppressorName;
    }

    public final VolumeDialogSafetyWarningModel component2() {
        return this.isShowingSafetyWarning;
    }

    public final VolumeDialogCsdWarningModel component3() {
        return this.isShowingCsdWarning;
    }

    public final Map<Integer, VolumeDialogStreamModel> component5() {
        return this.streamModels;
    }

    public final ComponentName component9() {
        return this.effectsSuppressor;
    }

    public final VolumeDialogStateModel copy(boolean z, VolumeDialogSafetyWarningModel volumeDialogSafetyWarningModel, VolumeDialogCsdWarningModel volumeDialogCsdWarningModel, boolean z2, Map<Integer, VolumeDialogStreamModel> map, int i, int i2, int i3, ComponentName componentName, String str, int i4, boolean z3, boolean z4, boolean z5, boolean z6) {
        return new VolumeDialogStateModel(z, volumeDialogSafetyWarningModel, volumeDialogCsdWarningModel, z2, map, i, i2, i3, componentName, str, i4, z3, z4, z5, z6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeDialogStateModel)) {
            return false;
        }
        VolumeDialogStateModel volumeDialogStateModel = (VolumeDialogStateModel) obj;
        return this.shouldShowA11ySlider == volumeDialogStateModel.shouldShowA11ySlider && Intrinsics.areEqual(this.isShowingSafetyWarning, volumeDialogStateModel.isShowingSafetyWarning) && Intrinsics.areEqual(this.isShowingCsdWarning, volumeDialogStateModel.isShowingCsdWarning) && this.isHovering == volumeDialogStateModel.isHovering && Intrinsics.areEqual(this.streamModels, volumeDialogStateModel.streamModels) && this.ringerModeInternal == volumeDialogStateModel.ringerModeInternal && this.ringerModeExternal == volumeDialogStateModel.ringerModeExternal && this.zenMode == volumeDialogStateModel.zenMode && Intrinsics.areEqual(this.effectsSuppressor, volumeDialogStateModel.effectsSuppressor) && Intrinsics.areEqual(this.effectsSuppressorName, volumeDialogStateModel.effectsSuppressorName) && this.activeStream == volumeDialogStateModel.activeStream && this.disallowAlarms == volumeDialogStateModel.disallowAlarms && this.disallowMedia == volumeDialogStateModel.disallowMedia && this.disallowSystem == volumeDialogStateModel.disallowSystem && this.disallowRinger == volumeDialogStateModel.disallowRinger;
    }

    public final int getActiveStream() {
        return this.activeStream;
    }

    public final boolean getDisallowAlarms() {
        return this.disallowAlarms;
    }

    public final boolean getDisallowMedia() {
        return this.disallowMedia;
    }

    public final boolean getDisallowRinger() {
        return this.disallowRinger;
    }

    public final boolean getDisallowSystem() {
        return this.disallowSystem;
    }

    public final ComponentName getEffectsSuppressor() {
        return this.effectsSuppressor;
    }

    public final String getEffectsSuppressorName() {
        return this.effectsSuppressorName;
    }

    public final int getRingerModeExternal() {
        return this.ringerModeExternal;
    }

    public final int getRingerModeInternal() {
        return this.ringerModeInternal;
    }

    public final boolean getShouldShowA11ySlider() {
        return this.shouldShowA11ySlider;
    }

    public final Map<Integer, VolumeDialogStreamModel> getStreamModels() {
        return this.streamModels;
    }

    public final int getZenMode() {
        return this.zenMode;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.zenMode, MonoSpline$$ExternalSyntheticOutline0.m(this.ringerModeExternal, MonoSpline$$ExternalSyntheticOutline0.m(this.ringerModeInternal, (this.streamModels.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((this.isShowingCsdWarning.hashCode() + ((this.isShowingSafetyWarning.hashCode() + (Boolean.hashCode(this.shouldShowA11ySlider) * 31)) * 31)) * 31, 31, this.isHovering)) * 31, 31), 31), 31);
        ComponentName componentName = this.effectsSuppressor;
        int iHashCode = (iM + (componentName == null ? 0 : componentName.hashCode())) * 31;
        String str = this.effectsSuppressorName;
        return Boolean.hashCode(this.disallowRinger) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.activeStream, (iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31), 31, this.disallowAlarms), 31, this.disallowMedia), 31, this.disallowSystem);
    }

    public final VolumeDialogCsdWarningModel isShowingCsdWarning() {
        return this.isShowingCsdWarning;
    }

    public final VolumeDialogSafetyWarningModel isShowingSafetyWarning() {
        return this.isShowingSafetyWarning;
    }

    public String toString() {
        VolumeDialogSafetyWarningModel volumeDialogSafetyWarningModel = this.isShowingSafetyWarning;
        VolumeDialogCsdWarningModel volumeDialogCsdWarningModel = this.isShowingCsdWarning;
        Map<Integer, VolumeDialogStreamModel> map = this.streamModels;
        ComponentName componentName = this.effectsSuppressor;
        String str = this.effectsSuppressorName;
        StringBuilder sb = new StringBuilder("VolumeDialogStateModel(shouldShowA11ySlider=");
        sb.append(this.shouldShowA11ySlider);
        sb.append(", isShowingSafetyWarning=");
        sb.append(volumeDialogSafetyWarningModel);
        sb.append(", isShowingCsdWarning=");
        sb.append(volumeDialogCsdWarningModel);
        sb.append(", isHovering=");
        sb.append(this.isHovering);
        sb.append(", streamModels=");
        sb.append(map);
        sb.append(", ringerModeInternal=");
        sb.append(this.ringerModeInternal);
        sb.append(", ringerModeExternal=");
        RectList$$ExternalSyntheticOutline0.m(this.ringerModeExternal, this.zenMode, ", zenMode=", ", effectsSuppressor=", sb);
        sb.append(componentName);
        sb.append(", effectsSuppressorName=");
        sb.append(str);
        sb.append(", activeStream=");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(this.activeStream, ", disallowAlarms=", ", disallowMedia=", sb, this.disallowAlarms);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", disallowSystem=", ", disallowRinger=", sb, this.disallowMedia, this.disallowSystem);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.disallowRinger);
    }
}
