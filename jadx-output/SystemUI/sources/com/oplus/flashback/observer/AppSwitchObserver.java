package com.oplus.flashback.observer;

import android.content.Context;
import android.os.Bundle;
import com.oplus.flashback.manager.FlashBackManager;
import com.oplus.flashback.model.bean.FrontApp;
import com.oplus.flashback.utils.DumpHelper;
import com.oplus.flashback.utils.IDumper;
import com.oplus.flashback.utils.LogUtils;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppSwitchObserver implements IDumper {
    public static final String TAG = "AppSwitchObserver";
    private static IAppSwitchCallback mAppSwitchCallback;
    public static final AppSwitchObserver INSTANCE = new AppSwitchObserver();
    private static final AppSwitchObserverImpl mAppSwitchObserverImpl = new AppSwitchObserverImpl();
    private static final ArrayList<FrontApp> mFrontApps = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class AppSwitchObserverImpl implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (LogUtils.DEBUG_ALL) {
                StringBuilder sb = new StringBuilder("AppSwitchObserverImpl invoke: ");
                sb.append(method);
                sb.append(' ');
                sb.append(method != null ? method.getName() : null);
                LogUtils.d(AppSwitchObserver.TAG, sb.toString());
            }
            if (method != null) {
                try {
                    String name = method.getName();
                    if (Intrinsics.areEqual(name, "onAppEnter")) {
                        if (objArr != null) {
                            AppSwitchObserver.access$onAppEnter(AppSwitchObserver.INSTANCE, objArr[0]);
                        }
                    } else if (Intrinsics.areEqual(name, "onAppExit") && objArr != null) {
                        AppSwitchObserver.access$onAppExit(AppSwitchObserver.INSTANCE, objArr[0]);
                    }
                } catch (Exception unused) {
                }
            }
            if (method == null) {
                return Boolean.FALSE;
            }
            if (LogUtils.DEBUG_ALL) {
                LogUtils.d(AppSwitchObserver.TAG, "AppSwitchObserverImpl invoke returnType=" + method.getReturnType().getTypeName());
            }
            String typeName = method.getReturnType().getTypeName();
            if (Intrinsics.areEqual(typeName, Integer.TYPE.getTypeName())) {
                return 1;
            }
            return Intrinsics.areEqual(typeName, Double.TYPE.getTypeName()) ? Double.valueOf(1.0d) : Intrinsics.areEqual(typeName, String.class.getTypeName()) ? "" : Intrinsics.areEqual(typeName, Void.class.getTypeName()) ? Unit.INSTANCE : Boolean.TRUE;
        }
    }

    public static final void access$onAppEnter(AppSwitchObserver appSwitchObserver, Object obj) {
        String str = (String) appSwitchObserver.getPropertyValue(obj, "targetName");
        Object propertyValue = appSwitchObserver.getPropertyValue(obj, "extension");
        int i = propertyValue != null ? ((Bundle) propertyValue).getInt("uid", -1) : -1;
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d(TAG, "onAppEnter: " + i + ' ' + str + ", " + obj);
        }
        ArrayList<FrontApp> arrayList = mFrontApps;
        synchronized (arrayList) {
            arrayList.add(new FrontApp(i, str));
        }
        IAppSwitchCallback iAppSwitchCallback = mAppSwitchCallback;
        if (iAppSwitchCallback != null) {
            ((FlashBackManager) iAppSwitchCallback).onAppEnter(str, i);
        }
    }

    public static final void access$onAppExit(AppSwitchObserver appSwitchObserver, Object obj) {
        String str = (String) appSwitchObserver.getPropertyValue(obj, "targetName");
        Object propertyValue = appSwitchObserver.getPropertyValue(obj, "extension");
        int i = propertyValue != null ? ((Bundle) propertyValue).getInt("uid", -1) : -1;
        if (LogUtils.DEBUG_ALL) {
            LogUtils.d(TAG, "onAppExit: " + i + ' ' + str + ", " + obj);
        }
        ArrayList<FrontApp> arrayList = mFrontApps;
        synchronized (arrayList) {
            Iterator<FrontApp> it = arrayList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getPackageName(), str)) {
                    it.remove();
                }
            }
        }
        IAppSwitchCallback iAppSwitchCallback = mAppSwitchCallback;
        if (iAppSwitchCallback != null) {
            ((FlashBackManager) iAppSwitchCallback).onAppExit(str, i);
        }
    }

    public static Field getField(Class cls, String str) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            return getField(cls.getSuperclass(), str);
        }
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void dump(PrintWriter printWriter, String... strArr) {
        printWriter.println("FrontApp:");
        printWriter.println("  useReflect=false");
        printWriter.println("  reflect=true");
        ArrayList<FrontApp> arrayList = mFrontApps;
        synchronized (arrayList) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                FrontApp frontApp = arrayList.get(i);
                i++;
                FrontApp frontApp2 = frontApp;
                printWriter.println("  " + frontApp2.getUid() + ':' + frontApp2.getPackageName());
            }
        }
    }

    public final Object getPropertyValue(Object obj, String str) {
        Field field = getField(obj.getClass(), str);
        if (field == null) {
            return null;
        }
        field.setAccessible(true);
        return field.get(obj);
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void help(PrintWriter printWriter) {
    }

    public final void init(Context context, IAppSwitchCallback iAppSwitchCallback) {
        mAppSwitchCallback = iAppSwitchCallback;
        DumpHelper.registerDumper("front", this);
    }

    public final boolean isFront(String str) {
        ArrayList<FrontApp> arrayList = mFrontApps;
        synchronized (arrayList) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                FrontApp frontApp = arrayList.get(i);
                i++;
                if (Intrinsics.areEqual(frontApp.getPackageName(), str)) {
                    return true;
                }
            }
            return false;
        }
    }

    public final void registerAppSwitchObserver(Context context) {
    }

    public final void unregisterAppSwitchObserver(Context context) {
    }
}
