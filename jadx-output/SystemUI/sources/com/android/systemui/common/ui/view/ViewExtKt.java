package com.android.systemui.common.ui.view;

import android.view.View;
import android.view.ViewGroup;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ViewExtKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.common.ui.view.ViewExtKt$onLayoutChanged$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements View.OnLayoutChangeListener {
        public /* synthetic */ Function1 $onLayoutChanged;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Function1 function1 = this.$onLayoutChanged;
            view.getClass();
            function1.invoke(view);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.common.ui.view.ViewExtKt$onLayoutChanged$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements DisposableHandle {
        public /* synthetic */ View.OnLayoutChangeListener $listener;
        public /* synthetic */ View $this_onLayoutChanged;

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            this.$this_onLayoutChanged.removeOnLayoutChangeListener(this.$listener);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.common.ui.view.ViewExtKt$onTouchListener$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    public final class C12591 implements DisposableHandle {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ View $this_onTouchListener;

        public /* synthetic */ C12591(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            switch (this.$r8$classId) {
                case 0:
                    this.$this_onTouchListener.setOnTouchListener(null);
                    break;
                default:
                    this.$this_onTouchListener.setOnApplyWindowInsetsListener(null);
                    break;
            }
        }
    }

    public static final DisposableHandle onApplyWindowInsets(View view, View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListener);
        C12591 c12591 = new C12591(1);
        c12591.$this_onTouchListener = view;
        VarHandle.storeStoreFence();
        return c12591;
    }

    public static final DisposableHandle onLayoutChanged(View view, View.OnLayoutChangeListener onLayoutChangeListener) {
        view.addOnLayoutChangeListener(onLayoutChangeListener);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_onLayoutChanged = view;
        anonymousClass2.$listener = onLayoutChangeListener;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }

    public static final DisposableHandle onTouchListener(View view, View.OnTouchListener onTouchListener) {
        view.setOnTouchListener(onTouchListener);
        C12591 c12591 = new C12591(0);
        c12591.$this_onTouchListener = view;
        VarHandle.storeStoreFence();
        return c12591;
    }

    public static final void setImportantForAccessibilityYesNo(View view, boolean z) {
        view.setImportantForAccessibility(z ? 1 : 2);
    }

    public static final void updateLongClickListener(View view, View.OnLongClickListener onLongClickListener) {
        view.setOnLongClickListener(onLongClickListener);
        if (onLongClickListener == null) {
            view.setLongClickable(false);
        }
    }

    public static final void updateMargin(View view, int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.leftMargin = i;
            marginLayoutParams2.topMargin = i2;
            marginLayoutParams2.rightMargin = i3;
            marginLayoutParams2.bottomMargin = i4;
            marginLayoutParams = marginLayoutParams2;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    public static /* synthetic */ void updateMargin$default(View view, int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            i = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
        }
        if ((i5 & 2) != 0) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            i2 = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
        }
        if ((i5 & 4) != 0) {
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            i3 = marginLayoutParams3 != null ? marginLayoutParams3.rightMargin : 0;
        }
        if ((i5 & 8) != 0) {
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            i4 = marginLayoutParams4 != null ? marginLayoutParams4.bottomMargin : 0;
        }
        updateMargin(view, i, i2, i3, i4);
    }

    public static final DisposableHandle onLayoutChanged(View view, Function1 function1) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onLayoutChanged = function1;
        VarHandle.storeStoreFence();
        return onLayoutChanged(view, anonymousClass1);
    }
}
