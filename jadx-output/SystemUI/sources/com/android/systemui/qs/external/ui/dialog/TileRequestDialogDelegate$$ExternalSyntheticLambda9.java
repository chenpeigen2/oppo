package com.android.systemui.qs.external.ui.dialog;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileRequestDialogDelegate$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((MutableState) obj).setValue(Boolean.FALSE);
                return Unit.INSTANCE;
            case 1:
                ((MutableState) obj).setValue(Boolean.TRUE);
                return Unit.INSTANCE;
            case 2:
                ((MutableState) obj).setValue(Boolean.TRUE);
                return Unit.INSTANCE;
            case 3:
                ((MutableState) obj).setValue(Boolean.FALSE);
                return Unit.INSTANCE;
            default:
                ((Function0) obj).invoke();
                return Boolean.TRUE;
        }
    }
}
