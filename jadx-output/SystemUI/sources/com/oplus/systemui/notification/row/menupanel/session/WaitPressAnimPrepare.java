package com.oplus.systemui.notification.row.menupanel.session;

import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.OplusExpandableViewEx;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WaitPressAnimPrepare implements OverlayMenuPrepare {
    public boolean cancelled;
    private final View row;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.menupanel.session.WaitPressAnimPrepare$start$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OverlayMenuPrepareCallback $callback;
        public /* synthetic */ WaitPressAnimPrepare this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.cancelled) {
                return;
            }
            this.$callback.onReady();
        }
    }

    public WaitPressAnimPrepare(View view) {
        this.row = view;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public final void cancel() {
        this.cancelled = true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public void start(OverlayMenuPrepareCallback overlayMenuPrepareCallback) {
        OplusExpandableViewEx oplusExpandableViewEx;
        this.cancelled = false;
        View view = this.row;
        OplusExpandableViewEx oplusExpandableViewEx2 = null;
        ExpandableNotificationRow expandableNotificationRow = view instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) view : null;
        if (expandableNotificationRow == null || (oplusExpandableViewEx = expandableNotificationRow.mExpandableViewEx) == null) {
            OplusCustomRow oplusCustomRow = view instanceof OplusCustomRow ? (OplusCustomRow) view : null;
            if (oplusCustomRow != null) {
                oplusExpandableViewEx2 = oplusCustomRow.mExpandableViewEx;
            }
        } else {
            oplusExpandableViewEx2 = oplusExpandableViewEx;
        }
        if (oplusExpandableViewEx2 == null) {
            overlayMenuPrepareCallback.onReady();
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$callback = overlayMenuPrepareCallback;
        VarHandle.storeStoreFence();
        oplusExpandableViewEx2.executeRunnableAnimationFinish(anonymousClass1);
    }
}
