package com.android.settingslib.widget;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface FragmentAttachablePreference {
    void displayCustomDialog(Fragment fragment, String str);

    void onFragmentViewCreated(LifecycleOwner lifecycleOwner);
}
