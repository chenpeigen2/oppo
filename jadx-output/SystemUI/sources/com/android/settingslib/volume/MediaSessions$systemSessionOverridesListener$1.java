package com.android.settingslib.volume;

import com.android.settingslib.volume.MediaSessions;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final /* synthetic */ class MediaSessions$systemSessionOverridesListener$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaSessions mediaSessions = (MediaSessions) this.receiver;
        MediaSessions.Companion companion = MediaSessions.Companion;
        mediaSessions.onSystemSessionOverridesChanged((Set) obj);
        return Unit.INSTANCE;
    }
}
