package com.android.systemui.keyguard.ui.viewmodel;

import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class KeyguardQuickAffordanceHapticViewModel {
    public boolean activated;
    public boolean longPressed;
    private final MSDLPlayer msdlPlayer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        KeyguardQuickAffordanceHapticViewModel create();
    }

    public KeyguardQuickAffordanceHapticViewModel(MSDLPlayer mSDLPlayer) {
        this.msdlPlayer = mSDLPlayer;
    }

    public final boolean getLongPressed() {
        return this.longPressed;
    }

    public final void onQuickAffordanceClick() {
        MSDLPlayer mSDLPlayer = this.msdlPlayer;
        MSDLToken mSDLToken = MSDLToken.FAILURE;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
    }

    public final void updateActivatedHistory(boolean z) {
        boolean z2 = this.activated;
        boolean z3 = !z2 && z;
        boolean z4 = z2 && !z;
        this.activated = z;
        if (this.longPressed) {
            if (z3) {
                MSDLPlayer mSDLPlayer = this.msdlPlayer;
                MSDLToken mSDLToken = MSDLToken.SWITCH_ON;
                MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                mSDLPlayer.playToken(mSDLToken, null);
            } else if (z4) {
                MSDLPlayer mSDLPlayer2 = this.msdlPlayer;
                MSDLToken mSDLToken2 = MSDLToken.SWITCH_OFF;
                MSDLPlayer.Companion companion2 = MSDLPlayer.Companion;
                mSDLPlayer2.playToken(mSDLToken2, null);
            }
            this.longPressed = false;
        }
    }
}
