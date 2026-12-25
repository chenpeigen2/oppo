package com.android.systemui.biometrics;

import android.content.res.Resources;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricMessageDeferralLogger;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import dagger.Lazy;
import java.util.UUID;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FaceHelpMessageDeferralFactory {
    private final DumpManager dumpManager;
    private final LogBuffer logBuffer;
    private final Resources resources;
    private final Lazy systemClock;

    public FaceHelpMessageDeferralFactory(Resources resources, LogBuffer logBuffer, DumpManager dumpManager, Lazy lazy) {
        this.resources = resources;
        this.logBuffer = logBuffer;
        this.dumpManager = dumpManager;
        this.systemClock = lazy;
    }

    public final FaceHelpMessageDeferral create() {
        String string = UUID.randomUUID().toString();
        return new FaceHelpMessageDeferral(this.resources, new BiometricMessageDeferralLogger(this.logBuffer, Bundler$$ExternalSyntheticOutline0.m("FaceHelpMessageDeferral[", string, "]")), this.dumpManager, string, this.systemClock);
    }
}
