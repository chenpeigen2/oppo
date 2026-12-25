package com.android.systemui.screenshot.proxy;

import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LifecycleService;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.display.data.repository.FocusedDisplayRepository;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.screenshot.proxy.IScreenshotProxy;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenshotProxyService extends LifecycleService {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ScreenshotProxyService";
    private final ActivityStarter activityStarter;
    private final StateFlow focusedDisplayId;
    private final IBinder mBinder = new IScreenshotProxy.Stub() { // from class: com.android.systemui.screenshot.proxy.ScreenshotProxyService$mBinder$1
        @Override // com.android.systemui.screenshot.proxy.IScreenshotProxy
        public void dismissKeyguard(IOnDoneCallback iOnDoneCallback) {
            CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(this.this$0), "IScreenshotProxy#dismissKeyguard", null, null, new ScreenshotProxyService$mBinder$1$dismissKeyguard$1(this.this$0, iOnDoneCallback, null), 6);
        }

        @Override // com.android.systemui.screenshot.proxy.IScreenshotProxy
        public int getFocusedDisplay() {
            return ((Number) this.this$0.focusedDisplayId.getValue()).intValue();
        }

        @Override // com.android.systemui.screenshot.proxy.IScreenshotProxy
        public boolean isNotificationShadeExpanded() {
            boolean zBooleanValue = ((Boolean) this.this$0.shadeInteractor.isAnyExpansionGreaterThanZero().getValue()).booleanValue();
            BluetoothUtils$$ExternalSyntheticOutline0.m("isNotificationShadeExpanded(): ", "ScreenshotProxyService", zBooleanValue);
            return zBooleanValue;
        }
    };
    private final CoroutineDispatcher mMainDispatcher;
    private final ShadeInteractor shadeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public ScreenshotProxyService(ShadeInteractor shadeInteractor, CoroutineDispatcher coroutineDispatcher, ActivityStarter activityStarter, FocusedDisplayRepository focusedDisplayRepository) {
        this.shadeInteractor = shadeInteractor;
        this.mMainDispatcher = coroutineDispatcher;
        this.activityStarter = activityStarter;
        this.focusedDisplayId = focusedDisplayRepository.getFocusedDisplayId();
    }

    public static final Object access$executeAfterDismissing(ScreenshotProxyService screenshotProxyService, IOnDoneCallback iOnDoneCallback, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(screenshotProxyService.mMainDispatcher, new ScreenshotProxyService$executeAfterDismissing$2(screenshotProxyService, iOnDoneCallback, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public IBinder onBind(Intent intent) {
        Log.d("ScreenshotProxyService", "onBind: " + intent);
        return this.mBinder;
    }
}
