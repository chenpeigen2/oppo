package com.android.systemui.headline.ui.viewmodel;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.statusbar.pipeline.shared.ui.model.HeadlineItemImpl;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MutableHeadlineViewModelImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MutableHeadlineViewModelImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(MutableHeadlineViewModelImpl.$r8$lambda$pznTjMNwwNjFCmCKtAfYiof2S4Q((MutableHeadlineViewModelImpl) obj2, (SceneKey) obj));
            case 1:
                ((MutableHeadlineViewModelImpl) obj2).pruneItems();
                return Unit.INSTANCE;
            case 2:
                ((MutableHeadlineViewModelImpl) obj2).pruneItems();
                return Unit.INSTANCE;
            default:
                return Boolean.valueOf(((Set) obj2).contains(new HeadlineItemKey(((HeadlineItemImpl) ((HeadlineItem) obj)).mo5799getKeyZHqxNPE())));
        }
    }
}
