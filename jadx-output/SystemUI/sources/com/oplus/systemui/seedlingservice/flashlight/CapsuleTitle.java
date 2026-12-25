package com.oplus.systemui.seedlingservice.flashlight;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CapsuleTitle {
    private final String desc;
    private final int position;
    private final String text;

    public CapsuleTitle(String str, String str2, int i) {
        this.desc = str;
        this.text = str2;
        this.position = i;
    }

    public static /* synthetic */ CapsuleTitle copy$default(CapsuleTitle capsuleTitle, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = capsuleTitle.desc;
        }
        if ((i2 & 2) != 0) {
            str2 = capsuleTitle.text;
        }
        if ((i2 & 4) != 0) {
            i = capsuleTitle.position;
        }
        return capsuleTitle.copy(str, str2, i);
    }

    public final String component1() {
        return this.desc;
    }

    public final String component2() {
        return this.text;
    }

    public final int component3() {
        return this.position;
    }

    public final CapsuleTitle copy(String str, String str2, int i) {
        return new CapsuleTitle(str, str2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CapsuleTitle)) {
            return false;
        }
        CapsuleTitle capsuleTitle = (CapsuleTitle) obj;
        return Intrinsics.areEqual(this.desc, capsuleTitle.desc) && Intrinsics.areEqual(this.text, capsuleTitle.text) && this.position == capsuleTitle.position;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getPosition() {
        return this.position;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return Integer.hashCode(this.position) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.desc.hashCode() * 31, 31, this.text);
    }

    public String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.position, ")", ExifInterface$$ExternalSyntheticOutline1.m("CapsuleTitle(desc=", this.desc, ", text=", this.text, ", position="));
    }

    public /* synthetic */ CapsuleTitle(String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? 4 : i);
    }
}
