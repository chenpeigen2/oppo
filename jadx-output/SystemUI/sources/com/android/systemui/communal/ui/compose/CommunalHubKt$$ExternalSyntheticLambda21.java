package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.unit.IntSize;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda21 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MutableState mutableState = this.f$0;
        switch (i) {
            case 0:
                mutableState.setValue((IntSize) obj);
                break;
            case 1:
                mutableState.setValue((LayoutCoordinates) obj);
                break;
            case 2:
                mutableState.setValue((LayoutCoordinates) obj);
                break;
            case 3:
                mutableState.setValue((LayoutCoordinates) obj);
                break;
            case 4:
                mutableState.setValue(Offset.m2828boximpl(((Offset) obj).packedValue));
                break;
            default:
                Float f = (Float) obj;
                f.floatValue();
                mutableState.setValue(f);
                break;
        }
        return Unit.INSTANCE;
    }
}
