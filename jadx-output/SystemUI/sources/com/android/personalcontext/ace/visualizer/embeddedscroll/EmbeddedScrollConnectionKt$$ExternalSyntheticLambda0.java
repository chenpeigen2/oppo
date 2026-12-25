package com.android.personalcontext.ace.visualizer.embeddedscroll;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import com.android.personalcontext.ace.common.EmbeddedScrollEvent;
import com.android.personalcontext.ace.common.EmbeddedScrollEventType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EmbeddedScrollConnectionKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ MutableState f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        Function1 function1 = this.f$1;
        MutableState mutableState = this.f$2;
        MutableState mutableState2 = this.f$3;
        Offset offset = (Offset) obj;
        if (((LockedAxis) mutableState.getValue()) == LockedAxis.Undecided) {
            mutableState.setValue(EmbeddedScrollConnectionKt.m5301getPrimaryAxis3MmeM6k(i, offset.packedValue));
            if (((LockedAxis) mutableState2.getValue()) != ((LockedAxis) mutableState.getValue())) {
                function1.invoke(new EmbeddedScrollEvent(EmbeddedScrollEventType.SCROLL_START, ((LockedAxis) mutableState.getValue()).getAxis(), 0.0f, 0.0f, 12));
                mutableState2.setValue((LockedAxis) mutableState.getValue());
            }
        }
        long jM5299clampToAxis3MmeM6k = EmbeddedScrollConnectionKt.m5299clampToAxis3MmeM6k(offset.packedValue, (LockedAxis) mutableState.getValue());
        if (!EmbeddedScrollConnectionKt.m5302isEmptyk4lQ0M(jM5299clampToAxis3MmeM6k)) {
            function1.invoke(new EmbeddedScrollEvent(EmbeddedScrollEventType.SCROLL_DELTA, 0, Float.intBitsToFloat((int) (jM5299clampToAxis3MmeM6k >> 32)), Float.intBitsToFloat((int) (jM5299clampToAxis3MmeM6k & 4294967295L)), 2));
        }
        return Unit.INSTANCE;
    }
}
