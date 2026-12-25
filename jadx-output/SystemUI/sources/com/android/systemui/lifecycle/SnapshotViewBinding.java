package com.android.systemui.lifecycle;

import android.view.View;
import androidx.compose.runtime.snapshots.MutableSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SnapshotViewBinding implements View.OnAttachStateChangeListener {
    private final Function1 onError;
    private final Function0 performBind;

    public SnapshotViewBinding(Function0 function0, Function1 function1) {
        this.performBind = function0;
        this.onError = function1;
    }

    public final Function1 getOnError() {
        return this.onError;
    }

    public final Function0 getPerformBind() {
        return this.performBind;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        MutableSnapshot mutableSnapshotTakeMutableSnapshot = Snapshot.Companion.takeMutableSnapshot(null, null);
        try {
            Snapshot snapshotMakeCurrent = mutableSnapshotTakeMutableSnapshot.makeCurrent();
            try {
                SnapshotViewBindingKt.access$getBindingRoot(view.getRootView()).performBindOf(this);
                mutableSnapshotTakeMutableSnapshot.apply().check();
            } finally {
                mutableSnapshotTakeMutableSnapshot.restoreCurrent(snapshotMakeCurrent);
            }
        } finally {
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        SnapshotViewBindingKt.access$getBindingRoot(view.getRootView()).forgetBinding(this);
    }
}
