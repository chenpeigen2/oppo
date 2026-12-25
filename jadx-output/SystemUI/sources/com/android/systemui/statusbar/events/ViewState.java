package com.android.systemui.statusbar.events;

import android.graphics.Rect;
import android.view.View;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ViewState {
    private final String contentDescription;
    private final PrivacyDotCorner corner;
    public final int cornerIndex;
    private final View designatedCorner;
    public final boolean dotDuplicatedByAvControlsChip;
    public final int dotMargin;
    public final int dotSize;
    private final Rect landscapeRect;
    public final boolean layoutRtl;
    public final boolean needShow;
    public final int paddingBottom;
    public final int paddingTop;
    public final int persistentDotFillColorRes;
    private final Rect portraitRect;
    public final boolean qsExpanded;
    public final int rotation;
    private final Rect seascapeRect;
    public final boolean shadeExpanded;
    public final boolean systemPrivacyEventIsActive;
    public final boolean systemPrivacyEventLocationOnlyIsActive;
    private final Rect upsideDownRect;
    public final boolean viewInitialized;
    public final boolean wakeAllowsPrivacyDot;

    public ViewState(boolean z, boolean z2, boolean z3, int i, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, Rect rect, Rect rect2, Rect rect3, Rect rect4, boolean z9, int i2, int i3, int i4, int i5, PrivacyDotCorner privacyDotCorner, View view, String str, int i6, int i7) {
        this.viewInitialized = z;
        this.systemPrivacyEventIsActive = z2;
        this.systemPrivacyEventLocationOnlyIsActive = z3;
        this.persistentDotFillColorRes = i;
        this.shadeExpanded = z4;
        this.qsExpanded = z5;
        this.needShow = z6;
        this.wakeAllowsPrivacyDot = z7;
        this.dotDuplicatedByAvControlsChip = z8;
        this.portraitRect = rect;
        this.landscapeRect = rect2;
        this.upsideDownRect = rect3;
        this.seascapeRect = rect4;
        this.layoutRtl = z9;
        this.rotation = i2;
        this.paddingTop = i3;
        this.paddingBottom = i4;
        this.cornerIndex = i5;
        this.corner = privacyDotCorner;
        this.designatedCorner = view;
        this.contentDescription = str;
        this.dotMargin = i6;
        this.dotSize = i7;
    }

    public static /* synthetic */ ViewState copy$default(ViewState viewState, boolean z, boolean z2, int i, boolean z3, boolean z4, boolean z5, boolean z6, Rect rect, Rect rect2, Rect rect3, Rect rect4, boolean z7, int i2, int i3, int i4, PrivacyDotCorner privacyDotCorner, View view, String str, int i5, int i6, int i7) {
        int i8;
        PrivacyDotCorner privacyDotCorner2;
        int i9;
        boolean z8;
        int i10;
        boolean z9 = (i7 & 1) != 0 ? viewState.viewInitialized : true;
        boolean z10 = (i7 & 2) != 0 ? viewState.systemPrivacyEventIsActive : z;
        boolean z11 = (i7 & 4) != 0 ? viewState.systemPrivacyEventLocationOnlyIsActive : z2;
        int i11 = (i7 & 8) != 0 ? viewState.persistentDotFillColorRes : i;
        boolean z12 = (i7 & 16) != 0 ? viewState.shadeExpanded : z3;
        boolean z13 = viewState.qsExpanded;
        boolean z14 = (i7 & 64) != 0 ? viewState.needShow : z4;
        boolean z15 = (i7 & 128) != 0 ? viewState.wakeAllowsPrivacyDot : z5;
        boolean z16 = (i7 & 256) != 0 ? viewState.dotDuplicatedByAvControlsChip : z6;
        Rect rect5 = (i7 & 512) != 0 ? viewState.portraitRect : rect;
        Rect rect6 = (i7 & 1024) != 0 ? viewState.landscapeRect : rect2;
        Rect rect7 = (i7 & 2048) != 0 ? viewState.upsideDownRect : rect3;
        Rect rect8 = (i7 & 4096) != 0 ? viewState.seascapeRect : rect4;
        boolean z17 = (i7 & 8192) != 0 ? viewState.layoutRtl : z7;
        boolean z18 = z9;
        int i12 = (i7 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? viewState.rotation : i2;
        int i13 = (i7 & 32768) != 0 ? viewState.paddingTop : i3;
        int i14 = (i7 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? viewState.paddingBottom : i4;
        int i15 = viewState.cornerIndex;
        if ((i7 & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0) {
            i8 = i15;
            privacyDotCorner2 = viewState.corner;
        } else {
            i8 = i15;
            privacyDotCorner2 = privacyDotCorner;
        }
        View view2 = (i7 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? viewState.designatedCorner : view;
        String str2 = (i7 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? viewState.contentDescription : str;
        int i16 = (i7 & 2097152) != 0 ? viewState.dotMargin : i5;
        if ((i7 & 4194304) != 0) {
            i9 = i12;
            z8 = z18;
            i10 = viewState.dotSize;
        } else {
            i9 = i12;
            z8 = z18;
            i10 = i6;
        }
        return viewState.copy(z8, z10, z11, i11, z12, z13, z14, z15, z16, rect5, rect6, rect7, rect8, z17, i9, i13, i14, i8, privacyDotCorner2, view2, str2, i16, i10);
    }

    public final Rect component10() {
        return this.portraitRect;
    }

    public final Rect component11() {
        return this.landscapeRect;
    }

    public final Rect component12() {
        return this.upsideDownRect;
    }

    public final Rect component13() {
        return this.seascapeRect;
    }

    public final PrivacyDotCorner component19() {
        return this.corner;
    }

    public final View component20() {
        return this.designatedCorner;
    }

    public final String component21() {
        return this.contentDescription;
    }

    public final Rect contentRectForRotation(int i) {
        if (i == 0) {
            Rect rect = this.portraitRect;
            rect.getClass();
            return rect;
        }
        if (i == 1) {
            Rect rect2 = this.landscapeRect;
            rect2.getClass();
            return rect2;
        }
        if (i == 2) {
            Rect rect3 = this.upsideDownRect;
            rect3.getClass();
            return rect3;
        }
        if (i != 3) {
            Path$$ExternalSyntheticBUOutline0.m(ActionsConstraints$$ExternalSyntheticOutline0.m(i, "not a rotation (", ")"));
            return null;
        }
        Rect rect4 = this.seascapeRect;
        rect4.getClass();
        return rect4;
    }

    public final ViewState copy(boolean z, boolean z2, boolean z3, int i, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, Rect rect, Rect rect2, Rect rect3, Rect rect4, boolean z9, int i2, int i3, int i4, int i5, PrivacyDotCorner privacyDotCorner, View view, String str, int i6, int i7) {
        return new ViewState(z, z2, z3, i, z4, z5, z6, z7, z8, rect, rect2, rect3, rect4, z9, i2, i3, i4, i5, privacyDotCorner, view, str, i6, i7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewState)) {
            return false;
        }
        ViewState viewState = (ViewState) obj;
        return this.viewInitialized == viewState.viewInitialized && this.systemPrivacyEventIsActive == viewState.systemPrivacyEventIsActive && this.systemPrivacyEventLocationOnlyIsActive == viewState.systemPrivacyEventLocationOnlyIsActive && this.persistentDotFillColorRes == viewState.persistentDotFillColorRes && this.shadeExpanded == viewState.shadeExpanded && this.qsExpanded == viewState.qsExpanded && this.needShow == viewState.needShow && this.wakeAllowsPrivacyDot == viewState.wakeAllowsPrivacyDot && this.dotDuplicatedByAvControlsChip == viewState.dotDuplicatedByAvControlsChip && Intrinsics.areEqual(this.portraitRect, viewState.portraitRect) && Intrinsics.areEqual(this.landscapeRect, viewState.landscapeRect) && Intrinsics.areEqual(this.upsideDownRect, viewState.upsideDownRect) && Intrinsics.areEqual(this.seascapeRect, viewState.seascapeRect) && this.layoutRtl == viewState.layoutRtl && this.rotation == viewState.rotation && this.paddingTop == viewState.paddingTop && this.paddingBottom == viewState.paddingBottom && this.cornerIndex == viewState.cornerIndex && this.corner == viewState.corner && Intrinsics.areEqual(this.designatedCorner, viewState.designatedCorner) && Intrinsics.areEqual(this.contentDescription, viewState.contentDescription) && this.dotMargin == viewState.dotMargin && this.dotSize == viewState.dotSize;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final PrivacyDotCorner getCorner() {
        return this.corner;
    }

    public final int getCornerIndex() {
        return this.cornerIndex;
    }

    public final View getDesignatedCorner() {
        return this.designatedCorner;
    }

    public final boolean getDotDuplicatedByAvControlsChip() {
        return this.dotDuplicatedByAvControlsChip;
    }

    public final int getDotMargin() {
        return this.dotMargin;
    }

    public final int getDotSize() {
        return this.dotSize;
    }

    public final Rect getLandscapeRect() {
        return this.landscapeRect;
    }

    public final boolean getLayoutRtl() {
        return this.layoutRtl;
    }

    public final boolean getNeedShow() {
        return this.needShow;
    }

    public final int getPaddingBottom() {
        return this.paddingBottom;
    }

    public final int getPaddingTop() {
        return this.paddingTop;
    }

    public final int getPersistentDotFillColorRes() {
        return this.persistentDotFillColorRes;
    }

    public final Rect getPortraitRect() {
        return this.portraitRect;
    }

    public final boolean getQsExpanded() {
        return this.qsExpanded;
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final Rect getSeascapeRect() {
        return this.seascapeRect;
    }

    public final boolean getShadeExpanded() {
        return this.shadeExpanded;
    }

    public final boolean getSystemPrivacyEventIsActive() {
        return this.systemPrivacyEventIsActive;
    }

    public final boolean getSystemPrivacyEventLocationOnlyIsActive() {
        return this.systemPrivacyEventLocationOnlyIsActive;
    }

    public final Rect getUpsideDownRect() {
        return this.upsideDownRect;
    }

    public final boolean getViewInitialized() {
        return this.viewInitialized;
    }

    public final boolean getWakeAllowsPrivacyDot() {
        return this.wakeAllowsPrivacyDot;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.persistentDotFillColorRes, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.viewInitialized) * 31, 31, this.systemPrivacyEventIsActive), 31, this.systemPrivacyEventLocationOnlyIsActive), 31), 31, this.shadeExpanded), 31, this.qsExpanded), 31, this.needShow), 31, this.wakeAllowsPrivacyDot), 31, this.dotDuplicatedByAvControlsChip);
        Rect rect = this.portraitRect;
        int iHashCode = (iM + (rect == null ? 0 : rect.hashCode())) * 31;
        Rect rect2 = this.landscapeRect;
        int iHashCode2 = (iHashCode + (rect2 == null ? 0 : rect2.hashCode())) * 31;
        Rect rect3 = this.upsideDownRect;
        int iHashCode3 = (iHashCode2 + (rect3 == null ? 0 : rect3.hashCode())) * 31;
        Rect rect4 = this.seascapeRect;
        int iM2 = MonoSpline$$ExternalSyntheticOutline0.m(this.cornerIndex, MonoSpline$$ExternalSyntheticOutline0.m(this.paddingBottom, MonoSpline$$ExternalSyntheticOutline0.m(this.paddingTop, MonoSpline$$ExternalSyntheticOutline0.m(this.rotation, ChangeSize$$ExternalSyntheticOutline0.m((iHashCode3 + (rect4 == null ? 0 : rect4.hashCode())) * 31, 31, this.layoutRtl), 31), 31), 31), 31);
        PrivacyDotCorner privacyDotCorner = this.corner;
        int iHashCode4 = (iM2 + (privacyDotCorner == null ? 0 : privacyDotCorner.hashCode())) * 31;
        View view = this.designatedCorner;
        int iHashCode5 = (iHashCode4 + (view == null ? 0 : view.hashCode())) * 31;
        String str = this.contentDescription;
        return Integer.hashCode(this.dotSize) + MonoSpline$$ExternalSyntheticOutline0.m(this.dotMargin, (iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31);
    }

    public final boolean needsLayout(ViewState viewState) {
        return (this.rotation == viewState.rotation && this.layoutRtl == viewState.layoutRtl && Intrinsics.areEqual(this.portraitRect, viewState.portraitRect) && Intrinsics.areEqual(this.landscapeRect, viewState.landscapeRect) && Intrinsics.areEqual(this.upsideDownRect, viewState.upsideDownRect) && Intrinsics.areEqual(this.seascapeRect, viewState.seascapeRect) && this.paddingTop == viewState.paddingTop && this.paddingBottom == viewState.paddingBottom && this.dotMargin == viewState.dotMargin) ? false : true;
    }

    public final boolean shouldShowDot() {
        return this.systemPrivacyEventIsActive && !this.shadeExpanded && this.needShow && this.wakeAllowsPrivacyDot && !this.dotDuplicatedByAvControlsChip;
    }

    public String toString() {
        Rect rect = this.portraitRect;
        Rect rect2 = this.landscapeRect;
        Rect rect3 = this.upsideDownRect;
        Rect rect4 = this.seascapeRect;
        PrivacyDotCorner privacyDotCorner = this.corner;
        View view = this.designatedCorner;
        String str = this.contentDescription;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("ViewState(viewInitialized=", ", systemPrivacyEventIsActive=", ", systemPrivacyEventLocationOnlyIsActive=", this.viewInitialized, this.systemPrivacyEventIsActive);
        PromptIconState$$ExternalSyntheticOutline0.m(this.persistentDotFillColorRes, ", persistentDotFillColorRes=", ", shadeExpanded=", sbM, this.systemPrivacyEventLocationOnlyIsActive);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", qsExpanded=", ", needShow=", sbM, this.shadeExpanded, this.qsExpanded);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", wakeAllowsPrivacyDot=", ", dotDuplicatedByAvControlsChip=", sbM, this.needShow, this.wakeAllowsPrivacyDot);
        sbM.append(this.dotDuplicatedByAvControlsChip);
        sbM.append(", portraitRect=");
        sbM.append(rect);
        sbM.append(", landscapeRect=");
        sbM.append(rect2);
        sbM.append(", upsideDownRect=");
        sbM.append(rect3);
        sbM.append(", seascapeRect=");
        sbM.append(rect4);
        sbM.append(", layoutRtl=");
        sbM.append(this.layoutRtl);
        sbM.append(", rotation=");
        RectList$$ExternalSyntheticOutline0.m(this.rotation, this.paddingTop, ", paddingTop=", ", paddingBottom=", sbM);
        RectList$$ExternalSyntheticOutline0.m(this.paddingBottom, this.cornerIndex, ", cornerIndex=", ", corner=", sbM);
        sbM.append(privacyDotCorner);
        sbM.append(", designatedCorner=");
        sbM.append(view);
        sbM.append(", contentDescription=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(this.dotMargin, str, ", dotMargin=", ", dotSize=", sbM);
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.dotSize, ")", sbM);
    }
}
