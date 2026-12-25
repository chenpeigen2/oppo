package com.coui.animatekit.view.dsl;

import android.view.View;
import com.coui.animatekit.core.dsl.AnimationBuilder;
import com.coui.animatekit.curve.IAnimCurve;
import com.coui.animatekit.view.property.ViewProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ViewDSLBuilder extends AnimationBuilder {
    public ViewDSLBuilder(View view) {
        super(view);
    }

    public final ViewDSLBuilder alpha(Float f, float f2, IAnimCurve iAnimCurve) {
        AnimationBuilder.option$default(this, ViewProperties.INSTANCE.getALPHA(), f2, f, iAnimCurve, 16);
        return this;
    }

    public final ViewDSLBuilder comboScale(float f, float f2, float f3, float f4, IAnimCurve iAnimCurve, float f5, float f6) {
        if (!Float.isNaN(f5)) {
            ((View) getTarget()).setPivotX(f5);
        }
        if (!Float.isNaN(f6)) {
            ((View) getTarget()).setPivotY(f6);
        }
        option(ViewProperties.INSTANCE.getSCALE(), new float[]{f, f2}, new float[]{f3, f4}, iAnimCurve, (Function1) null);
        return this;
    }

    @Override // com.coui.animatekit.core.dsl.AnimationBuilder
    public ViewDSLBuilder createNew() {
        return new ViewDSLBuilder((View) getTarget());
    }

    public final ViewDSLBuilder position(final float f, final float f2, final float f3, final float f4, final IAnimCurve iAnimCurve) {
        animateTo(new Function1() { // from class: com.coui.animatekit.view.dsl.ViewDSLBuilder.position.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(ViewDSLBuilder viewDSLBuilder) {
                ViewProperties viewProperties = ViewProperties.INSTANCE;
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getPOS_X(), f3, Float.valueOf(f), iAnimCurve, 16);
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getPOS_Y(), f4, Float.valueOf(f2), iAnimCurve, 16);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ViewDSLBuilder) obj);
                return Unit.INSTANCE;
            }
        });
        return this;
    }

    public final ViewDSLBuilder rotation(Float f, float f2, float f3, float f4, IAnimCurve iAnimCurve) {
        if (!Float.isNaN(f3)) {
            ((View) getTarget()).setPivotX(f3);
        }
        if (!Float.isNaN(f4)) {
            ((View) getTarget()).setPivotY(f4);
        }
        AnimationBuilder.option$default(this, ViewProperties.INSTANCE.getROTATION(), f2, f, iAnimCurve, 16);
        return this;
    }

    public final ViewDSLBuilder scale(final float f, final float f2, final float f3, final float f4, final IAnimCurve iAnimCurve, float f5, float f6) {
        if (!Float.isNaN(f5)) {
            ((View) getTarget()).setPivotX(f5);
        }
        if (!Float.isNaN(f6)) {
            ((View) getTarget()).setPivotY(f6);
        }
        animateTo(new Function1() { // from class: com.coui.animatekit.view.dsl.ViewDSLBuilder.scale.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(ViewDSLBuilder viewDSLBuilder) {
                ViewProperties viewProperties = ViewProperties.INSTANCE;
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getSCALE_X(), f3, Float.valueOf(f), iAnimCurve, 16);
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getSCALE_Y(), f4, Float.valueOf(f2), iAnimCurve, 16);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ViewDSLBuilder) obj);
                return Unit.INSTANCE;
            }
        });
        return this;
    }

    public final ViewDSLBuilder scroll(final float f, final float f2, final float f3, final float f4, final IAnimCurve iAnimCurve) {
        animateTo(new Function1() { // from class: com.coui.animatekit.view.dsl.ViewDSLBuilder.scroll.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(ViewDSLBuilder viewDSLBuilder) {
                ViewProperties viewProperties = ViewProperties.INSTANCE;
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getSCROLL_X(), f3, Float.valueOf(f), iAnimCurve, 16);
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getSCROLL_Y(), f4, Float.valueOf(f2), iAnimCurve, 16);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ViewDSLBuilder) obj);
                return Unit.INSTANCE;
            }
        });
        return this;
    }

    public final ViewDSLBuilder translate(final float f, final float f2, final float f3, final float f4, final IAnimCurve iAnimCurve) {
        animateTo(new Function1() { // from class: com.coui.animatekit.view.dsl.ViewDSLBuilder.translate.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(ViewDSLBuilder viewDSLBuilder) {
                ViewProperties viewProperties = ViewProperties.INSTANCE;
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getTRANSLATION_X(), f3, Float.valueOf(f), iAnimCurve, 16);
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getTRANSLATION_Y(), f4, Float.valueOf(f2), iAnimCurve, 16);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ViewDSLBuilder) obj);
                return Unit.INSTANCE;
            }
        });
        return this;
    }

    public final ViewDSLBuilder position(final float f, final float f2, final IAnimCurve iAnimCurve) {
        animateTo(new Function1() { // from class: com.coui.animatekit.view.dsl.ViewDSLBuilder.position.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(ViewDSLBuilder viewDSLBuilder) {
                ViewProperties viewProperties = ViewProperties.INSTANCE;
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getPOS_X(), f, null, iAnimCurve, 20);
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getPOS_Y(), f2, null, iAnimCurve, 20);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ViewDSLBuilder) obj);
                return Unit.INSTANCE;
            }
        });
        return this;
    }

    public final ViewDSLBuilder scroll(final float f, final float f2, final IAnimCurve iAnimCurve) {
        animateTo(new Function1() { // from class: com.coui.animatekit.view.dsl.ViewDSLBuilder.scroll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(ViewDSLBuilder viewDSLBuilder) {
                ViewProperties viewProperties = ViewProperties.INSTANCE;
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getSCROLL_X(), f, null, iAnimCurve, 20);
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getSCROLL_Y(), f2, null, iAnimCurve, 20);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ViewDSLBuilder) obj);
                return Unit.INSTANCE;
            }
        });
        return this;
    }

    public final ViewDSLBuilder translate(final float f, final float f2, final IAnimCurve iAnimCurve) {
        animateTo(new Function1() { // from class: com.coui.animatekit.view.dsl.ViewDSLBuilder.translate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(ViewDSLBuilder viewDSLBuilder) {
                ViewProperties viewProperties = ViewProperties.INSTANCE;
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getTRANSLATION_X(), f, null, iAnimCurve, 20);
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getTRANSLATION_Y(), f2, null, iAnimCurve, 20);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ViewDSLBuilder) obj);
                return Unit.INSTANCE;
            }
        });
        return this;
    }

    public final ViewDSLBuilder alpha(float f, IAnimCurve iAnimCurve) {
        return alpha(null, f, iAnimCurve);
    }

    public final ViewDSLBuilder scale(float f, float f2, float f3, float f4, IAnimCurve iAnimCurve) {
        return scale(f, f2, f3, f4, iAnimCurve, Float.NaN, Float.NaN);
    }

    public final ViewDSLBuilder scale(final float f, final float f2, final IAnimCurve iAnimCurve, float f3, float f4) {
        if (!Float.isNaN(f3)) {
            ((View) getTarget()).setPivotX(f3);
        }
        if (!Float.isNaN(f4)) {
            ((View) getTarget()).setPivotY(f4);
        }
        animateTo(new Function1() { // from class: com.coui.animatekit.view.dsl.ViewDSLBuilder.scale.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(ViewDSLBuilder viewDSLBuilder) {
                ViewProperties viewProperties = ViewProperties.INSTANCE;
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getSCALE_X(), f, null, iAnimCurve, 20);
                AnimationBuilder.option$default(viewDSLBuilder, viewProperties.getSCALE_Y(), f2, null, iAnimCurve, 20);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ViewDSLBuilder) obj);
                return Unit.INSTANCE;
            }
        });
        return this;
    }

    public final ViewDSLBuilder rotation(float f, float f2, float f3, IAnimCurve iAnimCurve) {
        return rotation(null, f, f2, f3, iAnimCurve);
    }
}
