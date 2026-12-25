package com.oplus.systemui.notification.lockscreen.capsule.utils;

import android.content.res.Resources;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ViewExpandKtKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.lockscreen.capsule.utils.ViewExpandKtKt$addOnPreDraw$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ Function0 $action;
        public /* synthetic */ View $this_addOnPreDraw;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            this.$action.invoke();
            this.$this_addOnPreDraw.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    public static final void addOnPreDraw(View view, Function0 function0) {
        if (view == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$action = function0;
        anonymousClass1.$this_addOnPreDraw = view;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnPreDrawListener(anonymousClass1);
    }

    public static final String getActionName(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        return action != 0 ? action != 1 ? action != 2 ? action != 3 ? "ACTION_UNKNOWN" : "ACTION_CANCEL" : "ACTION_MOVE" : "ACTION_UP" : "ACTION_DOWN";
    }

    public static final float getDimensionFloat(Resources resources, int i, float f) {
        Object objM10817constructorimpl;
        try {
            TypedValue typedValue = new TypedValue();
            resources.getValue(i, typedValue, true);
            objM10817constructorimpl = Result.m10817constructorimpl(Float.valueOf(typedValue.getFloat()));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Float fValueOf = Float.valueOf(f);
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = fValueOf;
        }
        return ((Number) objM10817constructorimpl).floatValue();
    }

    public static final void setHeight(View view, int i) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    public static final void setPivotXY(View view, float f, float f2) {
        if (view == null) {
            return;
        }
        view.setPivotX(f);
        view.setPivotY(f2);
    }

    public static final void setScaleXY(View view, float f, float f2) {
        if (view == null) {
            return;
        }
        view.setScaleX(f);
        view.setScaleY(f2);
    }

    public static final void setWidth(View view, int i) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.width = i;
        view.setLayoutParams(layoutParams);
    }

    public static final void setHeight(View view, float f) {
        setHeight(view, (int) f);
    }

    public static final void setWidth(View view, float f) {
        setWidth(view, (int) f);
    }
}
