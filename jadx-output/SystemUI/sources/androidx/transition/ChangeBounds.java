package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.TypedArrayUtils;
import androidx.transition.Transition;
import com.android.systemui.R;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo;
import java.lang.invoke.VarHandle;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ChangeBounds extends Transition {
    public static final AnonymousClass1 BOTTOM_RIGHT_ONLY_PROPERTY;
    public static final AnonymousClass1 BOTTOM_RIGHT_PROPERTY;
    public static final AnonymousClass1 POSITION_PROPERTY;
    public static final AnonymousClass1 TOP_LEFT_ONLY_PROPERTY;
    public static final AnonymousClass1 TOP_LEFT_PROPERTY;
    public boolean mResizeClip;
    public static final String[] sTransitionProperties = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final RectEvaluator sRectEvaluator = new RectEvaluator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class SuppressLayoutListener extends TransitionListenerAdapter {
        public boolean mCanceled;
        public ViewGroup mParent;

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public final void onTransitionCancel(Transition transition) {
            this.mParent.suppressLayout(false);
            this.mCanceled = true;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public final void onTransitionEnd(Transition transition) {
            if (!this.mCanceled) {
                this.mParent.suppressLayout(false);
            }
            transition.removeListener(this);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public final void onTransitionPause() {
            this.mParent.suppressLayout(false);
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public final void onTransitionResume() {
            this.mParent.suppressLayout(true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class ViewBounds {
        public int mBottom;
        public int mBottomRightCalls;
        public int mLeft;
        public int mRight;
        public int mTop;
        public int mTopLeftCalls;
        public View mView;

        public void setBottomRight(PointF pointF) {
            this.mRight = Math.round(pointF.x);
            int iRound = Math.round(pointF.y);
            this.mBottom = iRound;
            int i = this.mBottomRightCalls + 1;
            this.mBottomRightCalls = i;
            if (this.mTopLeftCalls == i) {
                View view = this.mView;
                int i2 = this.mLeft;
                int i3 = this.mTop;
                int i4 = this.mRight;
                ViewUtilsApi29 viewUtilsApi29 = ViewUtils.IMPL;
                view.setLeftTopRightBottom(i2, i3, i4, iRound);
                this.mTopLeftCalls = 0;
                this.mBottomRightCalls = 0;
            }
        }

        public void setTopLeft(PointF pointF) {
            this.mLeft = Math.round(pointF.x);
            int iRound = Math.round(pointF.y);
            this.mTop = iRound;
            int i = this.mTopLeftCalls + 1;
            this.mTopLeftCalls = i;
            if (i == this.mBottomRightCalls) {
                View view = this.mView;
                int i2 = this.mLeft;
                int i3 = this.mRight;
                int i4 = this.mBottom;
                ViewUtilsApi29 viewUtilsApi29 = ViewUtils.IMPL;
                view.setLeftTopRightBottom(i2, iRound, i3, i4);
                this.mTopLeftCalls = 0;
                this.mBottomRightCalls = 0;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.transition.ChangeBounds$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.transition.ChangeBounds$1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.transition.ChangeBounds$1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.transition.ChangeBounds$1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.transition.ChangeBounds$1] */
    static {
        final int i = 0;
        String str = "topLeft";
        TOP_LEFT_PROPERTY = new Property(PointF.class, str) { // from class: androidx.transition.ChangeBounds.1
            @Override // android.util.Property
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                switch (i) {
                    case 0:
                        break;
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    default:
                        break;
                }
                return null;
            }

            @Override // android.util.Property
            public final void set(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        ((ViewBounds) obj).setTopLeft((PointF) obj2);
                        break;
                    case 1:
                        ((ViewBounds) obj).setBottomRight((PointF) obj2);
                        break;
                    case 2:
                        View view = (View) obj;
                        PointF pointF = (PointF) obj2;
                        int left = view.getLeft();
                        int top = view.getTop();
                        int iRound = Math.round(pointF.x);
                        int iRound2 = Math.round(pointF.y);
                        ViewUtilsApi29 viewUtilsApi29 = ViewUtils.IMPL;
                        view.setLeftTopRightBottom(left, top, iRound, iRound2);
                        break;
                    case 3:
                        View view2 = (View) obj;
                        PointF pointF2 = (PointF) obj2;
                        int iRound3 = Math.round(pointF2.x);
                        int iRound4 = Math.round(pointF2.y);
                        int right = view2.getRight();
                        int bottom = view2.getBottom();
                        ViewUtilsApi29 viewUtilsApi292 = ViewUtils.IMPL;
                        view2.setLeftTopRightBottom(iRound3, iRound4, right, bottom);
                        break;
                    default:
                        View view3 = (View) obj;
                        PointF pointF3 = (PointF) obj2;
                        int iRound5 = Math.round(pointF3.x);
                        int iRound6 = Math.round(pointF3.y);
                        int width = view3.getWidth() + iRound5;
                        int height = view3.getHeight() + iRound6;
                        ViewUtilsApi29 viewUtilsApi293 = ViewUtils.IMPL;
                        view3.setLeftTopRightBottom(iRound5, iRound6, width, height);
                        break;
                }
            }
        };
        final int i2 = 1;
        String str2 = "bottomRight";
        BOTTOM_RIGHT_PROPERTY = new Property(PointF.class, str2) { // from class: androidx.transition.ChangeBounds.1
            @Override // android.util.Property
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                switch (i2) {
                    case 0:
                        break;
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    default:
                        break;
                }
                return null;
            }

            @Override // android.util.Property
            public final void set(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        ((ViewBounds) obj).setTopLeft((PointF) obj2);
                        break;
                    case 1:
                        ((ViewBounds) obj).setBottomRight((PointF) obj2);
                        break;
                    case 2:
                        View view = (View) obj;
                        PointF pointF = (PointF) obj2;
                        int left = view.getLeft();
                        int top = view.getTop();
                        int iRound = Math.round(pointF.x);
                        int iRound2 = Math.round(pointF.y);
                        ViewUtilsApi29 viewUtilsApi29 = ViewUtils.IMPL;
                        view.setLeftTopRightBottom(left, top, iRound, iRound2);
                        break;
                    case 3:
                        View view2 = (View) obj;
                        PointF pointF2 = (PointF) obj2;
                        int iRound3 = Math.round(pointF2.x);
                        int iRound4 = Math.round(pointF2.y);
                        int right = view2.getRight();
                        int bottom = view2.getBottom();
                        ViewUtilsApi29 viewUtilsApi292 = ViewUtils.IMPL;
                        view2.setLeftTopRightBottom(iRound3, iRound4, right, bottom);
                        break;
                    default:
                        View view3 = (View) obj;
                        PointF pointF3 = (PointF) obj2;
                        int iRound5 = Math.round(pointF3.x);
                        int iRound6 = Math.round(pointF3.y);
                        int width = view3.getWidth() + iRound5;
                        int height = view3.getHeight() + iRound6;
                        ViewUtilsApi29 viewUtilsApi293 = ViewUtils.IMPL;
                        view3.setLeftTopRightBottom(iRound5, iRound6, width, height);
                        break;
                }
            }
        };
        final int i3 = 2;
        BOTTOM_RIGHT_ONLY_PROPERTY = new Property(PointF.class, str2) { // from class: androidx.transition.ChangeBounds.1
            @Override // android.util.Property
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                switch (i3) {
                    case 0:
                        break;
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    default:
                        break;
                }
                return null;
            }

            @Override // android.util.Property
            public final void set(Object obj, Object obj2) {
                switch (i3) {
                    case 0:
                        ((ViewBounds) obj).setTopLeft((PointF) obj2);
                        break;
                    case 1:
                        ((ViewBounds) obj).setBottomRight((PointF) obj2);
                        break;
                    case 2:
                        View view = (View) obj;
                        PointF pointF = (PointF) obj2;
                        int left = view.getLeft();
                        int top = view.getTop();
                        int iRound = Math.round(pointF.x);
                        int iRound2 = Math.round(pointF.y);
                        ViewUtilsApi29 viewUtilsApi29 = ViewUtils.IMPL;
                        view.setLeftTopRightBottom(left, top, iRound, iRound2);
                        break;
                    case 3:
                        View view2 = (View) obj;
                        PointF pointF2 = (PointF) obj2;
                        int iRound3 = Math.round(pointF2.x);
                        int iRound4 = Math.round(pointF2.y);
                        int right = view2.getRight();
                        int bottom = view2.getBottom();
                        ViewUtilsApi29 viewUtilsApi292 = ViewUtils.IMPL;
                        view2.setLeftTopRightBottom(iRound3, iRound4, right, bottom);
                        break;
                    default:
                        View view3 = (View) obj;
                        PointF pointF3 = (PointF) obj2;
                        int iRound5 = Math.round(pointF3.x);
                        int iRound6 = Math.round(pointF3.y);
                        int width = view3.getWidth() + iRound5;
                        int height = view3.getHeight() + iRound6;
                        ViewUtilsApi29 viewUtilsApi293 = ViewUtils.IMPL;
                        view3.setLeftTopRightBottom(iRound5, iRound6, width, height);
                        break;
                }
            }
        };
        final int i4 = 3;
        TOP_LEFT_ONLY_PROPERTY = new Property(PointF.class, str) { // from class: androidx.transition.ChangeBounds.1
            @Override // android.util.Property
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                switch (i4) {
                    case 0:
                        break;
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    default:
                        break;
                }
                return null;
            }

            @Override // android.util.Property
            public final void set(Object obj, Object obj2) {
                switch (i4) {
                    case 0:
                        ((ViewBounds) obj).setTopLeft((PointF) obj2);
                        break;
                    case 1:
                        ((ViewBounds) obj).setBottomRight((PointF) obj2);
                        break;
                    case 2:
                        View view = (View) obj;
                        PointF pointF = (PointF) obj2;
                        int left = view.getLeft();
                        int top = view.getTop();
                        int iRound = Math.round(pointF.x);
                        int iRound2 = Math.round(pointF.y);
                        ViewUtilsApi29 viewUtilsApi29 = ViewUtils.IMPL;
                        view.setLeftTopRightBottom(left, top, iRound, iRound2);
                        break;
                    case 3:
                        View view2 = (View) obj;
                        PointF pointF2 = (PointF) obj2;
                        int iRound3 = Math.round(pointF2.x);
                        int iRound4 = Math.round(pointF2.y);
                        int right = view2.getRight();
                        int bottom = view2.getBottom();
                        ViewUtilsApi29 viewUtilsApi292 = ViewUtils.IMPL;
                        view2.setLeftTopRightBottom(iRound3, iRound4, right, bottom);
                        break;
                    default:
                        View view3 = (View) obj;
                        PointF pointF3 = (PointF) obj2;
                        int iRound5 = Math.round(pointF3.x);
                        int iRound6 = Math.round(pointF3.y);
                        int width = view3.getWidth() + iRound5;
                        int height = view3.getHeight() + iRound6;
                        ViewUtilsApi29 viewUtilsApi293 = ViewUtils.IMPL;
                        view3.setLeftTopRightBottom(iRound5, iRound6, width, height);
                        break;
                }
            }
        };
        final int i5 = 4;
        POSITION_PROPERTY = new Property(PointF.class, ItemInfo.KEY_POSITION) { // from class: androidx.transition.ChangeBounds.1
            @Override // android.util.Property
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                switch (i5) {
                    case 0:
                        break;
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
                        break;
                    default:
                        break;
                }
                return null;
            }

            @Override // android.util.Property
            public final void set(Object obj, Object obj2) {
                switch (i5) {
                    case 0:
                        ((ViewBounds) obj).setTopLeft((PointF) obj2);
                        break;
                    case 1:
                        ((ViewBounds) obj).setBottomRight((PointF) obj2);
                        break;
                    case 2:
                        View view = (View) obj;
                        PointF pointF = (PointF) obj2;
                        int left = view.getLeft();
                        int top = view.getTop();
                        int iRound = Math.round(pointF.x);
                        int iRound2 = Math.round(pointF.y);
                        ViewUtilsApi29 viewUtilsApi29 = ViewUtils.IMPL;
                        view.setLeftTopRightBottom(left, top, iRound, iRound2);
                        break;
                    case 3:
                        View view2 = (View) obj;
                        PointF pointF2 = (PointF) obj2;
                        int iRound3 = Math.round(pointF2.x);
                        int iRound4 = Math.round(pointF2.y);
                        int right = view2.getRight();
                        int bottom = view2.getBottom();
                        ViewUtilsApi29 viewUtilsApi292 = ViewUtils.IMPL;
                        view2.setLeftTopRightBottom(iRound3, iRound4, right, bottom);
                        break;
                    default:
                        View view3 = (View) obj;
                        PointF pointF3 = (PointF) obj2;
                        int iRound5 = Math.round(pointF3.x);
                        int iRound6 = Math.round(pointF3.y);
                        int width = view3.getWidth() + iRound5;
                        int height = view3.getHeight() + iRound6;
                        ViewUtilsApi29 viewUtilsApi293 = ViewUtils.IMPL;
                        view3.setLeftTopRightBottom(iRound5, iRound6, width, height);
                        break;
                }
            }
        };
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mResizeClip = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.CHANGE_BOUNDS);
        boolean z = TypedArrayUtils.hasAttribute((XmlResourceParser) attributeSet, "resizeClip") ? typedArrayObtainStyledAttributes.getBoolean(0, false) : false;
        typedArrayObtainStyledAttributes.recycle();
        setResizeClip(z);
    }

    @Override // androidx.transition.Transition
    public final void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    @Override // androidx.transition.Transition
    public final void captureStartValues(TransitionValues transitionValues) {
        Rect rect;
        captureValues(transitionValues);
        if (!this.mResizeClip || (rect = (Rect) transitionValues.view.getTag(R.id.transition_clip)) == null) {
            return;
        }
        transitionValues.values.put("android:changeBounds:clip", rect);
    }

    public final void captureValues(TransitionValues transitionValues) {
        View view = transitionValues.view;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        transitionValues.values.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        transitionValues.values.put("android:changeBounds:parent", transitionValues.view.getParent());
        if (this.mResizeClip) {
            transitionValues.values.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.transition.Transition
    public final Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        int i;
        int i2;
        int i3;
        Animator animatorOfObject;
        int i4;
        Rect rect;
        Transition transition;
        ObjectAnimator objectAnimatorOfObject;
        Animator animatorOfObject2;
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        Map map = transitionValues.values;
        Map map2 = transitionValues2.values;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = transitionValues2.view;
        Rect rect2 = (Rect) transitionValues.values.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) transitionValues2.values.get("android:changeBounds:bounds");
        int i5 = rect2.left;
        int i6 = rect3.left;
        int i7 = rect2.top;
        int i8 = rect3.top;
        int i9 = rect2.right;
        int i10 = rect3.right;
        int i11 = rect2.bottom;
        int i12 = rect3.bottom;
        int i13 = i9 - i5;
        int i14 = i11 - i7;
        int i15 = i10 - i6;
        int i16 = i12 - i8;
        Rect rect4 = (Rect) transitionValues.values.get("android:changeBounds:clip");
        Rect rect5 = (Rect) transitionValues2.values.get("android:changeBounds:clip");
        if ((i13 == 0 || i14 == 0) && (i15 == 0 || i16 == 0)) {
            i = 0;
        } else {
            i = (i5 == i6 && i7 == i8) ? 0 : 1;
            if (i9 != i10 || i11 != i12) {
                i++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i++;
        }
        int i17 = i;
        if (i17 <= 0) {
            return null;
        }
        if (this.mResizeClip) {
            int iMax = Math.max(i13, i15);
            int iMax2 = i7 + Math.max(i14, i16);
            ViewUtilsApi29 viewUtilsApi29 = ViewUtils.IMPL;
            view.setLeftTopRightBottom(i5, i7, i5 + iMax, iMax2);
            if (i5 == i6 && i7 == i8) {
                i2 = i12;
                i3 = i10;
                animatorOfObject = null;
            } else {
                i2 = i12;
                i3 = i10;
                animatorOfObject = ObjectAnimator.ofObject(view, POSITION_PROPERTY, (TypeConverter) null, getPathMotion().getPath(i5, i7, i6, i8));
            }
            boolean z = rect4 == null;
            if (z) {
                i4 = 0;
                rect = new Rect(0, 0, i13, i14);
            } else {
                i4 = 0;
                rect = rect4;
            }
            boolean z2 = rect5 == null ? 1 : i4;
            Rect rect6 = z2 != 0 ? new Rect(i4, i4, i15, i16) : rect5;
            if (rect.equals(rect6)) {
                transition = this;
                objectAnimatorOfObject = null;
            } else {
                view.setClipBounds(rect);
                objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", sRectEvaluator, rect, rect6);
                ClipListener clipListener = new ClipListener();
                clipListener.mView = view;
                clipListener.mStartClip = rect;
                clipListener.mStartClipIsNull = z;
                clipListener.mEndClip = rect6;
                clipListener.mEndClipIsNull = z2;
                clipListener.mStartLeft = i5;
                clipListener.mStartTop = i7;
                clipListener.mStartRight = i9;
                clipListener.mStartBottom = i11;
                clipListener.mEndLeft = i6;
                clipListener.mEndTop = i8;
                clipListener.mEndRight = i3;
                clipListener.mEndBottom = i2;
                VarHandle.storeStoreFence();
                objectAnimatorOfObject.addListener(clipListener);
                transition = this;
                transition.addListener(clipListener);
            }
            if (animatorOfObject == null) {
                animatorOfObject = objectAnimatorOfObject;
            } else if (objectAnimatorOfObject != null) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(animatorOfObject, objectAnimatorOfObject);
                animatorOfObject = animatorSet;
            }
        } else {
            ViewUtilsApi29 viewUtilsApi292 = ViewUtils.IMPL;
            view.setLeftTopRightBottom(i5, i7, i9, i11);
            if (i17 != 2) {
                animatorOfObject2 = (i5 == i6 && i7 == i8) ? ObjectAnimator.ofObject(view, BOTTOM_RIGHT_ONLY_PROPERTY, (TypeConverter) null, getPathMotion().getPath(i9, i11, i10, i12)) : ObjectAnimator.ofObject(view, TOP_LEFT_ONLY_PROPERTY, (TypeConverter) null, getPathMotion().getPath(i5, i7, i6, i8));
            } else if (i13 == i15 && i14 == i16) {
                animatorOfObject2 = ObjectAnimator.ofObject(view, POSITION_PROPERTY, (TypeConverter) null, getPathMotion().getPath(i5, i7, i6, i8));
            } else {
                ViewBounds viewBounds = new ViewBounds();
                viewBounds.mView = view;
                VarHandle.storeStoreFence();
                Animator animatorOfObject3 = ObjectAnimator.ofObject(viewBounds, TOP_LEFT_PROPERTY, (TypeConverter) null, getPathMotion().getPath(i5, i7, i6, i8));
                Animator animatorOfObject4 = ObjectAnimator.ofObject(viewBounds, BOTTOM_RIGHT_PROPERTY, (TypeConverter) null, getPathMotion().getPath(i9, i11, i10, i12));
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(animatorOfObject3, animatorOfObject4);
                animatorSet2.addListener(new AnimatorListenerAdapter(viewBounds) { // from class: androidx.transition.ChangeBounds.6
                    private final ViewBounds mViewBounds;

                    {
                        this.mViewBounds = viewBounds;
                    }
                });
                transition = this;
                animatorOfObject = animatorSet2;
            }
            Animator animator = animatorOfObject2;
            transition = this;
            animatorOfObject = animator;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            viewGroup4.suppressLayout(true);
            Transition rootTransition = transition.getRootTransition();
            SuppressLayoutListener suppressLayoutListener = new SuppressLayoutListener();
            suppressLayoutListener.mCanceled = false;
            suppressLayoutListener.mParent = viewGroup4;
            VarHandle.storeStoreFence();
            rootTransition.addListener(suppressLayoutListener);
        }
        return animatorOfObject;
    }

    public boolean getResizeClip() {
        return this.mResizeClip;
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    @Override // androidx.transition.Transition
    public final boolean isSeekingSupported() {
        return true;
    }

    public void setResizeClip(boolean z) {
        this.mResizeClip = z;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class ClipListener extends AnimatorListenerAdapter implements Transition.TransitionListener {
        public int mEndBottom;
        public Rect mEndClip;
        public boolean mEndClipIsNull;
        public int mEndLeft;
        public int mEndRight;
        public int mEndTop;
        public boolean mIsCanceled;
        public int mStartBottom;
        public Rect mStartClip;
        public boolean mStartClipIsNull;
        public int mStartLeft;
        public int mStartRight;
        public int mStartTop;
        public View mView;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator, boolean z) {
            if (this.mIsCanceled) {
                return;
            }
            Rect rect = null;
            if (z) {
                if (!this.mStartClipIsNull) {
                    rect = this.mStartClip;
                }
            } else if (!this.mEndClipIsNull) {
                rect = this.mEndClip;
            }
            this.mView.setClipBounds(rect);
            View view = this.mView;
            if (z) {
                int i = this.mStartLeft;
                int i2 = this.mStartTop;
                int i3 = this.mStartRight;
                int i4 = this.mStartBottom;
                ViewUtilsApi29 viewUtilsApi29 = ViewUtils.IMPL;
                view.setLeftTopRightBottom(i, i2, i3, i4);
                return;
            }
            int i5 = this.mEndLeft;
            int i6 = this.mEndTop;
            int i7 = this.mEndRight;
            int i8 = this.mEndBottom;
            ViewUtilsApi29 viewUtilsApi292 = ViewUtils.IMPL;
            view.setLeftTopRightBottom(i5, i6, i7, i8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator, boolean z) {
            int iMax = Math.max(this.mStartRight - this.mStartLeft, this.mEndRight - this.mEndLeft);
            int iMax2 = Math.max(this.mStartBottom - this.mStartTop, this.mEndBottom - this.mEndTop);
            int i = z ? this.mEndLeft : this.mStartLeft;
            int i2 = z ? this.mEndTop : this.mStartTop;
            ViewUtilsApi29 viewUtilsApi29 = ViewUtils.IMPL;
            this.mView.setLeftTopRightBottom(i, i2, iMax + i, iMax2 + i2);
            this.mView.setClipBounds(z ? this.mEndClip : this.mStartClip);
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionCancel(Transition transition) {
            this.mIsCanceled = true;
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionEnd(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionPause() {
            this.mView.setTag(R.id.transition_clip, this.mView.getClipBounds());
            this.mView.setClipBounds(this.mEndClipIsNull ? null : this.mEndClip);
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionResume() {
            Rect rect = (Rect) this.mView.getTag(R.id.transition_clip);
            this.mView.setTag(R.id.transition_clip, null);
            this.mView.setClipBounds(rect);
        }

        @Override // androidx.transition.Transition.TransitionListener
        public final void onTransitionStart(Transition transition) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }
    }
}
