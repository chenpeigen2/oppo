package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ButtonUiState {
    private final Integer image;
    public final boolean isEnabled;
    private final Integer mainTitle;
    private final Integer subText;
    private final Integer subTitle;
    private final Integer subTitleArg;

    public /* synthetic */ ButtonUiState(boolean z, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : num2, (i & 8) != 0 ? null : num3, (i & 16) != 0 ? null : num4, (i & 32) != 0 ? null : num5);
    }

    public final Integer component2() {
        return this.mainTitle;
    }

    public final Integer component3() {
        return this.subTitle;
    }

    public final Integer component4() {
        return this.subTitleArg;
    }

    public final Integer component5() {
        return this.subText;
    }

    public final Integer component6() {
        return this.image;
    }

    public final ButtonUiState copy(boolean z, Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        return new ButtonUiState(z, num, num2, num3, num4, num5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonUiState)) {
            return false;
        }
        ButtonUiState buttonUiState = (ButtonUiState) obj;
        return this.isEnabled == buttonUiState.isEnabled && Intrinsics.areEqual(this.mainTitle, buttonUiState.mainTitle) && Intrinsics.areEqual(this.subTitle, buttonUiState.subTitle) && Intrinsics.areEqual(this.subTitleArg, buttonUiState.subTitleArg) && Intrinsics.areEqual(this.subText, buttonUiState.subText) && Intrinsics.areEqual(this.image, buttonUiState.image);
    }

    public final Integer getImage() {
        return this.image;
    }

    public final Integer getMainTitle() {
        return this.mainTitle;
    }

    public final Integer getSubText() {
        return this.subText;
    }

    public final Integer getSubTitle() {
        return this.subTitle;
    }

    public final Integer getSubTitleArg() {
        return this.subTitleArg;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isEnabled) * 31;
        Integer num = this.mainTitle;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.subTitle;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.subTitleArg;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.subText;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.image;
        return iHashCode5 + (num5 != null ? num5.hashCode() : 0);
    }

    public String toString() {
        return "ButtonUiState(isEnabled=" + this.isEnabled + ", mainTitle=" + this.mainTitle + ", subTitle=" + this.subTitle + ", subTitleArg=" + this.subTitleArg + ", subText=" + this.subText + ", image=" + this.image + ")";
    }

    public ButtonUiState(boolean z, Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.isEnabled = z;
        this.mainTitle = num;
        this.subTitle = num2;
        this.subTitleArg = num3;
        this.subText = num4;
        this.image = num5;
    }
}
