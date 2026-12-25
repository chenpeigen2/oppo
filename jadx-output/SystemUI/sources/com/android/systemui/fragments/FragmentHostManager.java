package com.android.systemui.fragments;

import android.app.Fragment;
import android.app.FragmentController;
import android.app.FragmentHostCallback;
import android.app.FragmentManager;
import android.app.FragmentManagerNonConfig;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Parcelable;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import com.android.settingslib.applications.InterestingConfigChanges;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.util.leak.LeakDetector;
import com.oplus.systemui.qs.OplusQSContainerImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FragmentHostManager {
    public InterestingConfigChanges mConfigChanges;
    public Context mContext;
    public FragmentController mFragments;
    public Handler mHandler;
    public LeakDetector mLeakDetector;
    public AnonymousClass1 mLifecycleCallbacks;
    public HashMap mListeners;
    public FragmentService mManager;
    public ExtensionFragmentManager mPlugins;
    public View mRootView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ExtensionFragmentManager {
        public ArrayMap mExtensionLookup;
        public /* synthetic */ FragmentHostManager this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public final Fragment instantiate(Context context, String str, Bundle bundle) {
            Context context2 = (Context) this.mExtensionLookup.get(str);
            if (context2 == null) {
                return instantiateWithInjections(context, str, bundle);
            }
            Fragment fragmentInstantiateWithInjections = instantiateWithInjections(context2, str, bundle);
            if (fragmentInstantiateWithInjections instanceof Plugin) {
                ((Plugin) fragmentInstantiateWithInjections).onCreate(this.this$0.mContext, context2);
            }
            return fragmentInstantiateWithInjections;
        }

        public final Fragment instantiateWithInjections(Context context, String str, Bundle bundle) {
            Provider provider = this.this$0.mManager.getInjectionMap().get(str);
            if (provider == null) {
                return Fragment.instantiate(context, str, bundle);
            }
            Fragment fragment = (Fragment) provider.get();
            if (bundle != null) {
                bundle.setClassLoader(fragment.getClass().getClassLoader());
                fragment.setArguments(bundle);
            }
            return fragment;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        FragmentHostManager create(View view);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface FragmentListener {
        void onFragmentViewCreated(Fragment fragment);

        default void onFragmentViewDestroyed(Fragment fragment) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HostCallbacks extends FragmentHostCallback {
        public HostCallbacks() {
            super(FragmentHostManager.this.mContext, FragmentHostManager.this.mHandler, 0);
        }

        public final Fragment instantiate(Context context, String str, Bundle bundle) {
            return FragmentHostManager.this.mPlugins.instantiate(context, str, bundle);
        }

        @Override // android.app.FragmentHostCallback
        public final void onAttachFragment(Fragment fragment) {
        }

        @Override // android.app.FragmentHostCallback
        public final void onDump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        }

        @Override // android.app.FragmentHostCallback, android.app.FragmentContainer
        public final View onFindViewById(int i) {
            return FragmentHostManager.this.mRootView.findViewById(i);
        }

        @Override // android.app.FragmentHostCallback
        public final Object onGetHost() {
            return FragmentHostManager.this;
        }

        @Override // android.app.FragmentHostCallback
        public final LayoutInflater onGetLayoutInflater() {
            return LayoutInflater.from(FragmentHostManager.this.mContext);
        }

        @Override // android.app.FragmentHostCallback
        public final int onGetWindowAnimations() {
            return 0;
        }

        @Override // android.app.FragmentHostCallback, android.app.FragmentContainer
        public final boolean onHasView() {
            return true;
        }

        @Override // android.app.FragmentHostCallback
        public final boolean onHasWindowAnimations() {
            return false;
        }

        @Override // android.app.FragmentHostCallback
        public final boolean onShouldSaveFragmentState(Fragment fragment) {
            return true;
        }

        @Override // android.app.FragmentHostCallback
        public final boolean onUseFragmentManagerInflaterFactory() {
            return true;
        }
    }

    public static FragmentHostManager get(OplusQSContainerImpl oplusQSContainerImpl) {
        LogUtil.i(LogUtil.TAG_QS, "FragmentHostManager", "get view= " + oplusQSContainerImpl);
        if (oplusQSContainerImpl == null || !oplusQSContainerImpl.isAttachedToWindow()) {
            return null;
        }
        return ((FragmentService) Dependency.sDependency.getDependencyInner(FragmentService.class)).getFragmentHostManager(oplusQSContainerImpl);
    }

    public final void addTagListener(FragmentListener fragmentListener) {
        ArrayList arrayList = (ArrayList) this.mListeners.get("QS");
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.mListeners.put("QS", arrayList);
        }
        arrayList.add(fragmentListener);
        Fragment fragmentFindFragmentByTag = getFragmentManager().findFragmentByTag("QS");
        if (fragmentFindFragmentByTag == null || fragmentFindFragmentByTag.getView() == null) {
            return;
        }
        fragmentListener.onFragmentViewCreated(fragmentFindFragmentByTag);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.android.systemui.fragments.FragmentHostManager$1] */
    public final void createFragmentHost(Parcelable parcelable) {
        Trace.traceBegin(8L, "createFragmentHost");
        int priority = Looper.getMainLooper().getThread().getPriority();
        Looper.getMainLooper().getThread().setPriority(10);
        FragmentController fragmentControllerCreateController = FragmentController.createController(new HostCallbacks());
        this.mFragments = fragmentControllerCreateController;
        fragmentControllerCreateController.attachHost(null);
        this.mLifecycleCallbacks = new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.android.systemui.fragments.FragmentHostManager.1
            @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
                FragmentHostManager.this.mLeakDetector.getClass();
            }

            @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
                FragmentHostManager fragmentHostManager = FragmentHostManager.this;
                String tag = fragment.getTag();
                ArrayList arrayList = (ArrayList) fragmentHostManager.mListeners.get(tag);
                if (arrayList != null) {
                    FragmentHostManager$$ExternalSyntheticLambda1 fragmentHostManager$$ExternalSyntheticLambda1 = new FragmentHostManager$$ExternalSyntheticLambda1(0);
                    fragmentHostManager$$ExternalSyntheticLambda1.f$0 = tag;
                    fragmentHostManager$$ExternalSyntheticLambda1.f$1 = fragment;
                    VarHandle.storeStoreFence();
                    arrayList.forEach(fragmentHostManager$$ExternalSyntheticLambda1);
                }
            }

            @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
                FragmentHostManager fragmentHostManager = FragmentHostManager.this;
                String tag = fragment.getTag();
                ArrayList arrayList = (ArrayList) fragmentHostManager.mListeners.get(tag);
                if (arrayList != null) {
                    FragmentHostManager$$ExternalSyntheticLambda1 fragmentHostManager$$ExternalSyntheticLambda1 = new FragmentHostManager$$ExternalSyntheticLambda1(1);
                    fragmentHostManager$$ExternalSyntheticLambda1.f$0 = tag;
                    fragmentHostManager$$ExternalSyntheticLambda1.f$1 = fragment;
                    VarHandle.storeStoreFence();
                    arrayList.forEach(fragmentHostManager$$ExternalSyntheticLambda1);
                }
            }
        };
        this.mFragments.getFragmentManager().registerFragmentLifecycleCallbacks(this.mLifecycleCallbacks, true);
        if (parcelable != null) {
            this.mFragments.restoreAllState(parcelable, (FragmentManagerNonConfig) null);
        }
        this.mFragments.dispatchCreate();
        this.mFragments.dispatchStart();
        this.mFragments.dispatchResume();
        Looper.getMainLooper().getThread().setPriority(priority);
        Trace.traceEnd(8L);
    }

    public ExtensionFragmentManager getExtensionManager() {
        return this.mPlugins;
    }

    public FragmentManager getFragmentManager() {
        return this.mFragments.getFragmentManager();
    }

    public final void reloadFragments() {
        Trace.beginSection("FrargmentHostManager#reloadFragments");
        if (((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).shouldReloadImmediately()) {
            LogUtil.i(LogUtil.TAG_QS, "FragmentHostManager", "reloadFragments shouldReloadImmediately");
            reloadFragmentsImpl();
        } else {
            LogUtil.i(LogUtil.TAG_QS, "FragmentHostManager", "reloadFragments addIdleTasks");
            FragmentService fragmentService = (FragmentService) Dependency.sDependency.getDependencyInner(FragmentService.class);
            FragmentHostManager$$ExternalSyntheticLambda0 fragmentHostManager$$ExternalSyntheticLambda0 = new FragmentHostManager$$ExternalSyntheticLambda0();
            fragmentHostManager$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            fragmentService.getClass();
            LogUtil.i(LogUtil.TAG_QS, "FragmentService", "addIdleTasks host: " + this);
            synchronized (fragmentService.mIdleTasks) {
                try {
                    if (!fragmentService.mIdleTasks.containsKey(this)) {
                        fragmentService.mIdleTasks.put(this, fragmentHostManager$$ExternalSyntheticLambda0);
                    }
                    MessageQueue queue = Looper.getMainLooper().getQueue();
                    queue.removeIdleHandler(fragmentService.mIdleHandler);
                    queue.addIdleHandler(fragmentService.mIdleHandler);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Trace.endSection();
    }

    public final void reloadFragmentsImpl() {
        Trace.traceBegin(8L, "FrargmentHostManager#reloadFragments");
        Parcelable parcelableSaveAllState = null;
        try {
            this.mFragments.dispatchPause();
            parcelableSaveAllState = this.mFragments.saveAllState();
            this.mFragments.dispatchStop();
            this.mFragments.dispatchDestroy();
            this.mFragments.getFragmentManager().unregisterFragmentLifecycleCallbacks(this.mLifecycleCallbacks);
        } catch (IllegalStateException unused) {
            Log.e("FragmentHostManager", "Failed to destroy fragment host. This is expected to happen only in tests when displays are added and removed quickly");
        }
        createFragmentHost(parcelableSaveAllState);
        Trace.traceEnd(8L);
    }

    public final void removeTagListener(FragmentListener fragmentListener) {
        ArrayList arrayList = (ArrayList) this.mListeners.get("QS");
        if (arrayList != null && arrayList.remove(fragmentListener) && arrayList.size() == 0) {
            this.mListeners.remove("QS");
        }
    }
}
