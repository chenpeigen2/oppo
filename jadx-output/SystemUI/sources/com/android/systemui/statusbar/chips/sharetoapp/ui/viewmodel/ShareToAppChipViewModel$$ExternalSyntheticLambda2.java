package com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel;

import android.content.Context;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel;
import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShareToAppChipViewModel$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShareToAppChipViewModel f$0;
    public /* synthetic */ ProjectionChipModel.Projecting f$1;

    public /* synthetic */ ShareToAppChipViewModel$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ShareToAppChipViewModel shareToAppChipViewModel = this.f$0;
                ProjectionChipModel.Projecting projecting = this.f$1;
                ShareToAppChipViewModel.Companion companion = ShareToAppChipViewModel.Companion;
                return shareToAppChipViewModel.createGenericShareToAppDialogDelegate((Context) obj, projecting);
            default:
                ShareToAppChipViewModel shareToAppChipViewModel2 = this.f$0;
                ProjectionChipModel.Projecting projecting2 = this.f$1;
                ShareToAppChipViewModel.Companion companion2 = ShareToAppChipViewModel.Companion;
                return shareToAppChipViewModel2.createShareScreenToAppDialogDelegate((Context) obj, projecting2);
        }
    }
}
