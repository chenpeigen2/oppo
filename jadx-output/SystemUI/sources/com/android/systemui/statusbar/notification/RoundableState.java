package com.android.systemui.statusbar.notification;

import android.util.FloatProperty;
import android.view.View;
import androidx.collection.ArrayMap;
import com.android.systemui.R;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.oplus.systemui.notification.base.RowAnimatorExt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RoundableState {
    public static final Companion Companion = new Companion();
    private static final AnimationProperties DURATION = new AnimationProperties().setDuration(200);
    private final AnimatableProperty bottomAnimatable;
    public float bottomRoundness;
    private final ArrayMap bottomRoundnessMap;
    public float maxRadius;
    private final float[] radiiBuffer;
    private final Roundable roundable;
    private final AnimatableProperty roundnessAnimatable;
    private final View targetView;
    private final AnimatableProperty topAnimatable;
    public float topRoundness;
    private final ArrayMap topRoundnessMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public RoundableState(View view, final Roundable roundable, float f) {
        this.targetView = view;
        this.roundable = roundable;
        this.maxRadius = f;
        Companion.getClass();
        final int i = 0;
        this.topAnimatable = AnimatableProperty.from(new FloatProperty(roundable, i) { // from class: com.android.systemui.statusbar.notification.RoundableState$Companion$topAnimatable$1
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ Roundable $roundable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("topRoundness");
                this.$r8$classId = i;
                switch (i) {
                    case 1:
                        super("bottomRoundness");
                        break;
                    case 2:
                        super("roundness");
                        break;
                    default:
                        break;
                }
            }

            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (this.$r8$classId) {
                    case 0:
                        return Float.valueOf(this.$roundable.getTopRoundness());
                    case 1:
                        return Float.valueOf(this.$roundable.getBottomRoundness());
                    default:
                        return Float.valueOf(this.$roundable.getTopRoundness());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f2) {
                switch (this.$r8$classId) {
                    case 0:
                        if (this.$roundable.getRoundableState().getTopRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() != f2) {
                            this.$roundable.getRoundableState().topRoundness = f2;
                            this.$roundable.applyRoundnessAndInvalidate();
                            break;
                        }
                        break;
                    case 1:
                        if (this.$roundable.getRoundableState().getBottomRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() != f2) {
                            this.$roundable.getRoundableState().bottomRoundness = f2;
                            this.$roundable.applyRoundnessAndInvalidate();
                            break;
                        }
                        break;
                    default:
                        if (this.$roundable.getRoundableState().getTopRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() != f2 || this.$roundable.getRoundableState().getBottomRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() != f2) {
                            this.$roundable.getRoundableState().topRoundness = f2;
                            this.$roundable.getRoundableState().bottomRoundness = f2;
                            this.$roundable.applyRoundnessAndInvalidate();
                            break;
                        }
                        break;
                }
            }
        }, R.id.top_roundess_animator_tag, R.id.top_roundess_animator_end_tag, R.id.top_roundess_animator_start_tag);
        final int i2 = 1;
        this.bottomAnimatable = AnimatableProperty.from(new FloatProperty(roundable, i2) { // from class: com.android.systemui.statusbar.notification.RoundableState$Companion$topAnimatable$1
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ Roundable $roundable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("topRoundness");
                this.$r8$classId = i2;
                switch (i2) {
                    case 1:
                        super("bottomRoundness");
                        break;
                    case 2:
                        super("roundness");
                        break;
                    default:
                        break;
                }
            }

            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (this.$r8$classId) {
                    case 0:
                        return Float.valueOf(this.$roundable.getTopRoundness());
                    case 1:
                        return Float.valueOf(this.$roundable.getBottomRoundness());
                    default:
                        return Float.valueOf(this.$roundable.getTopRoundness());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f2) {
                switch (this.$r8$classId) {
                    case 0:
                        if (this.$roundable.getRoundableState().getTopRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() != f2) {
                            this.$roundable.getRoundableState().topRoundness = f2;
                            this.$roundable.applyRoundnessAndInvalidate();
                            break;
                        }
                        break;
                    case 1:
                        if (this.$roundable.getRoundableState().getBottomRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() != f2) {
                            this.$roundable.getRoundableState().bottomRoundness = f2;
                            this.$roundable.applyRoundnessAndInvalidate();
                            break;
                        }
                        break;
                    default:
                        if (this.$roundable.getRoundableState().getTopRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() != f2 || this.$roundable.getRoundableState().getBottomRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() != f2) {
                            this.$roundable.getRoundableState().topRoundness = f2;
                            this.$roundable.getRoundableState().bottomRoundness = f2;
                            this.$roundable.applyRoundnessAndInvalidate();
                            break;
                        }
                        break;
                }
            }
        }, R.id.bottom_roundess_animator_tag, R.id.bottom_roundess_animator_end_tag, R.id.bottom_roundess_animator_start_tag);
        final int i3 = 2;
        this.roundnessAnimatable = AnimatableProperty.from(new FloatProperty(roundable, i3) { // from class: com.android.systemui.statusbar.notification.RoundableState$Companion$topAnimatable$1
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ Roundable $roundable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("topRoundness");
                this.$r8$classId = i3;
                switch (i3) {
                    case 1:
                        super("bottomRoundness");
                        break;
                    case 2:
                        super("roundness");
                        break;
                    default:
                        break;
                }
            }

            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (this.$r8$classId) {
                    case 0:
                        return Float.valueOf(this.$roundable.getTopRoundness());
                    case 1:
                        return Float.valueOf(this.$roundable.getBottomRoundness());
                    default:
                        return Float.valueOf(this.$roundable.getTopRoundness());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f2) {
                switch (this.$r8$classId) {
                    case 0:
                        if (this.$roundable.getRoundableState().getTopRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() != f2) {
                            this.$roundable.getRoundableState().topRoundness = f2;
                            this.$roundable.applyRoundnessAndInvalidate();
                            break;
                        }
                        break;
                    case 1:
                        if (this.$roundable.getRoundableState().getBottomRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() != f2) {
                            this.$roundable.getRoundableState().bottomRoundness = f2;
                            this.$roundable.applyRoundnessAndInvalidate();
                            break;
                        }
                        break;
                    default:
                        if (this.$roundable.getRoundableState().getTopRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() != f2 || this.$roundable.getRoundableState().getBottomRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() != f2) {
                            this.$roundable.getRoundableState().topRoundness = f2;
                            this.$roundable.getRoundableState().bottomRoundness = f2;
                            this.$roundable.applyRoundnessAndInvalidate();
                            break;
                        }
                        break;
                }
            }
        }, R.id.roundess_animator_tag, R.id.roundess_animator_end_tag, R.id.roundess_animator_start_tag);
        this.topRoundnessMap = new ArrayMap(0);
        this.bottomRoundnessMap = new ArrayMap(0);
        this.radiiBuffer = new float[8];
    }

    public final String debugString() {
        StringBuilder sb = new StringBuilder("Roundable { ");
        sb.append("top: { value: " + this.topRoundness + ", requests: " + this.topRoundnessMap + "}");
        sb.append(", ");
        sb.append("bottom: { value: " + this.bottomRoundness + ", requests: " + this.bottomRoundnessMap + "}");
        sb.append(", ");
        float f = this.maxRadius;
        StringBuilder sb2 = new StringBuilder("maxRadius: ");
        sb2.append(f);
        sb.append(sb2.toString());
        sb.append("}");
        return sb.toString();
    }

    public final float getBottomCornerRadius$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        int clipHeight = this.roundable.getClipHeight();
        float f = this.topRoundness;
        float f2 = this.maxRadius;
        float f3 = f * f2;
        float f4 = this.bottomRoundness;
        float f5 = f2 * f4;
        if (clipHeight == 0) {
            return 0.0f;
        }
        float f6 = f3 + f5;
        float f7 = clipHeight;
        return f6 > f7 ? f5 - (((f6 - f7) * f4) / (f + f4)) : f5;
    }

    public final float getBottomRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.bottomRoundness;
    }

    public final ArrayMap getBottomRoundnessMap() {
        return this.bottomRoundnessMap;
    }

    public final float getMaxRadius$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.maxRadius;
    }

    public final float[] getRadiiBuffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.radiiBuffer;
    }

    public final View getTargetView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.targetView;
    }

    public final float getTopCornerRadius$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        int clipHeight = this.roundable.getClipHeight();
        float f = this.topRoundness;
        float f2 = this.maxRadius;
        float f3 = f * f2;
        float f4 = this.bottomRoundness;
        float f5 = f2 * f4;
        if (clipHeight == 0) {
            return 0.0f;
        }
        float f6 = f5 + f3;
        float f7 = clipHeight;
        return f6 > f7 ? f3 - (((f6 - f7) * f) / (f + f4)) : f3;
    }

    public final float getTopRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.topRoundness;
    }

    public final ArrayMap getTopRoundnessMap() {
        return this.topRoundnessMap;
    }

    public final boolean isBottomAnimating() {
        View view = this.targetView;
        AnimatableProperty animatableProperty = this.bottomAnimatable;
        RowAnimatorExt rowAnimatorExt = PropertyAnimator.rowAnimatorExt;
        return view.getTag(animatableProperty.getAnimatorTag()) != null;
    }

    public final boolean isRoundnessAnimating() {
        View view = this.targetView;
        AnimatableProperty animatableProperty = this.roundnessAnimatable;
        RowAnimatorExt rowAnimatorExt = PropertyAnimator.rowAnimatorExt;
        return view.getTag(animatableProperty.getAnimatorTag()) != null;
    }

    public final boolean isTopAnimating() {
        View view = this.targetView;
        AnimatableProperty animatableProperty = this.topAnimatable;
        RowAnimatorExt rowAnimatorExt = PropertyAnimator.rowAnimatorExt;
        return view.getTag(animatableProperty.getAnimatorTag()) != null;
    }

    public final void setBottomRoundness(float f, boolean z) {
        PropertyAnimator.cancelAnimation(this.targetView, this.roundnessAnimatable);
        PropertyAnimator.setProperty(this.targetView, this.bottomAnimatable, f, DURATION, z);
    }

    public final void setMaxRadius(float f) {
        if (this.maxRadius == f) {
            return;
        }
        this.maxRadius = f;
        this.roundable.applyRoundnessAndInvalidate();
    }

    public final void setRoundness(float f, boolean z) {
        PropertyAnimator.cancelAnimation(this.targetView, this.topAnimatable);
        PropertyAnimator.cancelAnimation(this.targetView, this.bottomAnimatable);
        PropertyAnimator.setProperty(this.targetView, this.roundnessAnimatable, f, DURATION, z);
    }

    public final void setTopRoundness(float f, boolean z) {
        PropertyAnimator.cancelAnimation(this.targetView, this.roundnessAnimatable);
        PropertyAnimator.setProperty(this.targetView, this.topAnimatable, f, DURATION, z);
    }
}
