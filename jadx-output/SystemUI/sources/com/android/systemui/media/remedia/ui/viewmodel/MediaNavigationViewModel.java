package com.android.systemui.media.remedia.ui.viewmodel;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface MediaNavigationViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Hidden implements MediaNavigationViewModel {
        private final MediaSecondaryActionViewModel left;
        private final MediaSecondaryActionViewModel right;

        public Hidden(MediaSecondaryActionViewModel mediaSecondaryActionViewModel, MediaSecondaryActionViewModel mediaSecondaryActionViewModel2) {
            this.left = mediaSecondaryActionViewModel;
            this.right = mediaSecondaryActionViewModel2;
        }

        public final MediaSecondaryActionViewModel component1() {
            return this.left;
        }

        public final MediaSecondaryActionViewModel component2() {
            return this.right;
        }

        public final Hidden copy(MediaSecondaryActionViewModel mediaSecondaryActionViewModel, MediaSecondaryActionViewModel mediaSecondaryActionViewModel2) {
            return new Hidden(mediaSecondaryActionViewModel, mediaSecondaryActionViewModel2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Hidden)) {
                return false;
            }
            Hidden hidden = (Hidden) obj;
            return Intrinsics.areEqual(this.left, hidden.left) && Intrinsics.areEqual(this.right, hidden.right);
        }

        @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel
        public MediaSecondaryActionViewModel getLeft() {
            return this.left;
        }

        @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel
        public MediaSecondaryActionViewModel getRight() {
            return this.right;
        }

        public final int hashCode() {
            return this.right.hashCode() + (this.left.hashCode() * 31);
        }

        public String toString() {
            return "Hidden(left=" + this.left + ", right=" + this.right + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Showing implements MediaNavigationViewModel {
        private final String contentDescription;
        private final String durationText;
        public final boolean isScrubbing;
        public final boolean isSquiggly;
        private final MediaSecondaryActionViewModel left;
        private final Function1 onScrubChange;
        private final Function2 onScrubFinished;
        public final float progress;
        private final String progressText;
        private final MediaSecondaryActionViewModel right;

        public Showing(float f, MediaSecondaryActionViewModel mediaSecondaryActionViewModel, MediaSecondaryActionViewModel mediaSecondaryActionViewModel2, boolean z, boolean z2, Function1 function1, Function2 function2, String str, String str2, String str3) {
            this.progress = f;
            this.left = mediaSecondaryActionViewModel;
            this.right = mediaSecondaryActionViewModel2;
            this.isSquiggly = z;
            this.isScrubbing = z2;
            this.onScrubChange = function1;
            this.onScrubFinished = function2;
            this.contentDescription = str;
            this.durationText = str2;
            this.progressText = str3;
        }

        public final String component10() {
            return this.progressText;
        }

        public final MediaSecondaryActionViewModel component2() {
            return this.left;
        }

        public final MediaSecondaryActionViewModel component3() {
            return this.right;
        }

        public final Function1 component6() {
            return this.onScrubChange;
        }

        public final Function2 component7() {
            return this.onScrubFinished;
        }

        public final String component8() {
            return this.contentDescription;
        }

        public final String component9() {
            return this.durationText;
        }

        public final Showing copy(float f, MediaSecondaryActionViewModel mediaSecondaryActionViewModel, MediaSecondaryActionViewModel mediaSecondaryActionViewModel2, boolean z, boolean z2, Function1 function1, Function2 function2, String str, String str2, String str3) {
            return new Showing(f, mediaSecondaryActionViewModel, mediaSecondaryActionViewModel2, z, z2, function1, function2, str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Showing)) {
                return false;
            }
            Showing showing = (Showing) obj;
            return Float.compare(this.progress, showing.progress) == 0 && Intrinsics.areEqual(this.left, showing.left) && Intrinsics.areEqual(this.right, showing.right) && this.isSquiggly == showing.isSquiggly && this.isScrubbing == showing.isScrubbing && Intrinsics.areEqual(this.onScrubChange, showing.onScrubChange) && Intrinsics.areEqual(this.onScrubFinished, showing.onScrubFinished) && Intrinsics.areEqual(this.contentDescription, showing.contentDescription) && Intrinsics.areEqual(this.durationText, showing.durationText) && Intrinsics.areEqual(this.progressText, showing.progressText);
        }

        public final String getContentDescription() {
            return this.contentDescription;
        }

        public final String getDurationText() {
            return this.durationText;
        }

        @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel
        public MediaSecondaryActionViewModel getLeft() {
            return this.left;
        }

        public final Function1 getOnScrubChange() {
            return this.onScrubChange;
        }

        public final Function2 getOnScrubFinished() {
            return this.onScrubFinished;
        }

        public final float getProgress() {
            return this.progress;
        }

        public final String getProgressText() {
            return this.progressText;
        }

        @Override // com.android.systemui.media.remedia.ui.viewmodel.MediaNavigationViewModel
        public MediaSecondaryActionViewModel getRight() {
            return this.right;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.right.hashCode() + ((this.left.hashCode() + (Float.hashCode(this.progress) * 31)) * 31)) * 31, 31, this.isSquiggly), 31, this.isScrubbing);
            Function1 function1 = this.onScrubChange;
            int iHashCode = (iM + (function1 == null ? 0 : function1.hashCode())) * 31;
            Function2 function2 = this.onScrubFinished;
            return this.progressText.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode + (function2 != null ? function2.hashCode() : 0)) * 31, 31, this.contentDescription), 31, this.durationText);
        }

        public String toString() {
            MediaSecondaryActionViewModel mediaSecondaryActionViewModel = this.left;
            MediaSecondaryActionViewModel mediaSecondaryActionViewModel2 = this.right;
            Function1 function1 = this.onScrubChange;
            Function2 function2 = this.onScrubFinished;
            String str = this.contentDescription;
            String str2 = this.durationText;
            String str3 = this.progressText;
            StringBuilder sb = new StringBuilder("Showing(progress=");
            sb.append(this.progress);
            sb.append(", left=");
            sb.append(mediaSecondaryActionViewModel);
            sb.append(", right=");
            sb.append(mediaSecondaryActionViewModel2);
            sb.append(", isSquiggly=");
            sb.append(this.isSquiggly);
            sb.append(", isScrubbing=");
            sb.append(this.isScrubbing);
            sb.append(", onScrubChange=");
            sb.append(function1);
            sb.append(", onScrubFinished=");
            sb.append(function2);
            sb.append(", contentDescription=");
            sb.append(str);
            sb.append(", durationText=");
            return FontRequest$$ExternalSyntheticOutline0.m(sb, str2, ", progressText=", str3, ")");
        }
    }

    MediaSecondaryActionViewModel getLeft();

    MediaSecondaryActionViewModel getRight();
}
