package com.oplus.systemui.biometrics.ui.binder;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBiometricFallbackListRowModel {
    private final RowAction action;
    public final boolean enabled;
    public final int iconResId;
    private final String subtitle;
    private final String title;

    public OplusBiometricFallbackListRowModel(String str, String str2, int i, boolean z, RowAction rowAction) {
        this.title = str;
        this.subtitle = str2;
        this.iconResId = i;
        this.enabled = z;
        this.action = rowAction;
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.subtitle;
    }

    public final RowAction component5() {
        return this.action;
    }

    public final OplusBiometricFallbackListRowModel copy(String str, String str2, int i, boolean z, RowAction rowAction) {
        return new OplusBiometricFallbackListRowModel(str, str2, i, z, rowAction);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusBiometricFallbackListRowModel)) {
            return false;
        }
        OplusBiometricFallbackListRowModel oplusBiometricFallbackListRowModel = (OplusBiometricFallbackListRowModel) obj;
        return Intrinsics.areEqual(this.title, oplusBiometricFallbackListRowModel.title) && Intrinsics.areEqual(this.subtitle, oplusBiometricFallbackListRowModel.subtitle) && this.iconResId == oplusBiometricFallbackListRowModel.iconResId && this.enabled == oplusBiometricFallbackListRowModel.enabled && Intrinsics.areEqual(this.action, oplusBiometricFallbackListRowModel.action);
    }

    public final RowAction getAction() {
        return this.action;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subtitle;
        return this.action.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.iconResId, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.enabled);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        RowAction rowAction = this.action;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("OplusBiometricFallbackListRowModel(title=", str, ", subtitle=", str2, ", iconResId=");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(this.iconResId, ", enabled=", ", action=", sbM, this.enabled);
        sbM.append(rowAction);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ OplusBiometricFallbackListRowModel(String str, int i, RowAction rowAction) {
        this(str, null, i, true, rowAction);
    }
}
