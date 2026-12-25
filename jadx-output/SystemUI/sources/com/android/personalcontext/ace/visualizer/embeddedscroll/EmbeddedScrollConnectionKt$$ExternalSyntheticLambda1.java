package com.android.personalcontext.ace.visualizer.embeddedscroll;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.Velocity;
import com.android.personalcontext.ace.common.EmbeddedScrollEvent;
import com.android.personalcontext.ace.common.EmbeddedScrollEventType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EmbeddedScrollConnectionKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        MutableState mutableState = this.f$1;
        MutableState mutableState2 = this.f$2;
        long jM5300clampToAxissFctU = EmbeddedScrollConnectionKt.m5300clampToAxissFctU(((Velocity) obj).packedValue, (LockedAxis) mutableState.getValue());
        function1.invoke(new EmbeddedScrollEvent(EmbeddedScrollEventType.SCROLL_STOP, 0, Velocity.m4602getXimpl(jM5300clampToAxissFctU), Velocity.m4603getYimpl(jM5300clampToAxissFctU), 2));
        mutableState.setValue(LockedAxis.Undecided);
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }
}
