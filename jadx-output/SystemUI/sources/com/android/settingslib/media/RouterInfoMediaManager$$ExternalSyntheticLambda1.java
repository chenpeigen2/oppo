package com.android.settingslib.media;

import android.media.MediaRouter2;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RouterInfoMediaManager$$ExternalSyntheticLambda1 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((MediaRouter2.RoutingController) obj).getRoutingSessionInfo();
    }
}
