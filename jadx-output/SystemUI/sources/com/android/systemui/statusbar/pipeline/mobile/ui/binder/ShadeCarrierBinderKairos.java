package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.util.AutoMarqueeTextView;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ShadeCarrierBinderKairos {
    public static final ShadeCarrierBinderKairos INSTANCE = new ShadeCarrierBinderKairos();

    public final Pair<ShadeCarrierBinding, Job> bind(int i, AutoMarqueeTextView autoMarqueeTextView, Function1 function1, KairosNetwork kairosNetwork, CoroutineScope coroutineScope) {
        autoMarqueeTextView.setVisibility(0);
        Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, null, null, new ShadeCarrierBinderKairos$bind$job$1(i, kairosNetwork, autoMarqueeTextView, null, function1), 3);
        ShadeCarrierBinderKairos$bind$binding$1 shadeCarrierBinderKairos$bind$binding$1 = new ShadeCarrierBinderKairos$bind$binding$1();
        shadeCarrierBinderKairos$bind$binding$1.$carrierTextView = autoMarqueeTextView;
        VarHandle.storeStoreFence();
        return TuplesKt.to(shadeCarrierBinderKairos$bind$binding$1, jobLaunch$default);
    }
}
