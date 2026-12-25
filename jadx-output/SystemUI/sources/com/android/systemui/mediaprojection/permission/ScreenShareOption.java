package com.android.systemui.mediaprojection.permission;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenShareOption {
    public final int displayId;
    private final String displayName;
    public final int mode;
    private final String spinnerDisabledText;
    public final int spinnerText;
    public final int startButtonText;
    public final int warningText;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ ScreenShareOption(int r9, int r10, int r11, int r12, int r13, int r14, java.lang.String r15, java.lang.String r16) {
        /*
            r8 = this;
            r0 = r14 & 16
            if (r0 == 0) goto L5
            r13 = 0
        L5:
            r5 = r13
            r13 = r14 & 32
            r0 = 0
            if (r13 == 0) goto Ld
            r6 = r0
            goto Le
        Ld:
            r6 = r15
        Le:
            r13 = r14 & 64
            if (r13 == 0) goto L19
            r7 = r0
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r0 = r8
            goto L20
        L19:
            r7 = r16
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
        L20:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.mediaprojection.permission.ScreenShareOption.<init>(int, int, int, int, int, int, java.lang.String, java.lang.String):void");
    }

    public final String component6() {
        return this.spinnerDisabledText;
    }

    public final String component7() {
        return this.displayName;
    }

    public final ScreenShareOption copy(int i, int i2, int i3, int i4, int i5, String str, String str2) {
        return new ScreenShareOption(i, i2, i3, i4, i5, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenShareOption)) {
            return false;
        }
        ScreenShareOption screenShareOption = (ScreenShareOption) obj;
        return this.mode == screenShareOption.mode && this.spinnerText == screenShareOption.spinnerText && this.warningText == screenShareOption.warningText && this.startButtonText == screenShareOption.startButtonText && this.displayId == screenShareOption.displayId && Intrinsics.areEqual(this.spinnerDisabledText, screenShareOption.spinnerDisabledText) && Intrinsics.areEqual(this.displayName, screenShareOption.displayName);
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final int getMode() {
        return this.mode;
    }

    public final String getSpinnerDisabledText() {
        return this.spinnerDisabledText;
    }

    public final int getSpinnerText() {
        return this.spinnerText;
    }

    public final int getStartButtonText() {
        return this.startButtonText;
    }

    public final int getWarningText() {
        return this.warningText;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, MonoSpline$$ExternalSyntheticOutline0.m(this.startButtonText, MonoSpline$$ExternalSyntheticOutline0.m(this.warningText, MonoSpline$$ExternalSyntheticOutline0.m(this.spinnerText, Integer.hashCode(this.mode) * 31, 31), 31), 31), 31);
        String str = this.spinnerDisabledText;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.displayName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.spinnerDisabledText;
        String str2 = this.displayName;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("ScreenShareOption(mode=", this.mode, this.spinnerText, ", spinnerText=", ", warningText=");
        RectList$$ExternalSyntheticOutline0.m(this.warningText, this.startButtonText, ", startButtonText=", ", displayId=", sbM);
        BluetoothUtils$$ExternalSyntheticOutline0.m(this.displayId, ", spinnerDisabledText=", str, ", displayName=", sbM);
        return DebugInfo$$ExternalSyntheticOutline0.m(sbM, str2, ")");
    }

    public ScreenShareOption(int i, int i2, int i3, int i4, int i5, String str, String str2) {
        this.mode = i;
        this.spinnerText = i2;
        this.warningText = i3;
        this.startButtonText = i4;
        this.displayId = i5;
        this.spinnerDisabledText = str;
        this.displayName = str2;
    }
}
