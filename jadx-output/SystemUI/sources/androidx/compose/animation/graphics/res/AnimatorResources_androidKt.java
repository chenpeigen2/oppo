package androidx.compose.animation.graphics.res;

import android.R;
import android.animation.TimeInterpolator;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.BounceInterpolator;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.graphics.vector.Animator;
import androidx.compose.animation.graphics.vector.compat.XmlAnimatorParser_androidKt;
import androidx.compose.animation.graphics.vector.compat.XmlPullParserUtils_androidKt;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnimatorResources_androidKt {
    private static final Easing AccelerateDecelerateEasing;
    private static final Easing AccelerateEasing;
    private static final Easing BounceEasing = toEasing(new BounceInterpolator());
    private static final Easing DecelerateEasing;
    private static final HashMap<Integer, Easing> builtinInterpolators;

    static {
        final int i = 0;
        AccelerateDecelerateEasing = new Easing() { // from class: androidx.compose.animation.graphics.res.AnimatorResources_androidKt$$ExternalSyntheticLambda3
            @Override // androidx.compose.animation.core.Easing
            public final float transform(float f) {
                switch (i) {
                    case 0:
                        return (float) ((Math.cos((f + 1.0f) * 3.141592653589793d) / 2.0d) + 0.5d);
                    case 1:
                        return f * f;
                    default:
                        float f2 = 1.0f - f;
                        return 1.0f - (f2 * f2);
                }
            }
        };
        final int i2 = 1;
        AccelerateEasing = new Easing() { // from class: androidx.compose.animation.graphics.res.AnimatorResources_androidKt$$ExternalSyntheticLambda3
            @Override // androidx.compose.animation.core.Easing
            public final float transform(float f) {
                switch (i2) {
                    case 0:
                        return (float) ((Math.cos((f + 1.0f) * 3.141592653589793d) / 2.0d) + 0.5d);
                    case 1:
                        return f * f;
                    default:
                        float f2 = 1.0f - f;
                        return 1.0f - (f2 * f2);
                }
            }
        };
        final int i3 = 2;
        DecelerateEasing = new Easing() { // from class: androidx.compose.animation.graphics.res.AnimatorResources_androidKt$$ExternalSyntheticLambda3
            @Override // androidx.compose.animation.core.Easing
            public final float transform(float f) {
                switch (i3) {
                    case 0:
                        return (float) ((Math.cos((f + 1.0f) * 3.141592653589793d) / 2.0d) + 0.5d);
                    case 1:
                        return f * f;
                    default:
                        float f2 = 1.0f - f;
                        return 1.0f - (f2 * f2);
                }
            }
        };
        Pair pair = TuplesKt.to(Integer.valueOf(R.anim.linear_interpolator), EasingKt.getLinearEasing());
        Integer numValueOf = Integer.valueOf(R.interpolator.fast_out_linear_in);
        Pair pair2 = TuplesKt.to(numValueOf, EasingKt.getFastOutLinearInEasing());
        Integer numValueOf2 = Integer.valueOf(R.interpolator.fast_out_slow_in);
        Pair pair3 = TuplesKt.to(numValueOf2, EasingKt.getFastOutSlowInEasing());
        Pair pair4 = TuplesKt.to(Integer.valueOf(R.interpolator.linear), EasingKt.getLinearEasing());
        Integer numValueOf3 = Integer.valueOf(R.interpolator.linear_out_slow_in);
        builtinInterpolators = MapsKt__MapsKt.hashMapOf(pair, pair2, pair3, pair4, TuplesKt.to(numValueOf3, EasingKt.getLinearOutSlowInEasing()), TuplesKt.to(numValueOf, EasingKt.getFastOutLinearInEasing()), TuplesKt.to(numValueOf2, EasingKt.getFastOutSlowInEasing()), TuplesKt.to(numValueOf3, EasingKt.getLinearOutSlowInEasing()));
    }

    public static final Easing AccelerateEasing(float f) {
        AnimatorResources_androidKt$$ExternalSyntheticLambda1 animatorResources_androidKt$$ExternalSyntheticLambda1 = new AnimatorResources_androidKt$$ExternalSyntheticLambda1(1);
        animatorResources_androidKt$$ExternalSyntheticLambda1.f$0 = f;
        VarHandle.storeStoreFence();
        return animatorResources_androidKt$$ExternalSyntheticLambda1;
    }

    public static final Easing AnticipateEasing(float f) {
        AnimatorResources_androidKt$$ExternalSyntheticLambda1 animatorResources_androidKt$$ExternalSyntheticLambda1 = new AnimatorResources_androidKt$$ExternalSyntheticLambda1(0);
        animatorResources_androidKt$$ExternalSyntheticLambda1.f$0 = f;
        VarHandle.storeStoreFence();
        return animatorResources_androidKt$$ExternalSyntheticLambda1;
    }

    public static final Easing AnticipateOvershootEasing(float f, float f2) {
        return toEasing(new AnticipateOvershootInterpolator(f, f2));
    }

    public static final Easing CycleEasing(float f) {
        AnimatorResources_androidKt$$ExternalSyntheticLambda1 animatorResources_androidKt$$ExternalSyntheticLambda1 = new AnimatorResources_androidKt$$ExternalSyntheticLambda1(3);
        animatorResources_androidKt$$ExternalSyntheticLambda1.f$0 = f;
        VarHandle.storeStoreFence();
        return animatorResources_androidKt$$ExternalSyntheticLambda1;
    }

    public static final Easing DecelerateEasing(float f) {
        AnimatorResources_androidKt$$ExternalSyntheticLambda1 animatorResources_androidKt$$ExternalSyntheticLambda1 = new AnimatorResources_androidKt$$ExternalSyntheticLambda1(4);
        animatorResources_androidKt$$ExternalSyntheticLambda1.f$0 = f;
        VarHandle.storeStoreFence();
        return animatorResources_androidKt$$ExternalSyntheticLambda1;
    }

    public static final Easing OvershootEasing(float f) {
        AnimatorResources_androidKt$$ExternalSyntheticLambda1 animatorResources_androidKt$$ExternalSyntheticLambda1 = new AnimatorResources_androidKt$$ExternalSyntheticLambda1(2);
        animatorResources_androidKt$$ExternalSyntheticLambda1.f$0 = f;
        VarHandle.storeStoreFence();
        return animatorResources_androidKt$$ExternalSyntheticLambda1;
    }

    public static final Easing getAccelerateDecelerateEasing() {
        return AccelerateDecelerateEasing;
    }

    public static final Easing getAccelerateEasing() {
        return AccelerateEasing;
    }

    public static final Easing getBounceEasing() {
        return BounceEasing;
    }

    public static final Easing getDecelerateEasing() {
        return DecelerateEasing;
    }

    public static final Animator loadAnimatorResource(Resources.Theme theme, Resources resources, int i) throws XmlPullParserException, Resources.NotFoundException, IOException {
        XmlResourceParser xml = resources.getXml(i);
        XmlResourceParser xmlResourceParser = xml;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        XmlPullParserUtils_androidKt.seekToStartTag(xmlResourceParser);
        String name = xml.getName();
        if (Intrinsics.areEqual(name, XmlAnimatorParser_androidKt.TagSet)) {
            return XmlAnimatorParser_androidKt.parseAnimatorSet(xml, resources, theme, attributeSetAsAttributeSet);
        }
        if (Intrinsics.areEqual(name, XmlAnimatorParser_androidKt.TagObjectAnimator)) {
            return XmlAnimatorParser_androidKt.parseObjectAnimator(xml, resources, theme, attributeSetAsAttributeSet);
        }
        throw new XmlPullParserException("Unknown tag: " + xml.getName());
    }

    public static final Easing loadInterpolatorResource(Resources.Theme theme, Resources resources, int i) throws Resources.NotFoundException {
        Easing easing = builtinInterpolators.get(Integer.valueOf(i));
        if (easing != null) {
            return easing;
        }
        XmlResourceParser xml = resources.getXml(i);
        return XmlAnimatorParser_androidKt.parseInterpolator(XmlPullParserUtils_androidKt.seekToStartTag(xml), resources, theme, Xml.asAttributeSet(xml));
    }

    public static final Easing toEasing(TimeInterpolator timeInterpolator) {
        AnimatorResources_androidKt$$ExternalSyntheticLambda0 animatorResources_androidKt$$ExternalSyntheticLambda0 = new AnimatorResources_androidKt$$ExternalSyntheticLambda0();
        animatorResources_androidKt$$ExternalSyntheticLambda0.f$0 = timeInterpolator;
        VarHandle.storeStoreFence();
        return animatorResources_androidKt$$ExternalSyntheticLambda0;
    }
}
