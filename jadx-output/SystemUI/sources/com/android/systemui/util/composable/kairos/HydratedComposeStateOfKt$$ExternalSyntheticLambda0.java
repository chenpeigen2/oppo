package com.android.systemui.util.composable.kairos;

import androidx.compose.runtime.MutableState;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HydratedComposeStateOfKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        String str = this.f$1;
        MutableState mutableState = this.f$2;
        NameTag nameTag = TaggingKt.nameTag(str);
        HydratedComposeStateOfKt$$ExternalSyntheticLambda1 hydratedComposeStateOfKt$$ExternalSyntheticLambda1 = new HydratedComposeStateOfKt$$ExternalSyntheticLambda1();
        hydratedComposeStateOfKt$$ExternalSyntheticLambda1.f$0 = mutableState;
        VarHandle.storeStoreFence();
        ((BuildScope) obj).observe(state, EmptyCoroutineContext.INSTANCE, nameTag, hydratedComposeStateOfKt$$ExternalSyntheticLambda1);
        return Unit.INSTANCE;
    }
}
