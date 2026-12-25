package com.oplus.flashback.settings.search;

import android.database.MatrixCursor;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SettingsSearchIndexablesProvider$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ SettingsSearchIndexablesProvider f$0;
    public /* synthetic */ MatrixCursor f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        SettingsSearchIndexablesProvider settingsSearchIndexablesProvider = this.f$0;
        MatrixCursor matrixCursor = this.f$1;
        if (obj == null) {
            SettingsSearchIndexablesProvider.queryNonIndexableKeys$lambda$1(settingsSearchIndexablesProvider, matrixCursor, null);
        } else {
            Status$$ExternalSyntheticBUOutline0.m();
        }
    }
}
