package com.android.systemui.haptics.msdl.dagger;

import android.annotation.SuppressLint;
import android.os.Vibrator;
import com.google.android.msdl.domain.MSDLPlayer;
import java.util.concurrent.Executors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MSDLModule {
    public static final MSDLModule INSTANCE = new MSDLModule();

    @SuppressLint({"NonInjectedService"})
    public final MSDLPlayer provideMSDLPlayer(Vibrator vibrator) {
        MSDLPlayer.Companion companion = MSDLPlayer.Companion;
        MSDLPlayer.Companion companion2 = MSDLPlayer.Companion.$$INSTANCE;
        return companion.createPlayer(vibrator, Executors.newSingleThreadExecutor(), null);
    }
}
