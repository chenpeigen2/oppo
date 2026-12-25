package com.android.systemui.fragments;

import android.app.Fragment;
import android.content.Context;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.plugins.FragmentBase;
import com.android.systemui.statusbar.policy.ExtensionControllerImpl;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ExtensionFragmentListener implements Consumer {
    public ExtensionControllerImpl.ExtensionImpl mExtension;
    public FragmentHostManager mFragmentHostManager;
    public String mOldClass;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        FragmentBase fragmentBase = (FragmentBase) obj;
        if (Fragment.class.isInstance(fragmentBase)) {
            FragmentHostManager.ExtensionFragmentManager extensionManager = this.mFragmentHostManager.getExtensionManager();
            String str = this.mOldClass;
            String name = fragmentBase.getClass().getName();
            Context context = this.mExtension.getContext();
            FragmentHostManager fragmentHostManager = extensionManager.this$0;
            if (str != null) {
                extensionManager.mExtensionLookup.remove(str);
            }
            extensionManager.mExtensionLookup.put(name, context);
            fragmentHostManager.getFragmentManager().beginTransaction().replace(R.id.qs_frame, extensionManager.instantiate(context, name, null), "QS").commit();
            fragmentHostManager.reloadFragments();
            this.mOldClass = fragmentBase.getClass().getName();
        } else {
            Log.e("ExtensionFragmentListener", fragmentBase.getClass().getName().concat(" must be a Fragment"));
        }
        ExtensionControllerImpl.ExtensionImpl extensionImpl = this.mExtension;
        if (extensionImpl.mItem != null) {
            extensionImpl.this$0.mLeakDetector.getClass();
        }
        extensionImpl.mItem = null;
    }
}
