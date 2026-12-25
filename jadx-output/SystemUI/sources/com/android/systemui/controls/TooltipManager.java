package com.android.systemui.controls;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.ShapeDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.android.systemui.Prefs;
import com.android.systemui.R;
import com.android.systemui.recents.TriangleShape;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TooltipManager {
    public static final Companion Companion = new Companion();
    private final View arrowView;
    public final boolean below;
    private final View dismissView;
    private final ViewGroup layout;
    public final int maxTimesShown;
    private final String preferenceName;
    private final Function1 preferenceStorer;
    public int shown;
    private final TextView textView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.TooltipManager$hide$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $animate;
        public /* synthetic */ TooltipManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            boolean z = this.$animate;
            TooltipManager tooltipManager = this.this$0;
            if (z) {
                tooltipManager.getLayout().animate().alpha(0.0f).withLayer().setStartDelay(0L).setDuration(100L).setInterpolator(new AccelerateInterpolator()).start();
            } else {
                tooltipManager.getLayout().animate().cancel();
                this.this$0.getLayout().setAlpha(0.0f);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.TooltipManager$show$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC12981 implements Runnable {
        public /* synthetic */ int $x;
        public /* synthetic */ int $y;
        public /* synthetic */ TooltipManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            int[] iArr = new int[2];
            this.this$0.getLayout().getLocationOnScreen(iArr);
            this.this$0.getLayout().setTranslationX((this.$x - iArr[0]) - (this.this$0.getLayout().getWidth() / 2));
            this.this$0.getLayout().setTranslationY((this.$y - iArr[1]) - (this.this$0.below ? 0 : r2.getLayout().getHeight()));
            if (this.this$0.getLayout().getAlpha() == 0.0f) {
                this.this$0.getLayout().animate().alpha(1.0f).withLayer().setStartDelay(500L).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
            }
        }
    }

    public static Unit $r8$lambda$b6W55OI8sIBmx56jWD7CmhyIpYQ(Context context, TooltipManager tooltipManager, int i) {
        Prefs.putInt(context, tooltipManager.preferenceName, i);
        return Unit.INSTANCE;
    }

    public TooltipManager(Context context, String str, int i, boolean z) throws Resources.NotFoundException {
        this.preferenceName = str;
        this.maxTimesShown = i;
        this.below = z;
        this.shown = Prefs.getInt(context, str, 0);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.controls_onboarding, (ViewGroup) null);
        this.layout = viewGroup;
        TooltipManager$$ExternalSyntheticLambda0 tooltipManager$$ExternalSyntheticLambda0 = new TooltipManager$$ExternalSyntheticLambda0();
        tooltipManager$$ExternalSyntheticLambda0.f$0 = context;
        tooltipManager$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.preferenceStorer = tooltipManager$$ExternalSyntheticLambda0;
        viewGroup.setAlpha(0.0f);
        this.textView = (TextView) viewGroup.requireViewById(R.id.onboarding_text);
        View viewRequireViewById = viewGroup.requireViewById(R.id.dismiss);
        TooltipManager$dismissView$1$1 tooltipManager$dismissView$1$1 = new TooltipManager$dismissView$1$1();
        tooltipManager$dismissView$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        viewRequireViewById.setOnClickListener(tooltipManager$dismissView$1$1);
        this.dismissView = viewRequireViewById;
        View viewRequireViewById2 = viewGroup.requireViewById(R.id.arrow);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.colorAccent, typedValue, true);
        int color = context.getResources().getColor(typedValue.resourceId, context.getTheme());
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.recents_onboarding_toast_arrow_corner_radius);
        ViewGroup.LayoutParams layoutParams = viewRequireViewById2.getLayoutParams();
        float f = layoutParams.width;
        float f2 = layoutParams.height;
        int i2 = TriangleShape.$r8$clinit;
        Path path = new Path();
        if (z) {
            path.moveTo(0.0f, f2);
            path.lineTo(f, f2);
            path.lineTo(f / 2.0f, 0.0f);
            path.close();
        } else {
            path.moveTo(0.0f, 0.0f);
            path.lineTo(f / 2.0f, f2);
            path.lineTo(f, 0.0f);
            path.close();
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new TriangleShape(path, f, f2));
        Paint paint = shapeDrawable.getPaint();
        paint.setColor(color);
        paint.setPathEffect(new CornerPathEffect(dimensionPixelSize));
        viewRequireViewById2.setBackground(shapeDrawable);
        this.arrowView = viewRequireViewById2;
        if (z) {
            return;
        }
        viewGroup.removeView(viewRequireViewById2);
        viewGroup.addView(viewRequireViewById2);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewRequireViewById2.getLayoutParams();
        marginLayoutParams.bottomMargin = marginLayoutParams.topMargin;
        marginLayoutParams.topMargin = 0;
    }

    public final ViewGroup getLayout() {
        return this.layout;
    }

    public final Function1 getPreferenceStorer() {
        return this.preferenceStorer;
    }

    public final void hide(boolean z) {
        if (this.layout.getAlpha() == 0.0f) {
            return;
        }
        ViewGroup viewGroup = this.layout;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$animate = z;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.post(anonymousClass1);
    }

    public final void show(int i, int i2) {
        if (this.shown < this.maxTimesShown) {
            this.textView.setText(R.string.controls_structure_tooltip);
            int i3 = this.shown + 1;
            this.shown = i3;
            this.preferenceStorer.invoke(Integer.valueOf(i3));
            ViewGroup viewGroup = this.layout;
            RunnableC12981 runnableC12981 = new RunnableC12981();
            runnableC12981.this$0 = this;
            runnableC12981.$x = i;
            runnableC12981.$y = i2;
            VarHandle.storeStoreFence();
            viewGroup.post(runnableC12981);
        }
    }
}
