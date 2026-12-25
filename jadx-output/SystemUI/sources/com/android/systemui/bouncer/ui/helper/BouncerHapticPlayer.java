package com.android.systemui.bouncer.ui.helper;

import com.android.keyguard.AuthInteractionProperties;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BouncerHapticPlayer {
    private final Lazy authInteractionProperties$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new BouncerHapticPlayer$$ExternalSyntheticLambda0());
    private final dagger.Lazy msdlPlayer;

    public BouncerHapticPlayer(dagger.Lazy lazy) {
        this.msdlPlayer = lazy;
    }

    private final AuthInteractionProperties getAuthInteractionProperties() {
        return (AuthInteractionProperties) this.authInteractionProperties$delegate.getValue();
    }

    public final void playAuthenticationFeedback(boolean z) {
        ((MSDLPlayer) this.msdlPlayer.get()).playToken(z ? MSDLToken.UNLOCK : MSDLToken.FAILURE, getAuthInteractionProperties());
    }

    public final void playDeleteKeyLongPressedFeedback() {
        MSDLPlayer mSDLPlayer = (MSDLPlayer) this.msdlPlayer.get();
        MSDLToken mSDLToken = MSDLToken.LONG_PRESS;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
    }

    public final void playDeleteKeyPressFeedback() {
        MSDLPlayer mSDLPlayer = (MSDLPlayer) this.msdlPlayer.get();
        MSDLToken mSDLToken = MSDLToken.KEYPRESS_DELETE;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
    }

    public final void playEmergencyButtonClickFeedback() {
        MSDLPlayer mSDLPlayer = (MSDLPlayer) this.msdlPlayer.get();
        MSDLToken mSDLToken = MSDLToken.KEYPRESS_RETURN;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
    }

    public final void playNumpadKeyFeedback() {
        MSDLPlayer mSDLPlayer = (MSDLPlayer) this.msdlPlayer.get();
        MSDLToken mSDLToken = MSDLToken.KEYPRESS_STANDARD;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
    }

    public final void playPatternDotFeedback() {
        MSDLPlayer mSDLPlayer = (MSDLPlayer) this.msdlPlayer.get();
        MSDLToken mSDLToken = MSDLToken.DRAG_INDICATOR_DISCRETE;
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        mSDLPlayer.playToken(mSDLToken, null);
    }
}
