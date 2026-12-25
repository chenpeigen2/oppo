package com.android.systemui.accessibility;

import android.annotation.NonNull;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.Range;
import com.android.internal.accessibility.common.MagnificationConstants;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.graphics.SfVsyncFrameCallbackProvider;
import com.android.systemui.R;
import com.android.systemui.accessibility.AccessibilityLogger;
import com.android.systemui.accessibility.MagnificationImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class MagnificationSettingsController implements ComponentCallbacks {
    public static final Range A11Y_ACTION_SCALE_RANGE = new Range(Float.valueOf(1.0f), Float.valueOf(MagnificationConstants.SCALE_MAX_VALUE));
    public final Configuration mConfiguration;
    public final Context mContext;
    public final int mDisplayId;
    public final Callback mSettingsControllerCallback;
    public final WindowMagnificationSettings mWindowMagnificationSettings;

    @VisibleForTesting
    final WindowMagnificationSettingsCallback mWindowMagnificationSettingsCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.MagnificationSettingsController$1, reason: invalid class name */
    public final class AnonymousClass1 implements WindowMagnificationSettingsCallback {
        public /* synthetic */ MagnificationSettingsController this$0;

        public final void onMagnifierScale(float f, boolean z) {
            MagnificationSettingsController magnificationSettingsController = this.this$0;
            Callback callback = magnificationSettingsController.mSettingsControllerCallback;
            int i = magnificationSettingsController.mDisplayId;
            float fFloatValue = ((Float) MagnificationSettingsController.A11Y_ACTION_SCALE_RANGE.clamp(Float.valueOf(f))).floatValue();
            MagnificationImpl magnificationImpl = ((MagnificationImpl.AnonymousClass3) callback).this$0;
            MagnificationConnectionImpl magnificationConnectionImpl = magnificationImpl.mMagnificationConnectionImpl;
            if (magnificationConnectionImpl != null) {
                magnificationConnectionImpl.onPerformScaleAction(i, fFloatValue, z);
            }
            magnificationImpl.mA11yLogger.logThrottled(AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_ZOOM_SLIDER_CHANGED);
        }

        public final void onSettingsPanelVisibilityChanged(boolean z) {
            MagnificationSettingsController magnificationSettingsController = this.this$0;
            Callback callback = magnificationSettingsController.mSettingsControllerCallback;
            int i = magnificationSettingsController.mDisplayId;
            MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) callback;
            MagnificationImpl.AnonymousClass1 anonymousClass1 = anonymousClass3.this$0.mHandler;
            MagnificationImpl$4$$ExternalSyntheticLambda0 magnificationImpl$4$$ExternalSyntheticLambda0 = new MagnificationImpl$4$$ExternalSyntheticLambda0(2);
            magnificationImpl$4$$ExternalSyntheticLambda0.f$0 = anonymousClass3;
            magnificationImpl$4$$ExternalSyntheticLambda0.f$1 = i;
            magnificationImpl$4$$ExternalSyntheticLambda0.f$2 = z;
            VarHandle.storeStoreFence();
            anonymousClass1.post(magnificationImpl$4$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Callback {
    }

    @VisibleForTesting
    public MagnificationSettingsController(Context context, SfVsyncFrameCallbackProvider sfVsyncFrameCallbackProvider, @NonNull Callback callback, SecureSettings secureSettings, WindowManagerProvider windowManagerProvider, WindowMagnificationSettings windowMagnificationSettings, AccessibilityLogger accessibilityLogger) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWindowMagnificationSettingsCallback = anonymousClass1;
        Context contextCreateWindowContext = context.createWindowContext(context.getDisplay(), 2024, null);
        this.mContext = contextCreateWindowContext;
        contextCreateWindowContext.setTheme(R.style.Theme_SystemUI_Origin);
        this.mDisplayId = contextCreateWindowContext.getDisplayId();
        this.mConfiguration = new Configuration(contextCreateWindowContext.getResources().getConfiguration());
        this.mSettingsControllerCallback = callback;
        if (windowMagnificationSettings != null) {
            this.mWindowMagnificationSettings = windowMagnificationSettings;
        } else {
            this.mWindowMagnificationSettings = new WindowMagnificationSettings(contextCreateWindowContext, anonymousClass1, sfVsyncFrameCallbackProvider, secureSettings, ((WindowManagerProviderImpl) windowManagerProvider).getWindowManager(contextCreateWindowContext), accessibilityLogger);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int iDiff = configuration.diff(this.mConfiguration);
        this.mConfiguration.setTo(configuration);
        onConfigurationChanged(iDiff);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    public void setMagnificationScale(float f) {
        this.mWindowMagnificationSettings.setMagnificationScale(f);
    }

    @VisibleForTesting
    public void onConfigurationChanged(int i) throws Resources.NotFoundException {
        this.mWindowMagnificationSettings.onConfigurationChanged(i);
    }
}
