package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface TextModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BundleTextModel implements TextModel {
        private final IntRange emojiRange;
        private final IntRange nameRange;
        private final String text;

        public BundleTextModel(String str, IntRange intRange, IntRange intRange2) {
            this.text = str;
            this.nameRange = intRange;
            this.emojiRange = intRange2;
        }

        public final String component1() {
            return this.text;
        }

        public final IntRange component2() {
            return this.nameRange;
        }

        public final IntRange component3() {
            return this.emojiRange;
        }

        public final BundleTextModel copy(String str, IntRange intRange, IntRange intRange2) {
            return new BundleTextModel(str, intRange, intRange2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BundleTextModel)) {
                return false;
            }
            BundleTextModel bundleTextModel = (BundleTextModel) obj;
            return Intrinsics.areEqual(this.text, bundleTextModel.text) && Intrinsics.areEqual(this.nameRange, bundleTextModel.nameRange) && Intrinsics.areEqual(this.emojiRange, bundleTextModel.emojiRange);
        }

        public final IntRange getEmojiRange() {
            return this.emojiRange;
        }

        public final IntRange getNameRange() {
            return this.nameRange;
        }

        @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextModel
        public String getText() {
            return this.text;
        }

        public final int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            IntRange intRange = this.nameRange;
            int iHashCode2 = (iHashCode + (intRange == null ? 0 : intRange.hashCode())) * 31;
            IntRange intRange2 = this.emojiRange;
            return iHashCode2 + (intRange2 != null ? intRange2.hashCode() : 0);
        }

        public String toString() {
            return "BundleTextModel(text=" + this.text + ", nameRange=" + this.nameRange + ", emojiRange=" + this.emojiRange + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SingleFieldTextModel implements TextModel {
        private final Object firstItem;
        private final String firstItemIconId;
        public final boolean isAmbiguous;
        private final Function0 onClick;
        private final String text;
        private final IntRange valueFieldRange;

        public SingleFieldTextModel(String str, boolean z, IntRange intRange, Object obj, String str2, Function0 function0) {
            this.text = str;
            this.isAmbiguous = z;
            this.valueFieldRange = intRange;
            this.firstItem = obj;
            this.firstItemIconId = str2;
            this.onClick = function0;
        }

        public final String component1() {
            return this.text;
        }

        public final IntRange component3() {
            return this.valueFieldRange;
        }

        public final Object component4() {
            return this.firstItem;
        }

        public final String component5() {
            return this.firstItemIconId;
        }

        public final Function0 component6() {
            return this.onClick;
        }

        public final SingleFieldTextModel copy(String str, boolean z, IntRange intRange, Object obj, String str2, Function0 function0) {
            return new SingleFieldTextModel(str, z, intRange, obj, str2, function0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SingleFieldTextModel)) {
                return false;
            }
            SingleFieldTextModel singleFieldTextModel = (SingleFieldTextModel) obj;
            return Intrinsics.areEqual(this.text, singleFieldTextModel.text) && this.isAmbiguous == singleFieldTextModel.isAmbiguous && Intrinsics.areEqual(this.valueFieldRange, singleFieldTextModel.valueFieldRange) && Intrinsics.areEqual(this.firstItem, singleFieldTextModel.firstItem) && Intrinsics.areEqual(this.firstItemIconId, singleFieldTextModel.firstItemIconId) && Intrinsics.areEqual(this.onClick, singleFieldTextModel.onClick);
        }

        public final Object getFirstItem() {
            return this.firstItem;
        }

        public final String getFirstItemIconId() {
            return this.firstItemIconId;
        }

        public final Function0 getOnClick() {
            return this.onClick;
        }

        @Override // com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextModel
        public String getText() {
            return this.text;
        }

        public final IntRange getValueFieldRange() {
            return this.valueFieldRange;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.text.hashCode() * 31, 31, this.isAmbiguous);
            IntRange intRange = this.valueFieldRange;
            int iHashCode = (iM + (intRange == null ? 0 : intRange.hashCode())) * 31;
            Object obj = this.firstItem;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            String str = this.firstItemIconId;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Function0 function0 = this.onClick;
            return iHashCode3 + (function0 != null ? function0.hashCode() : 0);
        }

        public String toString() {
            String str = this.text;
            IntRange intRange = this.valueFieldRange;
            Object obj = this.firstItem;
            String str2 = this.firstItemIconId;
            Function0 function0 = this.onClick;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("SingleFieldTextModel(text=", str, ", isAmbiguous=", this.isAmbiguous, ", valueFieldRange=");
            sbM.append(intRange);
            sbM.append(", firstItem=");
            sbM.append(obj);
            sbM.append(", firstItemIconId=");
            sbM.append(str2);
            sbM.append(", onClick=");
            sbM.append(function0);
            sbM.append(")");
            return sbM.toString();
        }
    }

    String getText();
}
