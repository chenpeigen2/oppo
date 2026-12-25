package com.oplus.flashback.observer;

import android.os.Bundle;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.flashback.manager.FlashBackManager;
import com.oplus.flashback.utils.DumpHelper;
import com.oplus.flashback.utils.IDumper;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.zoomwindow.IOplusZoomWindowObserver;
import com.oplus.zoomwindow.OplusZoomWindowInfo;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ZoomWindowObserver implements IDumper {
    private static final String TAG = "ZoomWindowObserver";
    private static IAppSwitchCallback mAppSwitchCallback = null;
    private static Method mGetZoomWindowManagerMethod = null;
    private static Class<?> mIZoomWindowObserverClass = null;
    public static boolean mReflectSuccess = true;
    private static Method mRegisterZoomWindowObserverMethod;
    private static Method mUnregisterZoomWindowObserverMethod;
    private static Object mZoomWindowManager;
    private static Class<?> mZoomWindowManagerClass;
    public static final ZoomWindowObserver INSTANCE = new ZoomWindowObserver();
    private static final InnerZoomWindowObserver mZoomWindowObserver = new InnerZoomWindowObserver();
    private static final Object mLock = new Object();
    private static final HashSet<String> mZoomShowSet = new HashSet<>();
    private static final HashSet<String> mZoomHideSet = new HashSet<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InnerZoomWindowObserver extends IOplusZoomWindowObserver.Stub {
        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onInputMethodChanged(boolean z) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onZoomWindowDied(String str) {
            ZoomWindowObserver.access$onZoomWindowDiedInner(ZoomWindowObserver.INSTANCE, str);
        }

        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onZoomWindowHide(OplusZoomWindowInfo oplusZoomWindowInfo) {
            ZoomWindowObserver.access$onZoomWindowHideInner(ZoomWindowObserver.INSTANCE, oplusZoomWindowInfo);
        }

        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onZoomWindowShow(OplusZoomWindowInfo oplusZoomWindowInfo) {
            ZoomWindowObserver.access$onZoomWindowShowInner(ZoomWindowObserver.INSTANCE, oplusZoomWindowInfo);
        }
    }

    public static final void access$onZoomWindowDiedInner(ZoomWindowObserver zoomWindowObserver, Object obj) {
        zoomWindowObserver.getClass();
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d(TAG, "onZoomWindowDiedInner " + obj);
        }
        if (obj != null) {
            String str = (String) obj;
            synchronized (mLock) {
                mZoomShowSet.remove(str);
                mZoomHideSet.remove(str);
            }
            IAppSwitchCallback iAppSwitchCallback = mAppSwitchCallback;
            if (iAppSwitchCallback != null) {
                ((FlashBackManager) iAppSwitchCallback).onAppExit(str, -1);
            }
        }
    }

    public static final void access$onZoomWindowHideInner(ZoomWindowObserver zoomWindowObserver, OplusZoomWindowInfo oplusZoomWindowInfo) {
        String str = (String) zoomWindowObserver.getPropertyValue(oplusZoomWindowInfo, "zoomPkg");
        boolean z = ((Bundle) zoomWindowObserver.getPropertyValue(oplusZoomWindowInfo, "extension")).getBoolean("toFullScreen", false);
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d(TAG, "onZoomWindowHideInner " + str + ", toFullScreen=" + z);
        }
        synchronized (mLock) {
            mZoomShowSet.remove(str);
            if (!z) {
                mZoomHideSet.add(str);
            }
        }
        if (z) {
            TaskSwitchObserver.INSTANCE.onTaskStackChanged(str, null);
            return;
        }
        IAppSwitchCallback iAppSwitchCallback = mAppSwitchCallback;
        if (iAppSwitchCallback != null) {
            ((FlashBackManager) iAppSwitchCallback).onAppExit(str, -1);
        }
    }

    public static final void access$onZoomWindowShowInner(ZoomWindowObserver zoomWindowObserver, OplusZoomWindowInfo oplusZoomWindowInfo) {
        String str = (String) zoomWindowObserver.getPropertyValue(oplusZoomWindowInfo, "zoomPkg");
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d(TAG, "onZoomWindowShowInner " + str);
        }
        synchronized (mLock) {
            mZoomShowSet.add(str);
            mZoomHideSet.remove(str);
        }
        IAppSwitchCallback iAppSwitchCallback = mAppSwitchCallback;
        if (iAppSwitchCallback != null) {
            ((FlashBackManager) iAppSwitchCallback).onAppEnter(str, -1);
        }
    }

    public static Field getField$1(Class cls, String str) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            return getField$1(cls.getSuperclass(), str);
        }
    }

    public static final boolean isShowZoomWindow(String str) {
        boolean zContains;
        synchronized (mLock) {
            zContains = mZoomShowSet.contains(str);
        }
        return zContains;
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void dump(PrintWriter printWriter, String... strArr) {
        printWriter.println("ZoomWindow:");
        printWriter.println("  useReflect=true");
        OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  reflect="), mReflectSuccess, printWriter);
        synchronized (mLock) {
            try {
                printWriter.println("  Show:");
                Iterator<String> it = mZoomShowSet.iterator();
                while (it.hasNext()) {
                    printWriter.println("    " + it.next());
                }
                printWriter.println("  Hide:");
                Iterator<String> it2 = mZoomHideSet.iterator();
                while (it2.hasNext()) {
                    printWriter.println("    " + it2.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object getPropertyValue(Object obj, String str) {
        Field field$1 = getField$1(obj.getClass(), str);
        if (field$1 == null) {
            return null;
        }
        field$1.setAccessible(true);
        return field$1.get(obj);
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void help(PrintWriter printWriter) {
        printWriter.println("ZoomWindowObserver:");
        printWriter.println("1. adb shell dumpsys activity service FlashViewsService zw");
    }

    public final void init$6() throws NoSuchMethodException, SecurityException {
        DumpHelper.registerDumper("zw", this);
        try {
            mZoomWindowManagerClass = Class.forName("com.oplus.zoomwindow.OplusZoomWindowManager");
            mIZoomWindowObserverClass = Class.forName(IOplusZoomWindowObserver.DESCRIPTOR);
            Class<?> cls = mZoomWindowManagerClass;
            cls.getClass();
            Class[] clsArr = new Class[0];
            Method declaredMethod = cls.getDeclaredMethod("getInstance", null);
            mGetZoomWindowManagerMethod = declaredMethod;
            declaredMethod.getClass();
            mZoomWindowManager = declaredMethod.invoke(null, null);
            Class<?> cls2 = mZoomWindowManagerClass;
            cls2.getClass();
            mRegisterZoomWindowObserverMethod = cls2.getDeclaredMethod("registerZoomWindowObserver", mIZoomWindowObserverClass);
            Class<?> cls3 = mZoomWindowManagerClass;
            cls3.getClass();
            mUnregisterZoomWindowObserverMethod = cls3.getDeclaredMethod("unregisterZoomWindowObserver", mIZoomWindowObserverClass);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("unregisterZoomWindowObserver: ");
            e.printStackTrace();
            sb.append(Unit.INSTANCE);
            LogUtils.e(TAG, sb.toString());
            mReflectSuccess = false;
        }
    }

    public final void registerAppSwitchCallback(IAppSwitchCallback iAppSwitchCallback) throws NoSuchMethodException, SecurityException {
        init$6();
        mAppSwitchCallback = iAppSwitchCallback;
    }

    public final void registerZoomWindowObserver() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        init$6();
        try {
            if (LogUtils.DEBUG_ALL) {
                LogUtils.e(TAG, "registerZoomWindowObserver");
            }
            Method method = mRegisterZoomWindowObserverMethod;
            if (method != null) {
                method.invoke(mZoomWindowManager, mZoomWindowObserver);
            }
        } catch (Exception e) {
            mReflectSuccess = false;
            StringBuilder sb = new StringBuilder("registerZoomWindowObserver: ");
            e.printStackTrace();
            sb.append(Unit.INSTANCE);
            LogUtils.e(TAG, sb.toString());
        }
    }

    public final void removeZoomWindow(String str) {
        synchronized (mLock) {
            mZoomHideSet.remove(str);
        }
    }

    public final boolean shouldReturnZoomWindow(String str) {
        boolean zContains;
        synchronized (mLock) {
            zContains = mZoomHideSet.contains(str);
        }
        return zContains;
    }
}
