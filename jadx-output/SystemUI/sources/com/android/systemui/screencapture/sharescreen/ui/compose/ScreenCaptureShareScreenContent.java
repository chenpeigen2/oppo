package com.android.systemui.screencapture.sharescreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;
import com.android.systemui.screencapture.data.repository.ScreenCaptureDeviceStateRepository;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureShareScreenContent implements ScreenCaptureContent {
    private final ScreenCaptureDeviceStateRepository deviceStateRepository;
    private final Lazy largeShareScreenContent;
    private final Lazy smallShareScreenContent;

    public static ScreenCaptureContent $r8$lambda$8UL0hQr69Efd_8mM40_v3ZorNOY(ScreenCaptureShareScreenContent screenCaptureShareScreenContent, State state) {
        if (((Boolean) state.getValue()).booleanValue()) {
            Object obj = screenCaptureShareScreenContent.largeShareScreenContent.get();
            obj.getClass();
            return (ScreenCaptureContent) obj;
        }
        Object obj2 = screenCaptureShareScreenContent.smallShareScreenContent.get();
        obj2.getClass();
        return (ScreenCaptureContent) obj2;
    }

    public ScreenCaptureShareScreenContent(Lazy lazy, Lazy lazy2, ScreenCaptureDeviceStateRepository screenCaptureDeviceStateRepository) {
        this.largeShareScreenContent = lazy;
        this.smallShareScreenContent = lazy2;
        this.deviceStateRepository = screenCaptureDeviceStateRepository;
    }

    @Override // com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent
    public void Content(Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(329789795);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(this) : composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(329789795, i2, -1, "com.android.systemui.screencapture.sharescreen.ui.compose.ScreenCaptureShareScreenContent.Content (ScreenCaptureShareScreenContent.kt:39)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(this.deviceStateRepository.isLargeScreen(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            boolean zChanged = composerStartRestartGroup.changed(((Boolean) stateCollectAsStateWithLifecycle.getValue()).booleanValue());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                ScreenCaptureShareScreenContent$$ExternalSyntheticLambda0 screenCaptureShareScreenContent$$ExternalSyntheticLambda0 = new ScreenCaptureShareScreenContent$$ExternalSyntheticLambda0();
                screenCaptureShareScreenContent$$ExternalSyntheticLambda0.f$0 = this;
                screenCaptureShareScreenContent$$ExternalSyntheticLambda0.f$1 = stateCollectAsStateWithLifecycle;
                VarHandle.storeStoreFence();
                objRememberedValue = SnapshotStateKt.derivedStateOf(screenCaptureShareScreenContent$$ExternalSyntheticLambda0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ((ScreenCaptureContent) ((State) objRememberedValue).getValue()).Content(composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScreenCaptureShareScreenContent$$ExternalSyntheticLambda1 screenCaptureShareScreenContent$$ExternalSyntheticLambda1 = new ScreenCaptureShareScreenContent$$ExternalSyntheticLambda1();
            screenCaptureShareScreenContent$$ExternalSyntheticLambda1.f$0 = this;
            screenCaptureShareScreenContent$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(screenCaptureShareScreenContent$$ExternalSyntheticLambda1);
        }
    }
}
