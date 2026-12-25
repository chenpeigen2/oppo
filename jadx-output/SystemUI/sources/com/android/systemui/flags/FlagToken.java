package com.android.systemui.flags;

import androidx.remotecallback.CallbackHandlerRegistry$$ExternalSyntheticOutline0;
import com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlagToken {
    public final boolean isEnabled;
    private final String name;

    public FlagToken(String str, boolean z) {
        this.name = str;
        this.isEnabled = z;
    }

    public final String component1() {
        return this.name;
    }

    public final FlagToken copy(String str, boolean z) {
        return new FlagToken(str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlagToken)) {
            return false;
        }
        FlagToken flagToken = (FlagToken) obj;
        return Intrinsics.areEqual(this.name, flagToken.name) && this.isEnabled == flagToken.isEnabled;
    }

    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isEnabled) + (this.name.hashCode() * 31);
    }

    public String toString() {
        return CallbackHandlerRegistry$$ExternalSyntheticOutline0.m(this.name, " (", this.isEnabled ? FrameLayoutTouchPassthrough.COL_CLIP_ENABLED : "disabled", ")");
    }
}
