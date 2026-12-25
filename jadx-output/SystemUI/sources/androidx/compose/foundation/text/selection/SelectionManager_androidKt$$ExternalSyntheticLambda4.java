package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.PlatformMagnifierFactory;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import com.android.wm.shell.common.SchedUtil;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SelectionManager_androidKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Density f$0;
    public /* synthetic */ MutableState f$1;

    public /* synthetic */ SelectionManager_androidKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Density density = this.f$0;
                MutableState mutableState = this.f$1;
                Modifier.Companion companion = Modifier.Companion;
                SelectionManager_androidKt$$ExternalSyntheticLambda8 selectionManager_androidKt$$ExternalSyntheticLambda8 = new SelectionManager_androidKt$$ExternalSyntheticLambda8();
                selectionManager_androidKt$$ExternalSyntheticLambda8.f$0 = (Function0) obj;
                VarHandle.storeStoreFence();
                SelectionManager_androidKt$$ExternalSyntheticLambda4 selectionManager_androidKt$$ExternalSyntheticLambda4 = new SelectionManager_androidKt$$ExternalSyntheticLambda4(1);
                selectionManager_androidKt$$ExternalSyntheticLambda4.f$0 = density;
                selectionManager_androidKt$$ExternalSyntheticLambda4.f$1 = mutableState;
                VarHandle.storeStoreFence();
                return Magnifier_androidKt.m183magnifierjPUL71Q$default(companion, selectionManager_androidKt$$ExternalSyntheticLambda8, null, selectionManager_androidKt$$ExternalSyntheticLambda4, 0.0f, true, 0L, 0.0f, 0.0f, false, PlatformMagnifierFactory.Companion.getForCurrentPlatform(), SchedUtil.EVENT_WMSHELL_ANIM_UAH);
            default:
                Density density2 = this.f$0;
                DpSize dpSize = (DpSize) obj;
                this.f$1.setValue(IntSize.m4573boximpl((density2.mo233roundToPx0680j_4(DpSize.m4542getWidthD9Ej5fM(dpSize.packedValue)) << 32) | (density2.mo233roundToPx0680j_4(DpSize.m4540getHeightD9Ej5fM(dpSize.packedValue)) & 4294967295L)));
                return Unit.INSTANCE;
        }
    }
}
