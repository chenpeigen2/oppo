package com.google.android.material.appbar.olivelink;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.wm.shell.transition.Transitions;
import com.coui.appcompat.anim.param.PopupGravityMotionParams$$ExternalSyntheticOutline0;
import com.coui.iola.SpringData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUICollapsableAppBarLayoutParams {
    public static final Companion Companion = new Companion(null);
    private SpringData alphaSpring;
    private float attachBounce;
    private float attachResponse;
    private float followBounce;
    private float followHeaderBounce;
    private float followHeaderResponse;
    private float followListResponseDown;
    private float followListResponseUp;
    private float followResponse;
    private SpringData titleAlphaSpring;

    public /* synthetic */ COUICollapsableAppBarLayoutParams(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, SpringData springData, SpringData springData2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.25f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.3f : f3, (i & 8) != 0 ? 0.0f : f4, (i & 16) != 0 ? 0.2f : f5, (i & 32) != 0 ? 0.1f : f6, (i & 64) != 0 ? 0.15f : f7, (i & 128) != 0 ? 0.0f : f8, (i & 256) != 0 ? new SpringData(0.0f, 0.3f, 0.0f) : springData, (i & 512) != 0 ? new SpringData(0.0f, 0.15f, 0.0f) : springData2);
    }

    public static /* synthetic */ COUICollapsableAppBarLayoutParams copy$default(COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, SpringData springData, SpringData springData2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = cOUICollapsableAppBarLayoutParams.attachResponse;
        }
        if ((i & 2) != 0) {
            f2 = cOUICollapsableAppBarLayoutParams.attachBounce;
        }
        if ((i & 4) != 0) {
            f3 = cOUICollapsableAppBarLayoutParams.followResponse;
        }
        if ((i & 8) != 0) {
            f4 = cOUICollapsableAppBarLayoutParams.followBounce;
        }
        if ((i & 16) != 0) {
            f5 = cOUICollapsableAppBarLayoutParams.followListResponseUp;
        }
        if ((i & 32) != 0) {
            f6 = cOUICollapsableAppBarLayoutParams.followListResponseDown;
        }
        if ((i & 64) != 0) {
            f7 = cOUICollapsableAppBarLayoutParams.followHeaderResponse;
        }
        if ((i & 128) != 0) {
            f8 = cOUICollapsableAppBarLayoutParams.followHeaderBounce;
        }
        if ((i & 256) != 0) {
            springData = cOUICollapsableAppBarLayoutParams.alphaSpring;
        }
        if ((i & 512) != 0) {
            springData2 = cOUICollapsableAppBarLayoutParams.titleAlphaSpring;
        }
        SpringData springData3 = springData;
        SpringData springData4 = springData2;
        float f9 = f7;
        float f10 = f8;
        float f11 = f5;
        float f12 = f6;
        return cOUICollapsableAppBarLayoutParams.copy(f, f2, f3, f4, f11, f12, f9, f10, springData3, springData4);
    }

    public static /* synthetic */ void getAlphaSpring$annotations() {
    }

    public static /* synthetic */ void getAttachBounce$annotations() {
    }

    public static /* synthetic */ void getAttachResponse$annotations() {
    }

    public static /* synthetic */ void getFollowBounce$annotations() {
    }

    public static /* synthetic */ void getFollowHeaderBounce$annotations() {
    }

    public static /* synthetic */ void getFollowHeaderResponse$annotations() {
    }

    public static /* synthetic */ void getFollowListResponseDown$annotations() {
    }

    public static /* synthetic */ void getFollowListResponseUp$annotations() {
    }

    public static /* synthetic */ void getFollowResponse$annotations() {
    }

    public static /* synthetic */ void getTitleAlphaSpring$annotations() {
    }

    public final float component1() {
        return this.attachResponse;
    }

    public final SpringData component10() {
        return this.titleAlphaSpring;
    }

    public final float component2() {
        return this.attachBounce;
    }

    public final float component3() {
        return this.followResponse;
    }

    public final float component4() {
        return this.followBounce;
    }

    public final float component5() {
        return this.followListResponseUp;
    }

    public final float component6() {
        return this.followListResponseDown;
    }

    public final float component7() {
        return this.followHeaderResponse;
    }

    public final float component8() {
        return this.followHeaderBounce;
    }

    public final SpringData component9() {
        return this.alphaSpring;
    }

    public final COUICollapsableAppBarLayoutParams copy(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, SpringData springData, SpringData springData2) {
        return new COUICollapsableAppBarLayoutParams(f, f2, f3, f4, f5, f6, f7, f8, springData, springData2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof COUICollapsableAppBarLayoutParams)) {
            return false;
        }
        COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams = (COUICollapsableAppBarLayoutParams) obj;
        return Float.compare(this.attachResponse, cOUICollapsableAppBarLayoutParams.attachResponse) == 0 && Float.compare(this.attachBounce, cOUICollapsableAppBarLayoutParams.attachBounce) == 0 && Float.compare(this.followResponse, cOUICollapsableAppBarLayoutParams.followResponse) == 0 && Float.compare(this.followBounce, cOUICollapsableAppBarLayoutParams.followBounce) == 0 && Float.compare(this.followListResponseUp, cOUICollapsableAppBarLayoutParams.followListResponseUp) == 0 && Float.compare(this.followListResponseDown, cOUICollapsableAppBarLayoutParams.followListResponseDown) == 0 && Float.compare(this.followHeaderResponse, cOUICollapsableAppBarLayoutParams.followHeaderResponse) == 0 && Float.compare(this.followHeaderBounce, cOUICollapsableAppBarLayoutParams.followHeaderBounce) == 0 && Intrinsics.areEqual(this.alphaSpring, cOUICollapsableAppBarLayoutParams.alphaSpring) && Intrinsics.areEqual(this.titleAlphaSpring, cOUICollapsableAppBarLayoutParams.titleAlphaSpring);
    }

    public final SpringData getAlphaSpring() {
        return this.alphaSpring;
    }

    public final float getAttachBounce() {
        return this.attachBounce;
    }

    public final float getAttachResponse() {
        return this.attachResponse;
    }

    public final float getFollowBounce() {
        return this.followBounce;
    }

    public final float getFollowHeaderBounce() {
        return this.followHeaderBounce;
    }

    public final float getFollowHeaderResponse() {
        return this.followHeaderResponse;
    }

    public final float getFollowListResponseDown() {
        return this.followListResponseDown;
    }

    public final float getFollowListResponseUp() {
        return this.followListResponseUp;
    }

    public final float getFollowResponse() {
        return this.followResponse;
    }

    public final SpringData getTitleAlphaSpring() {
        return this.titleAlphaSpring;
    }

    public int hashCode() {
        return this.titleAlphaSpring.hashCode() + PopupGravityMotionParams$$ExternalSyntheticOutline0.m(this.alphaSpring, ChangeSize$$ExternalSyntheticOutline0.m(this.followHeaderBounce, ChangeSize$$ExternalSyntheticOutline0.m(this.followHeaderResponse, ChangeSize$$ExternalSyntheticOutline0.m(this.followListResponseDown, ChangeSize$$ExternalSyntheticOutline0.m(this.followListResponseUp, ChangeSize$$ExternalSyntheticOutline0.m(this.followBounce, ChangeSize$$ExternalSyntheticOutline0.m(this.followResponse, ChangeSize$$ExternalSyntheticOutline0.m(this.attachBounce, Float.hashCode(this.attachResponse) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setAlphaSpring(SpringData springData) {
        this.alphaSpring = springData;
    }

    public final void setAttachBounce(float f) {
        this.attachBounce = f;
    }

    public final void setAttachResponse(float f) {
        this.attachResponse = f;
    }

    public final void setFollowBounce(float f) {
        this.followBounce = f;
    }

    public final void setFollowHeaderBounce(float f) {
        this.followHeaderBounce = f;
    }

    public final void setFollowHeaderResponse(float f) {
        this.followHeaderResponse = f;
    }

    public final void setFollowListResponseDown(float f) {
        this.followListResponseDown = f;
    }

    public final void setFollowListResponseUp(float f) {
        this.followListResponseUp = f;
    }

    public final void setFollowResponse(float f) {
        this.followResponse = f;
    }

    public final void setTitleAlphaSpring(SpringData springData) {
        this.titleAlphaSpring = springData;
    }

    public String toString() {
        return "COUICollapsableAppBarLayoutParams(attachResponse=" + this.attachResponse + ", attachBounce=" + this.attachBounce + ", followResponse=" + this.followResponse + ", followBounce=" + this.followBounce + ", followListResponseUp=" + this.followListResponseUp + ", followListResponseDown=" + this.followListResponseDown + ", followHeaderResponse=" + this.followHeaderResponse + ", followHeaderBounce=" + this.followHeaderBounce + ", alphaSpring=" + this.alphaSpring + ", titleAlphaSpring=" + this.titleAlphaSpring + ')';
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public COUICollapsableAppBarLayoutParams(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, SpringData springData, SpringData springData2) {
        this.attachResponse = f;
        this.attachBounce = f2;
        this.followResponse = f3;
        this.followBounce = f4;
        this.followListResponseUp = f5;
        this.followListResponseDown = f6;
        this.followHeaderResponse = f7;
        this.followHeaderBounce = f8;
        this.alphaSpring = springData;
        this.titleAlphaSpring = springData2;
    }

    public COUICollapsableAppBarLayoutParams() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, Transitions.TRANSIT_MOVE_LETTERBOX_REACHABILITY, null);
    }
}
