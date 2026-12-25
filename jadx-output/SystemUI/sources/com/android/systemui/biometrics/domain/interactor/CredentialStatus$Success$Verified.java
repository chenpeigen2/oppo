package com.android.systemui.biometrics.domain.interactor;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CredentialStatus$Success$Verified implements CredentialStatus {
    private final byte[] hat;

    public CredentialStatus$Success$Verified(byte[] bArr) {
        this.hat = bArr;
    }

    public final byte[] component1() {
        return this.hat;
    }

    public final CredentialStatus$Success$Verified copy(byte[] bArr) {
        return new CredentialStatus$Success$Verified(bArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CredentialStatus$Success$Verified) && Intrinsics.areEqual(this.hat, ((CredentialStatus$Success$Verified) obj).hat);
    }

    public final byte[] getHat() {
        return this.hat;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.hat);
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("Verified(hat=", Arrays.toString(this.hat), ")");
    }
}
