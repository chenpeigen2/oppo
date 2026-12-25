package com.oplus.systemui.media.output.data;

import android.os.SystemProperties;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OutputAudioSharingRepository$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(SystemProperties.getBoolean("ro.oplus.audio.support.audio_sharing", false));
    }
}
