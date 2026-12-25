package com.coui.appcompat.toolbar;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.coui.appcompat.anim.param.PopupGravityMotionParams$$ExternalSyntheticOutline0;
import com.coui.iola.SpringData;
import com.heytap.accessory.constant.FastPairConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ToolbarGroupTransitionParams {
    public static final Companion Companion = new Companion(null);
    private SpringData buttonEnterAlphaSpring;
    private SpringData buttonEnterBlurSpring;
    private float buttonEnterMaxBlurRadius;
    private float buttonEnterScaleFrom;
    private SpringData buttonEnterScaleSpring;
    private SpringData buttonExitAlphaSpring;
    private SpringData buttonExitBlurSpring;
    private float buttonExitMaxBlurRadius;
    private SpringData buttonExitScaleSpring;
    private float buttonExitScaleTo;
    private float buttonGroupExitAlphaMinimumVisibleChange;
    private float buttonGroupExitBlurMinimumVisibleChange;
    private float buttonGroupExitScaleMinimumVisibleChange;
    private SpringData textEnterAlphaSpring;
    private float textExitAlphaMinimumVisibleChange;
    private SpringData textExitAlphaSpring;

    public /* synthetic */ ToolbarGroupTransitionParams(SpringData springData, SpringData springData2, SpringData springData3, float f, float f2, SpringData springData4, SpringData springData5, SpringData springData6, float f3, float f4, float f5, float f6, float f7, SpringData springData7, SpringData springData8, float f8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        SpringData springData9;
        SpringData springData10;
        SpringData springData11 = (i & 1) != 0 ? new SpringData(0.0f, 0.2f, 0.0f) : springData;
        SpringData springData12 = (i & 2) != 0 ? new SpringData(0.35f, 0.3f, 0.0f) : springData2;
        SpringData springData13 = (i & 4) != 0 ? new SpringData(0.0f, 0.2f, 0.0f) : springData3;
        float f9 = (i & 8) != 0 ? 0.8f : f;
        float f10 = (i & 16) != 0 ? 10.0f : f2;
        SpringData springData14 = (i & 32) != 0 ? new SpringData(0.0f, 0.2f, 0.0f) : springData4;
        SpringData springData15 = (i & 64) != 0 ? new SpringData(0.0f, 0.2f, 0.0f) : springData5;
        SpringData springData16 = (i & 128) != 0 ? new SpringData(0.0f, 0.2f, 0.0f) : springData6;
        float f11 = (i & 256) == 0 ? f3 : 0.8f;
        float f12 = (i & 512) == 0 ? f4 : 10.0f;
        float f13 = (i & 1024) != 0 ? 1.0f : f5;
        float f14 = (i & 2048) != 0 ? 1.0f : f6;
        float f15 = (i & 4096) != 0 ? 1.0f : f7;
        if ((i & 8192) != 0) {
            springData9 = springData11;
            springData10 = new SpringData(0.0f, 0.2f, 0.0f);
        } else {
            springData9 = springData11;
            springData10 = springData7;
        }
        this(springData9, springData12, springData13, f9, f10, springData14, springData15, springData16, f11, f12, f13, f14, f15, springData10, (i & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? new SpringData(0.0f, 0.2f, 0.0f) : springData8, (i & 32768) != 0 ? 0.00390625f : f8);
    }

    public static /* synthetic */ void getButtonEnterAlphaSpring$annotations() {
    }

    public static /* synthetic */ void getButtonEnterBlurSpring$annotations() {
    }

    public static /* synthetic */ void getButtonEnterMaxBlurRadius$annotations() {
    }

    public static /* synthetic */ void getButtonEnterScaleFrom$annotations() {
    }

    public static /* synthetic */ void getButtonEnterScaleSpring$annotations() {
    }

    public static /* synthetic */ void getButtonExitAlphaSpring$annotations() {
    }

    public static /* synthetic */ void getButtonExitBlurSpring$annotations() {
    }

    public static /* synthetic */ void getButtonExitMaxBlurRadius$annotations() {
    }

    public static /* synthetic */ void getButtonExitScaleSpring$annotations() {
    }

    public static /* synthetic */ void getButtonExitScaleTo$annotations() {
    }

    public static /* synthetic */ void getButtonGroupExitAlphaMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getButtonGroupExitBlurMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getButtonGroupExitScaleMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getTextEnterAlphaSpring$annotations() {
    }

    public static /* synthetic */ void getTextExitAlphaMinimumVisibleChange$annotations() {
    }

    public static /* synthetic */ void getTextExitAlphaSpring$annotations() {
    }

    public final SpringData component1() {
        return this.buttonEnterAlphaSpring;
    }

    public final float component10() {
        return this.buttonExitMaxBlurRadius;
    }

    public final float component11() {
        return this.buttonGroupExitAlphaMinimumVisibleChange;
    }

    public final float component12() {
        return this.buttonGroupExitScaleMinimumVisibleChange;
    }

    public final float component13() {
        return this.buttonGroupExitBlurMinimumVisibleChange;
    }

    public final SpringData component14() {
        return this.textEnterAlphaSpring;
    }

    public final SpringData component15() {
        return this.textExitAlphaSpring;
    }

    public final float component16() {
        return this.textExitAlphaMinimumVisibleChange;
    }

    public final SpringData component2() {
        return this.buttonEnterScaleSpring;
    }

    public final SpringData component3() {
        return this.buttonEnterBlurSpring;
    }

    public final float component4() {
        return this.buttonEnterScaleFrom;
    }

    public final float component5() {
        return this.buttonEnterMaxBlurRadius;
    }

    public final SpringData component6() {
        return this.buttonExitAlphaSpring;
    }

    public final SpringData component7() {
        return this.buttonExitScaleSpring;
    }

    public final SpringData component8() {
        return this.buttonExitBlurSpring;
    }

    public final float component9() {
        return this.buttonExitScaleTo;
    }

    public final ToolbarGroupTransitionParams copy(SpringData springData, SpringData springData2, SpringData springData3, float f, float f2, SpringData springData4, SpringData springData5, SpringData springData6, float f3, float f4, float f5, float f6, float f7, SpringData springData7, SpringData springData8, float f8) {
        return new ToolbarGroupTransitionParams(springData, springData2, springData3, f, f2, springData4, springData5, springData6, f3, f4, f5, f6, f7, springData7, springData8, f8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToolbarGroupTransitionParams)) {
            return false;
        }
        ToolbarGroupTransitionParams toolbarGroupTransitionParams = (ToolbarGroupTransitionParams) obj;
        return Intrinsics.areEqual(this.buttonEnterAlphaSpring, toolbarGroupTransitionParams.buttonEnterAlphaSpring) && Intrinsics.areEqual(this.buttonEnterScaleSpring, toolbarGroupTransitionParams.buttonEnterScaleSpring) && Intrinsics.areEqual(this.buttonEnterBlurSpring, toolbarGroupTransitionParams.buttonEnterBlurSpring) && Float.compare(this.buttonEnterScaleFrom, toolbarGroupTransitionParams.buttonEnterScaleFrom) == 0 && Float.compare(this.buttonEnterMaxBlurRadius, toolbarGroupTransitionParams.buttonEnterMaxBlurRadius) == 0 && Intrinsics.areEqual(this.buttonExitAlphaSpring, toolbarGroupTransitionParams.buttonExitAlphaSpring) && Intrinsics.areEqual(this.buttonExitScaleSpring, toolbarGroupTransitionParams.buttonExitScaleSpring) && Intrinsics.areEqual(this.buttonExitBlurSpring, toolbarGroupTransitionParams.buttonExitBlurSpring) && Float.compare(this.buttonExitScaleTo, toolbarGroupTransitionParams.buttonExitScaleTo) == 0 && Float.compare(this.buttonExitMaxBlurRadius, toolbarGroupTransitionParams.buttonExitMaxBlurRadius) == 0 && Float.compare(this.buttonGroupExitAlphaMinimumVisibleChange, toolbarGroupTransitionParams.buttonGroupExitAlphaMinimumVisibleChange) == 0 && Float.compare(this.buttonGroupExitScaleMinimumVisibleChange, toolbarGroupTransitionParams.buttonGroupExitScaleMinimumVisibleChange) == 0 && Float.compare(this.buttonGroupExitBlurMinimumVisibleChange, toolbarGroupTransitionParams.buttonGroupExitBlurMinimumVisibleChange) == 0 && Intrinsics.areEqual(this.textEnterAlphaSpring, toolbarGroupTransitionParams.textEnterAlphaSpring) && Intrinsics.areEqual(this.textExitAlphaSpring, toolbarGroupTransitionParams.textExitAlphaSpring) && Float.compare(this.textExitAlphaMinimumVisibleChange, toolbarGroupTransitionParams.textExitAlphaMinimumVisibleChange) == 0;
    }

    public final SpringData getButtonEnterAlphaSpring() {
        return this.buttonEnterAlphaSpring;
    }

    public final SpringData getButtonEnterBlurSpring() {
        return this.buttonEnterBlurSpring;
    }

    public final float getButtonEnterMaxBlurRadius() {
        return this.buttonEnterMaxBlurRadius;
    }

    public final float getButtonEnterScaleFrom() {
        return this.buttonEnterScaleFrom;
    }

    public final SpringData getButtonEnterScaleSpring() {
        return this.buttonEnterScaleSpring;
    }

    public final SpringData getButtonExitAlphaSpring() {
        return this.buttonExitAlphaSpring;
    }

    public final SpringData getButtonExitBlurSpring() {
        return this.buttonExitBlurSpring;
    }

    public final float getButtonExitMaxBlurRadius() {
        return this.buttonExitMaxBlurRadius;
    }

    public final SpringData getButtonExitScaleSpring() {
        return this.buttonExitScaleSpring;
    }

    public final float getButtonExitScaleTo() {
        return this.buttonExitScaleTo;
    }

    public final float getButtonGroupExitAlphaMinimumVisibleChange() {
        return this.buttonGroupExitAlphaMinimumVisibleChange;
    }

    public final float getButtonGroupExitBlurMinimumVisibleChange() {
        return this.buttonGroupExitBlurMinimumVisibleChange;
    }

    public final float getButtonGroupExitScaleMinimumVisibleChange() {
        return this.buttonGroupExitScaleMinimumVisibleChange;
    }

    public final SpringData getTextEnterAlphaSpring() {
        return this.textEnterAlphaSpring;
    }

    public final float getTextExitAlphaMinimumVisibleChange() {
        return this.textExitAlphaMinimumVisibleChange;
    }

    public final SpringData getTextExitAlphaSpring() {
        return this.textExitAlphaSpring;
    }

    public int hashCode() {
        return Float.hashCode(this.textExitAlphaMinimumVisibleChange) + PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.textExitAlphaSpring, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.textEnterAlphaSpring, ChangeSize$$ExternalSyntheticOutline0.m(this.buttonGroupExitBlurMinimumVisibleChange, ChangeSize$$ExternalSyntheticOutline0.m(this.buttonGroupExitScaleMinimumVisibleChange, ChangeSize$$ExternalSyntheticOutline0.m(this.buttonGroupExitAlphaMinimumVisibleChange, ChangeSize$$ExternalSyntheticOutline0.m(this.buttonExitMaxBlurRadius, ChangeSize$$ExternalSyntheticOutline0.m(this.buttonExitScaleTo, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.buttonExitBlurSpring, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.buttonExitScaleSpring, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.buttonExitAlphaSpring, ChangeSize$$ExternalSyntheticOutline0.m(this.buttonEnterMaxBlurRadius, ChangeSize$$ExternalSyntheticOutline0.m(this.buttonEnterScaleFrom, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.buttonEnterBlurSpring, PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.buttonEnterScaleSpring, this.buttonEnterAlphaSpring.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setButtonEnterAlphaSpring(SpringData springData) {
        this.buttonEnterAlphaSpring = springData;
    }

    public final void setButtonEnterBlurSpring(SpringData springData) {
        this.buttonEnterBlurSpring = springData;
    }

    public final void setButtonEnterMaxBlurRadius(float f) {
        this.buttonEnterMaxBlurRadius = f;
    }

    public final void setButtonEnterScaleFrom(float f) {
        this.buttonEnterScaleFrom = f;
    }

    public final void setButtonEnterScaleSpring(SpringData springData) {
        this.buttonEnterScaleSpring = springData;
    }

    public final void setButtonExitAlphaSpring(SpringData springData) {
        this.buttonExitAlphaSpring = springData;
    }

    public final void setButtonExitBlurSpring(SpringData springData) {
        this.buttonExitBlurSpring = springData;
    }

    public final void setButtonExitMaxBlurRadius(float f) {
        this.buttonExitMaxBlurRadius = f;
    }

    public final void setButtonExitScaleSpring(SpringData springData) {
        this.buttonExitScaleSpring = springData;
    }

    public final void setButtonExitScaleTo(float f) {
        this.buttonExitScaleTo = f;
    }

    public final void setButtonGroupExitAlphaMinimumVisibleChange(float f) {
        this.buttonGroupExitAlphaMinimumVisibleChange = f;
    }

    public final void setButtonGroupExitBlurMinimumVisibleChange(float f) {
        this.buttonGroupExitBlurMinimumVisibleChange = f;
    }

    public final void setButtonGroupExitScaleMinimumVisibleChange(float f) {
        this.buttonGroupExitScaleMinimumVisibleChange = f;
    }

    public final void setTextEnterAlphaSpring(SpringData springData) {
        this.textEnterAlphaSpring = springData;
    }

    public final void setTextExitAlphaMinimumVisibleChange(float f) {
        this.textExitAlphaMinimumVisibleChange = f;
    }

    public final void setTextExitAlphaSpring(SpringData springData) {
        this.textExitAlphaSpring = springData;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ToolbarGroupTransitionParams(buttonEnterAlphaSpring=");
        sb.append(this.buttonEnterAlphaSpring);
        sb.append(", buttonEnterScaleSpring=");
        sb.append(this.buttonEnterScaleSpring);
        sb.append(", buttonEnterBlurSpring=");
        sb.append(this.buttonEnterBlurSpring);
        sb.append(", buttonEnterScaleFrom=");
        sb.append(this.buttonEnterScaleFrom);
        sb.append(", buttonEnterMaxBlurRadius=");
        sb.append(this.buttonEnterMaxBlurRadius);
        sb.append(", buttonExitAlphaSpring=");
        sb.append(this.buttonExitAlphaSpring);
        sb.append(", buttonExitScaleSpring=");
        sb.append(this.buttonExitScaleSpring);
        sb.append(", buttonExitBlurSpring=");
        sb.append(this.buttonExitBlurSpring);
        sb.append(", buttonExitScaleTo=");
        sb.append(this.buttonExitScaleTo);
        sb.append(", buttonExitMaxBlurRadius=");
        sb.append(this.buttonExitMaxBlurRadius);
        sb.append(", buttonGroupExitAlphaMinimumVisibleChange=");
        sb.append(this.buttonGroupExitAlphaMinimumVisibleChange);
        sb.append(", buttonGroupExitScaleMinimumVisibleChange=");
        sb.append(this.buttonGroupExitScaleMinimumVisibleChange);
        sb.append(", buttonGroupExitBlurMinimumVisibleChange=");
        sb.append(this.buttonGroupExitBlurMinimumVisibleChange);
        sb.append(", textEnterAlphaSpring=");
        sb.append(this.textEnterAlphaSpring);
        sb.append(", textExitAlphaSpring=");
        sb.append(this.textExitAlphaSpring);
        sb.append(", textExitAlphaMinimumVisibleChange=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.textExitAlphaMinimumVisibleChange, ')');
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ToolbarGroupTransitionParams(SpringData springData, SpringData springData2, SpringData springData3, float f, float f2, SpringData springData4, SpringData springData5, SpringData springData6, float f3, float f4, float f5, float f6, float f7, SpringData springData7, SpringData springData8, float f8) {
        this.buttonEnterAlphaSpring = springData;
        this.buttonEnterScaleSpring = springData2;
        this.buttonEnterBlurSpring = springData3;
        this.buttonEnterScaleFrom = f;
        this.buttonEnterMaxBlurRadius = f2;
        this.buttonExitAlphaSpring = springData4;
        this.buttonExitScaleSpring = springData5;
        this.buttonExitBlurSpring = springData6;
        this.buttonExitScaleTo = f3;
        this.buttonExitMaxBlurRadius = f4;
        this.buttonGroupExitAlphaMinimumVisibleChange = f5;
        this.buttonGroupExitScaleMinimumVisibleChange = f6;
        this.buttonGroupExitBlurMinimumVisibleChange = f7;
        this.textEnterAlphaSpring = springData7;
        this.textExitAlphaSpring = springData8;
        this.textExitAlphaMinimumVisibleChange = f8;
    }

    public ToolbarGroupTransitionParams() {
        this(null, null, null, 0.0f, 0.0f, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0.0f, 65535, null);
    }
}
