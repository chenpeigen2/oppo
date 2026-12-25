package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R$styleable;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ViewTransition {
    public final ConstraintSet.Constraint mConstraintDelta;
    public final Context mContext;
    public int mId;
    public final KeyFrames mKeyFrames;
    public int mTargetId;
    public String mTargetString;
    public int mViewTransitionMode;
    public int mOnStateTransition = -1;
    public boolean mDisabled = false;
    public int mPathMotionArc = 0;
    public int mDuration = -1;
    public int mUpDuration = -1;
    public int mDefaultInterpolator = 0;
    public String mDefaultInterpolatorString = null;
    public int mDefaultInterpolatorID = -1;
    public int mSetsTag = -1;
    public int mClearsTag = -1;
    public int mIfTagSet = -1;
    public int mIfTagNotSet = -1;
    public int mSharedValueTarget = -1;
    public int mSharedValueID = -1;
    public int mSharedValueCurrent = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.constraintlayout.motion.widget.ViewTransition$1, reason: invalid class name */
    public final class AnonymousClass1 implements Interpolator {
        public /* synthetic */ Easing val$easing;

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            return (float) this.val$easing.get(f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Animate {
        public KeyCache mCache;
        public int mClearsTag;
        public float mDpositionDt;
        public boolean mHoldAt100;
        public Interpolator mInterpolator;
        public long mLastRender;
        public MotionController mMC;
        public float mPosition;
        public boolean mReverse;
        public int mSetsTag;
        public Rect mTempRec;
        public int mUpDuration;
        public ViewTransitionController mVtController;

        public final void mutate() {
            int i = this.mSetsTag;
            int i2 = this.mClearsTag;
            MotionController motionController = this.mMC;
            boolean z = this.mReverse;
            ViewTransitionController viewTransitionController = this.mVtController;
            if (z) {
                long jNanoTime = System.nanoTime();
                long j = jNanoTime - this.mLastRender;
                this.mLastRender = jNanoTime;
                float f = this.mPosition - (((float) (j * 1.0E-6d)) * this.mDpositionDt);
                this.mPosition = f;
                if (f < 0.0f) {
                    this.mPosition = 0.0f;
                }
                Interpolator interpolator = this.mInterpolator;
                float interpolation = this.mPosition;
                if (interpolator != null) {
                    interpolation = interpolator.getInterpolation(interpolation);
                }
                boolean zInterpolate = motionController.interpolate(interpolation, jNanoTime, motionController.mView, this.mCache);
                if (this.mPosition <= 0.0f) {
                    if (i != -1) {
                        motionController.getView().setTag(i, Long.valueOf(System.nanoTime()));
                    }
                    if (i2 != -1) {
                        motionController.getView().setTag(i2, null);
                    }
                    viewTransitionController.mRemoveList.add(this);
                }
                if (this.mPosition > 0.0f || zInterpolate) {
                    viewTransitionController.mMotionLayout.invalidate();
                    return;
                }
                return;
            }
            long jNanoTime2 = System.nanoTime();
            long j2 = jNanoTime2 - this.mLastRender;
            this.mLastRender = jNanoTime2;
            float f2 = (((float) (j2 * 1.0E-6d)) * this.mDpositionDt) + this.mPosition;
            this.mPosition = f2;
            if (f2 >= 1.0f) {
                this.mPosition = 1.0f;
            }
            Interpolator interpolator2 = this.mInterpolator;
            float interpolation2 = this.mPosition;
            if (interpolator2 != null) {
                interpolation2 = interpolator2.getInterpolation(interpolation2);
            }
            boolean zInterpolate2 = motionController.interpolate(interpolation2, jNanoTime2, motionController.mView, this.mCache);
            if (this.mPosition >= 1.0f) {
                if (i != -1) {
                    motionController.getView().setTag(i, Long.valueOf(System.nanoTime()));
                }
                if (i2 != -1) {
                    motionController.getView().setTag(i2, null);
                }
                if (!this.mHoldAt100) {
                    viewTransitionController.mRemoveList.add(this);
                }
            }
            if (this.mPosition < 1.0f || zInterpolate2) {
                viewTransitionController.mMotionLayout.invalidate();
            }
        }

        public final void reverse() {
            this.mReverse = true;
            int i = this.mUpDuration;
            if (i != -1) {
                this.mDpositionDt = i == 0 ? Float.MAX_VALUE : 1.0f / i;
            }
            this.mVtController.mMotionLayout.invalidate();
            this.mLastRender = System.nanoTime();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0099 A[Catch: IOException -> 0x0045, XmlPullParserException -> 0x0048, TryCatch #2 {IOException -> 0x0045, XmlPullParserException -> 0x0048, blocks: (B:3:0x002a, B:37:0x00cc, B:11:0x0039, B:18:0x004b, B:19:0x0053, B:36:0x0099, B:21:0x0057, B:26:0x0068, B:24:0x0060, B:27:0x0070, B:29:0x0076, B:30:0x007a, B:32:0x0082, B:33:0x008a, B:35:0x0092), top: B:42:0x002a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ViewTransition(android.content.Context r6, org.xmlpull.v1.XmlPullParser r7) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r5 = this;
            java.lang.String r0 = "Error parsing XML resource"
            java.lang.String r1 = "ViewTransition"
            r5.<init>()
            r2 = -1
            r5.mOnStateTransition = r2
            r3 = 0
            r5.mDisabled = r3
            r5.mPathMotionArc = r3
            r5.mDuration = r2
            r5.mUpDuration = r2
            r5.mDefaultInterpolator = r3
            r3 = 0
            r5.mDefaultInterpolatorString = r3
            r5.mDefaultInterpolatorID = r2
            r5.mSetsTag = r2
            r5.mClearsTag = r2
            r5.mIfTagSet = r2
            r5.mIfTagNotSet = r2
            r5.mSharedValueTarget = r2
            r5.mSharedValueID = r2
            r5.mSharedValueCurrent = r2
            r5.mContext = r6
            int r2 = r7.getEventType()     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
        L2e:
            r3 = 1
            if (r2 == r3) goto Ld9
            r3 = 2
            if (r2 == r3) goto L4b
            r3 = 3
            if (r2 == r3) goto L39
            goto Lcc
        L39:
            java.lang.String r2 = r7.getName()     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            boolean r2 = r1.equals(r2)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            if (r2 == 0) goto Lcc
            goto Ld9
        L45:
            r5 = move-exception
            goto Ld2
        L48:
            r5 = move-exception
            goto Ld6
        L4b:
            java.lang.String r2 = r7.getName()     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            int r3 = r2.hashCode()     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            switch(r3) {
                case -1962203927: goto L8a;
                case -1239391468: goto L7a;
                case 61998586: goto L70;
                case 366511058: goto L60;
                case 1791837707: goto L57;
                default: goto L56;
            }     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
        L56:
            goto L99
        L57:
            java.lang.String r3 = "CustomAttribute"
            boolean r3 = r2.equals(r3)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            if (r3 == 0) goto L99
            goto L68
        L60:
            java.lang.String r3 = "CustomMethod"
            boolean r3 = r2.equals(r3)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            if (r3 == 0) goto L99
        L68:
            androidx.constraintlayout.widget.ConstraintSet$Constraint r2 = r5.mConstraintDelta     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r2 = r2.mCustomConstraints     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            androidx.constraintlayout.widget.ConstraintAttribute.parse(r6, r7, r2)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            goto Lcc
        L70:
            boolean r3 = r2.equals(r1)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            if (r3 == 0) goto L99
            r5.parseViewTransitionTags(r6, r7)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            goto Lcc
        L7a:
            java.lang.String r3 = "KeyFrameSet"
            boolean r3 = r2.equals(r3)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            if (r3 == 0) goto L99
            androidx.constraintlayout.motion.widget.KeyFrames r2 = new androidx.constraintlayout.motion.widget.KeyFrames     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            r2.<init>(r6, r7)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            r5.mKeyFrames = r2     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            goto Lcc
        L8a:
            java.lang.String r3 = "ConstraintOverride"
            boolean r3 = r2.equals(r3)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            if (r3 == 0) goto L99
            androidx.constraintlayout.widget.ConstraintSet$Constraint r2 = androidx.constraintlayout.widget.ConstraintSet.buildDelta(r6, r7)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            r5.mConstraintDelta = r2     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            goto Lcc
        L99:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            r3.<init>()     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            java.lang.String r4 = androidx.constraintlayout.motion.widget.Debug.getLoc()     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            r3.append(r4)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            java.lang.String r4 = " unknown tag "
            r3.append(r4)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            r3.append(r2)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            java.lang.String r2 = r3.toString()     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            android.util.Log.e(r1, r2)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            r2.<init>()     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            java.lang.String r3 = ".xml:"
            r2.append(r3)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            int r3 = r7.getLineNumber()     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            r2.append(r3)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            java.lang.String r2 = r2.toString()     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            android.util.Log.e(r1, r2)     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
        Lcc:
            int r2 = r7.next()     // Catch: java.io.IOException -> L45 org.xmlpull.v1.XmlPullParserException -> L48
            goto L2e
        Ld2:
            android.util.Log.e(r1, r0, r5)
            goto Ld9
        Ld6:
            android.util.Log.e(r1, r0, r5)
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.ViewTransition.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public final void applyTransition(ViewTransitionController viewTransitionController, MotionLayout motionLayout, int i, ConstraintSet constraintSet, View... viewArr) {
        Interpolator anticipateInterpolator;
        if (this.mDisabled) {
            return;
        }
        int i2 = this.mViewTransitionMode;
        KeyFrames keyFrames = this.mKeyFrames;
        int i3 = 0;
        if (i2 == 2) {
            View view = viewArr[0];
            MotionController motionController = new MotionController(view);
            motionController.setBothStates(view);
            ArrayList arrayList = (ArrayList) keyFrames.mFramesMap.get(-1);
            if (arrayList != null) {
                motionController.mKeyList.addAll(arrayList);
            }
            motionController.setup(motionLayout.getWidth(), motionLayout.getHeight(), System.nanoTime());
            int i4 = this.mDuration;
            int i5 = this.mUpDuration;
            int i6 = this.mOnStateTransition;
            Context context = motionLayout.getContext();
            int i7 = this.mDefaultInterpolator;
            if (i7 == -2) {
                anticipateInterpolator = AnimationUtils.loadInterpolator(context, this.mDefaultInterpolatorID);
            } else if (i7 != -1) {
                anticipateInterpolator = i7 != 0 ? i7 != 1 ? i7 != 2 ? i7 != 4 ? i7 != 5 ? i7 != 6 ? null : new AnticipateInterpolator() : new OvershootInterpolator() : new BounceInterpolator() : new DecelerateInterpolator() : new AccelerateInterpolator() : new AccelerateDecelerateInterpolator();
            } else {
                Easing interpolator = Easing.getInterpolator(this.mDefaultInterpolatorString);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.val$easing = interpolator;
                VarHandle.storeStoreFence();
                anticipateInterpolator = anonymousClass1;
            }
            int i8 = this.mSetsTag;
            int i9 = this.mClearsTag;
            Animate animate = new Animate();
            animate.mCache = new KeyCache();
            animate.mReverse = false;
            animate.mTempRec = new Rect();
            animate.mHoldAt100 = false;
            animate.mVtController = viewTransitionController;
            animate.mMC = motionController;
            animate.mUpDuration = i5;
            animate.mLastRender = System.nanoTime();
            if (viewTransitionController.mAnimations == null) {
                viewTransitionController.mAnimations = new ArrayList();
            }
            viewTransitionController.mAnimations.add(animate);
            animate.mInterpolator = anticipateInterpolator;
            animate.mSetsTag = i8;
            animate.mClearsTag = i9;
            if (i6 == 3) {
                animate.mHoldAt100 = true;
            }
            animate.mDpositionDt = i4 == 0 ? Float.MAX_VALUE : 1.0f / i4;
            animate.mutate();
            VarHandle.storeStoreFence();
            return;
        }
        ConstraintSet.Constraint constraint = this.mConstraintDelta;
        if (i2 == 1) {
            int[] constraintSetIds = motionLayout.getConstraintSetIds();
            int i10 = 0;
            while (i10 < constraintSetIds.length) {
                int i11 = constraintSetIds[i10];
                if (i11 != i) {
                    MotionScene motionScene = motionLayout.mScene;
                    ConstraintSet constraintSet2 = motionScene == null ? null : motionScene.getConstraintSet(i11);
                    int length = viewArr.length;
                    for (int i12 = i3; i12 < length; i12++) {
                        ConstraintSet.Constraint constraint2 = constraintSet2.getConstraint(viewArr[i12].getId());
                        if (constraint != null) {
                            constraint.applyDelta(constraint2);
                            constraint2.mCustomConstraints.putAll(constraint.mCustomConstraints);
                        }
                    }
                }
                i10++;
                i3 = 0;
            }
        }
        ConstraintSet constraintSet3 = new ConstraintSet();
        constraintSet3.clone(constraintSet);
        for (View view2 : viewArr) {
            ConstraintSet.Constraint constraint3 = constraintSet3.getConstraint(view2.getId());
            if (constraint != null) {
                constraint.applyDelta(constraint3);
                constraint3.mCustomConstraints.putAll(constraint.mCustomConstraints);
            }
        }
        motionLayout.updateState(constraintSet3, i);
        motionLayout.updateState(constraintSet, R.id.view_transition);
        motionLayout.setState(R.id.view_transition, -1, -1);
        MotionScene motionScene2 = motionLayout.mScene;
        MotionScene.Transition transition = new MotionScene.Transition();
        transition.mId = -1;
        transition.mIsAbstract = false;
        transition.mConstraintSetEnd = -1;
        transition.mConstraintSetStart = -1;
        transition.mDefaultInterpolator = 0;
        transition.mDefaultInterpolatorString = null;
        transition.mDefaultInterpolatorID = -1;
        transition.mDuration = 400;
        transition.mStagger = 0.0f;
        transition.mKeyFramesList = new ArrayList();
        transition.mTouchResponse = null;
        transition.mOnClicks = new ArrayList();
        transition.mAutoTransition = 0;
        transition.mDisable = false;
        transition.mPathMotionArc = -1;
        transition.mLayoutDuringTransition = 0;
        transition.mTransitionFlags = 0;
        transition.mId = -1;
        transition.mMotionScene = motionScene2;
        transition.mConstraintSetStart = R.id.view_transition;
        transition.mConstraintSetEnd = i;
        transition.mDuration = motionScene2.mDefaultDuration;
        transition.mLayoutDuringTransition = motionScene2.mLayoutDuringTransition;
        VarHandle.storeStoreFence();
        for (View view3 : viewArr) {
            int i13 = this.mDuration;
            if (i13 != -1) {
                transition.setDuration(i13);
            }
            transition.setPathMotionArc(this.mPathMotionArc);
            int i14 = this.mDefaultInterpolator;
            String str = this.mDefaultInterpolatorString;
            int i15 = this.mDefaultInterpolatorID;
            transition.mDefaultInterpolator = i14;
            transition.mDefaultInterpolatorString = str;
            transition.mDefaultInterpolatorID = i15;
            int id = view3.getId();
            if (keyFrames != null) {
                ArrayList arrayList2 = (ArrayList) keyFrames.mFramesMap.get(-1);
                KeyFrames keyFrames2 = new KeyFrames();
                keyFrames2.mFramesMap = new HashMap();
                int size = arrayList2.size();
                int i16 = 0;
                while (i16 < size) {
                    Object obj = arrayList2.get(i16);
                    i16++;
                    keyFrames2.addKey(((Key) obj).clone().setViewId(id));
                }
                transition.mKeyFramesList.add(keyFrames2);
            }
        }
        motionLayout.setTransition(transition);
        ViewTransition$$ExternalSyntheticLambda0 viewTransition$$ExternalSyntheticLambda0 = new ViewTransition$$ExternalSyntheticLambda0();
        viewTransition$$ExternalSyntheticLambda0.f$0 = this;
        viewTransition$$ExternalSyntheticLambda0.f$1 = viewArr;
        VarHandle.storeStoreFence();
        motionLayout.animateTo(1.0f);
        motionLayout.mOnComplete = viewTransition$$ExternalSyntheticLambda0;
    }

    public final boolean checkTags(View view) {
        int i = this.mIfTagSet;
        boolean z = i == -1 || view.getTag(i) != null;
        int i2 = this.mIfTagNotSet;
        return z && (i2 == -1 || view.getTag(i2) == null);
    }

    public int getId() {
        return this.mId;
    }

    public int getSharedValue() {
        return this.mSharedValueTarget;
    }

    public int getSharedValueCurrent() {
        return this.mSharedValueCurrent;
    }

    public int getSharedValueID() {
        return this.mSharedValueID;
    }

    public int getStateTransition() {
        return this.mOnStateTransition;
    }

    public final boolean matchesView(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.mTargetId == -1 && this.mTargetString == null) || !checkTags(view)) {
            return false;
        }
        if (view.getId() == this.mTargetId) {
            return true;
        }
        return this.mTargetString != null && (view.getLayoutParams() instanceof ConstraintLayout.LayoutParams) && (str = ((ConstraintLayout.LayoutParams) view.getLayoutParams()).constraintTag) != null && str.matches(this.mTargetString);
    }

    public final void parseViewTransitionTags(Context context, XmlPullParser xmlPullParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R$styleable.ViewTransition);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.mId = typedArrayObtainStyledAttributes.getResourceId(index, this.mId);
            } else if (index == 8) {
                if (MotionLayout.IS_IN_EDIT_MODE) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.mTargetId);
                    this.mTargetId = resourceId;
                    if (resourceId == -1) {
                        this.mTargetString = typedArrayObtainStyledAttributes.getString(index);
                    }
                } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                    this.mTargetString = typedArrayObtainStyledAttributes.getString(index);
                } else {
                    this.mTargetId = typedArrayObtainStyledAttributes.getResourceId(index, this.mTargetId);
                }
            } else if (index == 9) {
                this.mOnStateTransition = typedArrayObtainStyledAttributes.getInt(index, this.mOnStateTransition);
            } else if (index == 12) {
                this.mDisabled = typedArrayObtainStyledAttributes.getBoolean(index, this.mDisabled);
            } else if (index == 10) {
                this.mPathMotionArc = typedArrayObtainStyledAttributes.getInt(index, this.mPathMotionArc);
            } else if (index == 4) {
                this.mDuration = typedArrayObtainStyledAttributes.getInt(index, this.mDuration);
            } else if (index == 13) {
                this.mUpDuration = typedArrayObtainStyledAttributes.getInt(index, this.mUpDuration);
            } else if (index == 14) {
                this.mViewTransitionMode = typedArrayObtainStyledAttributes.getInt(index, this.mViewTransitionMode);
            } else if (index == 7) {
                int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i2 == 1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.mDefaultInterpolatorID = resourceId2;
                    if (resourceId2 != -1) {
                        this.mDefaultInterpolator = -2;
                    }
                } else if (i2 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.mDefaultInterpolatorString = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.mDefaultInterpolator = -1;
                    } else {
                        this.mDefaultInterpolatorID = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.mDefaultInterpolator = -2;
                    }
                } else {
                    this.mDefaultInterpolator = typedArrayObtainStyledAttributes.getInteger(index, this.mDefaultInterpolator);
                }
            } else if (index == 11) {
                this.mSetsTag = typedArrayObtainStyledAttributes.getResourceId(index, this.mSetsTag);
            } else if (index == 3) {
                this.mClearsTag = typedArrayObtainStyledAttributes.getResourceId(index, this.mClearsTag);
            } else if (index == 6) {
                this.mIfTagSet = typedArrayObtainStyledAttributes.getResourceId(index, this.mIfTagSet);
            } else if (index == 5) {
                this.mIfTagNotSet = typedArrayObtainStyledAttributes.getResourceId(index, this.mIfTagNotSet);
            } else if (index == 2) {
                this.mSharedValueID = typedArrayObtainStyledAttributes.getResourceId(index, this.mSharedValueID);
            } else if (index == 1) {
                this.mSharedValueTarget = typedArrayObtainStyledAttributes.getInteger(index, this.mSharedValueTarget);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setEnabled(boolean z) {
        this.mDisabled = !z;
    }

    public void setId(int i) {
        this.mId = i;
    }

    public void setSharedValue(int i) {
        this.mSharedValueTarget = i;
    }

    public void setSharedValueCurrent(int i) {
        this.mSharedValueCurrent = i;
    }

    public void setSharedValueID(int i) {
        this.mSharedValueID = i;
    }

    public void setStateTransition(int i) {
        this.mOnStateTransition = i;
    }

    public final String toString() {
        return "ViewTransition(" + Debug.getName(this.mId, this.mContext) + ")";
    }
}
