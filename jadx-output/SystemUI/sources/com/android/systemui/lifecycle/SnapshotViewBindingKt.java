package com.android.systemui.lifecycle;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import android.view.View;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class SnapshotViewBindingKt {
    public static final SnapshotViewBindingRoot access$getBindingRoot(View view) {
        Looper looper;
        Object tag = view.getTag(R.id.snapshot_view_binding_root);
        SnapshotViewBindingRoot snapshotViewBindingRoot = tag instanceof SnapshotViewBindingRoot ? (SnapshotViewBindingRoot) tag : null;
        if (snapshotViewBindingRoot != null) {
            return snapshotViewBindingRoot;
        }
        Handler handler = view.getHandler();
        if (handler == null || (looper = handler.getLooper()) == null) {
            SnapshotViewBindingKt$$ExternalSyntheticBUOutline0.m(view, " is not attached to a window");
            return null;
        }
        SnapshotViewBindingRoot snapshotViewBindingRoot2 = new SnapshotViewBindingRoot(Handler.createAsync(looper), Choreographer.getInstance());
        view.setTag(R.id.snapshot_view_binding_root, snapshotViewBindingRoot2);
        SnapshotViewBindingKt$bindingRoot$1 snapshotViewBindingKt$bindingRoot$1 = new SnapshotViewBindingKt$bindingRoot$1();
        snapshotViewBindingKt$bindingRoot$1.$newRoot = snapshotViewBindingRoot2;
        VarHandle.storeStoreFence();
        view.addOnAttachStateChangeListener(snapshotViewBindingKt$bindingRoot$1);
        if (view.isAttachedToWindow()) {
            snapshotViewBindingRoot2.start();
        }
        return snapshotViewBindingRoot2;
    }

    public static final void clearBinding(View view) {
        Object tag = view.getTag(R.id.snapshot_view_binding);
        SnapshotViewBinding snapshotViewBinding = tag instanceof SnapshotViewBinding ? (SnapshotViewBinding) tag : null;
        if (snapshotViewBinding != null) {
            view.removeOnAttachStateChangeListener(snapshotViewBinding);
            if (view.isAttachedToWindow()) {
                snapshotViewBinding.onViewDetachedFromWindow(view);
            }
        }
    }

    public static final void setSnapshotBinding(View view, Function1 function1, Function0 function0) {
        clearBinding(view);
        View.OnAttachStateChangeListener snapshotViewBinding = new SnapshotViewBinding(function0, function1);
        view.setTag(R.id.snapshot_view_binding, snapshotViewBinding);
        view.addOnAttachStateChangeListener(snapshotViewBinding);
        if (view.isAttachedToWindow()) {
            snapshotViewBinding.onViewAttachedToWindow(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setSnapshotBinding$lambda$0(Throwable th) throws Throwable {
        throw th;
    }
}
