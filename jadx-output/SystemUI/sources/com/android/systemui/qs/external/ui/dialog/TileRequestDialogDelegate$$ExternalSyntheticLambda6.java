package com.android.systemui.qs.external.ui.dialog;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileRequestDialogDelegate$$ExternalSyntheticLambda6 implements Function0 {
    public /* synthetic */ TileRequestDialogDelegate f$0;
    public /* synthetic */ SystemUIDialog f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TileRequestDialogDelegate tileRequestDialogDelegate = this.f$0;
        return tileRequestDialogDelegate.tileRequestDialogViewModelFactory.create(this.f$1.getContext(), tileRequestDialogDelegate.tileData);
    }
}
