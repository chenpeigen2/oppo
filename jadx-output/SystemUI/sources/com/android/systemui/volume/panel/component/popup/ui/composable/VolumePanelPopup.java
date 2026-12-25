package com.android.systemui.volume.panel.component.popup.ui.composable;

import android.app.Dialog;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelPopup {
    public static final Companion Companion = new Companion();
    private final SystemUIDialogFactory dialogFactory;
    private final DialogTransitionAnimator dialogTransitionAnimator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int calculateGravity(LayoutCoordinates layoutCoordinates, float f) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (LayoutCoordinatesKt.boundsInRoot(layoutCoordinates).m2848getBottomCenterF1C5BW0() >> 32));
            float f2 = f / 2.0f;
            if (fIntBitsToFloat < f2) {
                return 3;
            }
            return fIntBitsToFloat > f2 ? 5 : 1;
        }
    }

    public VolumePanelPopup(SystemUIDialogFactory systemUIDialogFactory, DialogTransitionAnimator dialogTransitionAnimator) {
        this.dialogFactory = systemUIDialogFactory;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void PopupComposable(com.android.systemui.statusbar.phone.SystemUIDialog r19, kotlin.jvm.functions.Function4 r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.popup.ui.composable.VolumePanelPopup.PopupComposable(com.android.systemui.statusbar.phone.SystemUIDialog, kotlin.jvm.functions.Function4, androidx.compose.runtime.Composer, int):void");
    }

    public final void show(Expandable expandable, int i, Function4 function4) {
        SystemUIDialogFactory systemUIDialogFactory = this.dialogFactory;
        Integer numValueOf = Integer.valueOf(i);
        VolumePanelPopup$$ExternalSyntheticLambda0 volumePanelPopup$$ExternalSyntheticLambda0 = new VolumePanelPopup$$ExternalSyntheticLambda0();
        volumePanelPopup$$ExternalSyntheticLambda0.f$0 = this;
        volumePanelPopup$$ExternalSyntheticLambda0.f$1 = function4;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, null, R.style.Theme_VolumePanel_Popup, false, numValueOf, null, false, ComposableLambdaKt.composableLambdaInstance(-231656736, true, volumePanelPopup$$ExternalSyntheticLambda0), AFConstants.ACTION_DEVICE_STATE_CHANGED);
        DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable != null ? expandable.dialogTransitionController(null) : null;
        if (controllerDialogTransitionController == null) {
            componentSystemUIDialogCreate$default.show();
            return;
        }
        TransitionAnimator.Companion.getClass();
        DialogTransitionAnimator dialogTransitionAnimator = this.dialogTransitionAnimator;
        DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
        dialogTransitionAnimator.show((Dialog) componentSystemUIDialogCreate$default, controllerDialogTransitionController, false);
    }

    public final void show(Expandable expandable, int i, Function3 function3, Function3 function32) {
        VolumePanelPopup$$ExternalSyntheticLambda1 volumePanelPopup$$ExternalSyntheticLambda1 = new VolumePanelPopup$$ExternalSyntheticLambda1();
        volumePanelPopup$$ExternalSyntheticLambda1.f$0 = function3;
        volumePanelPopup$$ExternalSyntheticLambda1.f$1 = function32;
        VarHandle.storeStoreFence();
        show(expandable, i, ComposableLambdaKt.composableLambdaInstance(887952208, true, volumePanelPopup$$ExternalSyntheticLambda1));
    }
}
