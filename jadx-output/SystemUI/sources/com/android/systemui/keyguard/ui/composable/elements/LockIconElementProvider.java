package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import com.android.compose.animation.scene.ElementContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.R;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.flags.Flags;
import com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryBackgroundViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryForegroundViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.TouchHandlingViewLogger;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.shared.customization.data.SensorLocation;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.google.android.msdl.domain.MSDLPlayer;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockIconElementProvider implements LockscreenElementProvider {
    public static final Companion Companion = new Companion();
    private static final String TAG = "LockSection";
    private final CoroutineScope applicationScope;
    private final Context context;
    private final Lazy deviceEntryBackgroundViewModel;
    private final Lazy deviceEntryForegroundViewModel;
    private final Lazy deviceEntryIconViewModel;
    private final kotlin.Lazy elements$delegate;
    private final Lazy falsingManager;
    private final FeatureFlagsClassic featureFlags;
    private final LogBuffer logBuffer;
    private final CoroutineDispatcher mainDispatcher;
    private final Lazy msdlPlayer;
    private final Lazy vibratorHelper;
    private final WindowManager windowManager;
    private final WindowRootViewBlurInteractor windowRootViewBlurInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* renamed from: $r8$lambda$WGMaglVR5NCiWpc1SG-dO217jqY, reason: not valid java name */
    public static IntRect m6033$r8$lambda$WGMaglVR5NCiWpc1SGdO217jqY(Rect rect, LockIconElementProvider lockIconElementProvider, int i, State state, State state2) {
        float systemWindowInsetRight = rect.right;
        if (lockIconElementProvider.featureFlags.isEnabled(Flags.LOCKSCREEN_ENABLE_LANDSCAPE)) {
            WindowInsets windowInsets = lockIconElementProvider.windowManager.getCurrentWindowMetrics().getWindowInsets();
            systemWindowInsetRight -= windowInsets.getSystemWindowInsetRight() + windowInsets.getSystemWindowInsetLeft();
        }
        SensorLocation sensorLocation = (SensorLocation) state.getValue();
        if (((Boolean) state2.getValue()).booleanValue() && sensorLocation != null) {
            return IntRectKt.m4572IntRectar5cAso((Math.round(sensorLocation.getCenterY()) & 4294967295L) | (Math.round(sensorLocation.getCenterX()) << 32), (int) sensorLocation.getRadius());
        }
        return IntRectKt.m4572IntRectar5cAso((((int) (rect.bottom - ((i + r10) * r8))) & 4294967295L) | (((int) (systemWindowInsetRight / 2.0f)) << 32), (int) (((int) ((DisplayMetrics.DENSITY_DEVICE_STABLE / 160.0f) * 36.0f)) * ((DeviceEntryIconViewModel) lockIconElementProvider.deviceEntryIconViewModel.get()).getScaleFactor()));
    }

    public static DeviceEntryIconView $r8$lambda$nu89Ld3_5FO93mEvKPgA8ipyZNc(LockIconElementProvider lockIconElementProvider, Function1 function1, Color color, Context context) {
        DeviceEntryIconView deviceEntryIconView = new DeviceEntryIconView(context, null, 0, new TouchHandlingViewLogger(lockIconElementProvider.logBuffer, TAG), 4);
        deviceEntryIconView.setId(R.id.device_entry_icon_view);
        function1.invoke(DeviceEntryIconViewBinder.m6027bindqoVKn5M(lockIconElementProvider.applicationScope, lockIconElementProvider.mainDispatcher, lockIconElementProvider.windowRootViewBlurInteractor, deviceEntryIconView, (DeviceEntryIconViewModel) lockIconElementProvider.deviceEntryIconViewModel.get(), (DeviceEntryForegroundViewModel) lockIconElementProvider.deviceEntryForegroundViewModel.get(), (DeviceEntryBackgroundViewModel) lockIconElementProvider.deviceEntryBackgroundViewModel.get(), (FalsingManager) lockIconElementProvider.falsingManager.get(), (VibratorHelper) lockIconElementProvider.vibratorHelper.get(), (MSDLPlayer) lockIconElementProvider.msdlPlayer.get(), color));
        return deviceEntryIconView;
    }

    public LockIconElementProvider(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, WindowManager windowManager, WindowRootViewBlurInteractor windowRootViewBlurInteractor, FeatureFlagsClassic featureFlagsClassic, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, LogBuffer logBuffer) {
        this.context = context;
        this.applicationScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.windowManager = windowManager;
        this.windowRootViewBlurInteractor = windowRootViewBlurInteractor;
        this.featureFlags = featureFlagsClassic;
        this.deviceEntryIconViewModel = lazy;
        this.deviceEntryForegroundViewModel = lazy2;
        this.deviceEntryBackgroundViewModel = lazy3;
        this.falsingManager = lazy4;
        this.vibratorHelper = lazy5;
        this.msdlPlayer = lazy6;
        this.logBuffer = logBuffer;
        LockIconElementProvider$$ExternalSyntheticLambda4 lockIconElementProvider$$ExternalSyntheticLambda4 = new LockIconElementProvider$$ExternalSyntheticLambda4();
        lockIconElementProvider$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(lockIconElementProvider$$ExternalSyntheticLambda4);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: LockIcon-ZLcQsz0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m6034LockIconZLcQsz0(androidx.compose.ui.Modifier r19, androidx.compose.ui.graphics.Color r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.LockIconElementProvider.m6034LockIconZLcQsz0(androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Color, androidx.compose.runtime.Composer, int, int):void");
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<LockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class LockIconElement implements LockscreenElement {
        private final Context context;
        private final ElementKey key = LockscreenElementKeys.INSTANCE.getLockIcon();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public LockIconElement() {
            this.context = LockIconElementProvider.this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public void LockscreenElement(LockscreenScope<? extends ElementContentScope> lockscreenScope, Composer composer, int i) {
            Composer composerStartRestartGroup = composer.startRestartGroup(1694410371);
            int i2 = i & 1;
            if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1694410371, i, -1, "com.android.systemui.keyguard.ui.composable.elements.LockIconElementProvider.LockIconElement.LockscreenElement (LockIconElementProvider.kt:99)");
                }
                LockIconElementProvider.this.m6034LockIconZLcQsz0(null, null, composerStartRestartGroup, 0, 3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                LockIconElementProvider$LockIconElement$$ExternalSyntheticLambda0 lockIconElementProvider$LockIconElement$$ExternalSyntheticLambda0 = new LockIconElementProvider$LockIconElement$$ExternalSyntheticLambda0();
                lockIconElementProvider$LockIconElement$$ExternalSyntheticLambda0.f$0 = this;
                lockIconElementProvider$LockIconElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                lockIconElementProvider$LockIconElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(lockIconElementProvider$LockIconElement$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public BaseLockscreenElement.ElementSource getSource() {
            return this.source;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public ElementKey getKey() {
            return this.key;
        }
    }
}
