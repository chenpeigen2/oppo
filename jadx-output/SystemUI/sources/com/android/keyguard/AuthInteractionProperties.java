package com.android.keyguard;

import android.os.VibrationAttributes;
import com.google.android.msdl.domain.InteractionProperties;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AuthInteractionProperties implements InteractionProperties {
    private final VibrationAttributes vibrationAttributes;

    public /* synthetic */ AuthInteractionProperties() {
        this(VibrationAttributes.createForUsage(50));
    }

    public final VibrationAttributes component1() {
        return this.vibrationAttributes;
    }

    public final AuthInteractionProperties copy(VibrationAttributes vibrationAttributes) {
        return new AuthInteractionProperties(vibrationAttributes);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AuthInteractionProperties) && Intrinsics.areEqual(this.vibrationAttributes, ((AuthInteractionProperties) obj).vibrationAttributes);
    }

    @Override // com.google.android.msdl.domain.InteractionProperties
    public VibrationAttributes getVibrationAttributes() {
        return this.vibrationAttributes;
    }

    public final int hashCode() {
        return this.vibrationAttributes.hashCode();
    }

    public String toString() {
        return "AuthInteractionProperties(vibrationAttributes=" + this.vibrationAttributes + ")";
    }

    public AuthInteractionProperties(VibrationAttributes vibrationAttributes) {
        this.vibrationAttributes = vibrationAttributes;
    }
}
