package com.android.settingslib.volume;

import android.media.MediaRouter2;
import com.android.settingslib.volume.MediaSessions;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaSessions$$ExternalSyntheticLambda2 implements MediaRouter2.SystemSessionOverridesListener {
    public /* synthetic */ KFunction f$0;

    public final void onSystemSessionOverridesChanged(Set set) {
        KFunction kFunction = this.f$0;
        MediaSessions.Companion companion = MediaSessions.Companion;
        ((Function1) kFunction).invoke(set);
    }
}
