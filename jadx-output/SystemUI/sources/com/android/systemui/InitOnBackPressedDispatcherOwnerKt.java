package com.android.systemui;

import android.view.View;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.ViewTreeOnBackPressedDispatcherOwner;
import androidx.lifecycle.Lifecycle;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class InitOnBackPressedDispatcherOwnerKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.InitOnBackPressedDispatcherOwnerKt$initOnBackPressedDispatcherOwner$1, reason: invalid class name */
    public final class AnonymousClass1 implements OnBackPressedDispatcherOwner {
        public Lifecycle lifecycle;
        public OnBackPressedDispatcher onBackPressedDispatcher;

        @Override // androidx.activity.OnBackPressedDispatcherOwner
        public Lifecycle getLifecycle() {
            return this.lifecycle;
        }

        @Override // androidx.activity.OnBackPressedDispatcherOwner
        public OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return this.onBackPressedDispatcher;
        }
    }

    public static final void initOnBackPressedDispatcherOwner(View view, Lifecycle lifecycle, boolean z) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        OnBackPressedDispatcher onBackPressedDispatcher = new OnBackPressedDispatcher(null);
        onBackPressedDispatcher.setOnBackInvokedDispatcher(view.getViewRootImpl().getOnBackInvokedDispatcher());
        anonymousClass1.onBackPressedDispatcher = onBackPressedDispatcher;
        anonymousClass1.lifecycle = lifecycle;
        VarHandle.storeStoreFence();
        ViewTreeOnBackPressedDispatcherOwner.set(view, anonymousClass1);
    }
}
