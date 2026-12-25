package com.oplus.systemui.notification.lockscreen.notification;

import android.content.Context;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.util.Log;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.statusbar.TransformableView;
import com.android.systemui.statusbar.ViewTransformationHelper;
import com.android.systemui.statusbar.notification.TransformState;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView;
import com.oplus.systemui.notification.lockscreen.notification.CapsuleInternalAnimHelper;
import com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CapsuleNotificationContainerView extends FrameLayout {
    public static final Companion Companion = new Companion();
    public static final String TAG = "CapsuleNotificationContainerView";
    private CapsuleNotificationCardView currentView;
    private final CapsuleNotificationDataController dataController;
    public boolean hasNewNotificationForCurrentApp;
    public boolean isPreparingTransform;
    public ViewTransformationHelper newHelper;
    public ViewTransformationHelper oldHelper;
    private CapsuleItemView parentItemView;
    private Function0 pendingShowTask;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class BaseCustomTransformation extends ViewTransformationHelper.CustomTransformation {
        private final Interpolator alphaInterpolator;
        private final Interpolator scaleInterpolator;
        public final long startDelayMs;
        private final Interpolator translationInterpolator;
        public final int viewType;

        public BaseCustomTransformation(Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, int i, long j) {
            this.alphaInterpolator = interpolator;
            this.scaleInterpolator = interpolator2;
            this.translationInterpolator = interpolator3;
            this.viewType = i;
            this.startDelayMs = j;
        }

        public final float applyDelay(float f) {
            long j = this.startDelayMs;
            if (j <= 0) {
                return f;
            }
            float animateDuration = j / CapsuleInternalAnimHelper.INSTANCE.getAnimateDuration();
            return RangesKt___RangesKt.coerceIn((f - animateDuration) / (1.0f - animateDuration), 0.0f, 1.0f);
        }

        public final Interpolator getAlphaInterpolator() {
            return this.alphaInterpolator;
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public Interpolator getCustomInterpolator(int i, boolean z) {
            if (i == 1 || i == 16) {
                return this.translationInterpolator;
            }
            if (i == 256 || i == 4096) {
                return this.scaleInterpolator;
            }
            return null;
        }

        public final Interpolator getScaleInterpolator() {
            return this.scaleInterpolator;
        }

        public final long getStartDelayMs() {
            return this.startDelayMs;
        }

        public final Interpolator getTranslationInterpolator() {
            return this.translationInterpolator;
        }

        public final int getViewType() {
            return this.viewType;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean initTransformation(com.android.systemui.statusbar.notification.TransformState r11, com.android.systemui.statusbar.notification.TransformState r12) {
            /*
                r10 = this;
                android.view.View r0 = r11.getTransformedView()
                android.view.View r1 = r12.getTransformedView()
                android.view.animation.Interpolator r2 = r10.scaleInterpolator
                r3 = 1006(0x3ee, float:1.41E-42)
                int r4 = r10.viewType
                r5 = 1065353216(0x3f800000, float:1.0)
                if (r2 == 0) goto L6b
                if (r4 != r3) goto L1c
                r2 = 0
                r0.setPivotX(r2)
                r0.setPivotY(r2)
                goto L30
            L1c:
                int r2 = r0.getWidth()
                float r2 = (float) r2
                r6 = 1073741824(0x40000000, float:2.0)
                float r2 = r2 / r6
                r0.setPivotX(r2)
                int r2 = r0.getHeight()
                float r2 = (float) r2
                float r2 = r2 / r6
                r0.setPivotY(r2)
            L30:
                int r2 = r0.getWidth()
                if (r2 <= 0) goto L6b
                int r2 = r0.getHeight()
                if (r2 <= 0) goto L6b
                int r2 = r1.getWidth()
                if (r2 <= 0) goto L6b
                int r2 = r1.getHeight()
                if (r2 <= 0) goto L6b
                int r2 = r1.getWidth()
                float r2 = (float) r2
                int r6 = r0.getWidth()
                float r6 = (float) r6
                float r2 = r2 / r6
                int r1 = r1.getHeight()
                float r1 = (float) r1
                int r6 = r0.getHeight()
                float r6 = (float) r6
                float r1 = r1 / r6
                r0.setScaleX(r2)
                r0.setScaleY(r1)
                r11.setTransformationStartScaleX(r2)
                r11.setTransformationStartScaleY(r1)
                goto L6d
            L6b:
                r1 = r5
                r2 = r1
            L6d:
                android.view.animation.Interpolator r6 = r10.translationInterpolator
                r7 = 1
                if (r6 == 0) goto La5
                int[] r6 = r11.getLaidOutLocationOnScreen()
                int[] r12 = r12.getLaidOutLocationOnScreen()
                r8 = 0
                r9 = r12[r8]
                r8 = r6[r8]
                int r9 = r9 - r8
                r12 = r12[r7]
                r6 = r6[r7]
                int r12 = r12 - r6
                android.view.animation.Interpolator r10 = r10.scaleInterpolator
                if (r10 == 0) goto L9d
                if (r4 == r3) goto L9d
                float r2 = r2 - r5
                float r10 = r0.getPivotX()
                float r10 = r10 * r2
                float r1 = r1 - r5
                float r0 = r0.getPivotY()
                float r0 = r0 * r1
                float r1 = (float) r9
                float r1 = r1 + r10
                int r9 = (int) r1
                float r10 = (float) r12
                float r10 = r10 + r0
                int r12 = (int) r10
            L9d:
                float r10 = (float) r9
                r11.setTransformationStartX(r10)
                float r10 = (float) r12
                r11.setTransformationStartY(r10)
            La5:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationContainerView.BaseCustomTransformation.initTransformation(com.android.systemui.statusbar.notification.TransformState, com.android.systemui.statusbar.notification.TransformState):boolean");
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public boolean transformFrom(TransformState transformState, TransformableView transformableView, float f) {
            TransformState currentState = transformableView.getCurrentState(this.viewType);
            if (currentState == null) {
                return false;
            }
            View transformedView = transformState.getTransformedView();
            float fApplyDelay = applyDelay(f);
            Interpolator interpolator = this.alphaInterpolator;
            if (interpolator != null) {
                transformedView.animate().cancel();
                if (transformedView.getVisibility() == 4) {
                    transformedView.setVisibility(0);
                }
                float interpolation = interpolator.getInterpolation(fApplyDelay);
                transformedView.setAlpha(interpolation);
                CrossFadeHelper.updateLayerType(interpolation, transformedView);
            } else {
                transformState.ensureVisible();
            }
            transformState.transformViewFrom(currentState, 17, this, fApplyDelay);
            currentState.recycle();
            return true;
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public boolean transformTo(TransformState transformState, TransformableView transformableView, float f) {
            TransformState currentState = transformableView.getCurrentState(this.viewType);
            if (currentState == null) {
                return false;
            }
            View transformedView = transformState.getTransformedView();
            float fApplyDelay = applyDelay(f);
            Interpolator interpolator = this.alphaInterpolator;
            if (interpolator != null) {
                CrossFadeHelper.fadeOutWithInterpolator(transformedView, fApplyDelay, interpolator);
            } else if (transformState.getTransformedView().getVisibility() == 0) {
                transformState.getTransformedView().setAlpha(0.0f);
                transformState.getTransformedView().setVisibility(4);
            }
            transformState.transformViewTo(currentState, 17, this, fApplyDelay);
            currentState.recycle();
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public CapsuleNotificationContainerView(Context context, CapsuleNotificationDataController capsuleNotificationDataController) {
        super(context);
        this.dataController = capsuleNotificationDataController;
    }

    public static /* synthetic */ void registerTransformedViews$default(CapsuleNotificationContainerView capsuleNotificationContainerView, CapsuleInternalAnimHelper.CapsuleAnimScene capsuleAnimScene, View view, View view2, CapsuleInternalAnimHelper.AnimationAction animationAction, int i, int i2) {
        int i3;
        CapsuleInternalAnimHelper.AnimationAction animationAction2;
        CapsuleInternalAnimHelper.AnimationAction animationAction3 = CapsuleInternalAnimHelper.AnimationAction.TOP_RIGHT_BADGE;
        if ((i2 & 2) != 0) {
            view = null;
        }
        if ((i2 & 4) != 0) {
            animationAction3 = null;
        }
        if ((i2 & 8) != 0) {
            view2 = null;
        }
        if ((i2 & 16) != 0) {
            i3 = i;
            animationAction2 = null;
        } else {
            i3 = i;
            animationAction2 = animationAction;
        }
        capsuleNotificationContainerView.registerTransformedViews(capsuleAnimScene, view, animationAction3, view2, animationAction2, i3);
    }

    public final void bindItemView(CapsuleItemView capsuleItemView) {
        this.parentItemView = capsuleItemView;
    }

    public final CapsuleNotificationCardView createAndAddNewCard(CapsuleNotificationDataController.CapsuleNotificationInnerData capsuleNotificationInnerData) {
        CapsuleNotificationCardView capsuleNotificationCardViewCreateNewCard = createNewCard();
        capsuleNotificationCardViewCreateNewCard.bind(capsuleNotificationInnerData);
        capsuleNotificationCardViewCreateNewCard.setVisibility(0);
        addView(capsuleNotificationCardViewCreateNewCard);
        this.currentView = capsuleNotificationCardViewCreateNewCard;
        return capsuleNotificationCardViewCreateNewCard;
    }

    public final CapsuleNotificationCardView createNewCard() {
        CapsuleNotificationCardView capsuleNotificationCardView = new CapsuleNotificationCardView(getContext());
        capsuleNotificationCardView.setVisibility(8);
        CapsuleNotificationDataController capsuleNotificationDataController = this.dataController;
        if (capsuleNotificationDataController != null) {
            capsuleNotificationCardView.bindDataController(capsuleNotificationDataController);
        }
        return capsuleNotificationCardView;
    }

    public final CapsuleNotificationCardView getCurrentView() {
        return this.currentView;
    }

    public final boolean getHasNewNotificationForCurrentApp() {
        return this.hasNewNotificationForCurrentApp;
    }

    public final void handleGroupBadge(CapsuleNotificationCardView capsuleNotificationCardView, CapsuleNotificationCardView capsuleNotificationCardView2, CapsuleInternalAnimHelper.CapsuleAnimScene capsuleAnimScene) {
        if (capsuleAnimScene == CapsuleInternalAnimHelper.CapsuleAnimScene.GROUP_TO_GROUP) {
            TextView numView = capsuleNotificationCardView.getNumView();
            if (numView != null) {
                numView.setVisibility(4);
            }
            TextView numView2 = capsuleNotificationCardView2.getNumView();
            if (numView2 != null) {
                numView2.setVisibility(0);
                return;
            }
            return;
        }
        FrameLayout numViewContainer = capsuleNotificationCardView.getNumViewContainer();
        if (numViewContainer != null) {
            CapsuleInternalAnimHelper.AnimationAction animationAction = CapsuleInternalAnimHelper.AnimationAction.OLD_CONTENT;
            registerTransformedViews$default(this, capsuleAnimScene, numViewContainer, null, null, 1005, 24);
        }
        FrameLayout numViewContainer2 = capsuleNotificationCardView2.getNumViewContainer();
        if (numViewContainer2 != null) {
            registerTransformedViews$default(this, capsuleAnimScene, null, numViewContainer2, CapsuleInternalAnimHelper.AnimationAction.TOP_RIGHT_BADGE, 1005, 6);
        }
    }

    public final void handlePendingTaskIfNeed() {
        Function0 function0 = this.pendingShowTask;
        if (function0 == null) {
            return;
        }
        this.pendingShowTask = null;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "CapsuleNotificationContainerView-->handle pending show task");
        }
        function0.invoke();
    }

    public final void handleText(CapsuleNotificationCardView capsuleNotificationCardView, CapsuleNotificationCardView capsuleNotificationCardView2, CapsuleInternalAnimHelper.CapsuleAnimScene capsuleAnimScene) {
        registerTransformedViews(capsuleAnimScene, capsuleNotificationCardView.getTitleView(), CapsuleInternalAnimHelper.AnimationAction.OLD_TITLE, capsuleNotificationCardView2.getTitleView(), CapsuleInternalAnimHelper.AnimationAction.NEW_TITLE, 1);
        registerTransformedViews(capsuleAnimScene, capsuleNotificationCardView.getTextView(), CapsuleInternalAnimHelper.AnimationAction.OLD_TEXT, capsuleNotificationCardView2.getTextView(), CapsuleInternalAnimHelper.AnimationAction.NEW_TEXT, 2);
    }

    public final void onConfigChanged() {
        CapsuleNotificationCardView capsuleNotificationCardView = this.currentView;
        if (capsuleNotificationCardView != null) {
            capsuleNotificationCardView.reInflateViews();
        }
    }

    public final void registerTransformedViews(CapsuleInternalAnimHelper.CapsuleAnimScene capsuleAnimScene, View view, CapsuleInternalAnimHelper.AnimationAction animationAction, View view2, CapsuleInternalAnimHelper.AnimationAction animationAction2, int i) {
        BaseCustomTransformation baseCustomTransformationCreate;
        BaseCustomTransformation baseCustomTransformationCreate2;
        if (view != null) {
            ViewTransformationHelper viewTransformationHelper = this.oldHelper;
            if (viewTransformationHelper == null) {
                viewTransformationHelper = null;
            }
            viewTransformationHelper.addTransformedView(i, view);
            if (animationAction != null && (baseCustomTransformationCreate2 = CapsuleInternalAnimHelper.INSTANCE.create(capsuleAnimScene, animationAction, i)) != null) {
                ViewTransformationHelper viewTransformationHelper2 = this.oldHelper;
                if (viewTransformationHelper2 == null) {
                    viewTransformationHelper2 = null;
                }
                viewTransformationHelper2.setCustomTransformation(baseCustomTransformationCreate2, i);
            }
        }
        if (view2 != null) {
            ViewTransformationHelper viewTransformationHelper3 = this.newHelper;
            if (viewTransformationHelper3 == null) {
                viewTransformationHelper3 = null;
            }
            viewTransformationHelper3.addTransformedView(i, view2);
            if (animationAction2 == null || (baseCustomTransformationCreate = CapsuleInternalAnimHelper.INSTANCE.create(capsuleAnimScene, animationAction2, i)) == null) {
                return;
            }
            ViewTransformationHelper viewTransformationHelper4 = this.newHelper;
            (viewTransformationHelper4 != null ? viewTransformationHelper4 : null).setCustomTransformation(baseCustomTransformationCreate, i);
        }
    }

    public final void setHasNewNotificationForCurrentApp(boolean z) {
        this.hasNewNotificationForCurrentApp = z;
    }

    public final void showAggregate(CapsuleNotificationDataController.CapsuleNotificationInnerData capsuleNotificationInnerData, boolean z) {
        showCapsule(capsuleNotificationInnerData, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x021f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showCapsule(com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController.CapsuleNotificationInnerData r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 717
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationContainerView.showCapsule(com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationDataController$CapsuleNotificationInnerData, boolean):void");
    }

    public final void showSingle(CapsuleNotificationDataController.CapsuleNotificationInnerData capsuleNotificationInnerData, boolean z) {
        showCapsule(capsuleNotificationInnerData, z);
    }

    public CapsuleNotificationContainerView(Context context) {
        this(context, null);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ScaleAndFadeTransformation extends BaseCustomTransformation {
        private final Interpolator blurInterpolator;
        public final float endScale;
        public final float maxBlur;
        private final Float startScale;

        public /* synthetic */ ScaleAndFadeTransformation(COUISpringInterpolator cOUISpringInterpolator, COUISpringInterpolator cOUISpringInterpolator2, int i, COUISpringInterpolator cOUISpringInterpolator3, Float f, float f2, float f3, int i2) {
            this((i2 & 1) != 0 ? null : cOUISpringInterpolator, (i2 & 2) != 0 ? null : cOUISpringInterpolator2, i, 0L, (i2 & 16) != 0 ? null : cOUISpringInterpolator3, (i2 & 32) != 0 ? null : f, (i2 & 64) != 0 ? 1.0f : f2, (i2 & 128) != 0 ? 40.0f : f3);
        }

        public final void applyBlur(View view, float f) {
            float f2 = f * this.maxBlur;
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if (f2 <= 0.0f) {
                view.setRenderEffect(null);
            } else {
                view.setRenderEffect(RenderEffect.createBlurEffect(f2, f2, Shader.TileMode.CLAMP));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x006a A[PHI: r1
  0x006a: PHI (r1v12 java.lang.Float) = (r1v1 java.lang.Float), (r1v6 java.lang.Float) binds: [B:20:0x0068, B:26:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
        @Override // com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationContainerView.BaseCustomTransformation, com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean transformFrom(com.android.systemui.statusbar.notification.TransformState r6, com.android.systemui.statusbar.TransformableView r7, float r8) {
            /*
                r5 = this;
                android.view.View r7 = r6.getTransformedView()
                android.view.animation.Interpolator r0 = r5.getAlphaInterpolator()
                if (r0 == 0) goto L2b
                android.view.animation.Interpolator r6 = r5.getAlphaInterpolator()
                android.view.ViewPropertyAnimator r0 = r7.animate()
                r0.cancel()
                int r0 = r7.getVisibility()
                r1 = 4
                if (r0 != r1) goto L20
                r0 = 0
                r7.setVisibility(r0)
            L20:
                float r6 = r6.getInterpolation(r8)
                r7.setAlpha(r6)
                com.android.systemui.statusbar.CrossFadeHelper.updateLayerType(r6, r7)
                goto L2e
            L2b:
                r6.ensureVisible()
            L2e:
                android.view.animation.Interpolator r6 = r5.getScaleInterpolator()
                r0 = 1065353216(0x3f800000, float:1.0)
                if (r6 == 0) goto Lb4
                int r1 = r7.getWidth()
                if (r1 <= 0) goto L61
                int r1 = r7.getWidth()
                float r1 = (float) r1
                r2 = 1073741824(0x40000000, float:2.0)
                float r1 = r1 / r2
                int r3 = r7.getHeight()
                float r3 = (float) r3
                float r3 = r3 / r2
                float r2 = r7.getPivotX()
                int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
                if (r2 != 0) goto L5b
                float r2 = r7.getPivotY()
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 != 0) goto L5b
                goto L61
            L5b:
                r7.setPivotX(r1)
                r7.setPivotY(r3)
            L61:
                float r6 = r6.getInterpolation(r8)
                java.lang.Float r1 = r5.startScale
                r2 = 0
                if (r1 == 0) goto L6f
            L6a:
                float r1 = r1.floatValue()
                goto L84
            L6f:
                android.util.Pools$SimplePool r1 = com.android.systemui.statusbar.notification.TransformState.sInstancePool
                r1 = 2131365767(0x7f0a0f87, float:1.8351409E38)
                java.lang.Object r1 = r7.getTag(r1)
                boolean r3 = r1 instanceof java.lang.Float
                if (r3 == 0) goto L7f
                java.lang.Float r1 = (java.lang.Float) r1
                goto L80
            L7f:
                r1 = r2
            L80:
                if (r1 == 0) goto L83
                goto L6a
            L83:
                r1 = r0
            L84:
                java.lang.Float r3 = r5.startScale
                if (r3 == 0) goto L8d
                float r2 = r3.floatValue()
                goto La5
            L8d:
                android.util.Pools$SimplePool r3 = com.android.systemui.statusbar.notification.TransformState.sInstancePool
                r3 = 2131365768(0x7f0a0f88, float:1.835141E38)
                java.lang.Object r3 = r7.getTag(r3)
                boolean r4 = r3 instanceof java.lang.Float
                if (r4 == 0) goto L9d
                r2 = r3
                java.lang.Float r2 = (java.lang.Float) r2
            L9d:
                if (r2 == 0) goto La4
                float r2 = r2.floatValue()
                goto La5
            La4:
                r2 = r0
            La5:
                float r3 = r0 - r6
                float r1 = r1 * r3
                float r4 = r5.endScale
                float r4 = r4 * r6
                float r1 = r1 + r4
                r7.setScaleX(r1)
                float r3 = r3 * r2
                float r3 = r3 + r4
                r7.setScaleY(r3)
            Lb4:
                android.view.animation.Interpolator r6 = r5.blurInterpolator
                if (r6 == 0) goto Lc3
                float r6 = r6.getInterpolation(r8)
                r7.getClass()
                float r0 = r0 - r6
                r5.applyBlur(r7, r0)
            Lc3:
                r5 = 1
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationContainerView.ScaleAndFadeTransformation.transformFrom(com.android.systemui.statusbar.notification.TransformState, com.android.systemui.statusbar.TransformableView, float):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x005b A[PHI: r7
  0x005b: PHI (r7v12 java.lang.Float) = (r7v1 java.lang.Float), (r7v6 java.lang.Float) binds: [B:19:0x0059, B:25:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationContainerView.BaseCustomTransformation, com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean transformTo(com.android.systemui.statusbar.notification.TransformState r5, com.android.systemui.statusbar.TransformableView r6, float r7) {
            /*
                r4 = this;
                android.view.View r5 = r5.getTransformedView()
                android.view.animation.Interpolator r6 = r4.getAlphaInterpolator()
                if (r6 == 0) goto L11
                android.view.animation.Interpolator r6 = r4.getAlphaInterpolator()
                com.android.systemui.statusbar.CrossFadeHelper.fadeOutWithInterpolator(r5, r7, r6)
            L11:
                android.view.animation.Interpolator r6 = r4.blurInterpolator
                if (r6 == 0) goto L1f
                float r6 = r6.getInterpolation(r7)
                r5.getClass()
                r4.applyBlur(r5, r6)
            L1f:
                android.view.animation.Interpolator r6 = r4.getScaleInterpolator()
                if (r6 == 0) goto La4
                int r0 = r5.getWidth()
                if (r0 <= 0) goto L50
                int r0 = r5.getWidth()
                float r0 = (float) r0
                r1 = 1073741824(0x40000000, float:2.0)
                float r0 = r0 / r1
                int r2 = r5.getHeight()
                float r2 = (float) r2
                float r2 = r2 / r1
                float r1 = r5.getPivotX()
                int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r1 != 0) goto L4a
                float r1 = r5.getPivotY()
                int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                if (r1 != 0) goto L4a
                goto L50
            L4a:
                r5.setPivotX(r0)
                r5.setPivotY(r2)
            L50:
                float r6 = r6.getInterpolation(r7)
                java.lang.Float r7 = r4.startScale
                r0 = 1065353216(0x3f800000, float:1.0)
                r1 = 0
                if (r7 == 0) goto L60
            L5b:
                float r7 = r7.floatValue()
                goto L75
            L60:
                android.util.Pools$SimplePool r7 = com.android.systemui.statusbar.notification.TransformState.sInstancePool
                r7 = 2131365767(0x7f0a0f87, float:1.8351409E38)
                java.lang.Object r7 = r5.getTag(r7)
                boolean r2 = r7 instanceof java.lang.Float
                if (r2 == 0) goto L70
                java.lang.Float r7 = (java.lang.Float) r7
                goto L71
            L70:
                r7 = r1
            L71:
                if (r7 == 0) goto L74
                goto L5b
            L74:
                r7 = r0
            L75:
                java.lang.Float r2 = r4.startScale
                if (r2 == 0) goto L7e
                float r1 = r2.floatValue()
                goto L96
            L7e:
                android.util.Pools$SimplePool r2 = com.android.systemui.statusbar.notification.TransformState.sInstancePool
                r2 = 2131365768(0x7f0a0f88, float:1.835141E38)
                java.lang.Object r2 = r5.getTag(r2)
                boolean r3 = r2 instanceof java.lang.Float
                if (r3 == 0) goto L8e
                r1 = r2
                java.lang.Float r1 = (java.lang.Float) r1
            L8e:
                if (r1 == 0) goto L95
                float r1 = r1.floatValue()
                goto L96
            L95:
                r1 = r0
            L96:
                float r0 = r0 - r6
                float r7 = r7 * r0
                float r4 = r4.endScale
                float r4 = r4 * r6
                float r7 = r7 + r4
                r5.setScaleX(r7)
                float r0 = r0 * r1
                float r0 = r0 + r4
                r5.setScaleY(r0)
            La4:
                r4 = 1
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.notification.CapsuleNotificationContainerView.ScaleAndFadeTransformation.transformTo(com.android.systemui.statusbar.notification.TransformState, com.android.systemui.statusbar.TransformableView, float):boolean");
        }

        public ScaleAndFadeTransformation(Interpolator interpolator, Interpolator interpolator2, int i, long j, Interpolator interpolator3, Float f, float f2, float f3) {
            super(interpolator, interpolator2, null, i, j);
            this.blurInterpolator = interpolator3;
            this.startScale = f;
            this.endScale = f2;
            this.maxBlur = f3;
        }
    }
}
