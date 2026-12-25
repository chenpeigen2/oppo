package com.android.systemui.qs.tiles;

import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.dialog.CastDetailsViewModel;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CastTile$$ExternalSyntheticLambda4 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ Consumer f$0;
    public /* synthetic */ CastDetailsViewModel f$1;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        this.f$0.accept(this.f$1);
        return false;
    }
}
