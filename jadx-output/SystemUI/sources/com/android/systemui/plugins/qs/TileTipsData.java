package com.android.systemui.plugins.qs;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TileTipsData {
    public static final int $stable = 8;
    private CharSequence mainText;
    private CharSequence subText;

    public /* synthetic */ TileTipsData(String str, CharSequence charSequence, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, charSequence);
    }

    public static /* synthetic */ TileTipsData copy$default(TileTipsData tileTipsData, CharSequence charSequence, CharSequence charSequence2, int i, Object obj) {
        if ((i & 1) != 0) {
            charSequence = tileTipsData.mainText;
        }
        if ((i & 2) != 0) {
            charSequence2 = tileTipsData.subText;
        }
        return tileTipsData.copy(charSequence, charSequence2);
    }

    public final CharSequence component1() {
        return this.mainText;
    }

    public final CharSequence component2() {
        return this.subText;
    }

    public final TileTipsData copy(CharSequence charSequence, CharSequence charSequence2) {
        return new TileTipsData(charSequence, charSequence2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TileTipsData)) {
            return false;
        }
        TileTipsData tileTipsData = (TileTipsData) obj;
        return Intrinsics.areEqual(this.mainText, tileTipsData.mainText) && Intrinsics.areEqual(this.subText, tileTipsData.subText);
    }

    public final CharSequence getMainText() {
        return this.mainText;
    }

    public final CharSequence getSubText() {
        return this.subText;
    }

    public int hashCode() {
        CharSequence charSequence = this.mainText;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        CharSequence charSequence2 = this.subText;
        return iHashCode + (charSequence2 != null ? charSequence2.hashCode() : 0);
    }

    public final void setMainText(CharSequence charSequence) {
        this.mainText = charSequence;
    }

    public final void setSubText(CharSequence charSequence) {
        this.subText = charSequence;
    }

    public String toString() {
        return "TileTipsData(mainText=" + ((Object) this.mainText) + ", subText=" + ((Object) this.subText) + ")";
    }

    public TileTipsData(CharSequence charSequence, CharSequence charSequence2) {
        this.mainText = charSequence;
        this.subText = charSequence2;
    }
}
