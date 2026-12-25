package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.shared.model.RingerMode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RingerButtonViewModel {
    public final int contentDescriptionResId;
    public final int hintLabelResId;
    public final int imageResId;
    public final int ringerMode;

    public RingerButtonViewModel(int i, int i2, int i3, int i4) {
        this.imageResId = i;
        this.contentDescriptionResId = i2;
        this.hintLabelResId = i3;
        this.ringerMode = i4;
    }

    /* renamed from: copy-5Ll-zIg, reason: not valid java name */
    public final RingerButtonViewModel m6907copy5LlzIg(int i, int i2, int i3, int i4) {
        return new RingerButtonViewModel(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RingerButtonViewModel)) {
            return false;
        }
        RingerButtonViewModel ringerButtonViewModel = (RingerButtonViewModel) obj;
        if (this.imageResId != ringerButtonViewModel.imageResId || this.contentDescriptionResId != ringerButtonViewModel.contentDescriptionResId || this.hintLabelResId != ringerButtonViewModel.hintLabelResId) {
            return false;
        }
        int i = ringerButtonViewModel.ringerMode;
        int i2 = RingerMode.$r8$clinit;
        return this.ringerMode == i;
    }

    public final int getContentDescriptionResId() {
        return this.contentDescriptionResId;
    }

    public final int getHintLabelResId() {
        return this.hintLabelResId;
    }

    public final int getImageResId() {
        return this.imageResId;
    }

    /* renamed from: getRingerMode-EBv56Hg, reason: not valid java name */
    public final int m6908getRingerModeEBv56Hg() {
        return this.ringerMode;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.hintLabelResId, MonoSpline$$ExternalSyntheticOutline0.m(this.contentDescriptionResId, Integer.hashCode(this.imageResId) * 31, 31), 31);
        int i = RingerMode.$r8$clinit;
        return Integer.hashCode(this.ringerMode) + iM;
    }

    public String toString() {
        String strM5401toStringimpl = RingerMode.m5401toStringimpl(this.ringerMode);
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("RingerButtonViewModel(imageResId=", this.imageResId, this.contentDescriptionResId, ", contentDescriptionResId=", ", hintLabelResId=");
        sbM.append(this.hintLabelResId);
        sbM.append(", ringerMode=");
        sbM.append(strM5401toStringimpl);
        sbM.append(")");
        return sbM.toString();
    }
}
