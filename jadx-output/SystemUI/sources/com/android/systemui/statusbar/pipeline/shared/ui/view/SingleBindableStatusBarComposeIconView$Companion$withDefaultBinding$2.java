package com.android.systemui.statusbar.pipeline.shared.ui.view;

import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2 implements ModernStatusBarViewBinding {
    public /* synthetic */ MutableStateFlow $decorTint;
    public /* synthetic */ MutableStateFlow $iconTint;
    public /* synthetic */ Ref$BooleanRef $isCollecting;
    public /* synthetic */ Ref$BooleanRef $shouldBeVisibleLatestVal;
    public /* synthetic */ SingleBindableStatusBarComposeIconView $view;
    public /* synthetic */ MutableStateFlow $visibilityState;

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public boolean getShouldIconBeVisible() {
        return this.$shouldBeVisibleLatestVal.element;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public final boolean isCollecting() {
        return this.$isCollecting.element;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public final void onDecorTintChanged(int i) {
        this.$decorTint.setValue(Integer.valueOf(i));
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public final void onIconTintChanged(int i, int i2) {
        SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView = this.$view;
        if ((-855638017 == singleBindableStatusBarComposeIconView.getLastBoundIconTint()) != (-855638017 == i)) {
            String slot = singleBindableStatusBarComposeIconView.getSlot();
            String hexString = Integer.toHexString(singleBindableStatusBarComposeIconView.getLastBoundIconTint());
            String hexString2 = Integer.toHexString(i);
            String hexString3 = Integer.toHexString(singleBindableStatusBarComposeIconView.getLastComposeTint());
            boolean z = this.$isCollecting.element;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("onIconTintChanged slot=", slot, " 0x", hexString, "->0x");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, hexString2, " compose=0x", hexString3, " collecting=");
            sbM.append(z);
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, SingleBindableStatusBarComposeIconView.TAG, sbM.toString(), null, 8);
        }
        singleBindableStatusBarComposeIconView.setLastBoundIconTint(i);
        this.$iconTint.setValue(Integer.valueOf(i));
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding
    public final void onVisibilityStateChanged(int i) {
        this.$visibilityState.setValue(Integer.valueOf(i));
    }
}
