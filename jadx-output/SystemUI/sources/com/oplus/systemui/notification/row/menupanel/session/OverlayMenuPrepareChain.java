package com.oplus.systemui.notification.row.menupanel.session;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuPrepareChain implements OverlayMenuPrepare {
    private OverlayMenuPrepareCallback callback;
    public boolean cancelled;
    public int index;
    private final List<OverlayMenuPrepare> steps;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepareChain$startNext$1, reason: invalid class name */
    public final class AnonymousClass1 implements OverlayMenuPrepareCallback {
        public /* synthetic */ int $stepIndex;
        public /* synthetic */ OverlayMenuPrepareChain this$0;

        @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepareCallback
        public final void onFailed(String str) {
            OverlayMenuPrepareCallback overlayMenuPrepareCallback;
            OverlayMenuPrepareChain overlayMenuPrepareChain = this.this$0;
            if (overlayMenuPrepareChain.cancelled || (overlayMenuPrepareCallback = overlayMenuPrepareChain.callback) == null) {
                return;
            }
            overlayMenuPrepareCallback.onFailed(str);
        }

        @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepareCallback
        public final void onReady() {
            OverlayMenuPrepareChain overlayMenuPrepareChain = this.this$0;
            if (overlayMenuPrepareChain.cancelled) {
                return;
            }
            overlayMenuPrepareChain.index = this.$stepIndex + 1;
            overlayMenuPrepareChain.startNext();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OverlayMenuPrepareChain(List<? extends OverlayMenuPrepare> list) {
        this.steps = list;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public final void cancel() {
        this.cancelled = true;
        OverlayMenuPrepare overlayMenuPrepare = (OverlayMenuPrepare) CollectionsKt___CollectionsKt.getOrNull(this.steps, this.index);
        if (overlayMenuPrepare != null) {
            overlayMenuPrepare.cancel();
        }
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public void start(OverlayMenuPrepareCallback overlayMenuPrepareCallback) {
        this.callback = overlayMenuPrepareCallback;
        this.index = 0;
        this.cancelled = false;
        if (this.steps.isEmpty()) {
            overlayMenuPrepareCallback.onReady();
        } else {
            startNext();
        }
    }

    public final void startNext() {
        if (this.cancelled) {
            return;
        }
        if (this.index >= this.steps.size()) {
            OverlayMenuPrepareCallback overlayMenuPrepareCallback = this.callback;
            if (overlayMenuPrepareCallback != null) {
                overlayMenuPrepareCallback.onReady();
                return;
            }
            return;
        }
        int i = this.index;
        OverlayMenuPrepare overlayMenuPrepare = this.steps.get(i);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$stepIndex = i;
        VarHandle.storeStoreFence();
        overlayMenuPrepare.start(anonymousClass1);
    }
}
