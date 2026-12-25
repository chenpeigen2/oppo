package com.oplus.vfxsdk.common;

import androidx.annotation.Keep;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes8.dex */
public final class StatusAnim {
    private final Anim[] anims;
    private final String name;

    public StatusAnim(String str, Anim[] animArr) {
        this.name = str;
        this.anims = animArr;
    }

    public static /* synthetic */ StatusAnim copy$default(StatusAnim statusAnim, String str, Anim[] animArr, int i, Object obj) {
        if ((i & 1) != 0) {
            str = statusAnim.name;
        }
        if ((i & 2) != 0) {
            animArr = statusAnim.anims;
        }
        return statusAnim.copy(str, animArr);
    }

    public final String component1() {
        return this.name;
    }

    public final Anim[] component2() {
        return this.anims;
    }

    public final StatusAnim copy(String str, Anim[] animArr) {
        return new StatusAnim(str, animArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatusAnim)) {
            return false;
        }
        StatusAnim statusAnim = (StatusAnim) obj;
        return Intrinsics.areEqual(this.name, statusAnim.name) && Intrinsics.areEqual(this.anims, statusAnim.anims);
    }

    public final Anim[] getAnims() {
        return this.anims;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return Arrays.hashCode(this.anims) + (this.name.hashCode() * 31);
    }

    public String toString() {
        return CarZone$$ExternalSyntheticOutline0.m("StatusAnim(name=", this.name, ", anims=", Arrays.toString(this.anims), ")");
    }
}
