package com.android.systemui.statusbar.connectivity;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NetworkControllerImpl$$ExternalSyntheticLambda10 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = NetworkControllerImpl.DEBUG;
        Locale locale = Locale.US;
        return Bundler$$ExternalSyntheticOutline0.m("Received broadcast with action \"", ((LogMessage) obj).getStr1(), "\"");
    }
}
