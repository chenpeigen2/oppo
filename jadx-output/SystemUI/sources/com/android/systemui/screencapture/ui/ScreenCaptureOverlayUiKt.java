package com.android.systemui.screencapture.ui;

import android.graphics.Region;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.screencapture.record.camera.ui.viewmodel.ScreenCaptureCameraTransformationViewModel;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ScreenCaptureOverlayUiKt {
    public static final long outsideRegionUpdateSampleDuration;

    static {
        Duration.Companion companion = Duration.Companion;
        outsideRegionUpdateSampleDuration = DurationKt.toDuration(200, DurationUnit.MILLISECONDS);
    }

    public static final void ConditionalLaunchedEffect(boolean z, Function1 function1, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-195679756);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function1) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-195679756, i2, -1, "com.android.systemui.screencapture.ui.ConditionalLaunchedEffect (ScreenCaptureOverlayUi.kt:333)");
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            int i3 = i2 & 14;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(function1) | (i3 == 4);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ScreenCaptureOverlayUiKt$ConditionalLaunchedEffect$1$1(null, function1, z);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) objRememberedValue, composerStartRestartGroup, i3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScreenCaptureOverlayUiKt$$ExternalSyntheticLambda4 screenCaptureOverlayUiKt$$ExternalSyntheticLambda4 = new ScreenCaptureOverlayUiKt$$ExternalSyntheticLambda4();
            screenCaptureOverlayUiKt$$ExternalSyntheticLambda4.f$0 = z;
            screenCaptureOverlayUiKt$$ExternalSyntheticLambda4.f$1 = function1;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(screenCaptureOverlayUiKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LightLaunchedEffect(java.lang.Object r6, java.lang.Object r7, kotlin.jvm.functions.Function0 r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            r0 = 442418882(0x1a5ec6c2, float:4.606908E-23)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            boolean r1 = r9.changedInstance(r6)
            if (r1 == 0) goto Lf
            r1 = 4
            goto L10
        Lf:
            r1 = 2
        L10:
            r10 = r10 | r1
            boolean r1 = r9.changedInstance(r7)
            if (r1 == 0) goto L1a
            r1 = 32
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r10 = r10 | r1
            boolean r1 = r9.changedInstance(r8)
            r2 = 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L27
            r1 = r2
            goto L29
        L27:
            r1 = 128(0x80, float:1.8E-43)
        L29:
            r10 = r10 | r1
            r1 = r10 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            r4 = 0
            r5 = 1
            if (r1 == r3) goto L34
            r1 = r5
            goto L35
        L34:
            r1 = r4
        L35:
            r3 = r10 & 1
            boolean r1 = r9.shouldExecute(r1, r3)
            if (r1 == 0) goto L7b
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L49
            r1 = -1
            java.lang.String r3 = "com.android.systemui.screencapture.ui.LightLaunchedEffect (ScreenCaptureOverlayUi.kt:342)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r1, r3)
        L49:
            r0 = r10 & 896(0x380, float:1.256E-42)
            if (r0 != r2) goto L4e
            goto L4f
        L4e:
            r5 = r4
        L4f:
            java.lang.Object r0 = r9.rememberedValue()
            if (r5 != 0) goto L5d
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L6a
        L5d:
            com.android.systemui.screencapture.ui.ScreenCaptureOverlayUiKt$$ExternalSyntheticLambda2 r0 = new com.android.systemui.screencapture.ui.ScreenCaptureOverlayUiKt$$ExternalSyntheticLambda2
            r0.<init>(r4)
            r0.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r0)
        L6a:
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r10 = r10 & 126(0x7e, float:1.77E-43)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r6, r7, r0, r9, r10)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L7e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L7e
        L7b:
            r9.skipToGroupEnd()
        L7e:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto L95
            com.android.systemui.screencapture.ui.ScreenCaptureOverlayUiKt$$ExternalSyntheticLambda3 r10 = new com.android.systemui.screencapture.ui.ScreenCaptureOverlayUiKt$$ExternalSyntheticLambda3
            r10.<init>()
            r10.f$0 = r6
            r10.f$1 = r7
            r10.f$2 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r10)
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.ui.ScreenCaptureOverlayUiKt.LightLaunchedEffect(java.lang.Object, java.lang.Object, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public static final void fillTouchableRegionInto(ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel, Region region, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(195843261);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(screenCaptureCameraTransformationViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(region) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(195843261, i2, -1, "com.android.systemui.screencapture.ui.fillTouchableRegionInto (ScreenCaptureOverlayUi.kt:289)");
            }
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(screenCaptureCameraTransformationViewModel) | composerStartRestartGroup.changedInstance(region);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ScreenCaptureOverlayUiKt$fillTouchableRegionInto$1$1(screenCaptureCameraTransformationViewModel, region, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(screenCaptureCameraTransformationViewModel, region, (Function2) objRememberedValue, composerStartRestartGroup, i2 & 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScreenCaptureOverlayUiKt$$ExternalSyntheticLambda0 screenCaptureOverlayUiKt$$ExternalSyntheticLambda0 = new ScreenCaptureOverlayUiKt$$ExternalSyntheticLambda0();
            screenCaptureOverlayUiKt$$ExternalSyntheticLambda0.f$0 = screenCaptureCameraTransformationViewModel;
            screenCaptureOverlayUiKt$$ExternalSyntheticLambda0.f$1 = region;
            screenCaptureOverlayUiKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(screenCaptureOverlayUiKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void onUiBoundsChangedWithInsets(ScreenCaptureCameraTransformationViewModel screenCaptureCameraTransformationViewModel, Rect rect, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1545637807);
        int i2 = (composerStartRestartGroup.changedInstance(screenCaptureCameraTransformationViewModel) ? 4 : 2) | i | (composerStartRestartGroup.changed(rect) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1545637807, i2, -1, "com.android.systemui.screencapture.ui.onUiBoundsChangedWithInsets (ScreenCaptureOverlayUi.kt:301)");
            }
            WindowInsets safeGestures = WindowInsets_androidKt.getSafeGestures(WindowInsets.Companion, composerStartRestartGroup, 6);
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            LayoutDirection layoutDirection = (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalLayoutDirection());
            Object[] objArr = {screenCaptureCameraTransformationViewModel, density, layoutDirection, rect, safeGestures};
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(screenCaptureCameraTransformationViewModel) | ((i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 32) | composerStartRestartGroup.changed(safeGestures) | composerStartRestartGroup.changed(density) | composerStartRestartGroup.changed(layoutDirection.ordinal());
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                ScreenCaptureOverlayUiKt$onUiBoundsChangedWithInsets$1$1 screenCaptureOverlayUiKt$onUiBoundsChangedWithInsets$1$1 = new ScreenCaptureOverlayUiKt$onUiBoundsChangedWithInsets$1$1(screenCaptureCameraTransformationViewModel, rect, safeGestures, density, layoutDirection, null);
                composerStartRestartGroup.updateRememberedValue(screenCaptureOverlayUiKt$onUiBoundsChangedWithInsets$1$1);
                objRememberedValue = screenCaptureOverlayUiKt$onUiBoundsChangedWithInsets$1$1;
            }
            EffectsKt.LaunchedEffect(objArr, (Function2) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScreenCaptureOverlayUiKt$$ExternalSyntheticLambda1 screenCaptureOverlayUiKt$$ExternalSyntheticLambda1 = new ScreenCaptureOverlayUiKt$$ExternalSyntheticLambda1();
            screenCaptureOverlayUiKt$$ExternalSyntheticLambda1.f$0 = screenCaptureCameraTransformationViewModel;
            screenCaptureOverlayUiKt$$ExternalSyntheticLambda1.f$1 = rect;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(screenCaptureOverlayUiKt$$ExternalSyntheticLambda1);
        }
    }
}
