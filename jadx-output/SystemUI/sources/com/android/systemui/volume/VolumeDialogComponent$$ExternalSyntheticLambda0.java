package com.android.systemui.volume;

import android.content.Intent;
import com.android.systemui.plugins.VolumeDialog;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class VolumeDialogComponent$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ VolumeDialog f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        VolumeDialog volumeDialog = this.f$0;
        Intent intent = VolumeDialogComponent.ZEN_SETTINGS;
        return volumeDialog;
    }
}
