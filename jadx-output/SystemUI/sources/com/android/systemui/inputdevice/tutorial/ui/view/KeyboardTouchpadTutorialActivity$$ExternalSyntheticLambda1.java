package com.android.systemui.inputdevice.tutorial.ui.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyboardTouchpadTutorialActivity f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;

    public /* synthetic */ KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                KeyboardTouchpadTutorialActivity keyboardTouchpadTutorialActivity = this.f$0;
                boolean z = this.f$1;
                boolean z2 = this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                KeyboardTouchpadTutorialActivity.Companion companion = KeyboardTouchpadTutorialActivity.Companion;
                int i = 1;
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1102336700, iIntValue, -1, "com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity.onCreate.<anonymous> (KeyboardTouchpadTutorialActivity.kt:102)");
                    }
                    KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1 keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1 = new KeyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1(i);
                    keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1.f$0 = keyboardTouchpadTutorialActivity;
                    keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1.f$1 = z;
                    keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1.f$2 = z2;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(-93451470, true, keyboardTouchpadTutorialActivity$$ExternalSyntheticLambda1, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                return KeyboardTouchpadTutorialActivity.$r8$lambda$ysRVQlqP79W_TPQ9fYT2ZEleQtQ(this.f$0, this.f$1, this.f$2, (Composer) obj, ((Integer) obj2).intValue());
        }
    }
}
