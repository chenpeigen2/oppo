package androidx.core.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlin.sequences.SequencesKt__SequencesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ViewKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.core.view.ViewKt$doOnAttach$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ Function1 $action;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ View $this_doOnAttach;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        private final void onViewAttachedToWindow$androidx$core$view$ViewKt$doOnDetach$1(View view) {
        }

        private final void onViewDetachedFromWindow$androidx$core$view$ViewKt$doOnAttach$1(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            switch (this.$r8$classId) {
                case 0:
                    this.$this_doOnAttach.removeOnAttachStateChangeListener(this);
                    this.$action.invoke(view);
                    break;
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            switch (this.$r8$classId) {
                case 0:
                    break;
                default:
                    this.$this_doOnAttach.removeOnAttachStateChangeListener(this);
                    this.$action.invoke(view);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.core.view.ViewKt$doOnNextLayout$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    public final class ViewOnLayoutChangeListenerC11161 implements View.OnLayoutChangeListener {
        public /* synthetic */ Function1 $action;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ ViewOnLayoutChangeListenerC11161(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            switch (this.$r8$classId) {
                case 0:
                    view.removeOnLayoutChangeListener(this);
                    this.$action.invoke(view);
                    break;
                default:
                    view.removeOnLayoutChangeListener(this);
                    this.$action.invoke(view);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.core.view.ViewKt$doOnPreDraw$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    public final class RunnableC11171 implements Runnable {
        public /* synthetic */ Function1 $action;
        public /* synthetic */ View $this_doOnPreDraw;

        @Override // java.lang.Runnable
        public final void run() {
            this.$action.invoke(this.$this_doOnPreDraw);
        }
    }

    public static final void doOnAttach(View view, Function1 function1) {
        if (view.isAttachedToWindow()) {
            function1.invoke(view);
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$this_doOnAttach = view;
        anonymousClass1.$action = function1;
        VarHandle.storeStoreFence();
        view.addOnAttachStateChangeListener(anonymousClass1);
    }

    public static final void doOnDetach(View view, Function1 function1) {
        if (!view.isAttachedToWindow()) {
            function1.invoke(view);
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.$this_doOnAttach = view;
        anonymousClass1.$action = function1;
        VarHandle.storeStoreFence();
        view.addOnAttachStateChangeListener(anonymousClass1);
    }

    public static final void doOnLayout(View view, Function1 function1) {
        if (view.isLaidOut() && !view.isLayoutRequested()) {
            function1.invoke(view);
            return;
        }
        ViewOnLayoutChangeListenerC11161 viewOnLayoutChangeListenerC11161 = new ViewOnLayoutChangeListenerC11161(1);
        viewOnLayoutChangeListenerC11161.$action = function1;
        VarHandle.storeStoreFence();
        view.addOnLayoutChangeListener(viewOnLayoutChangeListenerC11161);
    }

    public static final void doOnNextLayout(View view, Function1 function1) {
        ViewOnLayoutChangeListenerC11161 viewOnLayoutChangeListenerC11161 = new ViewOnLayoutChangeListenerC11161(0);
        viewOnLayoutChangeListenerC11161.$action = function1;
        VarHandle.storeStoreFence();
        view.addOnLayoutChangeListener(viewOnLayoutChangeListenerC11161);
    }

    public static final OneShotPreDrawListener doOnPreDraw(View view, Function1 function1) {
        RunnableC11171 runnableC11171 = new RunnableC11171();
        runnableC11171.$action = function1;
        runnableC11171.$this_doOnPreDraw = view;
        VarHandle.storeStoreFence();
        return OneShotPreDrawListener.add(view, runnableC11171);
    }

    public static final Bitmap drawToBitmap(View view, Bitmap.Config config) {
        if (!view.isLaidOut()) {
            Path$$ExternalSyntheticBUOutline0.m$1("View needs to be laid out before calling drawToBitmap()");
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.translate(-view.getScrollX(), -view.getScrollY());
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static final Sequence getAllViews(View view) {
        return SequencesKt__SequenceBuilderKt.sequence(new ViewKt$allViews$1(view, null));
    }

    public static final Sequence getAncestors(View view) {
        return SequencesKt__SequencesKt.generateSequence(view.getParent(), ViewKt$ancestors$1.INSTANCE);
    }

    public static final int getMarginBottom(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.bottomMargin;
        }
        return 0;
    }

    public static final int getMarginEnd(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd();
        }
        return 0;
    }

    public static final int getMarginLeft(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.leftMargin;
        }
        return 0;
    }

    public static final int getMarginRight(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.rightMargin;
        }
        return 0;
    }

    public static final int getMarginStart(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart();
        }
        return 0;
    }

    public static final int getMarginTop(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            return marginLayoutParams.topMargin;
        }
        return 0;
    }

    public static final boolean isGone(View view) {
        return view.getVisibility() == 8;
    }

    public static final boolean isInvisible(View view) {
        return view.getVisibility() == 4;
    }

    public static final boolean isVisible(View view) {
        return view.getVisibility() == 0;
    }

    public static final Runnable postDelayed(View view, long j, Function0 function0) {
        ViewKt$postDelayed$runnable$1 viewKt$postDelayed$runnable$1 = new ViewKt$postDelayed$runnable$1();
        viewKt$postDelayed$runnable$1.$action = function0;
        VarHandle.storeStoreFence();
        view.postDelayed(viewKt$postDelayed$runnable$1, j);
        return viewKt$postDelayed$runnable$1;
    }

    public static final Runnable postOnAnimationDelayed(View view, long j, Function0 function0) {
        ViewKt$$ExternalSyntheticLambda1 viewKt$$ExternalSyntheticLambda1 = new ViewKt$$ExternalSyntheticLambda1();
        viewKt$$ExternalSyntheticLambda1.f$0 = function0;
        VarHandle.storeStoreFence();
        view.postOnAnimationDelayed(viewKt$$ExternalSyntheticLambda1, j);
        return viewKt$$ExternalSyntheticLambda1;
    }

    public static final void setGone(View view, boolean z) {
        view.setVisibility(z ? 8 : 0);
    }

    public static final void setInvisible(View view, boolean z) {
        view.setVisibility(z ? 4 : 0);
    }

    public static final void setPadding(View view, int i) {
        view.setPadding(i, i, i, i);
    }

    public static final void setVisible(View view, boolean z) {
        view.setVisibility(z ? 0 : 8);
    }

    public static final void updateLayoutParams(View view, Function1 function1) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        } else {
            function1.invoke(layoutParams);
            view.setLayoutParams(layoutParams);
        }
    }

    public static final void updatePadding(View view, int i, int i2, int i3, int i4) {
        view.setPadding(i, i2, i3, i4);
    }

    public static final void updatePaddingRelative(View view, int i, int i2, int i3, int i4) {
        view.setPaddingRelative(i, i2, i3, i4);
    }
}
