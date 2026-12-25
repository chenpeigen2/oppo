package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.ShadeCarrierGroupMobileIconViewModelKairos;
import com.android.systemui.util.AutoMarqueeTextView;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ShadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ AutoMarqueeTextView f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        int i = this.f$1;
        AutoMarqueeTextView autoMarqueeTextView = this.f$2;
        BuildScope buildScope = (BuildScope) obj;
        State carrierName = ((ShadeCarrierGroupMobileIconViewModelKairos) buildScope.applySpec(function1)).getCarrierName();
        ShadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda0 shadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda0 = new ShadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda0(1);
        shadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        NameTag nameTag = TaggingKt.nameTag(shadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda0);
        ShadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda3 shadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda3 = new ShadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda3();
        shadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda3.f$0 = autoMarqueeTextView;
        VarHandle.storeStoreFence();
        return buildScope.observe(carrierName, EmptyCoroutineContext.INSTANCE, nameTag, shadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda3);
    }
}
