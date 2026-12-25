package com.android.systemui.keyguard.shared.model;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.TrustGrantFlags;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TrustModel extends TrustMessage {
    private final TrustGrantFlags flags;
    public final boolean isTrusted;
    public final int userId;

    public TrustModel(boolean z, int i, TrustGrantFlags trustGrantFlags) {
        this.isTrusted = z;
        this.userId = i;
        this.flags = trustGrantFlags;
    }

    public final TrustGrantFlags component3() {
        return this.flags;
    }

    public final TrustModel copy(boolean z, int i, TrustGrantFlags trustGrantFlags) {
        return new TrustModel(z, i, trustGrantFlags);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrustModel)) {
            return false;
        }
        TrustModel trustModel = (TrustModel) obj;
        return this.isTrusted == trustModel.isTrusted && this.userId == trustModel.userId && Intrinsics.areEqual(this.flags, trustModel.flags);
    }

    public final TrustGrantFlags getFlags() {
        return this.flags;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int hashCode() {
        return this.flags.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.userId, Boolean.hashCode(this.isTrusted) * 31, 31);
    }

    public String toString() {
        TrustGrantFlags trustGrantFlags = this.flags;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("TrustModel(isTrusted=", this.userId, ", userId=", ", flags=", this.isTrusted);
        sbM.append(trustGrantFlags);
        sbM.append(")");
        return sbM.toString();
    }
}
