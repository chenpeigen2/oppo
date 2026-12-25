package com.oplus.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.OplusConfigurationControllerEx;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.utils.AodUtils;
import com.oplus.systemui.keyguard.helper.ScreenResolutionHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.statusbar.notification.collection.inflation.NotifInflateDelayStrategyImpl;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusConfigurationControllerExImpl extends OplusConfigurationControllerEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusConfigControllerEx";
    private final Context mContext;
    public int mDensityDpi;
    public int mLastLongSide;
    public int mLastShortSide;
    private final Lazy notifInflateDelayStrategy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public OplusConfigurationControllerExImpl(Context context, Lazy lazy) {
        this.mContext = context;
        this.notifInflateDelayStrategy = lazy;
        this.mDensityDpi = context.getResources().getConfiguration().densityDpi;
    }

    @Override // com.android.systemui.statusbar.phone.OplusConfigurationControllerEx
    public void onConfigurationChanged(Configuration configuration, Context context) {
        NotifInflateDelayStrategyImpl notifInflateDelayStrategyImpl = (NotifInflateDelayStrategyImpl) this.notifInflateDelayStrategy.get();
        notifInflateDelayStrategyImpl.getClass();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "NotifInflateDelay-->stopWaitActionForConfigChange");
        }
        notifInflateDelayStrategyImpl.configChangeProtectTimeout = Math.max(notifInflateDelayStrategyImpl.configChangeProtectTimeout, SystemClock.elapsedRealtime() + 3000);
        boolean z = true;
        notifInflateDelayStrategyImpl.stopWaitAction(notifInflateDelayStrategyImpl.currentType, true);
        super.onConfigurationChanged(configuration, context);
        if (AodUtils.sFixScaleContext != null) {
            synchronized (AodUtils.class) {
                try {
                    if (AodUtils.sFixScaleContext != null) {
                        AodUtils.sFixScaleContext = AodUtils.getContextInner(AodUtils.sFixScaleContext, configuration);
                    }
                } finally {
                }
            }
        }
        boolean z2 = this.mDensityDpi != configuration.densityDpi;
        Rect maxBounds = configuration.windowConfiguration.getMaxBounds();
        int iMin = Math.min(maxBounds.width(), maxBounds.height());
        int iMax = Math.max(maxBounds.width(), maxBounds.height());
        if (iMin == this.mLastShortSide && iMax == this.mLastLongSide) {
            z = false;
        }
        this.mLastShortSide = iMin;
        this.mLastLongSide = iMax;
        if (z2 || z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                int i = this.mDensityDpi;
                int i2 = configuration.densityDpi;
                int i3 = this.mLastShortSide;
                int i4 = this.mLastLongSide;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("updateDisplaySize: density=", i, i2, "->", ", sizeChanged=");
                PromptIconState$$ExternalSyntheticOutline0.m(i3, ", shortSide=", ", longSide=", sbM, z);
                MobileInputLogger$$ExternalSyntheticOutline0.m(i4, "OplusConfigControllerEx-->", "SystemUi--Statusbar", sbM);
            }
            ScreenResolutionHelper.Companion.getInstance(context).updateDisplaySize();
        }
        if (z2) {
            this.mDensityDpi = configuration.densityDpi;
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).handleResolutionChanged();
            PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
            if (pictorialMediator != null) {
                pictorialMediator.mDefaultDensityContext = KeyguardUtils.Companion.updateDisplayConfiguration(pictorialMediator.mContext);
            }
        }
    }
}
