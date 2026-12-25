package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import androidx.compose.ui.unit.IntSize;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$$ExternalSyntheticLambda13 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ScenarioDialogViewBinder$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((SnapshotMutableIntStateImpl) ((MutableIntState) obj2)).setIntValue((int) (((IntSize) obj).packedValue & 4294967295L));
                return Unit.INSTANCE;
            case 1:
                return (View) obj2;
            default:
                return LayoutInflater.from((Context) obj2).inflate(R.layout.scenario_dialog_header_layout, (ViewGroup) null);
        }
    }
}
