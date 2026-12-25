package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.model.SpanSize;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ISepTileConfigCtrlA {
    Object addTileWithLoc(String str, int i, Loc loc, SpanSize spanSize, boolean z, Continuation continuation);

    Object changeGridInfo(int i, int i2, Continuation continuation);

    Object clipSize(String str, SpanSize spanSize, Continuation continuation);

    Object deform(int i, SpanSize spanSize, boolean z, Continuation continuation);

    Object dragItem(int i, Loc loc, boolean z, Continuation continuation);

    Object removeEmptyPage(Continuation continuation);
}
