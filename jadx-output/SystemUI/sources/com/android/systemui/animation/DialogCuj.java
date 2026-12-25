package com.android.systemui.animation;

import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DialogCuj {
    public final int cujType;
    private final String tag;

    public DialogCuj(int i, String str) {
        this.cujType = i;
        this.tag = str;
    }

    public final String component2() {
        return this.tag;
    }

    public final DialogCuj copy(int i, String str) {
        return new DialogCuj(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DialogCuj)) {
            return false;
        }
        DialogCuj dialogCuj = (DialogCuj) obj;
        return this.cujType == dialogCuj.cujType && Intrinsics.areEqual(this.tag, dialogCuj.tag);
    }

    public final int getCujType() {
        return this.cujType;
    }

    public final String getTag() {
        return this.tag;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.cujType) * 31;
        String str = this.tag;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(this.cujType, "DialogCuj(cujType=", ", tag=", this.tag, ")");
    }
}
