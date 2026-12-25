package com.android.systemui.compose;

import android.view.View;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.android.systemui.lifecycle.ViewLifecycleOwner;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ComposeInitializer {
    public static final ComposeInitializer INSTANCE = new ComposeInitializer();

    public final void onAttachedToWindow(View view, boolean z) {
        if (ViewTreeLifecycleOwner.get(view) != null) {
            ComposeInitializer$$ExternalSyntheticBUOutline0.m("root ", view, " already has a LifecycleOwner");
            return;
        }
        Object parent = view.getParent();
        if ((parent instanceof View) && ((View) parent).getId() != 16908290) {
            Path$$ExternalSyntheticBUOutline0.m$1("ComposeInitializer.onAttachedToWindow(View) must be called on the content child.Outside of activities and dialogs, this is usually the top-most View of a window.");
            return;
        }
        ViewLifecycleOwner viewLifecycleOwner = new ViewLifecycleOwner(view, z);
        ComposeInitializer$onAttachedToWindow$savedStateRegistryOwner$1 composeInitializer$onAttachedToWindow$savedStateRegistryOwner$1 = new ComposeInitializer$onAttachedToWindow$savedStateRegistryOwner$1();
        composeInitializer$onAttachedToWindow$savedStateRegistryOwner$1.$lifecycleOwner = viewLifecycleOwner;
        SavedStateRegistryController savedStateRegistryControllerCreate = SavedStateRegistryController.Companion.create(composeInitializer$onAttachedToWindow$savedStateRegistryOwner$1);
        savedStateRegistryControllerCreate.performRestore(null);
        composeInitializer$onAttachedToWindow$savedStateRegistryOwner$1.savedStateRegistry = savedStateRegistryControllerCreate.getSavedStateRegistry();
        VarHandle.storeStoreFence();
        viewLifecycleOwner.onCreate();
        ViewTreeLifecycleOwner.set(view, viewLifecycleOwner);
        ViewTreeSavedStateRegistryOwner.set(view, composeInitializer$onAttachedToWindow$savedStateRegistryOwner$1);
    }

    public final void onDetachedFromWindow(View view) {
        ((ViewLifecycleOwner) ViewTreeLifecycleOwner.get(view)).onDestroy();
        ViewTreeLifecycleOwner.set(view, null);
        ViewTreeSavedStateRegistryOwner.set(view, null);
    }

    public final void onAttachedToWindow(View view) {
        onAttachedToWindow(view, false);
    }
}
