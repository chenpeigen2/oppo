package com.android.systemui.biometrics.ui.viewmodel;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SubCredentialViewAnimatorStyle {
    public final boolean authSucceeded;
    public final boolean enter;
    public final boolean lockout;
    public final boolean onlyAlpha;
    private final Runnable runnable;

    public SubCredentialViewAnimatorStyle(boolean z, boolean z2, boolean z3, boolean z4, Runnable runnable) {
        this.enter = z;
        this.authSucceeded = z2;
        this.onlyAlpha = z3;
        this.lockout = z4;
        this.runnable = runnable;
    }

    public final Runnable component5() {
        return this.runnable;
    }

    public final SubCredentialViewAnimatorStyle copy(boolean z, boolean z2, boolean z3, boolean z4, Runnable runnable) {
        return new SubCredentialViewAnimatorStyle(z, z2, z3, z4, runnable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubCredentialViewAnimatorStyle)) {
            return false;
        }
        SubCredentialViewAnimatorStyle subCredentialViewAnimatorStyle = (SubCredentialViewAnimatorStyle) obj;
        return this.enter == subCredentialViewAnimatorStyle.enter && this.authSucceeded == subCredentialViewAnimatorStyle.authSucceeded && this.onlyAlpha == subCredentialViewAnimatorStyle.onlyAlpha && this.lockout == subCredentialViewAnimatorStyle.lockout && Intrinsics.areEqual(this.runnable, subCredentialViewAnimatorStyle.runnable);
    }

    public final boolean getAuthSucceeded() {
        return this.authSucceeded;
    }

    public final boolean getEnter() {
        return this.enter;
    }

    public final boolean getLockout() {
        return this.lockout;
    }

    public final boolean getOnlyAlpha() {
        return this.onlyAlpha;
    }

    public final Runnable getRunnable() {
        return this.runnable;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.enter) * 31, 31, this.authSucceeded), 31, this.onlyAlpha), 31, this.lockout);
        Runnable runnable = this.runnable;
        return iM + (runnable == null ? 0 : runnable.hashCode());
    }

    public String toString() {
        Runnable runnable = this.runnable;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("SubCredentialViewAnimatorStyle(enter=", ", authSucceeded=", ", onlyAlpha=", this.enter, this.authSucceeded);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", lockout=", ", runnable=", sbM, this.onlyAlpha, this.lockout);
        sbM.append(runnable);
        sbM.append(")");
        return sbM.toString();
    }
}
