package com.android.systemui.biometrics;

import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class UdfpsControllerOverlay$show$2$1 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public /* synthetic */ View $this_apply;
    public /* synthetic */ UdfpsControllerOverlay this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.UdfpsControllerOverlay$show$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnHoverListener {
        public /* synthetic */ UdfpsControllerOverlay this$0;

        @Override // android.view.View.OnHoverListener
        public final boolean onHover(View view, MotionEvent motionEvent) {
            Function2 function2 = this.this$0.onTouch;
            view.getClass();
            motionEvent.getClass();
            return ((Boolean) function2.invoke(view, motionEvent)).booleanValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.biometrics.UdfpsControllerOverlay$show$2$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnTouchListener {
        public /* synthetic */ UdfpsControllerOverlay this$0;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            Function2 function2 = this.this$0.onTouch;
            view.getClass();
            motionEvent.getClass();
            return ((Boolean) function2.invoke(view, motionEvent)).booleanValue();
        }
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        boolean zIsTouchExplorationEnabled = this.this$0.accessibilityManager.isTouchExplorationEnabled();
        View view = this.$this_apply;
        if (zIsTouchExplorationEnabled) {
            UdfpsControllerOverlay udfpsControllerOverlay = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = udfpsControllerOverlay;
            VarHandle.storeStoreFence();
            view.setOnHoverListener(anonymousClass1);
            this.$this_apply.setOnTouchListener(null);
            this.this$0.getClass();
            return;
        }
        view.setOnHoverListener(null);
        View view2 = this.$this_apply;
        UdfpsControllerOverlay udfpsControllerOverlay2 = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = udfpsControllerOverlay2;
        VarHandle.storeStoreFence();
        view2.setOnTouchListener(anonymousClass2);
        this.this$0.getClass();
    }
}
