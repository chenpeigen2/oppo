package com.android.wm.shell.windowdecor.viewholder;

import android.view.View;
import com.android.wm.shell.windowdecor.WindowDecorationActions;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullscreenHeaderViewHolder$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowDecorationActions f$0;
    public /* synthetic */ FullscreenHeaderViewHolder f$1;

    public /* synthetic */ FullscreenHeaderViewHolder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return FullscreenHeaderViewHolder._init_$lambda$0(this.f$0, this.f$1, (View) obj);
            case 1:
                return FullscreenHeaderViewHolder._init_$lambda$1(this.f$0, this.f$1, (View) obj);
            case 2:
                return FullscreenHeaderViewHolder._init_$lambda$2(this.f$0, this.f$1, (View) obj);
            default:
                return FullscreenHeaderViewHolder._init_$lambda$3(this.f$0, this.f$1, (View) obj);
        }
    }
}
