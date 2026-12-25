package com.oplus.posteffect.util;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SystemApiUtilKt {
    private static final String CLASS_OPLUS_BITMAP = "com.oplus.graphics.OplusBitmap";
    private static final String METHOD_WRAP_BUFFER_WITHOUT_ALLOCATION = "wrapHardwareBufferWithoutAllocation";
    private static final String TAG = "SystemApiUtil";
    private static final Lazy wrapHardwareBufferExt$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.posteffect.util.SystemApiUtilKt$wrapHardwareBufferExt$2
        @Override // kotlin.jvm.functions.Function0
        public final Method invoke() {
            try {
                return Class.forName("com.oplus.graphics.OplusBitmap").getMethod("wrapHardwareBufferWithoutAllocation", HardwareBuffer.class, ColorSpace.class);
            } catch (ClassNotFoundException unused) {
                Log.e("SystemApiUtil", "Fail to find bitmap extension");
                return null;
            } catch (NoSuchMethodException unused2) {
                Log.e("SystemApiUtil", "Fail to find bitmap extension method");
                return null;
            } catch (SecurityException e) {
                Log.e("SystemApiUtil", "Disallow to get bitmap extension method", e);
                return null;
            }
        }
    });

    public static final Bitmap createBitmapFromHardwareBuffer(HardwareBuffer hardwareBuffer, ColorSpace colorSpace) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method wrapHardwareBufferExt = getWrapHardwareBufferExt();
        if (wrapHardwareBufferExt == null) {
            return Bitmap.wrapHardwareBuffer(hardwareBuffer, colorSpace);
        }
        Object objInvoke = wrapHardwareBufferExt.invoke(null, hardwareBuffer, colorSpace);
        if (objInvoke instanceof Bitmap) {
            return (Bitmap) objInvoke;
        }
        return null;
    }

    private static final Method getWrapHardwareBufferExt() {
        return (Method) wrapHardwareBufferExt$delegate.getValue();
    }
}
