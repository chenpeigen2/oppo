package com.android.systemui.development.ui.compose;

import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.development.ui.viewmodel.BuildNumberViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BuildNumberKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ BuildNumberViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                String str = (String) this.f$0;
                BuildNumberViewModel buildNumberViewModel = this.f$1;
                BuildNumberKt$$ExternalSyntheticLambda2 buildNumberKt$$ExternalSyntheticLambda2 = new BuildNumberKt$$ExternalSyntheticLambda2(1);
                buildNumberKt$$ExternalSyntheticLambda2.f$0 = buildNumberViewModel;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.onLongClick((SemanticsPropertyReceiver) obj, str, buildNumberKt$$ExternalSyntheticLambda2);
                break;
            default:
                HapticFeedback hapticFeedback = (HapticFeedback) this.f$0;
                BuildNumberViewModel buildNumberViewModel2 = this.f$1;
                ((PlatformHapticFeedback) hapticFeedback).m3365performHapticFeedbackCdsT49E(HapticFeedbackType.Companion.m3357getLongPress5zf0vsI());
                buildNumberViewModel2.onBuildNumberLongPress();
                break;
        }
        return Unit.INSTANCE;
    }
}
