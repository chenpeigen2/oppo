package com.android.systemui.scene.data.repository;

import androidx.datastore.preferences.core.Preferences;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DualShadeEducationRepository$persist$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Preferences.Key f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((Map) obj).put(this.f$0.getName(), String.valueOf(this.f$1));
        return Unit.INSTANCE;
    }
}
