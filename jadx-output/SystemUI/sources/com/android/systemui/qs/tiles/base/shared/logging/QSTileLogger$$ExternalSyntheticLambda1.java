package com.android.systemui.qs.tiles.base.shared.logging;

import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSTileLogger$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return CursorUtil$$ExternalSyntheticOutline0.m("tile ", ((LogMessage) obj).getStr1(), ": rejected by policy, restriction: ", this.f$0);
    }
}
