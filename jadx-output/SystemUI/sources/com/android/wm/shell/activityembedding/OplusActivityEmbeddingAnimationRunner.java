package com.android.wm.shell.activityembedding;

import android.app.WindowConfiguration;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemProperties;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateXAnimation;
import android.window.TransitionInfo;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.policy.TransitionAnimation;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.activityembedding.ActivityEmbeddingAnimationAdapter;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.DefaultTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.transition.OplusTransitionReflectionHelper;
import com.oplus.transition.ShellContinuousTransitionController;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusActivityEmbeddingAnimationRunner {
    private static final String ACTIVITY_RECORD = "ActivityRecord";
    private static final String COMPACT_MODE = "oplus-magic-window";
    private static final int DARK_MODE_COLOR = -14277082;
    private static final int DEFAULT_COLOR = -2302756;
    private static final String KEY_TF_HAS_FULLSCREEN_DIALOG = "tf_has_fullscreen_dialog";
    private static final String KEY_TF_IS_EMBEDDED = "tf_is_embedded";
    private static final String LAUNCHER_PKG_STRING = "com.android.launcher";
    private static final int OPLUS_MIRAGE_DISPLAY_ID_BASE = 10000;
    private static final String PHONE_MANAGER_PKG_STRING = "com.coloros.phonemanager";
    private static final String SETTINGS_PKG_STRING = "com.android.settings";
    private static final int SINGLE_SIZE = 1;
    private static final String TAG = "OplusActivityEmbeddingAnimationRunner";
    public static final int TASKFRAGMENT_COUNT = 3;
    private static final String TASK_FRAGMENT = "TaskFragment";
    private static final String TV_DANMAKU_BILI_UNITE_BIZ_DETAILS_ACTIVITY = "tv.danmaku.bili/com.bilibili.ship.theseus.detail.UnitedBizDetailsActivity";
    private static final int WINDOWING_MODE_COMPACTWINDOW = 120;
    private static volatile OplusActivityEmbeddingAnimationRunner sInstance;
    private Context mContext;
    private static final String FUNC_ENABLE_STRING = "persist.sys.opae.func_enable";
    private static final boolean SETTINGS_CUSTON_FUNC_ENABLE = SystemProperties.getBoolean(FUNC_ENABLE_STRING, true);
    private final List<String> mActivityEmbeddingSplitsEnabledApps = Arrays.asList("com.android.settings", "com.coloros.bootreg");
    private final List<String> mActivityAdjustEnabledApps = Arrays.asList("com.android.permissioncontroller");
    private final List<String> mAdjustActivityAnima = Arrays.asList("com.sina.weibo.preview.MediaPreviewActivity");
    private final List<String> mUseAlphaAnimation = Arrays.asList("com.android.intentresolver.ChooserActivity", "com.fltrp.organ.librarymodule.ui.BoxActivity");

    public static OplusActivityEmbeddingAnimationRunner getInstance() {
        if (sInstance == null) {
            synchronized (OplusActivityEmbeddingAnimationRunner.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new OplusActivityEmbeddingAnimationRunner();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private boolean isBiliEmbeddedActivityChange(TransitionInfo.Change change) {
        ComponentName activityComponent;
        return change != null && TransitionUtil.isOpenOrCloseMode(change.getMode()) && change.hasFlags(512) && change.getTaskInfo() == null && (activityComponent = change.getActivityComponent()) != null && TV_DANMAKU_BILI_UNITE_BIZ_DETAILS_ACTIVITY.equals(activityComponent.flattenToShortString());
    }

    private boolean isEmbedded(TransitionInfo.Change change) {
        Bundle bundleTransitionInfo_Change_PriBundle;
        if (change == null || (bundleTransitionInfo_Change_PriBundle = OplusEmbedReflectionUtils.TransitionInfo_Change_PriBundle(change)) == null) {
            return false;
        }
        return bundleTransitionInfo_Change_PriBundle.getBoolean(KEY_TF_IS_EMBEDDED);
    }

    private boolean isTaskFragmentEmbedded(TransitionInfo transitionInfo) {
        if (transitionInfo == null || transitionInfo.getChanges().size() <= 0) {
            return false;
        }
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            if (isEmbedded((TransitionInfo.Change) transitionInfo.getChanges().get(iM))) {
                return true;
            }
        }
        return false;
    }

    private boolean isTfCloseWithChangeSceneNeedRejectMerge(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        if (transitionInfo.getChanges() != null && SplitToggleHelper.getInstance().mIsTabletDevice) {
            SurfaceControl leash = null;
            boolean z = false;
            boolean z2 = false;
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                if (change == null || !ActivityEmbeddingController$$ExternalSyntheticOutline0.m(change, TASK_FRAGMENT) || change.hasFlags(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) || OplusEmbedReflectionUtils.getWindowModeFromChange(change) != 120) {
                    return false;
                }
                if (TransitionUtil.isClosingMode(change.getMode())) {
                    leash = change.getLeash();
                    z = true;
                } else if (!change.getStartAbsBounds().equals(change.getEndAbsBounds())) {
                    z2 = true;
                }
            }
            if (z && z2) {
                if (leash != null && leash.isValid()) {
                    transaction.hide(leash);
                }
                return true;
            }
        }
        return false;
    }

    private boolean isTfOpenWithChangeSceneNeedRejectMerge(TransitionInfo transitionInfo) {
        boolean z = SplitToggleHelper.getInstance().mIsFoldDevice && !SplitToggleHelper.getInstance().mIsFlipDevice;
        if (transitionInfo != null && transitionInfo.getChanges() != null && (SplitToggleHelper.getInstance().mIsTabletDevice || z)) {
            boolean z2 = false;
            boolean z3 = false;
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                if (change == null || !ActivityEmbeddingController$$ExternalSyntheticOutline0.m(change, TASK_FRAGMENT) || change.hasFlags(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) || !isSettingsTaskFragment(change)) {
                    return false;
                }
                if (TransitionUtil.isOpeningType(change.getMode())) {
                    z2 = true;
                } else if (!change.getStartAbsBounds().equals(change.getEndAbsBounds())) {
                    z3 = true;
                }
            }
            if (z2 && z3) {
                return true;
            }
        }
        return false;
    }

    private boolean needAdjustAnimIfNeed(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        return (transitionInfo == null || transitionInfo.getChanges() == null || transitionInfo.getChanges().size() != 2 || change == null || !TransitionUtil.isClosingType(change.getMode()) || !isCompactWindowMode(change) || change.getActivityComponent() == null || !this.mAdjustActivityAnima.contains(change.getActivityComponent().getClassName()) || change.hasFlags(1024)) ? false : true;
    }

    private void setVisibleForApplyStartT(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        if (transitionInfo == null || transaction == null || !TransitionUtil.isOpeningType(transitionInfo.getType())) {
            return;
        }
        List changes = transitionInfo.getChanges();
        for (int size = changes.size() - 1; size >= 0; size--) {
            TransitionInfo.Change change = (TransitionInfo.Change) changes.get(size);
            SurfaceControl leash = change.getLeash();
            int mode = change.getMode();
            if ((mode == 1 || mode == 3) && (change.getFlags() & 8) == 0) {
                transaction.setAlpha(leash, 1.0f);
            }
        }
    }

    private boolean shouldUseUnionBounds(TransitionInfo.Change change, TransitionInfo.Change change2) {
        if (change != null && change2 != null) {
            boolean zM = change.getLeash() != null ? ActivityEmbeddingController$$ExternalSyntheticOutline0.m(change, ACTIVITY_RECORD) : false;
            if (isCompactWindowMode(change2) && zM && change.getMode() == 6) {
                return true;
            }
        }
        return false;
    }

    public boolean canUseCustomCloseTaskFragmentAnimation(TransitionInfo.Change change, TransitionInfo transitionInfo) {
        if (!SETTINGS_CUSTON_FUNC_ENABLE) {
            return false;
        }
        if (change != null && ("com.android.settings".equals(OplusEmbedReflectionUtils.getPkgNameFromChange(change)) || PHONE_MANAGER_PKG_STRING.equals(OplusEmbedReflectionUtils.getPkgNameFromChange(change)))) {
            return true;
        }
        List changes = transitionInfo.getChanges();
        boolean z = false;
        for (int size = changes.size() - 1; size >= 0; size--) {
            if (changes.get(size) != null && ActivityEmbeddingController$$ExternalSyntheticOutline0.m((TransitionInfo.Change) changes.get(size), ACTIVITY_RECORD)) {
                z = true;
            }
        }
        if (z || !isCompactWindowMode(transitionInfo)) {
            return false;
        }
        Log.d(TAG, "UseCustomCloseTaskFragmentAnimation changes:" + change);
        return true;
    }

    public boolean canUseCustomOpenTaskFragmentAnimation(TransitionInfo.Change change) {
        return SETTINGS_CUSTON_FUNC_ENABLE && change != null && ("com.android.settings".equals(OplusEmbedReflectionUtils.getPkgNameFromChange(change)) || PHONE_MANAGER_PKG_STRING.equals(OplusEmbedReflectionUtils.getPkgNameFromChange(change)));
    }

    public void cleanUpScreenshotLeash(List<ActivityEmbeddingAnimationAdapter> list) {
        SurfaceControl surfaceControl;
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        try {
            for (ActivityEmbeddingAnimationAdapter activityEmbeddingAnimationAdapter : list) {
                if ((activityEmbeddingAnimationAdapter instanceof ActivityEmbeddingAnimationAdapter.SnapshotAdapter) && (surfaceControl = activityEmbeddingAnimationAdapter.mLeash) != null && surfaceControl.isValid()) {
                    transaction.remove(surfaceControl);
                }
            }
            transaction.apply();
            transaction.close();
        } catch (Throwable th) {
            try {
                transaction.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public void hideTaskFragmentSurfaceOnAbortIfNeed(SurfaceControl.Transaction transaction, TransitionInfo transitionInfo) {
        if (transitionInfo.getChanges() == null || !SplitToggleHelper.getInstance().mIsTabletDevice) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change == null || !ActivityEmbeddingController$$ExternalSyntheticOutline0.m(change, TASK_FRAGMENT) || !change.hasFlags(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) || OplusEmbedReflectionUtils.getWindowModeFromChange(change) != 120) {
                return;
            }
            if (TransitionUtil.isClosingMode(change.getMode())) {
                arrayList.add(change);
                z = true;
            } else if (!change.getStartAbsBounds().equals(change.getEndAbsBounds())) {
                z2 = true;
            }
        }
        if (z && z2) {
            Log.i(TAG, "hideTaskFragmentSurfaceOnAbortIfNeed " + arrayList);
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TransitionInfo.Change change2 = (TransitionInfo.Change) obj;
                if (change2.getLeash() != null && change2.getLeash().isValid()) {
                    transaction.hide(change2.getLeash());
                }
            }
        }
    }

    public Animation hookTaskFragmentCloseAnimation(TransitionInfo.Change change, TransitionAnimation transitionAnimation, boolean z) {
        if (change == null || !("com.android.settings".equals(OplusEmbedReflectionUtils.getPkgNameFromChange(change)) || PHONE_MANAGER_PKG_STRING.equals(OplusEmbedReflectionUtils.getPkgNameFromChange(change)))) {
            return transitionAnimation.loadDefaultAnimationRes(z ? R.anim.task_fragment_close_enter : R.anim.task_fragment_close_exit);
        }
        if (change.getLeash() != null && ActivityEmbeddingController$$ExternalSyntheticOutline0.m(change, ACTIVITY_RECORD)) {
            return transitionAnimation.loadDefaultAnimationRes(z ? R.anim.task_fragment_close_enter : R.anim.oplus_close_slide_exit);
        }
        if (change.getLeash() == null || !ActivityEmbeddingController$$ExternalSyntheticOutline0.m(change, TASK_FRAGMENT) || (change.getMode() != 4 && change.getMode() != 2)) {
            return transitionAnimation.loadDefaultAnimationRes(z ? R.anim.task_fragment_close_enter : R.anim.task_fragment_close_exit);
        }
        Rect endAbsBounds = change.getEndAbsBounds();
        Rect rect = new Rect();
        WindowConfiguration winConfigFromChange = OplusEmbedReflectionUtils.getWinConfigFromChange(change);
        if (winConfigFromChange != null) {
            rect = winConfigFromChange.getBounds();
        }
        if (endAbsBounds == null || !endAbsBounds.equals(rect)) {
            return transitionAnimation.loadDefaultAnimationRes(z ? R.anim.task_fragment_close_enter : R.anim.task_fragment_close_exit);
        }
        return transitionAnimation.loadDefaultAnimationRes(z ? R.anim.task_fragment_close_enter : R.anim.oplus_close_slide_exit);
    }

    public Animation hookTaskFragmentOpenAnimation(TransitionInfo transitionInfo, float f, TransitionInfo.Change change, Rect rect, TransitionAnimation transitionAnimation) {
        Animation animationLoadDefaultAnimationRes;
        WindowConfiguration winConfigFromChange;
        if (transitionInfo != null && change != null && rect != null && transitionAnimation != null) {
            List changes = transitionInfo.getChanges();
            boolean z = true;
            boolean z2 = false;
            boolean z3 = false;
            for (int size = changes.size() - 1; size >= 0; size--) {
                TransitionInfo.Change change2 = (TransitionInfo.Change) changes.get(size);
                if (change2 != null && change2.hasFlags(1024)) {
                    z2 = true;
                }
                if (change2 == null || !ActivityEmbeddingController$$ExternalSyntheticOutline0.m(change2, ACTIVITY_RECORD)) {
                    z = false;
                } else {
                    z3 = true;
                }
            }
            boolean zIsOpeningType = TransitionUtil.isOpeningType(change.getMode());
            if (zIsOpeningType || !isCompactWindowMode(transitionInfo) || change.getActivityComponent() == null || !this.mUseAlphaAnimation.contains(change.getActivityComponent().getClassName()) || (winConfigFromChange = OplusEmbedReflectionUtils.getWinConfigFromChange(change)) == null || winConfigFromChange.getBounds().width() <= change.getStartAbsBounds().width()) {
                animationLoadDefaultAnimationRes = null;
            } else {
                Log.d(TAG, "hookTaskFragmentOpenAnimation modify ChooserActivityLauncher anim for compact");
                animationLoadDefaultAnimationRes = new AlphaAnimation(1.0f, 0.0f);
            }
            if ((z && isCompactWindowMode(transitionInfo)) || needAdjustAnimIfNeed(transitionInfo, change)) {
                Log.d(TAG, "hookTaskFragmentOpenAnimation needAdjustAnimIfNeed");
                animationLoadDefaultAnimationRes = transitionAnimation.loadDefaultAnimationRes(zIsOpeningType ? R.anim.oplus_open_slide_enter : R.anim.oplus_task_fragment_activity_open_slide_exit);
            }
            if (PHONE_MANAGER_PKG_STRING.equals(OplusEmbedReflectionUtils.getPkgNameFromChange(change)) && z2) {
                animationLoadDefaultAnimationRes = transitionAnimation.loadDefaultAnimationRes(zIsOpeningType ? R.anim.oplus_open_slide_enter : R.anim.oplus_open_slide_exit);
            } else if (!z3 && isCompactWindowMode(transitionInfo)) {
                animationLoadDefaultAnimationRes = transitionAnimation.loadDefaultAnimationRes(zIsOpeningType ? R.anim.task_fragment_open_enter : R.anim.task_fragment_open_exit);
            }
            if (animationLoadDefaultAnimationRes != null) {
                Log.d(TAG, "hookTaskFragmentOpenAnimation, change:" + change);
                animationLoadDefaultAnimationRes.initialize(rect.width(), rect.height(), rect.width(), rect.height());
                animationLoadDefaultAnimationRes.scaleCurrentDuration(f);
                return animationLoadDefaultAnimationRes;
            }
        }
        return null;
    }

    public void init(Context context) {
        this.mContext = context;
    }

    public boolean isCompactWindowMode(TransitionInfo transitionInfo) {
        if (transitionInfo == null || transitionInfo.getChanges() == null || transitionInfo.getChanges().size() <= 0) {
            return false;
        }
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            if (isCompactWindowMode((TransitionInfo.Change) transitionInfo.getChanges().get(iM))) {
                return true;
            }
        }
        return false;
    }

    public boolean isFullscreenDialogInTaskFragment(TransitionInfo.Change change) {
        Bundle bundleTransitionInfo_Change_PriBundle;
        if (change == null || (bundleTransitionInfo_Change_PriBundle = OplusEmbedReflectionUtils.TransitionInfo_Change_PriBundle(change)) == null) {
            return false;
        }
        return bundleTransitionInfo_Change_PriBundle.getBoolean(KEY_TF_HAS_FULLSCREEN_DIALOG);
    }

    public boolean isMirageCompact(TransitionInfo.Change change) {
        return change != null && change.getStartDisplayId() == change.getEndDisplayId() && change.getEndDisplayId() >= 10000 && OplusEmbedReflectionUtils.getWindowModeFromChange(change) == 120;
    }

    public boolean isPermisstionTaskFragment(TransitionInfo.Change change) {
        if (change == null || !isCompactWindowMode(change)) {
            return false;
        }
        ComponentName tfComponentNameFromChange = OplusEmbedReflectionUtils.getTfComponentNameFromChange(change);
        return this.mActivityAdjustEnabledApps.contains(tfComponentNameFromChange != null ? tfComponentNameFromChange.getPackageName() : null);
    }

    public boolean isSettingsTaskFragment(TransitionInfo transitionInfo) {
        if (SETTINGS_CUSTON_FUNC_ENABLE && transitionInfo != null && transitionInfo.getChanges() != null && transitionInfo.getChanges().size() > 0) {
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                if (isSettingsTaskFragment((TransitionInfo.Change) transitionInfo.getChanges().get(iM))) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isTfAnimationNeedMergeRemote(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction) {
        boolean z = isTfCloseWithChangeSceneNeedRejectMerge(transitionInfo, transaction) || isTfOpenWithChangeSceneNeedRejectMerge(transitionInfo);
        if (z) {
            setVisibleForApplyStartT(transitionInfo, transaction);
        }
        return z;
    }

    public Animation loadSettingsTaskFragmentOpenAnimation(TransitionInfo.Change change, Rect rect, TransitionAnimation transitionAnimation, float f) {
        Animation animationLoadDefaultAnimationRes;
        change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        Rect rect2 = new Rect();
        WindowConfiguration winConfigFromChange = OplusEmbedReflectionUtils.getWinConfigFromChange(change);
        if (winConfigFromChange != null) {
            rect2 = winConfigFromChange.getBounds();
        }
        boolean zIsOpeningType = TransitionUtil.isOpeningType(change.getMode());
        boolean zM = change.getLeash() != null ? ActivityEmbeddingController$$ExternalSyntheticOutline0.m(change, ACTIVITY_RECORD) : false;
        boolean zEquals = PHONE_MANAGER_PKG_STRING.equals(OplusEmbedReflectionUtils.getPkgNameFromChange(change));
        if (endAbsBounds != null && (zM || zEquals)) {
            if (zM) {
                animationLoadDefaultAnimationRes = transitionAnimation.loadDefaultAnimationRes(zIsOpeningType ? R.anim.oplus_open_slide_enter : R.anim.oplus_task_fragment_activity_open_slide_exit);
                animationLoadDefaultAnimationRes.initialize(endAbsBounds.width(), endAbsBounds.height(), rect.width(), rect.height());
            } else {
                animationLoadDefaultAnimationRes = transitionAnimation.loadDefaultAnimationRes(zIsOpeningType ? R.anim.task_fragment_open_enter : R.anim.task_fragment_open_exit);
                animationLoadDefaultAnimationRes.initialize(endAbsBounds.width(), endAbsBounds.height(), rect.width(), rect.height());
            }
            animationLoadDefaultAnimationRes.scaleCurrentDuration(f);
            return animationLoadDefaultAnimationRes;
        }
        if (endAbsBounds == null || !endAbsBounds.equals(rect2)) {
            TranslateXAnimation translateXAnimation = new TranslateXAnimation(0.0f, 0.0f);
            translateXAnimation.setDuration(1L);
            return translateXAnimation;
        }
        Animation animationLoadDefaultAnimationRes2 = transitionAnimation.loadDefaultAnimationRes(zIsOpeningType ? R.anim.oplus_open_slide_enter : R.anim.oplus_task_fragment_activity_open_slide_exit);
        animationLoadDefaultAnimationRes2.initialize(rect2.width(), rect2.height(), rect.width(), rect.height());
        animationLoadDefaultAnimationRes2.scaleCurrentDuration(f);
        return animationLoadDefaultAnimationRes2;
    }

    public boolean needAnimCustomPageWhenCompactModeIfNeed(TransitionInfo transitionInfo, Animation animation) {
        if ((animation instanceof AlphaAnimation) && transitionInfo != null && transitionInfo.getChanges() != null && transitionInfo.getChanges().size() == 2 && transitionInfo.getType() == 1) {
            boolean z = true;
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                if (change != null && change.getLeash() != null) {
                    boolean zM = ActivityEmbeddingController$$ExternalSyntheticOutline0.m(change, ACTIVITY_RECORD);
                    if (!isCompactWindowMode(change) || !zM) {
                        z = false;
                    }
                }
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public boolean needCustomAnimWhenCompactModeIfNeed(TransitionInfo.Change change, Animation animation) {
        if (!isCompactWindowMode(change)) {
            return true;
        }
        boolean z = animation instanceof AlphaAnimation;
        if (z) {
            Log.d(TAG, "Did not load custom animation, isAlphaAnimation, change=" + change);
        }
        return !z;
    }

    public boolean needUserActivityEmbeddingScene(TransitionInfo transitionInfo) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.getAnimationOptions() != null && DefaultTransitionHandler.isSupportedOverrideAnimation(change.getAnimationOptions()) && (getInstance().isCompactWindowMode(transitionInfo) || getInstance().isSettingsTaskFragment(transitionInfo))) {
                return true;
            }
        }
        return false;
    }

    public void setBackdropColor(TransitionInfo.Change change, Animation animation) {
        if (animation == null || !isCompactWindowMode(change)) {
            return;
        }
        if ((this.mContext.getResources().getConfiguration().uiMode & 32) != 0) {
            animation.setBackdropColor(DARK_MODE_COLOR);
        } else {
            animation.setBackdropColor(DEFAULT_COLOR);
        }
        animation.setShowBackdrop(true);
    }

    public void setWindowCrop(SurfaceControl.Transaction transaction, TransitionInfo transitionInfo, TransitionInfo.Change change) {
        if (transitionInfo == null || change == null) {
            return;
        }
        if ((transitionInfo.getType() == 1 || transitionInfo.getType() == 3) && change.getMode() == 4 && "com.android.launcher".equals(OplusEmbedReflectionUtils.getPkgNameFromChange(change)) && change.getStartRotation() != change.getEndRotation()) {
            if (isCompactWindowMode(transitionInfo) || isTaskFragmentEmbedded(transitionInfo)) {
                transaction.setWindowCrop(change.getLeash(), change.getEndAbsBounds().width(), change.getEndAbsBounds().height());
            }
        }
    }

    public void settingsArAnimApplyStartTWhenAbortIfNeed(Transitions.ActiveTransition activeTransition, Transitions.ActiveTransition activeTransition2) {
        Transitions.TransitionHandler transitionHandler;
        TransitionInfo transitionInfo;
        if (activeTransition == null || activeTransition2 == null || !SplitToggleHelper.getInstance().mIsTabletDevice || (transitionHandler = activeTransition.mHandler) == null || (transitionHandler instanceof DefaultTransitionHandler) || activeTransition2.mStartT == null || (transitionInfo = activeTransition2.mInfo) == null) {
            return;
        }
        Iterator it = transitionInfo.getChanges().iterator();
        boolean z = false;
        boolean z2 = false;
        while (true) {
            if (!it.hasNext()) {
                z = true;
                break;
            }
            TransitionInfo.Change change = (TransitionInfo.Change) it.next();
            if (change.getLeash() != null && ActivityEmbeddingController$$ExternalSyntheticOutline0.m(change, "com.android.settings")) {
                z2 = true;
            }
            if (!change.hasFlags(512) || (change.getLeash() != null && !ActivityEmbeddingController$$ExternalSyntheticOutline0.m(change, ACTIVITY_RECORD))) {
                break;
            }
        }
        if (z2 && z) {
            activeTransition2.mStartT.apply();
            StringBuilder sb = new StringBuilder("apply startT of aborted ");
            sb.append(activeTransition2);
            sb.append(";  before merged into ");
            sb.append(activeTransition);
            ExifInterface$$ExternalSyntheticOutline1.m(sb, " for settings in LargeScreen", TAG);
        }
    }

    public boolean shouldApplyStartTInAdvance(TransitionInfo transitionInfo, TransitionInfo transitionInfo2, SurfaceControl.Transaction transaction) {
        if (transitionInfo != null && transitionInfo2 != null) {
            boolean zBooleanValue = ((Boolean) OplusTransitionReflectionHelper.methodInvokeOnExt(transitionInfo, ShellContinuousTransitionController.GET_IS_FROM_KEYGUARD_START_ACTIVITY, null, new Object[0])).booleanValue();
            List changes = transitionInfo2.getChanges();
            boolean z = false;
            boolean z2 = false;
            for (int size = changes.size() - 1; size >= 0; size--) {
                TransitionInfo.Change change = (TransitionInfo.Change) changes.get(size);
                if (change.getTaskInfo() != null) {
                    z2 = true;
                } else if (change.hasFlags(512) && isSettingsTaskFragment(change)) {
                    z = true;
                }
            }
            if (zBooleanValue && z && !z2) {
                Log.d(TAG, "isFromKeyguardStartActivity, shouldApplyStartTInAdvance");
                setVisibleForApplyStartT(transitionInfo2, transaction);
                return true;
            }
        }
        return false;
    }

    public boolean shouldResetCropAnimLeashInEmbedding(TransitionInfo.Change change) {
        return SETTINGS_CUSTON_FUNC_ENABLE && change != null && this.mActivityEmbeddingSplitsEnabledApps.contains(OplusEmbedReflectionUtils.getPkgNameFromChange(change));
    }

    public boolean shouldUseSnapshotAnimationForChange(TransitionInfo.Change change) {
        if (!SplitToggleHelper.getInstance().mIsTabletDevice) {
            return true;
        }
        Rect startAbsBounds = change.getStartAbsBounds();
        Rect endAbsBounds = change.getEndAbsBounds();
        return (startAbsBounds.width() == endAbsBounds.width() && startAbsBounds.height() == endAbsBounds.height()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a2, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean useDefaultActivityAnimation(android.window.TransitionInfo r8) {
        /*
            r7 = this;
            java.util.List r0 = r8.getChanges()
            java.util.Iterator r1 = r0.iterator()
        L8:
            boolean r2 = r1.hasNext()
            r3 = 0
            if (r2 == 0) goto La2
            java.lang.Object r2 = r1.next()
            android.window.TransitionInfo$Change r2 = (android.window.TransitionInfo.Change) r2
            android.window.TransitionInfo$AnimationOptions r4 = r2.getAnimationOptions()
            if (r4 == 0) goto La2
            int r4 = r4.getType()
            r5 = 1
            if (r4 == r5) goto L24
            goto La2
        L24:
            android.view.SurfaceControl r4 = r2.getLeash()
            if (r4 == 0) goto L33
            java.lang.String r4 = "ActivityRecord"
            boolean r4 = com.android.wm.shell.activityembedding.ActivityEmbeddingController$$ExternalSyntheticOutline0.m(r2, r4)
            if (r4 == 0) goto L33
            r3 = r5
        L33:
            int r4 = r8.getType()
            java.lang.String r6 = "OplusActivityEmbeddingAnimationRunner"
            if (r4 != r5) goto L5c
            boolean r4 = r7.isSettingsTaskFragment(r8)
            if (r4 == 0) goto L5c
            if (r3 == 0) goto L5c
            int r4 = r0.size()
            if (r4 != r5) goto L5c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "useDefaultActivityAnimation info="
            r7.<init>(r0)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            android.util.Log.i(r6, r7)
            return r5
        L5c:
            int r4 = r8.getType()
            boolean r4 = com.android.wm.shell.shared.TransitionUtil.isOpenOrCloseMode(r4)
            if (r4 == 0) goto L81
            if (r3 == 0) goto L81
            boolean r3 = r7.isBiliEmbeddedActivityChange(r2)
            if (r3 == 0) goto L81
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "useDefaultActivityAnimation for the TDB_BDActivity, info="
            r7.<init>(r0)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            android.util.Log.i(r6, r7)
            return r5
        L81:
            r3 = 516(0x204, float:7.23E-43)
            boolean r2 = r2.hasAllFlags(r3)
            if (r2 == 0) goto L8
            int r2 = r0.size()
            if (r2 != r5) goto L8
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "useDefaultActivityAnimation for the FLAG_TRANSLUCENT, info="
            r7.<init>(r0)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            android.util.Log.i(r6, r7)
            return r5
        La2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.activityembedding.OplusActivityEmbeddingAnimationRunner.useDefaultActivityAnimation(android.window.TransitionInfo):boolean");
    }

    public void useUnionBoundsIfNeeded(TransitionInfo.Change change, TransitionInfo.Change change2, Rect rect) {
        if (change == null || change2 == null || rect == null || !shouldUseUnionBounds(change, change2)) {
            return;
        }
        rect.union(change2.getStartAbsBounds());
        rect.union(change2.getEndAbsBounds());
        if (change2 != change) {
            rect.union(change.getStartAbsBounds());
        }
    }

    private boolean isCompactWindowMode(TransitionInfo.Change change) {
        return change != null && OplusEmbedReflectionUtils.getWindowModeFromChange(change) == 120;
    }

    public boolean isSettingsTaskFragment(TransitionInfo.Change change) {
        return SETTINGS_CUSTON_FUNC_ENABLE && change != null && "com.android.settings".equals(OplusEmbedReflectionUtils.getPkgNameFromChange(change));
    }
}
