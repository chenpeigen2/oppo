package com.android.systemui.fragments;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.ArrayMap;
import android.view.View;
import com.android.settingslib.applications.InterestingConfigChanges;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.util.leak.LeakDetector;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: com.android.systemui.fragments.FragmentHostManager_Factory, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1332FragmentHostManager_Factory {
    public static FragmentHostManager newInstance(View view, FragmentService fragmentService, LeakDetector leakDetector) {
        FragmentHostManager fragmentHostManager = new FragmentHostManager();
        fragmentHostManager.mHandler = new Handler(Looper.getMainLooper());
        fragmentHostManager.mListeners = new HashMap();
        InterestingConfigChanges interestingConfigChanges = new InterestingConfigChanges(-1073741820);
        fragmentHostManager.mConfigChanges = interestingConfigChanges;
        FragmentHostManager.ExtensionFragmentManager extensionFragmentManager = new FragmentHostManager.ExtensionFragmentManager();
        extensionFragmentManager.this$0 = fragmentHostManager;
        extensionFragmentManager.mExtensionLookup = new ArrayMap();
        VarHandle.storeStoreFence();
        fragmentHostManager.mPlugins = extensionFragmentManager;
        Context context = view.getContext();
        fragmentHostManager.mContext = context;
        fragmentHostManager.mManager = fragmentService;
        fragmentHostManager.mRootView = view;
        fragmentHostManager.mLeakDetector = leakDetector;
        interestingConfigChanges.applyNewConfig(context.getResources());
        fragmentHostManager.createFragmentHost(null);
        VarHandle.storeStoreFence();
        return fragmentHostManager;
    }
}
