package com.oplus.systemui.qs.detail.flashlight;

import android.content.Context;
import android.graphics.ColorFilter;
import android.view.View;
import com.oplus.vfxsdk.rsview.COEShadowDrawable;
import com.oplus.vfxsdk.rsview.RuntimeShaderOptions;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class COENeedShadowDrawable extends COEShadowDrawable {
    private View.OnAttachStateChangeListener attachStateChangeListener;
    private WeakReference<View> weakHostView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.detail.flashlight.COENeedShadowDrawable$bind$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            view.invalidate();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    public COENeedShadowDrawable(Context context, String str, boolean z, RuntimeShaderOptions runtimeShaderOptions) {
        super(context, str, z, runtimeShaderOptions);
    }

    public final COENeedShadowDrawable bind(View view) {
        WeakReference<View> weakReference;
        View view2;
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.attachStateChangeListener;
        if (onAttachStateChangeListener != null && (weakReference = this.weakHostView) != null && (view2 = weakReference.get()) != null) {
            view2.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        this.attachStateChangeListener = null;
        this.weakHostView = new WeakReference<>(view);
        if (view != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            this.attachStateChangeListener = anonymousClass1;
            view.addOnAttachStateChangeListener(anonymousClass1);
            view.invalidate();
        }
        return this;
    }

    @Override // com.oplus.vfxsdk.rsview.COEShadowDrawable, com.oplus.vfxsdk.common.IAnimator
    public void playAnimTo(String str, float f) {
        super.playAnimTo(str, f);
        requestRender();
    }

    public final COENeedShadowDrawable requestRender() {
        View view;
        WeakReference<View> weakReference = this.weakHostView;
        if (weakReference != null && (view = weakReference.get()) != null) {
            view.invalidate();
        }
        return this;
    }

    @Override // com.oplus.vfxsdk.rsview.COEShadowDrawable, com.oplus.vfxsdk.common.IAnimator
    public void seekAnimNext(String str) {
        super.seekAnimNext(str);
        requestRender();
    }

    @Override // com.oplus.vfxsdk.rsview.COEShadowDrawable, com.oplus.vfxsdk.common.IAnimator
    public void seekAnimTo(String str, float f) {
        super.seekAnimTo(str, f);
        requestRender();
    }

    @Override // com.oplus.vfxsdk.rsview.COEShadowDrawable, com.oplus.vfxsdk.common.IAnimator
    public void seekAnimToEnd(String str) {
        super.seekAnimToEnd(str);
        requestRender();
    }

    @Override // com.oplus.vfxsdk.rsview.COEShadowDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        requestRender();
    }

    @Override // com.oplus.vfxsdk.rsview.COEShadowDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
        requestRender();
    }

    public final COENeedShadowDrawable unbind() {
        WeakReference<View> weakReference;
        View view;
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.attachStateChangeListener;
        if (onAttachStateChangeListener != null && (weakReference = this.weakHostView) != null && (view = weakReference.get()) != null) {
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        this.attachStateChangeListener = null;
        this.weakHostView = null;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> COENeedShadowDrawable updateParameter(String str, T... tArr) {
        setParameter(str, Arrays.copyOf(tArr, tArr.length));
        requestRender();
        return this;
    }

    public final COENeedShadowDrawable withParams(Function1 function1) {
        function1.invoke(this);
        requestRender();
        return this;
    }
}
