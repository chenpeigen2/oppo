package com.android.systemui.accessibility.keygesture.ui;

import android.R;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import com.android.compose.dialog.AlertDialogContentKt;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo;
import com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyGestureDialogStartable$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ KeyGestureConfirmInfo f$0;
    public /* synthetic */ KeyGestureDialogStartable f$1;
    public /* synthetic */ KeyGestureDialogStartable.BaseDialogDelegate f$2;
    public /* synthetic */ SystemUIDialog f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        KeyGestureConfirmInfo keyGestureConfirmInfo = this.f$0;
        KeyGestureDialogStartable keyGestureDialogStartable = this.f$1;
        KeyGestureDialogStartable.BaseDialogDelegate baseDialogDelegate = this.f$2;
        SystemUIDialog systemUIDialog = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        KeyGestureDialogStartable.Companion companion = KeyGestureDialogStartable.Companion;
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1723838040, iIntValue, -1, "com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.createDialog.<anonymous>.<anonymous> (KeyGestureDialogStartable.kt:268)");
            }
            composer.startReplaceGroup(-1249012839);
            boolean zBooleanResource = PrimitiveResources_androidKt.booleanResource(R.bool.config_guestUserAllowEphemeralStateChange, composer, 6);
            composer.endReplaceGroup();
            KeyGestureDialogStartable$$ExternalSyntheticLambda2 keyGestureDialogStartable$$ExternalSyntheticLambda2 = new KeyGestureDialogStartable$$ExternalSyntheticLambda2();
            keyGestureDialogStartable$$ExternalSyntheticLambda2.f$0 = keyGestureConfirmInfo;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1731008138, true, keyGestureDialogStartable$$ExternalSyntheticLambda2, composer, 54);
            KeyGestureDialogStartable$$ExternalSyntheticLambda3 keyGestureDialogStartable$$ExternalSyntheticLambda3 = new KeyGestureDialogStartable$$ExternalSyntheticLambda3(0);
            keyGestureDialogStartable$$ExternalSyntheticLambda3.f$0 = keyGestureDialogStartable;
            keyGestureDialogStartable$$ExternalSyntheticLambda3.f$1 = keyGestureConfirmInfo;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-159773355, true, keyGestureDialogStartable$$ExternalSyntheticLambda3, composer, 54);
            KeyGestureDialogStartable$$ExternalSyntheticLambda4 keyGestureDialogStartable$$ExternalSyntheticLambda4 = new KeyGestureDialogStartable$$ExternalSyntheticLambda4();
            keyGestureDialogStartable$$ExternalSyntheticLambda4.f$0 = zBooleanResource;
            keyGestureDialogStartable$$ExternalSyntheticLambda4.f$1 = baseDialogDelegate;
            keyGestureDialogStartable$$ExternalSyntheticLambda4.f$2 = keyGestureConfirmInfo;
            keyGestureDialogStartable$$ExternalSyntheticLambda4.f$3 = systemUIDialog;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(258963698, true, keyGestureDialogStartable$$ExternalSyntheticLambda4, composer, 54);
            KeyGestureDialogStartable$$ExternalSyntheticLambda5 keyGestureDialogStartable$$ExternalSyntheticLambda5 = new KeyGestureDialogStartable$$ExternalSyntheticLambda5();
            keyGestureDialogStartable$$ExternalSyntheticLambda5.f$0 = zBooleanResource;
            keyGestureDialogStartable$$ExternalSyntheticLambda5.f$1 = systemUIDialog;
            keyGestureDialogStartable$$ExternalSyntheticLambda5.f$2 = baseDialogDelegate;
            VarHandle.storeStoreFence();
            AlertDialogContentKt.m4933AlertDialogContentHXNGIdc(composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, null, null, composableLambdaRememberComposableLambda3, ComposableLambdaKt.rememberComposableLambda(1830198481, true, keyGestureDialogStartable$$ExternalSyntheticLambda5, composer, 54), null, 0.0f, 0.0f, composer, 221238, 460);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
