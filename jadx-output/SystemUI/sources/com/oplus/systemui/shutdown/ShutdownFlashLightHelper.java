package com.oplus.systemui.shutdown;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.Log;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ShutdownFlashLightHelper {
    public static final int[] SHOW_SHUTDOWN_LIGHT = {1, 2, 4, 8};
    public final AtomicBoolean mBreathLightOff = new AtomicBoolean(true);
    public final Context mContext;
    public HandlerThread mHandlerThread;
    public volatile H mLightBgHandler;
    public final PowerManager mPowerManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class H extends Handler {
        public int mDelayTime;
        public int mDisplayCount;
        public final int[] mShutDownDialogLightDelay;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public H(Looper looper) {
            super(looper);
            Objects.requireNonNull(looper);
            this.mDisplayCount = 0;
            this.mDelayTime = 300;
            this.mShutDownDialogLightDelay = new int[]{300, 270, 240, FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_LINE_VERTICAL, 180, 150, 120, 90, 60};
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (message.what != 4) {
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_GLOBALACTIONS, "ShutdownFlashLightHelper", "MESSAGE_SHOW_LIGHT");
            }
            ShutdownFlashLightHelper shutdownFlashLightHelper = ShutdownFlashLightHelper.this;
            PowerManager powerManager = shutdownFlashLightHelper.mPowerManager;
            int i = this.mDisplayCount % 4;
            Context context = shutdownFlashLightHelper.mContext;
            shutdownFlashLightHelper.mBreathLightOff.set(false);
            FlavorOneFeatureOption.INSTANCE.getClass();
            if (FlavorOneFeatureOption.isShutdownBreathLightZondaSupport() && powerManager != null && context != null) {
                Class cls = Integer.TYPE;
                ShutdownFlashLightHelper.callDeclaredMethod(powerManager, new Class[]{cls, cls, cls, cls, cls}, new Object[]{5, Integer.valueOf(context.getResources().getColor(R.color.flavorone_shutdown_flashlight_default_color_zonda)), Integer.valueOf(ShutdownFlashLightHelper.SHOW_SHUTDOWN_LIGHT[i]), 31, 3});
            } else if (FlavorOneFeatureOption.isShutdownBreathLightDongFengSupport() && powerManager != null && context != null) {
                Class cls2 = Integer.TYPE;
                ShutdownFlashLightHelper.callDeclaredMethod(powerManager, new Class[]{cls2, cls2, cls2, cls2, cls2}, new Object[]{5, Integer.valueOf(context.getResources().getColor(R.color.flavorone_shutdown_flashlight_default_color_dongfeng)), 7, 8, 3});
            }
            int i2 = this.mDisplayCount / 4;
            int[] iArr = this.mShutDownDialogLightDelay;
            if (i2 <= 7) {
                this.mDelayTime = iArr[i2];
            } else {
                this.mDelayTime = iArr[8];
            }
            if (!ShutdownFlashLightHelper.this.mBreathLightOff.get() && FlavorOneFeatureOption.isShutdownBreathLightZondaSupport()) {
                ShutdownFlashLightHelper.this.mLightBgHandler.sendEmptyMessageDelayed(4, this.mDelayTime);
            }
            this.mDisplayCount++;
        }
    }

    public ShutdownFlashLightHelper(Context context) {
        this.mContext = context;
        this.mPowerManager = (PowerManager) context.getSystemService("power");
    }

    public static void callDeclaredMethod(Object obj, Class[] clsArr, Object[] objArr) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_GLOBALACTIONS, "ShutdownFlashLightHelper", obj + " callDeclaredMethod : android.os.PowerManager.setFlashing");
        }
        try {
            Method declaredMethod = Class.forName("android.os.PowerManager").getDeclaredMethod("setFlashing", clsArr);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(obj, objArr);
        } catch (ClassNotFoundException e) {
            Log.e("ShutdownFlashLightHelper", "callDeclaredMethod ClassNotFoundException caught : " + e.getMessage());
        } catch (IllegalAccessException e2) {
            Log.e("ShutdownFlashLightHelper", "callDeclaredMethod IllegalAccessException caught : " + e2.getMessage());
        } catch (IllegalArgumentException e3) {
            Log.e("ShutdownFlashLightHelper", "callDeclaredMethod IllegalArgumentException caught : " + e3.getMessage());
        } catch (NoSuchMethodException e4) {
            Log.e("ShutdownFlashLightHelper", "callDeclaredMethod NoSuchMethodException caught : " + e4.getMessage());
        } catch (Exception e5) {
            IconProvider$$ExternalSyntheticOutline0.m(e5, new StringBuilder("callDeclaredMethod exception caught : "), "ShutdownFlashLightHelper");
        }
    }

    public final boolean isFlavorOneShutdownFlashLightEnable() throws NumberFormatException {
        if (!FlavorOneFeatureOption.INSTANCE.isFlavorOneShutdownBreathLightSupport()) {
            return false;
        }
        if (Settings.Global.getInt(this.mContext.getContentResolver(), "customize_breath_light_master_switch", 1) == 0) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_GLOBALACTIONS, "ShutdownFlashLightHelper", "isFlavorOneShutdownFlashLightEnable return false");
            }
            return false;
        }
        boolean z = Settings.Global.getInt(this.mContext.getContentResolver(), "customize_breath_light_power_on_off", -1) != 0;
        Context context = this.mContext;
        if (context != null) {
            int i = Settings.Global.getInt(context.getContentResolver(), "customize_breath_light_time", 1836248);
            int i2 = i / StageCoordinatorExt.MIRAGE_ID_BASE;
            int i3 = i % StageCoordinatorExt.MIRAGE_ID_BASE;
            int i4 = Integer.parseInt(new SimpleDateFormat("HHmm").format(Long.valueOf(System.currentTimeMillis())));
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_GLOBALACTIONS, "ShutdownFlashLightHelper", TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i4, "breath lights settings time:", " now time:"));
            }
            if (i2 > i3 ? i4 >= i2 || i4 <= i3 : i4 <= i3 && i4 >= i2) {
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void stop() {
        if (isFlavorOneShutdownFlashLightEnable()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_GLOBALACTIONS, "ShutdownFlashLightHelper", "dismiss remove show light");
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_GLOBALACTIONS, "ShutdownFlashLightHelper", "stopBreathLightFlashing");
            }
            if (this.mBreathLightOff.get()) {
                return;
            }
            this.mBreathLightOff.set(true);
            HandlerThread handlerThread = this.mHandlerThread;
            if (handlerThread != null) {
                handlerThread.quit();
                this.mHandlerThread.interrupt();
                this.mHandlerThread = null;
            }
            this.mLightBgHandler = null;
            PowerManager powerManager = this.mPowerManager;
            Class cls = Integer.TYPE;
            callDeclaredMethod(powerManager, new Class[]{cls, cls, cls, cls, cls}, new Object[]{5, 0, Integer.valueOf(SHOW_SHUTDOWN_LIGHT[0]), 31, 3});
        }
    }
}
