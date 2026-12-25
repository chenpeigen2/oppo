package com.android.systemui;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KairosCoreStartable$start$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Set f$0;
    public /* synthetic */ KairosCoreStartable f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Set set = this.f$0;
        KairosCoreStartable kairosCoreStartable = this.f$1;
        BuildScope buildScope = (BuildScope) obj;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((KairosActivatable) it.next()).activate(buildScope);
        }
        NameTag nameTag = TaggingKt.nameTag("KairosCoreStartable::notifyStarted");
        KairosCoreStartable$start$1$$ExternalSyntheticLambda1 kairosCoreStartable$start$1$$ExternalSyntheticLambda1 = new KairosCoreStartable$start$1$$ExternalSyntheticLambda1();
        kairosCoreStartable$start$1$$ExternalSyntheticLambda1.f$0 = kairosCoreStartable;
        VarHandle.storeStoreFence();
        return BuildScopeKt.effect$default(buildScope, nameTag, kairosCoreStartable$start$1$$ExternalSyntheticLambda1, 1);
    }
}
