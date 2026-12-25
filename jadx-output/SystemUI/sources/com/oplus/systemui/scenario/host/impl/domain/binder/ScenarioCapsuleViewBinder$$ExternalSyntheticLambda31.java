package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextSwitcher;
import com.oplus.systemui.scenario.host.impl.ui.composable.LocalViewsMapKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScenarioCapsuleViewBinder$$ExternalSyntheticLambda31 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ConcurrentHashMap f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ConcurrentHashMap concurrentHashMap = this.f$0;
                String str = this.f$1;
                int i = this.f$2;
                ScenarioCapsuleViewBinder$$ExternalSyntheticLambda60 scenarioCapsuleViewBinder$$ExternalSyntheticLambda60 = new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda60();
                scenarioCapsuleViewBinder$$ExternalSyntheticLambda60.f$0 = i;
                VarHandle.storeStoreFence();
                return (TextSwitcher) LocalViewsMapKt.getOrCreateView(concurrentHashMap, (Context) obj, str, scenarioCapsuleViewBinder$$ExternalSyntheticLambda60);
            default:
                ConcurrentHashMap concurrentHashMap2 = this.f$0;
                String str2 = this.f$1;
                int i2 = this.f$2;
                Context context = (Context) obj;
                ScenarioCapsuleViewBinder$$ExternalSyntheticLambda56 scenarioCapsuleViewBinder$$ExternalSyntheticLambda56 = new ScenarioCapsuleViewBinder$$ExternalSyntheticLambda56();
                scenarioCapsuleViewBinder$$ExternalSyntheticLambda56.f$0 = context;
                scenarioCapsuleViewBinder$$ExternalSyntheticLambda56.f$1 = i2;
                VarHandle.storeStoreFence();
                return (ImageView) LocalViewsMapKt.getOrCreateView(concurrentHashMap2, context, str2, scenarioCapsuleViewBinder$$ExternalSyntheticLambda56);
        }
    }
}
