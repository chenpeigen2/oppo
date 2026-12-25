package com.android.systemui.statusbar.pipeline.mobile.ui.model;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface MobileContentDescription {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Cellular implements MobileContentDescription {
        public final int levelDescriptionRes;
        private final String networkName;

        public Cellular(String str, int i) {
            this.networkName = str;
            this.levelDescriptionRes = i;
        }

        public final String component1() {
            return this.networkName;
        }

        public final Cellular copy(String str, int i) {
            return new Cellular(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Cellular)) {
                return false;
            }
            Cellular cellular = (Cellular) obj;
            return Intrinsics.areEqual(this.networkName, cellular.networkName) && this.levelDescriptionRes == cellular.levelDescriptionRes;
        }

        public final int getLevelDescriptionRes() {
            return this.levelDescriptionRes;
        }

        public final String getNetworkName() {
            return this.networkName;
        }

        public final int hashCode() {
            return Integer.hashCode(this.levelDescriptionRes) + (this.networkName.hashCode() * 31);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription
        public String loadContentDescription(Context context) {
            return context.getString(R.string.accessibility_phone_string_format, this.networkName, context.getString(this.levelDescriptionRes));
        }

        public String toString() {
            return ConstraintSet$$ExternalSyntheticOutline0.m(this.levelDescriptionRes, "Cellular(networkName=", this.networkName, ", levelDescriptionRes=", ")");
        }
    }

    String loadContentDescription(Context context);
}
