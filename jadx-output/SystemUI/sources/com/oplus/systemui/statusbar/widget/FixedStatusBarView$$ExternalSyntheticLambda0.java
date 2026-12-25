package com.oplus.systemui.statusbar.widget;

import android.content.Context;
import com.android.internal.policy.SystemBarUtils;
import com.oplus.systemui.statusbar.util.OplusStatusBarUtils;
import com.oplus.systemui.statusbar.widget.FixedStatusBarView;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FixedStatusBarView$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;

    public /* synthetic */ FixedStatusBarView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int screenHoleHeight;
        int i = this.$r8$classId;
        Context context = this.f$0;
        switch (i) {
            case 0:
                FixedStatusBarView.Companion companion = FixedStatusBarView.Companion;
                screenHoleHeight = OplusStatusBarUtils.getScreenHoleHeight(context);
                break;
            case 1:
                FixedStatusBarView.Companion companion2 = FixedStatusBarView.Companion;
                screenHoleHeight = OplusStatusBarUtils.getScreenHoleParam(context, 1);
                break;
            case 2:
                FixedStatusBarView.Companion companion3 = FixedStatusBarView.Companion;
                screenHoleHeight = OplusStatusBarUtils.getScreenHoleParam(context, 3);
                break;
            default:
                FixedStatusBarView.Companion companion4 = FixedStatusBarView.Companion;
                screenHoleHeight = SystemBarUtils.getStatusBarHeight(context);
                break;
        }
        return Integer.valueOf(screenHoleHeight);
    }
}
