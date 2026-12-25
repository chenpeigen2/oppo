package androidx.remotecallback;

import android.util.Log;
import androidx.collection.SimpleArrayMap;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CallbackHandlerRegistry {
    public static final CallbackHandlerRegistry sInstance;
    public SimpleArrayMap mClsLookup;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClsHandler {
        public ContentProviderWithCallbacks mCallStub;
        public final SimpleArrayMap mHandlers = new SimpleArrayMap(0);
    }

    static {
        CallbackHandlerRegistry callbackHandlerRegistry = new CallbackHandlerRegistry();
        callbackHandlerRegistry.mClsLookup = new SimpleArrayMap(0);
        VarHandle.storeStoreFence();
        sInstance = callbackHandlerRegistry;
    }

    public static Class findInitClass(Class cls) {
        return Class.forName(CallbackHandlerRegistry$$ExternalSyntheticOutline0.m(cls.getPackage().getName(), ".", cls.getSimpleName(), "Initializer"), false, cls.getClassLoader());
    }

    public final ClsHandler findMap(Class cls) {
        ClsHandler clsHandler;
        synchronized (this) {
            clsHandler = (ClsHandler) this.mClsLookup.get(cls);
        }
        if (clsHandler != null) {
            return clsHandler;
        }
        if (cls.getSuperclass() != null) {
            return findMap(cls.getSuperclass());
        }
        return null;
    }

    public final void runInit(Class cls) {
        try {
            ClsHandler clsHandler = new ClsHandler();
            this.mClsLookup.put(cls, clsHandler);
            Class[] clsArr = new Class[0];
            clsHandler.mCallStub = (ContentProviderWithCallbacks) findInitClass(cls).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.e("CallbackHandlerRegistry", "Unable to initialize ".concat(cls.getName()), e);
        } catch (IllegalAccessException e2) {
            Log.e("CallbackHandlerRegistry", "Unable to initialize ".concat(cls.getName()), e2);
        } catch (InstantiationException e3) {
            Log.e("CallbackHandlerRegistry", "Unable to initialize ".concat(cls.getName()), e3);
        } catch (NoSuchMethodException e4) {
            Log.e("CallbackHandlerRegistry", "Unable to initialize ".concat(cls.getName()), e4);
        } catch (InvocationTargetException e5) {
            Log.e("CallbackHandlerRegistry", "Unable to initialize ".concat(cls.getName()), e5);
        }
    }
}
