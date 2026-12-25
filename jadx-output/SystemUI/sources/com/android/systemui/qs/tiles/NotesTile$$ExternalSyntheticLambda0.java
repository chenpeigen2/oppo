package com.android.systemui.qs.tiles;

import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProvider;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotesTile$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotesTile f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ((QSTileConfigProvider) this.f$0.qsTileConfigProvider.get()).getConfig("notes");
    }
}
