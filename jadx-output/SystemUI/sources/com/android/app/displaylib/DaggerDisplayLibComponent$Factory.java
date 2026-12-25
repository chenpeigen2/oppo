package com.android.app.displaylib;

import android.content.ContentResolver;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.IWindowManager;
import com.android.app.displaylib.DisplayLibComponent;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DaggerDisplayLibComponent$Factory implements DisplayLibComponent.Factory {
    @Override // com.android.app.displaylib.DisplayLibComponent.Factory
    public final DisplayLibComponent create(DisplayManager displayManager, IWindowManager iWindowManager, Handler handler, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, ContentResolver contentResolver) {
        displayManager.getClass();
        iWindowManager.getClass();
        handler.getClass();
        coroutineScope.getClass();
        coroutineDispatcher.getClass();
        contentResolver.getClass();
        DaggerDisplayLibComponent$DisplayLibComponentImpl daggerDisplayLibComponent$DisplayLibComponentImpl = new DaggerDisplayLibComponent$DisplayLibComponentImpl();
        InstanceFactory instanceFactory = new InstanceFactory(displayManager);
        daggerDisplayLibComponent$DisplayLibComponentImpl.displayManagerProvider = instanceFactory;
        InstanceFactory instanceFactory2 = new InstanceFactory(contentResolver);
        daggerDisplayLibComponent$DisplayLibComponentImpl.contentResolverProvider = instanceFactory2;
        InstanceFactory instanceFactory3 = new InstanceFactory(handler);
        daggerDisplayLibComponent$DisplayLibComponentImpl.bgHandlerProvider = instanceFactory3;
        InstanceFactory instanceFactory4 = new InstanceFactory(coroutineScope);
        daggerDisplayLibComponent$DisplayLibComponentImpl.bgApplicationScopeProvider = instanceFactory4;
        InstanceFactory instanceFactory5 = new InstanceFactory(coroutineDispatcher);
        daggerDisplayLibComponent$DisplayLibComponentImpl.backgroundCoroutineDispatcherProvider = instanceFactory5;
        DisplayRepositoryImpl_Factory displayRepositoryImpl_Factory = new DisplayRepositoryImpl_Factory();
        displayRepositoryImpl_Factory.displayManagerProvider = instanceFactory;
        displayRepositoryImpl_Factory.contentResolverProvider = instanceFactory2;
        displayRepositoryImpl_Factory.backgroundHandlerProvider = instanceFactory3;
        displayRepositoryImpl_Factory.bgApplicationScopeProvider = instanceFactory4;
        displayRepositoryImpl_Factory.backgroundCoroutineDispatcherProvider = instanceFactory5;
        VarHandle.storeStoreFence();
        DoubleCheck doubleCheckProvider = DoubleCheck.provider(displayRepositoryImpl_Factory);
        daggerDisplayLibComponent$DisplayLibComponentImpl.displayRepositoryImplProvider = doubleCheckProvider;
        InstanceFactory instanceFactory6 = new InstanceFactory(iWindowManager);
        daggerDisplayLibComponent$DisplayLibComponentImpl.windowManagerProvider = instanceFactory6;
        InstanceFactory instanceFactory7 = daggerDisplayLibComponent$DisplayLibComponentImpl.bgApplicationScopeProvider;
        DisplaysWithDecorationsRepositoryImpl_Factory displaysWithDecorationsRepositoryImpl_Factory = new DisplaysWithDecorationsRepositoryImpl_Factory();
        displaysWithDecorationsRepositoryImpl_Factory.windowManagerProvider = instanceFactory6;
        displaysWithDecorationsRepositoryImpl_Factory.bgApplicationScopeProvider = instanceFactory7;
        displaysWithDecorationsRepositoryImpl_Factory.displayRepositoryProvider = doubleCheckProvider;
        VarHandle.storeStoreFence();
        DoubleCheck doubleCheckProvider2 = DoubleCheck.provider(displaysWithDecorationsRepositoryImpl_Factory);
        daggerDisplayLibComponent$DisplayLibComponentImpl.displaysWithDecorationsRepositoryImplProvider = doubleCheckProvider2;
        InstanceFactory instanceFactory8 = daggerDisplayLibComponent$DisplayLibComponentImpl.bgApplicationScopeProvider;
        DisplaysWithDecorationsRepositoryCompat_Factory displaysWithDecorationsRepositoryCompat_Factory = new DisplaysWithDecorationsRepositoryCompat_Factory();
        displaysWithDecorationsRepositoryCompat_Factory.bgApplicationScopeProvider = instanceFactory8;
        displaysWithDecorationsRepositoryCompat_Factory.displayRepositoryProvider = doubleCheckProvider2;
        VarHandle.storeStoreFence();
        daggerDisplayLibComponent$DisplayLibComponentImpl.displaysWithDecorationsRepositoryCompatProvider = DoubleCheck.provider(displaysWithDecorationsRepositoryCompat_Factory);
        return daggerDisplayLibComponent$DisplayLibComponentImpl;
    }
}
