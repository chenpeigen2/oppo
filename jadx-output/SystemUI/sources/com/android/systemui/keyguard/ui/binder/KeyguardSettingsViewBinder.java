package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import com.android.systemui.keyguard.OplusRepeatWhenAttachedUnlockEx;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSettingsMenuViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.VibratorHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardSettingsViewBinder {
    private static final String TAG = "KeyguardSettingsViewBinder";
    public static final KeyguardSettingsViewBinder INSTANCE = new KeyguardSettingsViewBinder();
    private static final Lazy repeatWhenAttachedUnlockEx$delegate = LazyKt__LazyJVMKt.lazy(new KeyguardSettingsViewBinder$$ExternalSyntheticLambda0());

    private final OplusRepeatWhenAttachedUnlockEx getRepeatWhenAttachedUnlockEx() {
        return (OplusRepeatWhenAttachedUnlockEx) repeatWhenAttachedUnlockEx$delegate.getValue();
    }

    public final DisposableHandle bind(View view, KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel, KeyguardTouchHandlingViewModel.Factory factory, KeyguardRootViewModel keyguardRootViewModel, VibratorHelper vibratorHelper, ActivityStarter activityStarter) {
        return getRepeatWhenAttachedUnlockEx().repeatWhenAttachedUnlock(view, false, EmptyCoroutineContext.INSTANCE, new KeyguardSettingsViewBinder$bind$disposableHandle$1(factory, activityStarter, keyguardSettingsMenuViewModel, view, vibratorHelper, keyguardRootViewModel, null));
    }
}
