package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SaveLocationDropdownKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Density f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$1.setValue(Dp.m4512boximpl(this.f$0.mo236toDpu2uoSUM((int) (((IntSize) obj).packedValue >> 32))));
        return Unit.INSTANCE;
    }
}
