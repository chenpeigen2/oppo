package com.oplus.systemui.plugins.qs.customize.data.repo;

import java.util.Collection;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ISepTileConfigCtrlB {
    Object addTilesNonLoc(Collection<String> collection, int i, boolean z, Continuation continuation);

    Object dragItem(int i, int i2, boolean z, Continuation continuation);
}
