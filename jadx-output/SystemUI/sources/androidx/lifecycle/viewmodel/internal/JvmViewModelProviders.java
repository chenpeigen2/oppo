package androidx.lifecycle.viewmodel.internal;

import androidx.lifecycle.ViewModel;
import com.google.protobuf.Internal$$ExternalSyntheticBUOutline0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class JvmViewModelProviders {
    public static final JvmViewModelProviders INSTANCE = new JvmViewModelProviders();

    public final <T extends ViewModel> T createViewModel(Class<T> cls) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class[] clsArr = new Class[0];
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                Internal$$ExternalSyntheticBUOutline0.m(cls, "Cannot create an instance of ");
                return null;
            }
            try {
                T tNewInstance = declaredConstructor.newInstance(null);
                tNewInstance.getClass();
                return tNewInstance;
            } catch (IllegalAccessException e) {
                Internal$$ExternalSyntheticBUOutline0.m("Cannot create an instance of ", (Object) cls, (Throwable) e);
                return null;
            } catch (InstantiationException e2) {
                Internal$$ExternalSyntheticBUOutline0.m("Cannot create an instance of ", (Object) cls, (Throwable) e2);
                return null;
            }
        } catch (NoSuchMethodException e3) {
            Internal$$ExternalSyntheticBUOutline0.m("Cannot create an instance of ", (Object) cls, (Throwable) e3);
            return null;
        }
    }
}
