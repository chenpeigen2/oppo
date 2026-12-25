package com.android.systemui.dreams.ui.compose;

import android.util.Log;
import androidx.compose.material3.SheetState;
import androidx.compose.runtime.MutableState;
import com.android.systemui.dreams.ui.viewmodel.DreamSetupEvent;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DreamSetupScreenKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ SheetState f$2;
    public /* synthetic */ Function1 f$3;

    public /* synthetic */ DreamSetupScreenKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                MutableState mutableState = this.f$0;
                CoroutineScope coroutineScope = (CoroutineScope) this.f$1;
                SheetState sheetState = this.f$2;
                Function1 function1 = this.f$3;
                DreamSetupEvent dreamSetupEvent = (DreamSetupEvent) obj;
                if (!((Boolean) mutableState.getValue()).booleanValue()) {
                    Log.d("DreamSetupScreen", "Exit requested with event: " + dreamSetupEvent + ". Starting exit process.");
                    mutableState.setValue(Boolean.TRUE);
                    Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, null, null, new DreamSetupScreenKt$DreamSetupScreen$animateAndExit$1$1$1(sheetState, null), 3);
                    DreamSetupScreenKt$$ExternalSyntheticLambda1 dreamSetupScreenKt$$ExternalSyntheticLambda1 = new DreamSetupScreenKt$$ExternalSyntheticLambda1(1);
                    dreamSetupScreenKt$$ExternalSyntheticLambda1.f$2 = sheetState;
                    dreamSetupScreenKt$$ExternalSyntheticLambda1.f$3 = function1;
                    dreamSetupScreenKt$$ExternalSyntheticLambda1.f$1 = dreamSetupEvent;
                    dreamSetupScreenKt$$ExternalSyntheticLambda1.f$0 = mutableState;
                    VarHandle.storeStoreFence();
                    jobLaunch$default.invokeOnCompletion(dreamSetupScreenKt$$ExternalSyntheticLambda1);
                }
                break;
            default:
                SheetState sheetState2 = this.f$2;
                Function1 function12 = this.f$3;
                DreamSetupEvent dreamSetupEvent2 = (DreamSetupEvent) this.f$1;
                MutableState mutableState2 = this.f$0;
                if (sheetState2.isVisible()) {
                    Log.w("DreamSetupScreen", "Exit animation interrupted. Resetting guard.");
                    mutableState2.setValue(Boolean.FALSE);
                } else {
                    function12.invoke(dreamSetupEvent2);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
