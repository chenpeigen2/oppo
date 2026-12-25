package com.android.systemui.animation.back;

import android.util.DisplayMetrics;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedDispatcher;
import com.android.app.animation.Interpolators;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class OnBackAnimationCallbackExtensionKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.animation.back.OnBackAnimationCallbackExtensionKt$registerOnBackInvokedCallbackOnViewAttached$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ OnBackAnimationCallback $onBackAnimationCallback;
        public /* synthetic */ OnBackInvokedDispatcher $onBackInvokedDispatcher;
        public /* synthetic */ int $priority;
        public /* synthetic */ View $this_registerOnBackInvokedCallbackOnViewAttached;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.$onBackInvokedDispatcher.registerOnBackInvokedCallback(this.$priority, this.$onBackAnimationCallback);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.$this_registerOnBackInvokedCallbackOnViewAttached.removeOnAttachStateChangeListener(this);
            this.$onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.$onBackAnimationCallback);
        }
    }

    public static final OnBackAnimationCallback onBackAnimationCallbackFrom(BackAnimationSpec backAnimationSpec, DisplayMetrics displayMetrics, Function1 function1, Function1 function12, Function0 function0, Function0 function02) {
        return new FlingOnBackAnimationCallback(displayMetrics, backAnimationSpec, function1, function0, function02, Interpolators.LINEAR) { // from class: com.android.systemui.animation.back.OnBackAnimationCallbackExtensionKt.onBackAnimationCallbackFrom.4
            public final /* synthetic */ BackAnimationSpec $backAnimationSpec;
            public final /* synthetic */ DisplayMetrics $displayMetrics;
            public final /* synthetic */ Function0 $onBackCancelled;
            public final /* synthetic */ Function0 $onBackInvoked;
            public final /* synthetic */ Function1 $onBackProgressed;
            public float initialY;
            public final BackTransformation lastTransformation;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interpolator);
                interpolator.getClass();
                this.lastTransformation = new BackTransformation(Float.NaN, Float.NaN, Float.NaN, null);
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackCancelledCompat() {
                this.$onBackCancelled.invoke();
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackInvokedCompat() {
                this.$onBackInvoked.invoke();
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackProgressedCompat(BackEvent backEvent) {
                this.$backAnimationSpec.getBackTransformation(backEvent, (backEvent.getTouchY() - this.initialY) / this.$displayMetrics.heightPixels, this.lastTransformation);
                this.$onBackProgressed.invoke(this.lastTransformation);
            }

            @Override // com.android.systemui.animation.back.FlingOnBackAnimationCallback
            public final void onBackStartedCompat(BackEvent backEvent) {
                this.initialY = backEvent.getTouchY();
                this.$onBackStarted.invoke(backEvent);
            }
        };
    }

    public static final void registerOnBackInvokedCallbackOnViewAttached(View view, OnBackInvokedDispatcher onBackInvokedDispatcher, OnBackAnimationCallback onBackAnimationCallback, int i) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onBackInvokedDispatcher = onBackInvokedDispatcher;
        anonymousClass1.$priority = i;
        anonymousClass1.$onBackAnimationCallback = onBackAnimationCallback;
        anonymousClass1.$this_registerOnBackInvokedCallbackOnViewAttached = view;
        VarHandle.storeStoreFence();
        view.addOnAttachStateChangeListener(anonymousClass1);
        if (view.isAttachedToWindow()) {
            onBackInvokedDispatcher.registerOnBackInvokedCallback(i, onBackAnimationCallback);
        }
    }
}
