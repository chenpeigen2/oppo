package com.android.systemui.securelockdevice.ui.composable;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import com.android.systemui.R;
import com.android.systemui.biometrics.ui.PromptIconState;
import com.android.systemui.deviceentry.ui.binder.UdfpsAccessibilityOverlayBinder;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlay;
import com.android.systemui.deviceentry.ui.viewmodel.AlternateBouncerUdfpsAccessibilityOverlayViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SecureLockDeviceBiometricAuthContentKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                UdfpsAccessibilityOverlay udfpsAccessibilityOverlay = new UdfpsAccessibilityOverlay((Context) obj, null);
                udfpsAccessibilityOverlay.setId(R.id.udfps_accessibility_overlay);
                UdfpsAccessibilityOverlayBinder.bind(udfpsAccessibilityOverlay, (AlternateBouncerUdfpsAccessibilityOverlayViewModel) obj2);
                break;
            case 1:
                ((ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj)).setRotationZ(((PromptIconState) obj2).getRotation());
                break;
            default:
                ((MutableState) obj2).setValue((LayoutCoordinates) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
