package com.android.systemui.qs.tiles.impl.cell.domain.interactor;

import android.content.DialogInterface;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MobileDataTileUserActionInteractor$showEnableConfirmationDialog$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ MobileDataTileUserActionInteractor this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        MobileConnectionRepository dataRepo = this.this$0.getDataRepo();
        if (dataRepo != null) {
            dataRepo.setDataEnabled(true);
        }
    }
}
