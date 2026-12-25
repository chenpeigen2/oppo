package com.android.systemui.dreams.ui.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EdgeSwipeUiModel {
    public final boolean isCommitted;
    public final boolean isFromLeft;
    public final boolean isReleasing;
    public final boolean isVisible;
    public final float releaseVelocityX;
    public final float startY;
    private final DreamItemUiModel targetDream;

    public /* synthetic */ EdgeSwipeUiModel(boolean z, float f, DreamItemUiModel dreamItemUiModel, int i) {
        this((i & 1) == 0, (i & 2) != 0 ? true : z, false, false, (i & 16) != 0 ? 0.0f : f, 0.0f, (i & 64) != 0 ? null : dreamItemUiModel);
    }

    public final DreamItemUiModel component7() {
        return this.targetDream;
    }

    public final EdgeSwipeUiModel copy(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2, DreamItemUiModel dreamItemUiModel) {
        return new EdgeSwipeUiModel(z, z2, z3, z4, f, f2, dreamItemUiModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EdgeSwipeUiModel)) {
            return false;
        }
        EdgeSwipeUiModel edgeSwipeUiModel = (EdgeSwipeUiModel) obj;
        return this.isVisible == edgeSwipeUiModel.isVisible && this.isFromLeft == edgeSwipeUiModel.isFromLeft && this.isReleasing == edgeSwipeUiModel.isReleasing && this.isCommitted == edgeSwipeUiModel.isCommitted && Float.compare(this.startY, edgeSwipeUiModel.startY) == 0 && Float.compare(this.releaseVelocityX, edgeSwipeUiModel.releaseVelocityX) == 0 && Intrinsics.areEqual(this.targetDream, edgeSwipeUiModel.targetDream);
    }

    public final float getReleaseVelocityX() {
        return this.releaseVelocityX;
    }

    public final float getStartY() {
        return this.startY;
    }

    public final DreamItemUiModel getTargetDream() {
        return this.targetDream;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.releaseVelocityX, ChangeSize$$ExternalSyntheticOutline0.m(this.startY, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isVisible) * 31, 31, this.isFromLeft), 31, this.isReleasing), 31, this.isCommitted), 31), 31);
        DreamItemUiModel dreamItemUiModel = this.targetDream;
        return iM + (dreamItemUiModel == null ? 0 : dreamItemUiModel.hashCode());
    }

    public String toString() {
        DreamItemUiModel dreamItemUiModel = this.targetDream;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("EdgeSwipeUiModel(isVisible=", ", isFromLeft=", ", isReleasing=", this.isVisible, this.isFromLeft);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isCommitted=", ", startY=", sbM, this.isReleasing, this.isCommitted);
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.startY, ", releaseVelocityX=", this.releaseVelocityX, ", targetDream=");
        sbM.append(dreamItemUiModel);
        sbM.append(")");
        return sbM.toString();
    }

    public EdgeSwipeUiModel(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2, DreamItemUiModel dreamItemUiModel) {
        this.isVisible = z;
        this.isFromLeft = z2;
        this.isReleasing = z3;
        this.isCommitted = z4;
        this.startY = f;
        this.releaseVelocityX = f2;
        this.targetDream = dreamItemUiModel;
    }
}
