package com.android.systemui.fragments;

import android.app.Fragment;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.util.ArrayMap;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.settingslib.applications.InterestingConfigChanges;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.composefragment.QSFragmentCompose;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Iterator;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class FragmentService implements Dumpable {
    public final AnonymousClass1 mConfigurationListener;
    public final FragmentHostManager.Factory mFragmentHostManagerFactory;
    public final FragmentService$$ExternalSyntheticLambda0 mIdleHandler;
    public final HashMap mIdleTasks;
    public final ArrayMap mHosts = new ArrayMap();
    public final ArrayMap mInjectionMap = new ArrayMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.fragments.FragmentService$1, reason: invalid class name */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ FragmentService this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            boolean zApplyNewConfig;
            MessageQueue queue = Looper.getMainLooper().getQueue();
            FragmentService fragmentService = this.this$0;
            FragmentService$$ExternalSyntheticLambda0 fragmentService$$ExternalSyntheticLambda0 = fragmentService.mIdleHandler;
            queue.removeIdleHandler(fragmentService$$ExternalSyntheticLambda0);
            Iterator it = fragmentService.mHosts.values().iterator();
            while (it.hasNext()) {
                FragmentHostManager fragmentHostManager = ((FragmentHostState) it.next()).mFragmentHostManager;
                InterestingConfigChanges interestingConfigChanges = fragmentHostManager.mConfigChanges;
                Fragment fragmentFindFragmentByTag = fragmentHostManager.getFragmentManager().findFragmentByTag("QS");
                OplusQuickSettingsEx oplusQuickSettingsEx = (OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class);
                if (oplusQuickSettingsEx.isSeparateMode() || (fragmentFindFragmentByTag instanceof QSFragmentCompose)) {
                    zApplyNewConfig = interestingConfigChanges.applyNewConfig(fragmentHostManager.mContext.getResources());
                } else {
                    LogUtil.i(LogUtil.TAG_QS, "FragmentHostManager", "onConfigurationChanged qsFragment");
                    zApplyNewConfig = oplusQuickSettingsEx.shouldReloadFragments(fragmentHostManager.mFragments, configuration, interestingConfigChanges, fragmentHostManager.mContext);
                }
                if (zApplyNewConfig) {
                    fragmentHostManager.reloadFragments();
                } else {
                    fragmentHostManager.mFragments.dispatchConfigurationChanged(configuration);
                }
            }
            queue.addIdleHandler(fragmentService$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FragmentHostState {
        public FragmentHostManager mFragmentHostManager;

        public FragmentHostManager getFragmentHostManager() {
            return this.mFragmentHostManager;
        }
    }

    public FragmentService(FragmentHostManager.Factory factory, ConfigurationController configurationController, DumpManager dumpManager) {
        new Handler();
        this.mIdleTasks = new HashMap();
        FragmentService$$ExternalSyntheticLambda0 fragmentService$$ExternalSyntheticLambda0 = new FragmentService$$ExternalSyntheticLambda0();
        fragmentService$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mIdleHandler = fragmentService$$ExternalSyntheticLambda0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass1;
        this.mFragmentHostManagerFactory = factory;
        configurationController.addCallback(anonymousClass1);
        dumpManager.registerNormalDumpable(this);
    }

    public final void addFragmentInstantiationProvider(Class cls, Provider provider) {
        String name = cls.getName();
        if (this.mInjectionMap.containsKey(name)) {
            ConstraintSet$$ExternalSyntheticOutline0.m("Fragment ", name, " is already provided by different Dagger component; Not adding method", "FragmentService");
        } else {
            this.mInjectionMap.put(name, provider);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Dumping fragments:");
        Iterator it = this.mHosts.values().iterator();
        while (it.hasNext()) {
            ((FragmentHostState) it.next()).mFragmentHostManager.getFragmentManager().dump("  ", null, printWriter, strArr);
        }
    }

    public final FragmentHostManager getFragmentHostManager(View view) {
        View rootView = view.getRootView();
        FragmentHostState fragmentHostState = (FragmentHostState) this.mHosts.get(rootView);
        if (fragmentHostState == null) {
            fragmentHostState = new FragmentHostState();
            fragmentHostState.mFragmentHostManager = this.mFragmentHostManagerFactory.create(rootView);
            VarHandle.storeStoreFence();
            this.mHosts.put(rootView, fragmentHostState);
        }
        return fragmentHostState.getFragmentHostManager();
    }

    public ArrayMap<String, Provider> getInjectionMap() {
        return this.mInjectionMap;
    }
}
