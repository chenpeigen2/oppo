package com.oplus.systemui.statusbar.seeding.anim;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StatusBarViewProvider$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarViewProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        StatusBarViewProvider statusBarViewProvider = this.f$0;
        switch (i) {
            case 0:
                View viewFindViewById = statusBarViewProvider.getStatusBarContent().findViewById(R.id.status_bar_start_side_except_heads_up);
                viewFindViewById.getClass();
                return (ViewGroup) viewFindViewById;
            default:
                View viewFindViewById2 = statusBarViewProvider.getStatusBarContent().findViewById(R.id.status_bar_end_side_content);
                viewFindViewById2.getClass();
                return (ViewGroup) viewFindViewById2;
        }
    }
}
