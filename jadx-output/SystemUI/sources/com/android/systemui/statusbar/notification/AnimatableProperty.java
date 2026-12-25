package com.android.systemui.statusbar.notification;

import android.util.FloatProperty;
import android.util.Property;
import android.view.View;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.function.BiConsumer;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class AnimatableProperty {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.AnimatableProperty$6, reason: invalid class name */
    public final class AnonymousClass6 extends AnimatableProperty {
        public /* synthetic */ int val$animatorTag;
        public /* synthetic */ int val$endValueTag;
        public /* synthetic */ AnonymousClass5 val$property;
        public /* synthetic */ int val$startValueTag;

        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public int getAnimationEndTag() {
            return this.val$endValueTag;
        }

        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public int getAnimationStartTag() {
            return this.val$startValueTag;
        }

        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public int getAnimatorTag() {
            return this.val$animatorTag;
        }

        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public Property getProperty() {
            return this.val$property;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.AnimatableProperty$7, reason: invalid class name */
    public final class AnonymousClass7 extends AnimatableProperty {
        public /* synthetic */ int val$animatorTag;
        public /* synthetic */ int val$endValueTag;
        public /* synthetic */ Property val$property;
        public /* synthetic */ int val$startValueTag;

        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public int getAnimationEndTag() {
            return this.val$endValueTag;
        }

        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public int getAnimationStartTag() {
            return this.val$startValueTag;
        }

        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public int getAnimatorTag() {
            return this.val$animatorTag;
        }

        @Override // com.android.systemui.statusbar.notification.AnimatableProperty
        public Property getProperty() {
            return this.val$property;
        }
    }

    static {
        from(View.X, R.id.x_animator_tag, R.id.x_animator_tag_start_value, R.id.x_animator_tag_end_value);
        from(View.Y, R.id.y_animator_tag, R.id.y_animator_tag_start_value, R.id.y_animator_tag_end_value);
        from(View.TRANSLATION_X, R.id.x_animator_tag, R.id.x_animator_tag_start_value, R.id.x_animator_tag_end_value);
        from(View.SCALE_X, R.id.scale_x_animator_tag, R.id.scale_x_animator_start_value_tag, R.id.scale_x_animator_end_value_tag);
        from(View.SCALE_Y, R.id.scale_y_animator_tag, R.id.scale_y_animator_start_value_tag, R.id.scale_y_animator_end_value_tag);
        from(View.ALPHA, R.id.alpha_animator_tag, R.id.alpha_animator_start_value_tag, R.id.alpha_animator_end_value_tag);
        final int i = 0;
        from(new FloatProperty("ViewAbsoluteX") { // from class: com.android.systemui.statusbar.notification.AnimatableProperty.1
            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (i) {
                    case 0:
                        View view = (View) obj;
                        Object tag = view.getTag(R.id.absolute_x_current_value);
                        return tag instanceof Float ? (Float) tag : (Float) View.X.get(view);
                    case 1:
                        View view2 = (View) obj;
                        Object tag2 = view2.getTag(R.id.absolute_y_current_value);
                        return tag2 instanceof Float ? (Float) tag2 : (Float) View.Y.get(view2);
                    case 2:
                        Object tag3 = ((View) obj).getTag(R.id.view_width_current_value);
                        return tag3 instanceof Float ? (Float) tag3 : Float.valueOf(r2.getWidth());
                    default:
                        Object tag4 = ((View) obj).getTag(R.id.view_height_current_value);
                        return tag4 instanceof Float ? (Float) tag4 : Float.valueOf(r2.getHeight());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i) {
                    case 0:
                        View view = (View) obj;
                        view.setTag(R.id.absolute_x_current_value, Float.valueOf(f));
                        View.X.set(view, Float.valueOf(f));
                        break;
                    case 1:
                        View view2 = (View) obj;
                        view2.setTag(R.id.absolute_y_current_value, Float.valueOf(f));
                        View.Y.set(view2, Float.valueOf(f));
                        break;
                    case 2:
                        View view3 = (View) obj;
                        view3.setTag(R.id.view_width_current_value, Float.valueOf(f));
                        view3.setRight((int) (view3.getLeft() + f));
                        break;
                    default:
                        View view4 = (View) obj;
                        view4.setTag(R.id.view_height_current_value, Float.valueOf(f));
                        view4.setBottom((int) (view4.getTop() + f));
                        break;
                }
            }
        }, R.id.absolute_x_animator_tag, R.id.absolute_x_animator_start_tag, R.id.absolute_x_animator_end_tag);
        final int i2 = 1;
        from(new FloatProperty("ViewAbsoluteY") { // from class: com.android.systemui.statusbar.notification.AnimatableProperty.1
            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (i2) {
                    case 0:
                        View view = (View) obj;
                        Object tag = view.getTag(R.id.absolute_x_current_value);
                        return tag instanceof Float ? (Float) tag : (Float) View.X.get(view);
                    case 1:
                        View view2 = (View) obj;
                        Object tag2 = view2.getTag(R.id.absolute_y_current_value);
                        return tag2 instanceof Float ? (Float) tag2 : (Float) View.Y.get(view2);
                    case 2:
                        Object tag3 = ((View) obj).getTag(R.id.view_width_current_value);
                        return tag3 instanceof Float ? (Float) tag3 : Float.valueOf(r2.getWidth());
                    default:
                        Object tag4 = ((View) obj).getTag(R.id.view_height_current_value);
                        return tag4 instanceof Float ? (Float) tag4 : Float.valueOf(r2.getHeight());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i2) {
                    case 0:
                        View view = (View) obj;
                        view.setTag(R.id.absolute_x_current_value, Float.valueOf(f));
                        View.X.set(view, Float.valueOf(f));
                        break;
                    case 1:
                        View view2 = (View) obj;
                        view2.setTag(R.id.absolute_y_current_value, Float.valueOf(f));
                        View.Y.set(view2, Float.valueOf(f));
                        break;
                    case 2:
                        View view3 = (View) obj;
                        view3.setTag(R.id.view_width_current_value, Float.valueOf(f));
                        view3.setRight((int) (view3.getLeft() + f));
                        break;
                    default:
                        View view4 = (View) obj;
                        view4.setTag(R.id.view_height_current_value, Float.valueOf(f));
                        view4.setBottom((int) (view4.getTop() + f));
                        break;
                }
            }
        }, R.id.absolute_y_animator_tag, R.id.absolute_y_animator_start_tag, R.id.absolute_y_animator_end_tag);
        final int i3 = 2;
        from(new FloatProperty("ViewWidth") { // from class: com.android.systemui.statusbar.notification.AnimatableProperty.1
            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (i3) {
                    case 0:
                        View view = (View) obj;
                        Object tag = view.getTag(R.id.absolute_x_current_value);
                        return tag instanceof Float ? (Float) tag : (Float) View.X.get(view);
                    case 1:
                        View view2 = (View) obj;
                        Object tag2 = view2.getTag(R.id.absolute_y_current_value);
                        return tag2 instanceof Float ? (Float) tag2 : (Float) View.Y.get(view2);
                    case 2:
                        Object tag3 = ((View) obj).getTag(R.id.view_width_current_value);
                        return tag3 instanceof Float ? (Float) tag3 : Float.valueOf(r2.getWidth());
                    default:
                        Object tag4 = ((View) obj).getTag(R.id.view_height_current_value);
                        return tag4 instanceof Float ? (Float) tag4 : Float.valueOf(r2.getHeight());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i3) {
                    case 0:
                        View view = (View) obj;
                        view.setTag(R.id.absolute_x_current_value, Float.valueOf(f));
                        View.X.set(view, Float.valueOf(f));
                        break;
                    case 1:
                        View view2 = (View) obj;
                        view2.setTag(R.id.absolute_y_current_value, Float.valueOf(f));
                        View.Y.set(view2, Float.valueOf(f));
                        break;
                    case 2:
                        View view3 = (View) obj;
                        view3.setTag(R.id.view_width_current_value, Float.valueOf(f));
                        view3.setRight((int) (view3.getLeft() + f));
                        break;
                    default:
                        View view4 = (View) obj;
                        view4.setTag(R.id.view_height_current_value, Float.valueOf(f));
                        view4.setBottom((int) (view4.getTop() + f));
                        break;
                }
            }
        }, R.id.view_width_animator_tag, R.id.view_width_animator_start_tag, R.id.view_width_animator_end_tag);
        final int i4 = 3;
        from(new FloatProperty("ViewHeight") { // from class: com.android.systemui.statusbar.notification.AnimatableProperty.1
            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (i4) {
                    case 0:
                        View view = (View) obj;
                        Object tag = view.getTag(R.id.absolute_x_current_value);
                        return tag instanceof Float ? (Float) tag : (Float) View.X.get(view);
                    case 1:
                        View view2 = (View) obj;
                        Object tag2 = view2.getTag(R.id.absolute_y_current_value);
                        return tag2 instanceof Float ? (Float) tag2 : (Float) View.Y.get(view2);
                    case 2:
                        Object tag3 = ((View) obj).getTag(R.id.view_width_current_value);
                        return tag3 instanceof Float ? (Float) tag3 : Float.valueOf(r2.getWidth());
                    default:
                        Object tag4 = ((View) obj).getTag(R.id.view_height_current_value);
                        return tag4 instanceof Float ? (Float) tag4 : Float.valueOf(r2.getHeight());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i4) {
                    case 0:
                        View view = (View) obj;
                        view.setTag(R.id.absolute_x_current_value, Float.valueOf(f));
                        View.X.set(view, Float.valueOf(f));
                        break;
                    case 1:
                        View view2 = (View) obj;
                        view2.setTag(R.id.absolute_y_current_value, Float.valueOf(f));
                        View.Y.set(view2, Float.valueOf(f));
                        break;
                    case 2:
                        View view3 = (View) obj;
                        view3.setTag(R.id.view_width_current_value, Float.valueOf(f));
                        view3.setRight((int) (view3.getLeft() + f));
                        break;
                    default:
                        View view4 = (View) obj;
                        view4.setTag(R.id.view_height_current_value, Float.valueOf(f));
                        view4.setBottom((int) (view4.getTop() + f));
                        break;
                }
            }
        }, R.id.view_height_animator_tag, R.id.view_height_animator_start_tag, R.id.view_height_animator_end_tag);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.systemui.statusbar.notification.AnimatableProperty$5] */
    public static AnonymousClass6 from(String str, final BiConsumer biConsumer, final Function function, int i, int i2, int i3) {
        ?? r0 = new FloatProperty(str) { // from class: com.android.systemui.statusbar.notification.AnimatableProperty.5
            @Override // android.util.Property
            public final Float get(Object obj) {
                return (Float) function.apply((View) obj);
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                biConsumer.accept((View) obj, Float.valueOf(f));
            }
        };
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.val$startValueTag = i2;
        anonymousClass6.val$endValueTag = i3;
        anonymousClass6.val$animatorTag = i;
        anonymousClass6.val$property = r0;
        VarHandle.storeStoreFence();
        return anonymousClass6;
    }

    public abstract int getAnimationEndTag();

    public abstract int getAnimationStartTag();

    public abstract int getAnimatorTag();

    public abstract Property getProperty();

    public static AnonymousClass7 from(Property property, int i, int i2, int i3) {
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.val$startValueTag = i2;
        anonymousClass7.val$endValueTag = i3;
        anonymousClass7.val$animatorTag = i;
        anonymousClass7.val$property = property;
        VarHandle.storeStoreFence();
        return anonymousClass7;
    }
}
