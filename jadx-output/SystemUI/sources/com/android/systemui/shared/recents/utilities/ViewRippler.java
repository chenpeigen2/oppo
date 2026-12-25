package com.android.systemui.shared.recents.utilities;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ViewRippler {
    public AnonymousClass1 mRipple;
    public View mRoot;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.recents.utilities.ViewRippler$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ViewRippler this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.mRoot.isAttachedToWindow()) {
                this.this$0.mRoot.setPressed(true);
                this.this$0.mRoot.setPressed(false);
            }
        }
    }
}
