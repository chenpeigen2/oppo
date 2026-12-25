package com.oplus.systemui.qs.media;

import com.oplus.systemui.qs.base.seek.OplusQsVolumeIconView;
import com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OplusMediaViewPagerAdapter$OplusMediaViewHolder$$ExternalSyntheticLambda9 implements Function1 {
    public /* synthetic */ OplusMediaViewPagerAdapter.OplusMediaViewHolder f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OplusMediaViewPagerAdapter.OplusMediaViewHolder oplusMediaViewHolder = this.f$0;
        ((Boolean) obj).getClass();
        int i = OplusMediaViewPagerAdapter.OplusMediaViewHolder.$r8$clinit;
        oplusMediaViewHolder.updateMediaOutputBtn$1(OplusQsVolumeIconView.Companion.getMusicStreamRoute().get().intValue());
        return Unit.INSTANCE;
    }
}
