package com.google.android.setupcompat.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import com.android.systemui.R;
import com.google.android.setupcompat.R$styleable;
import com.google.android.setupcompat.template.Mixin;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TemplateLayout extends FrameLayout {
    public ViewGroup container;
    public Map mixins;
    public AnonymousClass1 preDrawListener;
    public float xFraction;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.android.setupcompat.internal.TemplateLayout$1, reason: invalid class name */
    public final class AnonymousClass1 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ TemplateLayout this$0;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            this.this$0.getViewTreeObserver().removeOnPreDrawListener(this.this$0.preDrawListener);
            TemplateLayout templateLayout = this.this$0;
            templateLayout.setXFraction(templateLayout.xFraction);
            return true;
        }
    }

    public TemplateLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mixins = new HashMap();
        init(0, 0, attributeSet, R.attr.sucLayoutTheme);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        this.container.addView(view, i, layoutParams);
    }

    public ViewGroup findContainer(int i) {
        return (ViewGroup) findViewById(i);
    }

    public View findManagedViewById(int i) {
        return findViewById(i);
    }

    public final Mixin getMixin(Class cls) {
        return (Mixin) this.mixins.get(cls);
    }

    @Keep
    @TargetApi(11)
    public float getXFraction() {
        return this.xFraction;
    }

    public final View inflateTemplate(LayoutInflater layoutInflater, int i, int i2) {
        if (i2 == 0) {
            Path$$ExternalSyntheticBUOutline0.m("android:layout not specified for TemplateLayout");
            return null;
        }
        if (i != 0) {
            layoutInflater = LayoutInflater.from(new FallbackThemeWrapper(layoutInflater.getContext(), i));
        }
        return layoutInflater.inflate(i2, (ViewGroup) this, false);
    }

    public final void init(int i, int i2, AttributeSet attributeSet, int i3) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SucTemplateLayout, i3, 0);
        if (i == 0) {
            i = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        }
        if (i2 == 0) {
            i2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        }
        onBeforeTemplateInflated(attributeSet, i3);
        super.addView(onInflateTemplate(LayoutInflater.from(getContext()), i), -1, generateDefaultLayoutParams());
        ViewGroup viewGroupFindContainer = findContainer(i2);
        this.container = viewGroupFindContainer;
        if (viewGroupFindContainer == null) {
            Path$$ExternalSyntheticBUOutline0.m("Container cannot be null in TemplateLayout");
        } else {
            onTemplateInflated();
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void onBeforeTemplateInflated(AttributeSet attributeSet, int i) {
    }

    public View onInflateTemplate(LayoutInflater layoutInflater, int i) {
        return inflateTemplate(layoutInflater, 0, i);
    }

    public void onTemplateInflated() {
    }

    public final void registerMixin(Class cls, Mixin mixin) {
        this.mixins.put(cls, mixin);
    }

    @Keep
    @TargetApi(11)
    public void setXFraction(float f) {
        this.xFraction = f;
        int width = getWidth();
        if (width != 0) {
            setTranslationX(width * f);
            return;
        }
        if (this.preDrawListener == null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            this.preDrawListener = anonymousClass1;
            getViewTreeObserver().addOnPreDrawListener(this.preDrawListener);
        }
    }

    @TargetApi(11)
    public TemplateLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mixins = new HashMap();
        init(0, 0, attributeSet, i);
    }
}
