package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.media.remedia.ui.viewmodel.MediaCarouselVisibility;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaUiBehavior {
    private final MediaCarouselVisibility carouselVisibility;
    public final boolean isCarouselDismissible;
    private final Function0 isCarouselScrollFalseTouch;
    public final boolean isCarouselScrollingEnabled;

    public /* synthetic */ MediaUiBehavior(boolean z, boolean z2, MediaCarouselVisibility mediaCarouselVisibility, Function0 function0, int i) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, mediaCarouselVisibility, (i & 8) != 0 ? null : function0);
    }

    public final MediaCarouselVisibility component3() {
        return this.carouselVisibility;
    }

    public final Function0 component4() {
        return this.isCarouselScrollFalseTouch;
    }

    public final MediaUiBehavior copy(boolean z, boolean z2, MediaCarouselVisibility mediaCarouselVisibility, Function0 function0) {
        return new MediaUiBehavior(z, z2, mediaCarouselVisibility, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaUiBehavior)) {
            return false;
        }
        MediaUiBehavior mediaUiBehavior = (MediaUiBehavior) obj;
        return this.isCarouselDismissible == mediaUiBehavior.isCarouselDismissible && this.isCarouselScrollingEnabled == mediaUiBehavior.isCarouselScrollingEnabled && this.carouselVisibility == mediaUiBehavior.carouselVisibility && Intrinsics.areEqual(this.isCarouselScrollFalseTouch, mediaUiBehavior.isCarouselScrollFalseTouch);
    }

    public final MediaCarouselVisibility getCarouselVisibility() {
        return this.carouselVisibility;
    }

    public final int hashCode() {
        int iHashCode = (this.carouselVisibility.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isCarouselDismissible) * 31, 31, this.isCarouselScrollingEnabled)) * 31;
        Function0 function0 = this.isCarouselScrollFalseTouch;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final Function0 isCarouselScrollFalseTouch() {
        return this.isCarouselScrollFalseTouch;
    }

    public String toString() {
        MediaCarouselVisibility mediaCarouselVisibility = this.carouselVisibility;
        Function0 function0 = this.isCarouselScrollFalseTouch;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("MediaUiBehavior(isCarouselDismissible=", ", isCarouselScrollingEnabled=", ", carouselVisibility=", this.isCarouselDismissible, this.isCarouselScrollingEnabled);
        sbM.append(mediaCarouselVisibility);
        sbM.append(", isCarouselScrollFalseTouch=");
        sbM.append(function0);
        sbM.append(")");
        return sbM.toString();
    }

    public MediaUiBehavior(boolean z, boolean z2, MediaCarouselVisibility mediaCarouselVisibility, Function0 function0) {
        this.isCarouselDismissible = z;
        this.isCarouselScrollingEnabled = z2;
        this.carouselVisibility = mediaCarouselVisibility;
        this.isCarouselScrollFalseTouch = function0;
    }
}
