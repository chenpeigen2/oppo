package com.android.systemui.keyguard.shared.model;

import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HelpFingerprintAuthenticationStatus extends FingerprintAuthenticationStatus {
    private final String msg;
    public final int msgId;

    public HelpFingerprintAuthenticationStatus(int i, String str) {
        super(null);
        this.msgId = i;
        this.msg = str;
    }

    public final String component2() {
        return this.msg;
    }

    public final HelpFingerprintAuthenticationStatus copy(int i, String str) {
        return new HelpFingerprintAuthenticationStatus(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HelpFingerprintAuthenticationStatus)) {
            return false;
        }
        HelpFingerprintAuthenticationStatus helpFingerprintAuthenticationStatus = (HelpFingerprintAuthenticationStatus) obj;
        return this.msgId == helpFingerprintAuthenticationStatus.msgId && Intrinsics.areEqual(this.msg, helpFingerprintAuthenticationStatus.msg);
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getMsgId() {
        return this.msgId;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.msgId) * 31;
        String str = this.msg;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(this.msgId, "HelpFingerprintAuthenticationStatus(msgId=", ", msg=", this.msg, ")");
    }
}
