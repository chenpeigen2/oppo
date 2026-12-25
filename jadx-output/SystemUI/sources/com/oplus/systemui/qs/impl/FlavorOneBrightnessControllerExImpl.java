package com.oplus.systemui.qs.impl;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.OplusPowerManager;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.qs.brightness.IBrightnessSliderController;
import com.oplus.systemui.qs.observer.IncreaseBrightnessObserver;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ReflectionUtils;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Method;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class FlavorOneBrightnessControllerExImpl extends OplusBrightnessControllerExImpl {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FlavorBrightnessController";
    public int brightnessSecMax;
    public boolean hasInited;
    private final Context mContext;
    private IBrightnessSliderController mController;
    private IncreaseBrightnessObserver mIncreaseBrightnessObserver;
    private final FlavorOneBrightnessControllerExImpl$mObserverListener$1 mObserverListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public FlavorOneBrightnessControllerExImpl(Context context) {
        super(context);
        this.mContext = context;
        this.brightnessSecMax = 1;
        FlavorOneBrightnessControllerExImpl$mObserverListener$1 flavorOneBrightnessControllerExImpl$mObserverListener$1 = new FlavorOneBrightnessControllerExImpl$mObserverListener$1();
        flavorOneBrightnessControllerExImpl$mObserverListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mObserverListener = flavorOneBrightnessControllerExImpl$mObserverListener$1;
    }

    @Override // com.android.systemui.qs.OplusBrightnessControllerEx
    public int getBrightnessSecMax() {
        return this.brightnessSecMax;
    }

    @Override // com.android.systemui.qs.OplusBrightnessControllerEx
    public int getMaxBrightness() {
        if (!FlavorOneFeatureOption.INSTANCE.isBrightnessSecMaxSupported()) {
            return getBrightnessMax();
        }
        IncreaseBrightnessObserver increaseBrightnessObserver = this.mIncreaseBrightnessObserver;
        return (increaseBrightnessObserver == null || !increaseBrightnessObserver.isIncreaseBrightnessEnabled) ? getBrightnessSecMax() : getBrightnessMax();
    }

    @Override // com.oplus.systemui.qs.impl.OplusBrightnessControllerExImpl, com.android.systemui.qs.OplusBrightnessControllerEx
    public void init(DisplayManager displayManager) {
        Object objM10817constructorimpl;
        super.init(displayManager);
        if (this.hasInited) {
            return;
        }
        if (FlavorOneFeatureOption.INSTANCE.isBrightnessSecMaxSupported()) {
            this.mIncreaseBrightnessObserver = IncreaseBrightnessObserver.Companion.getInstance();
            OplusPowerManager oplusPowerManager = new OplusPowerManager();
            try {
                Method methodWithParams = ReflectionUtils.getMethodWithParams(oplusPowerManager.getClass(), Float.TYPE);
                methodWithParams.setAccessible(true);
                setBrightnessSecMax((int) ((float[]) methodWithParams.invoke(oplusPowerManager, Float.valueOf(600.0f)))[0]);
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("initBrightnessSecMax, onFailure", thM10818exceptionOrNullimpl.getMessage(), "FlavorBrightnessController-->", "SystemUi--QuickSettings");
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                KeyguardService$$ExternalSyntheticOutline0.m(getBrightnessSecMax(), "brightnessSecMax=", "FlavorBrightnessController-->", "SystemUi--QuickSettings");
            }
            IncreaseBrightnessObserver increaseBrightnessObserver = this.mIncreaseBrightnessObserver;
            if (increaseBrightnessObserver != null) {
                increaseBrightnessObserver.registerForUserSwitch(this.mContext, -1, false);
            }
        }
        this.hasInited = true;
    }

    @Override // com.android.systemui.qs.OplusBrightnessControllerEx
    public void initControl(IBrightnessSliderController iBrightnessSliderController) {
        if (FlavorOneFeatureOption.INSTANCE.isBrightnessSecMaxSupported()) {
            this.mController = iBrightnessSliderController;
        }
    }

    @Override // com.android.systemui.qs.OplusBrightnessControllerEx
    public final boolean isHighBrightness(int i) {
        IncreaseBrightnessObserver increaseBrightnessObserver;
        return FlavorOneFeatureOption.INSTANCE.isBrightnessSecMaxSupported() && (increaseBrightnessObserver = this.mIncreaseBrightnessObserver) != null && increaseBrightnessObserver.isIncreaseBrightnessEnabled && getBrightnessMin() + i > getBrightnessSecMax();
    }

    @Override // com.android.systemui.qs.OplusBrightnessControllerEx
    public final boolean isLongLanguage() {
        String languageTag = Locale.getDefault().toLanguageTag();
        return TextUtils.equals(languageTag, "my-MM") || TextUtils.equals(languageTag, "my-ZG") || TextUtils.equals(languageTag, "ru-RU");
    }

    @Override // com.android.systemui.qs.OplusBrightnessControllerEx
    public final void registerIncreaseBrightnessObserver() {
        IncreaseBrightnessObserver increaseBrightnessObserver;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "FlavorBrightnessController-->registerIncreaseBrightnessObserver() called");
        }
        if (!FlavorOneFeatureOption.INSTANCE.isBrightnessSecMaxSupported() || (increaseBrightnessObserver = this.mIncreaseBrightnessObserver) == null) {
            return;
        }
        increaseBrightnessObserver.addListener(this.mObserverListener);
    }

    @Override // com.android.systemui.qs.OplusBrightnessControllerEx
    public void setBrightnessSecMax(int i) {
        this.brightnessSecMax = i;
    }

    @Override // com.android.systemui.qs.OplusBrightnessControllerEx
    public final void unregisterIncreaseBrightnessObserver() {
        IncreaseBrightnessObserver increaseBrightnessObserver;
        if (!FlavorOneFeatureOption.INSTANCE.isBrightnessSecMaxSupported() || (increaseBrightnessObserver = this.mIncreaseBrightnessObserver) == null) {
            return;
        }
        increaseBrightnessObserver.removeListener(this.mObserverListener);
    }
}
