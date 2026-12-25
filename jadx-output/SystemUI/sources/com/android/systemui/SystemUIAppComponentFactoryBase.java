package com.android.systemui;

import android.app.Activity;
import android.app.AppComponentFactory;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.core.app.CoreComponentFactory;
import com.android.systemui.application.ApplicationContextAvailableCallback;
import com.android.systemui.application.ApplicationContextInitializer;
import com.android.systemui.application.ContentProviderContextAvailableCallback;
import com.android.systemui.application.ContentProviderContextInitializer;
import com.android.systemui.dagger.ContextComponentHelper;
import com.android.systemui.dagger.ContextComponentResolver;
import com.android.systemui.dagger.SysUIComponent;
import com.android.tools.r8.keepanno.annotations.KeepTarget;
import com.android.tools.r8.keepanno.annotations.UsesReflection;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SystemUIAppComponentFactoryBase extends AppComponentFactory {
    public static final Companion Companion = new Companion();
    private static final String TAG = "AppComponentFactory";
    private static SystemUIInitializer systemUIInitializer;
    public ContextComponentHelper componentHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final SystemUIInitializer getSystemUIInitializer() {
            return SystemUIAppComponentFactoryBase.systemUIInitializer;
        }

        public final void setSystemUIInitializer(SystemUIInitializer systemUIInitializer) {
            SystemUIAppComponentFactoryBase.systemUIInitializer = systemUIInitializer;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.SystemUIAppComponentFactoryBase$instantiateApplicationCompat$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements ApplicationContextAvailableCallback {
        public /* synthetic */ SystemUIAppComponentFactoryBase this$0;

        @Override // com.android.systemui.application.ApplicationContextAvailableCallback
        public final SystemUIInitializer onContextAvailable(Context context) {
            return SystemUIAppComponentFactoryBase.access$createSystemUIInitializerInternal(this.this$0, context);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.SystemUIAppComponentFactoryBase$instantiateProviderCompat$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    public final class C11771 implements ContentProviderContextAvailableCallback {
        public /* synthetic */ ContentProvider $contentProvider;
        public /* synthetic */ SystemUIAppComponentFactoryBase this$0;

        @Override // com.android.systemui.application.ContentProviderContextAvailableCallback
        public final void onContextAvailable(Context context) {
            SysUIComponent sysUIComponent = SystemUIAppComponentFactoryBase.access$createSystemUIInitializerInternal(this.this$0, context).getSysUIComponent();
            try {
                sysUIComponent.getClass().getMethod("inject", this.$contentProvider.getClass()).invoke(sysUIComponent, this.$contentProvider);
            } catch (IllegalAccessException e) {
                Log.wtf(SystemUIAppComponentFactoryBase.TAG, "Couldn't access injector for: " + this.$contentProvider.getClass(), e);
            } catch (NoSuchMethodException e2) {
                Log.wtf(SystemUIAppComponentFactoryBase.TAG, "No injector for class: " + this.$contentProvider.getClass(), e2);
            } catch (InvocationTargetException e3) {
                Log.wtf(SystemUIAppComponentFactoryBase.TAG, "Injector failed for class: " + this.$contentProvider.getClass(), e3);
            }
        }
    }

    public static final SystemUIInitializer access$createSystemUIInitializerInternal(SystemUIAppComponentFactoryBase systemUIAppComponentFactoryBase, Context context) {
        SystemUIInitializer systemUIInitializer2 = systemUIInitializer;
        if (systemUIInitializer2 != null) {
            return systemUIInitializer2;
        }
        SystemUIInitializer systemUIInitializerCreateSystemUIInitializer = systemUIAppComponentFactoryBase.createSystemUIInitializer(context.getApplicationContext());
        systemUIInitializerCreateSystemUIInitializer.init(false);
        systemUIInitializerCreateSystemUIInitializer.getSysUIComponent().inject(systemUIAppComponentFactoryBase);
        systemUIInitializer = systemUIInitializerCreateSystemUIInitializer;
        return systemUIInitializerCreateSystemUIInitializer;
    }

    public abstract SystemUIInitializer createSystemUIInitializer(Context context);

    public final ContextComponentHelper getComponentHelper() {
        ContextComponentHelper contextComponentHelper = this.componentHelper;
        if (contextComponentHelper != null) {
            return contextComponentHelper;
        }
        return null;
    }

    @Override // android.app.AppComponentFactory
    public final Activity instantiateActivity(ClassLoader classLoader, String str, Intent intent) {
        return (Activity) CoreComponentFactory.checkCompatWrapper(instantiateActivityCompat(classLoader, str, intent));
    }

    public Activity instantiateActivityCompat(ClassLoader classLoader, String str, Intent intent) {
        SystemUIInitializer systemUIInitializer2;
        SysUIComponent sysUIComponent;
        if (this.componentHelper == null && (systemUIInitializer2 = systemUIInitializer) != null && (sysUIComponent = systemUIInitializer2.getSysUIComponent()) != null) {
            sysUIComponent.inject(this);
        }
        Activity activity = (Activity) ContextComponentResolver.resolve(str, ((ContextComponentResolver) getComponentHelper()).mActivityCreators);
        if (activity == null) {
            activity = null;
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(Activity.class);
                Class[] clsArr = new Class[0];
                return (Activity) clsAsSubclass.getDeclaredConstructor(null).newInstance(null);
            } catch (NoSuchMethodException | InvocationTargetException e) {
                Status$$ExternalSyntheticBUOutline0.m("Couldn't call constructor", e);
            }
        }
        return activity;
    }

    @Override // android.app.AppComponentFactory
    public final Application instantiateApplication(ClassLoader classLoader, String str) {
        return (Application) CoreComponentFactory.checkCompatWrapper(instantiateApplicationCompat(classLoader, str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Application instantiateApplicationCompat(ClassLoader classLoader, String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(Application.class);
            Class[] clsArr = new Class[0];
            Application application = (Application) clsAsSubclass.getDeclaredConstructor(null).newInstance(null);
            if (!(application instanceof ApplicationContextInitializer)) {
                a$$ExternalSyntheticBUOutline0.m("App must implement ApplicationContextInitializer");
                return null;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            ((ApplicationContextInitializer) application).setContextAvailableCallback(anonymousClass1);
            return application;
        } catch (NoSuchMethodException | InvocationTargetException e) {
            Status$$ExternalSyntheticBUOutline0.m("Couldn't call constructor", e);
            return null;
        }
    }

    @Override // android.app.AppComponentFactory
    public final ContentProvider instantiateProvider(ClassLoader classLoader, String str) {
        return (ContentProvider) CoreComponentFactory.checkCompatWrapper(instantiateProviderCompat(classLoader, str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @UsesReflection({@KeepTarget(instanceOfClassConstant = SysUIComponent.class, methodName = "inject")})
    public ContentProvider instantiateProviderCompat(ClassLoader classLoader, String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(ContentProvider.class);
            Class[] clsArr = new Class[0];
            ContentProvider contentProvider = (ContentProvider) clsAsSubclass.getDeclaredConstructor(null).newInstance(null);
            if (contentProvider instanceof ContentProviderContextInitializer) {
                C11771 c11771 = new C11771();
                c11771.this$0 = this;
                c11771.$contentProvider = contentProvider;
                VarHandle.storeStoreFence();
                ((ContentProviderContextInitializer) contentProvider).setContextAvailableCallback(c11771);
            }
            return contentProvider;
        } catch (NoSuchMethodException | InvocationTargetException e) {
            Status$$ExternalSyntheticBUOutline0.m("Couldn't call constructor", e);
            return null;
        }
    }

    @Override // android.app.AppComponentFactory
    public final BroadcastReceiver instantiateReceiver(ClassLoader classLoader, String str, Intent intent) {
        return (BroadcastReceiver) CoreComponentFactory.checkCompatWrapper(instantiateReceiverCompat(classLoader, str, intent));
    }

    public BroadcastReceiver instantiateReceiverCompat(ClassLoader classLoader, String str, Intent intent) {
        SystemUIInitializer systemUIInitializer2;
        SysUIComponent sysUIComponent;
        if (this.componentHelper == null && (systemUIInitializer2 = systemUIInitializer) != null && (sysUIComponent = systemUIInitializer2.getSysUIComponent()) != null) {
            sysUIComponent.inject(this);
        }
        BroadcastReceiver broadcastReceiver = (BroadcastReceiver) ContextComponentResolver.resolve(str, ((ContextComponentResolver) getComponentHelper()).mBroadcastReceiverCreators);
        if (broadcastReceiver == null) {
            broadcastReceiver = null;
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(BroadcastReceiver.class);
                Class[] clsArr = new Class[0];
                return (BroadcastReceiver) clsAsSubclass.getDeclaredConstructor(null).newInstance(null);
            } catch (NoSuchMethodException | InvocationTargetException e) {
                Status$$ExternalSyntheticBUOutline0.m("Couldn't call constructor", e);
            }
        }
        return broadcastReceiver;
    }

    @Override // android.app.AppComponentFactory
    public final Service instantiateService(ClassLoader classLoader, String str, Intent intent) {
        return (Service) CoreComponentFactory.checkCompatWrapper(instantiateServiceCompat(classLoader, str, intent));
    }

    public Service instantiateServiceCompat(ClassLoader classLoader, String str, Intent intent) {
        SystemUIInitializer systemUIInitializer2;
        SysUIComponent sysUIComponent;
        if (this.componentHelper == null && (systemUIInitializer2 = systemUIInitializer) != null && (sysUIComponent = systemUIInitializer2.getSysUIComponent()) != null) {
            sysUIComponent.inject(this);
        }
        Service service = (Service) ContextComponentResolver.resolve(str, ((ContextComponentResolver) getComponentHelper()).mServiceCreators);
        if (service == null) {
            service = null;
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(Service.class);
                Class[] clsArr = new Class[0];
                return (Service) clsAsSubclass.getDeclaredConstructor(null).newInstance(null);
            } catch (NoSuchMethodException | InvocationTargetException e) {
                Status$$ExternalSyntheticBUOutline0.m("Couldn't call constructor", e);
            }
        }
        return service;
    }

    public final void setComponentHelper(ContextComponentHelper contextComponentHelper) {
        this.componentHelper = contextComponentHelper;
    }
}
