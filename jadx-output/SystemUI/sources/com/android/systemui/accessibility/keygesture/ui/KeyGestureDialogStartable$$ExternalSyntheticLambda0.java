package com.android.systemui.accessibility.keygesture.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo;
import com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyGestureDialogStartable$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ KeyGestureConfirmInfo f$0;
    public /* synthetic */ KeyGestureDialogStartable f$1;
    public /* synthetic */ KeyGestureDialogStartable.BaseDialogDelegate f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyGestureConfirmInfo keyGestureConfirmInfo = this.f$0;
        KeyGestureDialogStartable keyGestureDialogStartable = this.f$1;
        KeyGestureDialogStartable.BaseDialogDelegate baseDialogDelegate = this.f$2;
        SystemUIDialog systemUIDialog = (SystemUIDialog) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        KeyGestureDialogStartable.Companion companion = KeyGestureDialogStartable.Companion;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1542659854, iIntValue, -1, "com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.createDialog.<anonymous> (KeyGestureDialogStartable.kt:267)");
        }
        KeyGestureDialogStartable$$ExternalSyntheticLambda1 keyGestureDialogStartable$$ExternalSyntheticLambda1 = new KeyGestureDialogStartable$$ExternalSyntheticLambda1();
        keyGestureDialogStartable$$ExternalSyntheticLambda1.f$0 = keyGestureConfirmInfo;
        keyGestureDialogStartable$$ExternalSyntheticLambda1.f$1 = keyGestureDialogStartable;
        keyGestureDialogStartable$$ExternalSyntheticLambda1.f$2 = baseDialogDelegate;
        keyGestureDialogStartable$$ExternalSyntheticLambda1.f$3 = systemUIDialog;
        VarHandle.storeStoreFence();
        PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(1723838040, true, keyGestureDialogStartable$$ExternalSyntheticLambda1, composer, 54), composer, 48, 1);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
