package com.android.systemui.inputmethod.data.model;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InputMethodModel {
    private final String imeId;
    private final List<Subtype> subtypes;
    public final int userId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Subtype {
        private final SubtypeIcon icon;
        public final boolean isAuxiliary;
        private final String shortLabel;
        public final int subtypeId;

        public Subtype(int i, boolean z, SubtypeIcon subtypeIcon, String str) {
            this.subtypeId = i;
            this.isAuxiliary = z;
            this.icon = subtypeIcon;
            this.shortLabel = str;
        }

        public final SubtypeIcon component3() {
            return this.icon;
        }

        public final String component4() {
            return this.shortLabel;
        }

        public final Subtype copy(int i, boolean z, SubtypeIcon subtypeIcon, String str) {
            return new Subtype(i, z, subtypeIcon, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Subtype)) {
                return false;
            }
            Subtype subtype = (Subtype) obj;
            return this.subtypeId == subtype.subtypeId && this.isAuxiliary == subtype.isAuxiliary && Intrinsics.areEqual(this.icon, subtype.icon) && Intrinsics.areEqual(this.shortLabel, subtype.shortLabel);
        }

        public final SubtypeIcon getIcon() {
            return this.icon;
        }

        public final String getShortLabel() {
            return this.shortLabel;
        }

        public final int getSubtypeId() {
            return this.subtypeId;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.subtypeId) * 31, 31, this.isAuxiliary);
            SubtypeIcon subtypeIcon = this.icon;
            int iHashCode = (iM + (subtypeIcon == null ? 0 : subtypeIcon.hashCode())) * 31;
            String str = this.shortLabel;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            SubtypeIcon subtypeIcon = this.icon;
            String str = this.shortLabel;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Subtype(subtypeId=", this.subtypeId, ", isAuxiliary=", ", icon=", this.isAuxiliary);
            sbM.append(subtypeIcon);
            sbM.append(", shortLabel=");
            sbM.append(str);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SubtypeIcon {
        private final String packageName;
        public final int resId;

        public SubtypeIcon(int i, String str) {
            this.resId = i;
            this.packageName = str;
        }

        public final String component2() {
            return this.packageName;
        }

        public final SubtypeIcon copy(int i, String str) {
            return new SubtypeIcon(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SubtypeIcon)) {
                return false;
            }
            SubtypeIcon subtypeIcon = (SubtypeIcon) obj;
            return this.resId == subtypeIcon.resId && Intrinsics.areEqual(this.packageName, subtypeIcon.packageName);
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int getResId() {
            return this.resId;
        }

        public final int hashCode() {
            return this.packageName.hashCode() + (Integer.hashCode(this.resId) * 31);
        }

        public String toString() {
            return MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(this.resId, "SubtypeIcon(resId=", ", packageName=", this.packageName, ")");
        }
    }

    public InputMethodModel(int i, String str, List<Subtype> list) {
        this.userId = i;
        this.imeId = str;
        this.subtypes = list;
    }

    public final String component2() {
        return this.imeId;
    }

    public final List<Subtype> component3() {
        return this.subtypes;
    }

    public final InputMethodModel copy(int i, String str, List<Subtype> list) {
        return new InputMethodModel(i, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InputMethodModel)) {
            return false;
        }
        InputMethodModel inputMethodModel = (InputMethodModel) obj;
        return this.userId == inputMethodModel.userId && Intrinsics.areEqual(this.imeId, inputMethodModel.imeId) && Intrinsics.areEqual(this.subtypes, inputMethodModel.subtypes);
    }

    public final String getImeId() {
        return this.imeId;
    }

    public final List<Subtype> getSubtypes() {
        return this.subtypes;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return this.subtypes.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.userId) * 31, 31, this.imeId);
    }

    public String toString() {
        String str = this.imeId;
        return CarZone$$ExternalSyntheticOutline0.m(KeyguardLogger$$ExternalSyntheticOutline0.m(this.userId, "InputMethodModel(userId=", ", imeId=", str, ", subtypes="), this.subtypes, ")");
    }
}
