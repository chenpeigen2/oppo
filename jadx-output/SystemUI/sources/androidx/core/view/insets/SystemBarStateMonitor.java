package androidx.core.view.insets;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.Insets;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SystemBarStateMonitor {
    public ArrayList mCallbacks;
    public int mColorHint;
    public AnonymousClass1 mDetector;
    public Insets mInsets;
    public Insets mInsetsIgnoringVisibility;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.core.view.insets.SystemBarStateMonitor$3, reason: invalid class name */
    public final class AnonymousClass3 implements View.OnAttachStateChangeListener {
        public /* synthetic */ AnonymousClass1 val$child;
        public /* synthetic */ ViewGroup val$group;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.val$group.addView(this.val$child, 0);
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.val$group.addView(this.val$child, 0);
            view.removeOnAttachStateChangeListener(this);
        }
    }
}
