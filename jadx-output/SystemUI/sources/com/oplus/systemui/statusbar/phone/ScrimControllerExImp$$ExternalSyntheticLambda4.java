package com.oplus.systemui.statusbar.phone;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ScrimControllerExImp$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ ScrimControllerExImp f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        boolean z2 = this.f$1;
        ScrimControllerExImp scrimControllerExImp = this.f$2;
        boolean z3 = this.f$3;
        boolean z4 = this.f$4;
        boolean z5 = scrimControllerExImp.runnerUnlock;
        boolean z6 = scrimControllerExImp.hasHandleUnlockState;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("blur State to UNLOCK, bouncer=", " changeFromBouncerScrim= ", " runnerUnlock= ", z, z2);
        KeyguardLogger$$ExternalSyntheticOutline0.m(" goingAway=", " hasHandle=", sbM, z5, z3);
        return KeyguardLogger$$ExternalSyntheticOutline0.m(sbM, z6, " isOccludeAnimationPlaying=", z4);
    }
}
