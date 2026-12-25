package com.android.systemui.headline.ui.compose;

import android.widget.ImageView;
import com.android.systemui.headline.ui.viewmodel.HeadlineItemContent;
import com.android.systemui.statusbar.pipeline.shared.ui.model.HeadlineItemImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadlineImplKt$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.invoke((HeadlineItemImpl) this.f$1);
                return Unit.INSTANCE;
            default:
                return (ImageView) this.f$0.invoke(((HeadlineItemContent.ImageViewItem) this.f$1).getIconKey());
        }
    }
}
