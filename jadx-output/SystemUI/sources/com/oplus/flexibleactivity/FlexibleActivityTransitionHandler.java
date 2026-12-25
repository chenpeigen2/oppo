package com.oplus.flexibleactivity;

import android.annotation.NonNull;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemProperties;
import android.util.ArraySet;
import android.util.Log;
import android.util.Slog;
import android.view.SurfaceControl;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ClipRectAnimation;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.flexiblewindow.FlexibleWindowTransitionHandler$$ExternalSyntheticLambda3;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.DefaultSurfaceAnimator;
import com.android.wm.shell.transition.DefaultTransitionHandler$$ExternalSyntheticLambda2;
import com.android.wm.shell.transition.TransitionAnimationUtil;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.transition.WindowAnimation;
import com.oplus.foldswitch.OplusFoldSwitchStateObserver;
import com.oplus.foldswitch.ReflectionHelper;
import com.oplus.transition.FlexibleSubDisplayTransition;
import com.oplus.wrapper.view.SurfaceControl;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FlexibleActivityTransitionHandler implements Transitions.TransitionHandler {
    public static final String ACTIVITY_VISIBLE = "isVisible";
    private static final int ANIM_BACK_ENTER_DURATION = 400;
    private static final float ANIM_BACK_ENTER_FROM_XDELTA = -0.3f;
    private static final float ANIM_BACK_ENTER_TO_XDELTA = 0.0f;
    private static final int ANIM_BACK_EXIT_DURATION = 400;
    private static final int ANIM_BACK_EXIT_END_RECT_RIGHT = 1;
    private static final float ANIM_BACK_EXIT_FROM_XDELTA = 0.0f;
    private static final float ANIM_BACK_EXIT_TO_XDELTA = 1.0f;
    private static final int ANIM_BACK_NORMAL_ENTER_DURATION = 317;
    private static final float ANIM_BACK_NORMAL_FROM_SCALE = 0.7f;
    private static final float ANIM_BACK_NORMAL_TO_SCALE = 1.0f;
    private static final int ANIM_ENTER_DURATION = 250;
    private static final int ANIM_EXIT_DURATION = 150;
    private static final float ANIM_FROM_ALPHA = 0.0f;
    private static final float ANIM_FROM_SCALE = 0.8f;
    private static final float ANIM_FROM_YDELTA = 0.0f;
    private static final int ANIM_START_NORMAL_ENTER_ALPHA_DURATION = 133;
    private static final float ANIM_START_NORMAL_ENTER_FROM_ALPHA = 0.0f;
    private static final float ANIM_START_NORMAL_ENTER_FROM_SCALE = 0.7f;
    private static final int ANIM_START_NORMAL_ENTER_SCALE_DURATION = 275;
    private static final float ANIM_START_NORMAL_ENTER_TO_ALPHA = 1.0f;
    private static final float ANIM_START_NORMAL_ENTER_TO_SCALE = 1.0f;
    private static final int ANIM_START_NORMAL_EXIT_DURATION = 167;
    private static final int ANIM_START_NORMAL_EXIT_STARTOFFSET = 167;
    private static final int ANIM_SWITCH_ENTER_DURATION = 400;
    private static final float ANIM_SWITCH_ENTER_FROM_XDELTA = 1.0f;
    private static final float ANIM_SWITCH_ENTER_TO_XDELTA = 0.0f;
    private static final int ANIM_SWITCH_EXIT_DURATION = 400;
    private static final float ANIM_SWITCH_EXIT_FROM_XDELTA = 0.0f;
    private static final float ANIM_SWITCH_EXIT_TO_XDELTA = -0.3f;
    private static final float ANIM_TO_ALPHA = 1.0f;
    private static final float ANIM_TO_SCALE = 1.0f;
    private static final float ANIM_TO_YDELTA = 0.0f;
    private static final int DP_CORNER_RADIUS = 20;
    private static final int DP_SHADOW_RADIUS = 10;
    private static final int DP_WIDTH = 360;
    private static final float FLEXIBLEACTIVITY_SHADOW_DEFAULT = 0.0f;
    public static final String FRONT_IS_FLEXIBLE = "frontIsFlexibleActivity";
    public static final String IS_FLEXIBLE = "isFlexibleActivity";
    private static final int METADATA_FLEXIBLE_ACTIVITY = 200;
    public static final String TAG = "FlexibleActivityTransitionHandler";
    public static final String TOP_IS_FLEXIBLE = "topIsFlexibleActivity";
    private static final int TRANSIT_CLOSE_IN_FLEXIBLE = 1101;
    private static final int TRANSIT_OPEN_IN_FLEXIBLE = 1100;
    private static final int ZERO = 0;
    private final ShellExecutor mAnimExecutor;
    private final ArrayList<ArrayList<WindowAnimation>> mAnimations = new ArrayList<>();
    private final Context mContext;
    private final ShellExecutor mMainExecutor;
    private final TransactionPool mTransactionPool;
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final float FLEXIBLEACTIVITY_SHADOW_OFFSET_X = SystemProperties.getInt("persist.flexibleactivity.shadows.offsetX", 0);
    private static final float FLEXIBLEACTIVITY_SHADOW_OFFSET_Y = SystemProperties.getInt("persist.flexibleactivity.shadows.offsetY", 80);
    private static final float FLEXIBLEACTIVITY_SHADOW_SPOT_ALPHA = SystemProperties.getInt("persist.flexibleactivity.shadows.spotAlpha", 22) / 100.0f;
    private static final float FLEXIBLEACTIVITY_SHADOW_RADIUS = SystemProperties.getInt("persist.flexibleactivity.shadows.radius", 200);

    public FlexibleActivityTransitionHandler(ShellExecutor shellExecutor, ShellExecutor shellExecutor2, TransactionPool transactionPool, @NonNull DisplayController displayController, Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.mMainExecutor = shellExecutor;
        this.mAnimExecutor = shellExecutor2;
        this.mTransactionPool = transactionPool;
        this.mContext = context;
        ReflectionHelper.registerOplusFoldSwitchStateObserver(new FlexibleFoldSwitchStateObserver(this, 0));
    }

    private Animation createBackEnterAnimation(Rect rect) {
        Slog.d(TAG, "**createBackEnterAnimation");
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setInterpolator(new PathInterpolator(0.3f, 0.26f, 0.4f, 1.0f));
        ClipRectAnimation clipRectAnimation = new ClipRectAnimation(new Rect((int) (1.0f - (rect.width() * (-0.3f))), 0, rect.width(), rect.height()), new Rect(0, 0, rect.width(), rect.height()));
        clipRectAnimation.setDuration(400L);
        animationSet.addAnimation(clipRectAnimation);
        TranslateAnimation translateAnimation = new TranslateAnimation(1, -0.3f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(400L);
        animationSet.addAnimation(translateAnimation);
        animationSet.setHasRoundedCorners(true);
        return animationSet;
    }

    private Animation createBackExitAnimation(Rect rect) {
        Slog.d(TAG, "**createBackExitAnimation");
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.3f, 1.0f));
        ClipRectAnimation clipRectAnimation = new ClipRectAnimation(new Rect(0, 0, rect.width(), rect.height()), new Rect(0, 0, 1, rect.height()));
        clipRectAnimation.setDuration(400L);
        animationSet.addAnimation(clipRectAnimation);
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(400L);
        animationSet.addAnimation(translateAnimation);
        animationSet.setHasRoundedCorners(true);
        return animationSet;
    }

    private Animation createBackNormalEnterAnimation(Rect rect) {
        Slog.d(TAG, "**createBackNormalEnterAnimation");
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.1f, 1.0f));
        ClipRectAnimation clipRectAnimation = new ClipRectAnimation(new Rect(0, 0, rect.width(), rect.height()), new Rect(0, 0, rect.width(), rect.height()));
        clipRectAnimation.setDuration(317L);
        animationSet.addAnimation(clipRectAnimation);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.7f, 1.0f, 0.7f, 1.0f, rect.width() / 2.0f, rect.height() / 2.0f);
        scaleAnimation.setStartOffset(167L);
        scaleAnimation.setDuration(317L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setStartOffset(167L);
        alphaAnimation.setDuration(317L);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setHasRoundedCorners(true);
        return animationSet;
    }

    private Animation createBackNormalExitAnimation() {
        Slog.d(TAG, "**createBackNormalExitAnimation");
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(167L);
        alphaAnimation.setInterpolator(new PathInterpolator(0.3f, 0.0f, 1.0f, 1.0f));
        alphaAnimation.setHasRoundedCorners(true);
        return alphaAnimation;
    }

    private Animation createEnterAnimation(Rect rect) {
        Slog.d(TAG, "**createEnterAnimation");
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setInterpolator(new PathInterpolator(0.1f, 0.0f, 0.1f, 1.0f));
        ClipRectAnimation clipRectAnimation = new ClipRectAnimation(new Rect(0, 0, rect.width(), rect.height()), new Rect(0, 0, rect.width(), rect.height()));
        clipRectAnimation.setDuration(250L);
        animationSet.addAnimation(clipRectAnimation);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, rect.width() / 2.0f, rect.height() / 2.0f);
        scaleAnimation.setDuration(250L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(250L);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setHasRoundedCorners(true);
        return animationSet;
    }

    private Animation createExitAnimation(SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, TransitionInfo.Change change) {
        Slog.d(TAG, "**createExitAnimation");
        SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction(transaction);
        SurfaceControl.Transaction transaction4 = new SurfaceControl.Transaction(transaction2);
        transaction3.setShadowParams(change.getLeash(), 0.0f, 0.0f, 0.0f, 0.0f);
        transaction4.setShadowParams(change.getLeash(), 0.0f, 0.0f, 0.0f, 0.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(150L);
        alphaAnimation.setHasRoundedCorners(true);
        return alphaAnimation;
    }

    private Animation createNoAnimation() {
        Slog.d(TAG, "createNoAnimation ");
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
        alphaAnimation.setDuration(133L);
        return alphaAnimation;
    }

    private Animation createStartNormalEnterAnimation(Rect rect, SurfaceControl.Transaction transaction, TransitionInfo.Change change) {
        Slog.d(TAG, "**createStartNormalEnterAnimation");
        if (TransitionUtil.isOpeningType(change.getMode())) {
            transaction.setAlpha(change.getLeash(), 0.0f);
        }
        AnimationSet animationSet = new AnimationSet(false);
        float fWidth = rect.width() / 2.0f;
        float fHeight = rect.height() / 2.0f;
        PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.7f, 1.0f, 0.7f, 1.0f, fWidth, fHeight);
        scaleAnimation.setInterpolator(pathInterpolator);
        scaleAnimation.setDuration(275L);
        scaleAnimation.setStartOffset(167L);
        animationSet.addAnimation(scaleAnimation);
        PathInterpolator pathInterpolator2 = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setInterpolator(pathInterpolator2);
        alphaAnimation.setDuration(133L);
        alphaAnimation.setStartOffset(167L);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setHasRoundedCorners(true);
        return animationSet;
    }

    private Animation createStartNormalExitAnimation() {
        Slog.d(TAG, "**createStartNormalExitAnimation");
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(167L);
        alphaAnimation.setInterpolator(new PathInterpolator(0.3f, 0.0f, 1.0f, 1.0f));
        alphaAnimation.setHasRoundedCorners(true);
        return alphaAnimation;
    }

    private Animation createSwitchEnterAnimation(Rect rect) {
        Slog.d(TAG, "**createSwitchEnterAnimation");
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setInterpolator(new PathInterpolator(0.3f, 0.1f, 0.3f, 1.0f));
        ClipRectAnimation clipRectAnimation = new ClipRectAnimation(new Rect(0, 0, 1, rect.height()), new Rect(0, 0, rect.width(), rect.height()));
        clipRectAnimation.setDuration(400L);
        animationSet.addAnimation(clipRectAnimation);
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(400L);
        animationSet.addAnimation(translateAnimation);
        animationSet.setHasRoundedCorners(true);
        return animationSet;
    }

    private Animation createSwitchExitAnimation(Rect rect) {
        Slog.d(TAG, "**createSwitchExitAnimation");
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setInterpolator(new PathInterpolator(0.3f, 0.15f, 0.3f, 1.0f));
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, -0.3f, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(400L);
        animationSet.addAnimation(translateAnimation);
        ClipRectAnimation clipRectAnimation = new ClipRectAnimation(new Rect(0, 0, rect.width(), rect.height()), new Rect((int) (rect.width() * 0.3f), 0, rect.width(), rect.height()));
        clipRectAnimation.setDuration(400L);
        animationSet.addAnimation(clipRectAnimation);
        animationSet.setHasRoundedCorners(true);
        return animationSet;
    }

    private boolean isTranslucent(TransitionInfo.Change change) {
        return (change.getFlags() & 4) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAnimation$0(ArrayList arrayList, Transitions.TransitionFinishCallback transitionFinishCallback, WindowAnimation windowAnimation) {
        arrayList.remove(windowAnimation);
        if (arrayList.isEmpty()) {
            transitionFinishCallback.onTransitionFinished(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAnimation$1(ArrayList arrayList) {
        arrayList.forEach(new FlexibleWindowTransitionHandler$$ExternalSyntheticLambda3());
    }

    private Animation loadActivityClose(boolean z, boolean z2, boolean z3, boolean z4, Rect rect, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, TransitionInfo.Change change) {
        new AlphaAnimation(1.0f, 1.0f);
        return z ? z2 ? !z3 ? createBackNormalEnterAnimation(rect) : createBackEnterAnimation(rect) : createNoAnimation() : z2 ? z4 ? createBackExitAnimation(rect) : createExitAnimation(transaction, transaction2, change) : createBackNormalExitAnimation();
    }

    private Animation loadActivityOpen(boolean z, boolean z2, boolean z3, Rect rect, Rect rect2, SurfaceControl.Transaction transaction, TransitionInfo.Change change) {
        new AlphaAnimation(1.0f, 1.0f);
        return z ? z2 ? createSwitchEnterAnimation(rect) : createStartNormalEnterAnimation(rect2, transaction, change) : z2 ? z3 ? createSwitchExitAnimation(rect) : createStartNormalExitAnimation() : createNoAnimation();
    }

    private Animation loadAnimation(TransitionInfo transitionInfo, TransitionInfo.Change change, ArraySet<TransitionInfo.Change> arraySet, ArraySet<TransitionInfo.Change> arraySet2, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) throws NoSuchFieldException {
        boolean z;
        int type = transitionInfo.getType();
        boolean zIsOpeningType = TransitionUtil.isOpeningType(change.getMode());
        Bundle subScenarioBundleFromChange = FlexibleSubDisplayTransition.getSubScenarioBundleFromChange(change);
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        boolean z2 = subScenarioBundleFromChange.getBoolean(IS_FLEXIBLE);
        boolean z3 = subScenarioBundleFromChange.getBoolean(FRONT_IS_FLEXIBLE);
        boolean z4 = subScenarioBundleFromChange.getBoolean(TOP_IS_FLEXIBLE);
        boolean z5 = true;
        boolean z6 = !arraySet.isEmpty();
        boolean z7 = !arraySet2.isEmpty();
        boolean z8 = subScenarioBundleFromChange.getBoolean(ACTIVITY_VISIBLE);
        Iterator<TransitionInfo.Change> it = arraySet.iterator();
        while (it.hasNext()) {
            TransitionInfo.Change next = it.next();
            if (!z8) {
                if (isTranslucent(next)) {
                    z5 = false;
                } else {
                    z6 = false;
                    z5 = false;
                }
            }
        }
        Iterator<TransitionInfo.Change> it2 = arraySet2.iterator();
        while (it2.hasNext()) {
            if (!isTranslucent(it2.next())) {
                z7 = false;
            }
        }
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m(" loadAnimation, isFlexibleActivity: ", ", frontIsFlexibleActivity: ", ", topIsFlexibleActivity: ", z2, z3);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isVisible: ", ", bounds: ", sbM, z4, z8);
        sbM.append(startAbsBounds);
        Log.d(TAG, sbM.toString());
        if (!arraySet2.isEmpty() && !arraySet.isEmpty()) {
            z = z4;
        } else {
            if (z6 && arraySet2.isEmpty()) {
                Slog.d(TAG, "loadTranslucentOpenAnimation ");
                return loadTranslucentOpenAnimation(zIsOpeningType, z2, z3, z4, startAbsBounds, endAbsBounds, transaction, change);
            }
            z = z4;
            if (z7 && z5) {
                Slog.d(TAG, "loadTranslucentCloseAnimation ");
                return loadTranslucentCloseAnimation(zIsOpeningType, z2, z3, startAbsBounds, transaction, transaction2, change);
            }
        }
        if (type == 1100) {
            Slog.d(TAG, "loadActivityOpen ");
            return loadActivityOpen(zIsOpeningType, z2, z, startAbsBounds, endAbsBounds, transaction, change);
        }
        if (type != 1101) {
            return createNoAnimation();
        }
        Slog.d(TAG, "loadActivityClose ");
        return loadActivityClose(zIsOpeningType, z2, z, z3, startAbsBounds, transaction, transaction2, change);
    }

    private Animation loadTranslucentCloseAnimation(boolean z, boolean z2, boolean z3, Rect rect, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, TransitionInfo.Change change) {
        return z ? z3 ? z2 ? createBackEnterAnimation(rect) : createBackNormalEnterAnimation(rect) : new AlphaAnimation(1.0f, 1.0f) : z2 ? z3 ? createBackExitAnimation(rect) : createExitAnimation(transaction, transaction2, change) : createBackNormalExitAnimation();
    }

    private Animation loadTranslucentOpenAnimation(boolean z, boolean z2, boolean z3, boolean z4, Rect rect, Rect rect2, SurfaceControl.Transaction transaction, TransitionInfo.Change change) {
        return z ? z2 ? z3 ? createSwitchEnterAnimation(rect) : createEnterAnimation(rect) : createStartNormalEnterAnimation(rect2, transaction, change) : z2 ? !z4 ? createStartNormalExitAnimation() : createSwitchExitAnimation(rect) : new AlphaAnimation(1.0f, 1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setupAnimHierarchy(android.window.TransitionInfo r6, android.view.SurfaceControl.Transaction r7) {
        /*
            r5 = this;
            java.util.List r5 = r6.getChanges()
            int r5 = r5.size()
            int r0 = r5 + 1
            int r1 = r5 + (-1)
        Lc:
            if (r1 < 0) goto L4e
            java.util.List r2 = r6.getChanges()
            java.lang.Object r2 = r2.get(r1)
            android.window.TransitionInfo$Change r2 = (android.window.TransitionInfo.Change) r2
            android.view.SurfaceControl r3 = r2.getLeash()
            int r2 = r2.getMode()
            r4 = 1
            if (r2 == r4) goto L3f
            r4 = 3
            if (r2 != r4) goto L27
            goto L3f
        L27:
            r4 = 2
            if (r2 == r4) goto L30
            r4 = 4
            if (r2 != r4) goto L2e
            goto L30
        L2e:
            r2 = 0
            goto L48
        L30:
            int r2 = r6.getType()
            r4 = 1101(0x44d, float:1.543E-42)
            if (r2 != r4) goto L3c
        L38:
            int r2 = r0 + r5
            int r2 = r2 - r1
            goto L48
        L3c:
            int r2 = r0 - r1
            goto L48
        L3f:
            int r2 = r6.getType()
            r4 = 1100(0x44c, float:1.541E-42)
            if (r2 != r4) goto L3c
            goto L38
        L48:
            r7.setLayer(r3, r2)
            int r1 = r1 + (-1)
            goto Lc
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flexibleactivity.FlexibleActivityTransitionHandler.setupAnimHierarchy(android.window.TransitionInfo, android.view.SurfaceControl$Transaction):void");
    }

    private void setupStartState(TransitionInfo.Change change, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) throws NoSuchFieldException {
        Bundle subScenarioBundleFromChange = FlexibleSubDisplayTransition.getSubScenarioBundleFromChange(change);
        Rect startAbsBounds = change.getStartAbsBounds();
        if (subScenarioBundleFromChange.getBoolean(IS_FLEXIBLE)) {
            if (TransitionUtil.isOpeningType(change.getMode())) {
                transaction.setAlpha(change.getLeash(), 0.0f);
            }
            transaction.setMetadata(change.getLeash(), 200, 1);
            SurfaceControl.Transaction transaction3 = new SurfaceControl.Transaction(transaction);
            SurfaceControl.Transaction transaction4 = new SurfaceControl.Transaction(transaction2);
            float fWidth = startAbsBounds.width() != 0 ? FLEXIBLEACTIVITY_SHADOW_OFFSET_Y / startAbsBounds.width() : 0.0f;
            android.view.SurfaceControl leash = change.getLeash();
            float f = FLEXIBLEACTIVITY_SHADOW_RADIUS;
            float f2 = FLEXIBLEACTIVITY_SHADOW_OFFSET_X;
            float f3 = FLEXIBLEACTIVITY_SHADOW_SPOT_ALPHA;
            transaction3.setShadowParams(leash, f, f2, fWidth, f3);
            Rect rect = new Rect(startAbsBounds);
            rect.offset(-change.getEndRelOffset().x, -change.getEndRelOffset().y);
            transaction2.setCrop(change.getLeash(), rect);
            transaction4.setShadowParams(change.getLeash(), f, f2, fWidth, f3);
            transaction2.setMetadata(change.getLeash(), 200, 1);
            transaction2.setCornerRadius(change.getLeash(), (int) TransitionAnimationUtil.dip2px((startAbsBounds.width() / TransitionAnimationUtil.dip2px(360.0f, this.mContext)) * 20.0f, this.mContext));
            if (TransitionUtil.isClosingType(change.getMode()) && change.getLeash() != null && change.getLeash().isValid()) {
                transaction2.hide(change.getLeash());
            }
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) throws NoSuchFieldException {
        int i;
        String str;
        boolean z;
        TransitionInfo transitionInfo2 = transitionInfo;
        SurfaceControl.Transaction transaction3 = transaction;
        if (transitionInfo2.getType() != 1100 && transitionInfo2.getType() != 1101) {
            return false;
        }
        setupAnimHierarchy(transitionInfo2, transaction3);
        ArrayList<WindowAnimation> arrayList = new ArrayList<>();
        this.mAnimations.add(arrayList);
        FlexibleActivityTransitionHandler$$ExternalSyntheticLambda0 flexibleActivityTransitionHandler$$ExternalSyntheticLambda0 = new FlexibleActivityTransitionHandler$$ExternalSyntheticLambda0();
        flexibleActivityTransitionHandler$$ExternalSyntheticLambda0.f$0 = arrayList;
        flexibleActivityTransitionHandler$$ExternalSyntheticLambda0.f$1 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        ArraySet<TransitionInfo.Change> arraySet = new ArraySet<>();
        ArraySet<TransitionInfo.Change> arraySet2 = new ArraySet<>();
        boolean z2 = true;
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo2, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo2.getChanges().get(iM);
            if (TransitionUtil.isOpeningType(change.getMode())) {
                arraySet.add(change);
            } else if (TransitionUtil.isClosingType(change.getMode())) {
                arraySet2.add(change);
            }
        }
        String str2 = "Flexible Transition startAnimation, type: " + transitionInfo2.getType() + ", openingApps: " + arraySet + ", closingApps: " + arraySet2;
        String str3 = TAG;
        Slog.d(TAG, str2);
        int size = transitionInfo2.getChanges().size() - 1;
        while (size >= 0) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo2.getChanges().get(size);
            if (change2.getStartRotation() == change2.getEndRotation() || change2.getEndRotation() == -1 || change2.getStartRotation() == -1) {
                setupStartState(change2, transaction3, transaction2);
                Animation animationLoadAnimation = loadAnimation(transitionInfo2, change2, arraySet, arraySet2, transaction3, transaction2);
                Rect startAbsBounds = change2.getStartAbsBounds();
                Rect rect = new Rect(startAbsBounds);
                rect.offset(-change2.getEndRelOffset().x, -change2.getEndRelOffset().y);
                animationLoadAnimation.initialize(startAbsBounds.width(), startAbsBounds.height(), startAbsBounds.width(), startAbsBounds.height());
                float fWidth = startAbsBounds.width() / TransitionAnimationUtil.dip2px(360.0f, this.mContext);
                i = size;
                android.view.SurfaceControl leash = change2.getLeash();
                TransactionPool transactionPool = this.mTransactionPool;
                ShellExecutor shellExecutor = this.mMainExecutor;
                Point endRelOffset = change2.getEndRelOffset();
                float fDip2px = (int) TransitionAnimationUtil.dip2px(fWidth * 20.0f, this.mContext);
                Bundle subScenarioBundleFromChange = FlexibleSubDisplayTransition.getSubScenarioBundleFromChange(change2);
                str = str3;
                z = true;
                arrayList.add(DefaultSurfaceAnimator.buildWindowAnimation(animationLoadAnimation, change2, leash, flexibleActivityTransitionHandler$$ExternalSyntheticLambda0, transactionPool, shellExecutor, endRelOffset, fDip2px, rect, null, subScenarioBundleFromChange));
            } else {
                Slog.d(str3, "Flexible Transition startAnimation,  change mode no need handle ");
                z = z2;
                str = str3;
                i = size;
            }
            size = i - 1;
            transaction3 = transaction;
            str3 = str;
            z2 = z;
            transitionInfo2 = transitionInfo;
        }
        boolean z3 = z2;
        transaction.apply();
        boolean zIsEmpty = arrayList.isEmpty();
        if (!zIsEmpty) {
            ShellExecutor shellExecutor2 = this.mAnimExecutor;
            FlexibleActivityTransitionHandler$$ExternalSyntheticLambda1 flexibleActivityTransitionHandler$$ExternalSyntheticLambda1 = new FlexibleActivityTransitionHandler$$ExternalSyntheticLambda1();
            flexibleActivityTransitionHandler$$ExternalSyntheticLambda1.f$0 = arrayList;
            VarHandle.storeStoreFence();
            shellExecutor2.execute(flexibleActivityTransitionHandler$$ExternalSyntheticLambda1);
        }
        if (zIsEmpty) {
            transitionFinishCallback.onTransitionFinished(null);
        }
        return z3;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class FlexibleFoldSwitchStateObserver extends OplusFoldSwitchStateObserver {
        private FlexibleFoldSwitchStateObserver() {
        }

        public void onFoldingSwitchStateChanged(Bundle bundle) {
            ArrayList arrayList = FlexibleActivityTransitionHandler.this.mAnimations;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    WindowAnimation windowAnimation = (WindowAnimation) obj2;
                    Log.d(FlexibleActivityTransitionHandler.TAG, "onFoldingSwitchStateChanged end animations");
                    ShellExecutor shellExecutor = FlexibleActivityTransitionHandler.this.mAnimExecutor;
                    Objects.requireNonNull(windowAnimation);
                    DefaultTransitionHandler$$ExternalSyntheticLambda2 defaultTransitionHandler$$ExternalSyntheticLambda2 = new DefaultTransitionHandler$$ExternalSyntheticLambda2(1);
                    defaultTransitionHandler$$ExternalSyntheticLambda2.f$0 = windowAnimation;
                    VarHandle.storeStoreFence();
                    shellExecutor.execute(defaultTransitionHandler$$ExternalSyntheticLambda2);
                }
            }
        }

        public /* synthetic */ FlexibleFoldSwitchStateObserver(FlexibleActivityTransitionHandler flexibleActivityTransitionHandler, int i) {
            this();
        }
    }
}
