package com.oplus.systemui.qs.media;

import com.android.systemui.R;
import com.oplus.systemui.qs.media.OplusMediaViewPagerAdapter;
import com.oplus.systemui.qs.media.multilight.OplusMediaItemBackgroundDrawable;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OplusMediaViewPagerAdapter$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusMediaViewPagerAdapter f$0;

    public /* synthetic */ OplusMediaViewPagerAdapter$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusMediaViewPagerAdapter oplusMediaViewPagerAdapter = this.f$0;
        switch (i) {
            case 0:
                return ArraysKt___ArraysKt.toSet(oplusMediaViewPagerAdapter.mContext.getResources().getStringArray(R.array.media_padding_special_packages));
            default:
                int i2 = OplusMediaViewPagerAdapter.OplusMediaViewHolder.$r8$clinit;
                if (oplusMediaViewPagerAdapter.isMiddleOrHighAnimLevel) {
                    return new OplusMediaItemBackgroundDrawable(oplusMediaViewPagerAdapter.mContext);
                }
                return null;
        }
    }
}
