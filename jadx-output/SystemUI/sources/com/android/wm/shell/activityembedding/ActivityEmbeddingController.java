package com.android.wm.shell.activityembedding;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.ArrayMap;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.DefaultTransitionHandler;
import com.android.wm.shell.transition.TransitionAnimationUtil;
import com.android.wm.shell.transition.Transitions;
import com.google.android.collect.Sets;
import com.oplus.compatui.FantasyWindowDBConstants;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ActivityEmbeddingController implements Transitions.TransitionHandler {
    private static final int CHANGE_SIZE_MAX = 5;
    private static final int CHANGE_SIZE_SETTING = 4;
    private static final int NULL_RES_ID = 0;
    private static final String OPLUS_SETTINGS_HOME_ACTIVITY = "com.oplus.settings.feature.homepage.OplusSettingsHomepageActivity";
    private static final String TAG = "TransitionUtil";
    private static final Set<String> TRANSIT_ACTIVITY_BLACK_LIST = Sets.newHashSet(new String[]{"com.coloros.phonemanager/com.oplus.phonemanager.FakeActivity", "com.tencent.mm/.ui.vas.VASCommonActivity"});
    private static final int TRANSIT_CUSTOM = 1;
    private static final String WECHAT_APP_BRAND_UI = "com.tencent.mm/.plugin.appbrand.ui.AppBrand";
    private static final String WECHAT_PLUGIN_FINDER_UI = "com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI";

    @VisibleForTesting
    final ActivityEmbeddingAnimationRunner mAnimationRunner;
    private final Context mContext;
    private final ArrayMap<IBinder, Transitions.TransitionFinishCallback> mTransitionCallbacks = new ArrayMap<>();

    @VisibleForTesting
    final Transitions mTransitions;

    private ActivityEmbeddingController(Context context, ShellInit shellInit, Transitions transitions) {
        Objects.requireNonNull(context);
        this.mContext = context;
        Objects.requireNonNull(transitions);
        this.mTransitions = transitions;
        this.mAnimationRunner = new ActivityEmbeddingAnimationRunner(context, this);
        ActivityEmbeddingController$$ExternalSyntheticLambda1 activityEmbeddingController$$ExternalSyntheticLambda1 = new ActivityEmbeddingController$$ExternalSyntheticLambda1();
        activityEmbeddingController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(activityEmbeddingController$$ExternalSyntheticLambda1, this);
    }

    private boolean containCustomAnimation(TransitionInfo.Change change) {
        TransitionInfo.AnimationOptions animationOptions = change.getAnimationOptions();
        return animationOptions != null && change.hasAllFlags(1028) && animationOptions.getType() == 1 && animationOptions.getEnterResId() == 0;
    }

    private boolean containsNonEmbeddedChange(TransitionInfo transitionInfo) {
        Iterator it = transitionInfo.getChanges().iterator();
        while (it.hasNext()) {
            if (!((TransitionInfo.Change) it.next()).hasFlags(512)) {
                return true;
            }
        }
        return false;
    }

    private boolean containsPhoneManagerAE(TransitionInfo.Change change) {
        return (change == null || change.getActivityComponent() == null || change.getSnapshot() == null || !TRANSIT_ACTIVITY_BLACK_LIST.contains(change.getActivityComponent().flattenToShortString()) || !change.hasFlags(512)) ? false : true;
    }

    private boolean containsSettingAE(TransitionInfo transitionInfo) {
        if (transitionInfo != null && transitionInfo.getType() == 1) {
            int size = transitionInfo.getChanges().size();
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                if (size == 4 && change.getMode() == 6 && change.hasFlags(512) && (ActivityEmbeddingController$$ExternalSyntheticOutline0.m(change, OPLUS_SETTINGS_HOME_ACTIVITY) || ActivityEmbeddingController$$ExternalSyntheticOutline0.m(change, FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ActivityEmbeddingController create(Context context, ShellInit shellInit, Transitions transitions) {
        return new ActivityEmbeddingController(context, shellInit, transitions);
    }

    private ComponentName getComponentNameFromChange(TransitionInfo.Change change) {
        if (change == null) {
            return null;
        }
        if (change.getActivityComponent() != null) {
            return change.getActivityComponent();
        }
        if (change.getTaskFragmentToken() != null) {
            return OplusEmbedReflectionUtils.getTfComponentNameFromChange(change);
        }
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo == null) {
            return null;
        }
        ComponentName componentName = taskInfo.realActivity;
        if (componentName != null) {
            return componentName;
        }
        ComponentName componentName2 = taskInfo.topActivity;
        if (componentName2 != null) {
            return componentName2;
        }
        Intent intent = taskInfo.baseIntent;
        if (intent != null) {
            return intent.getComponent();
        }
        return null;
    }

    private boolean handleNonEmbeddedChanges(List<TransitionInfo.Change> list) {
        Rect rect = new Rect();
        for (int size = list.size() - 1; size >= 0; size--) {
            TransitionInfo.Change change = list.get(size);
            if (!TransitionUtil.isClosingType(change.getMode())) {
                if (!change.hasFlags(512)) {
                    return false;
                }
                rect.union(change.getEndAbsBounds());
            }
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            TransitionInfo.Change change2 = list.get(size2);
            if (!change2.hasFlags(512) && !rect.contains(change2.getEndAbsBounds())) {
                return false;
            }
        }
        for (int size3 = list.size() - 1; size3 >= 0; size3--) {
            if (!list.get(size3).hasFlags(512)) {
                list.remove(size3);
            }
        }
        return true;
    }

    private boolean isWeChatAppBrandComponent(ComponentName componentName) {
        if (componentName == null) {
            return false;
        }
        String className = componentName.getClassName();
        return className.startsWith(WECHAT_APP_BRAND_UI) || className.startsWith(WECHAT_PLUGIN_FINDER_UI) || className.contains(".plugin.appbrand");
    }

    private boolean isWeChatAppBrandTransition(TransitionInfo transitionInfo) {
        if (transitionInfo == null || !((TransitionAnimationUtil.isFoldDevice() || TransitionAnimationUtil.isTabletDevice()) && TransitionUtil.isClosingMode(transitionInfo.getType()))) {
            return false;
        }
        for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            if (change.getTaskInfo() == null) {
                break;
            }
            if (isWeChatAppBrandComponent(getComponentNameFromChange(change)) && TransitionUtil.isClosingMode(change.getMode()) && change.hasFlags(33554432)) {
                Slog.d(TAG, "isAppBrandPageTransition change=" + change);
                return true;
            }
        }
        return false;
    }

    private boolean shouldAbortTransition(TransitionInfo transitionInfo) {
        if ((!TransitionAnimationUtil.isFoldDevice() && !TransitionAnimationUtil.isTabletDevice()) || transitionInfo == null || transitionInfo.getChanges().size() > 5) {
            return false;
        }
        if (skipCustomAnimation(transitionInfo) || isWeChatAppBrandTransition(transitionInfo)) {
            return true;
        }
        if (containsNonEmbeddedChange(transitionInfo) && !handleNonEmbeddedChanges(transitionInfo.getChanges()) && containsSettingAE(transitionInfo)) {
            return true;
        }
        for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            if (transitionInfo.getType() == 1 && change.getMode() == 6 && containsPhoneManagerAE(change)) {
                Slog.d(TAG, "abortTransition type of TRANSIT_CHANGE apply succeed! , change=" + change);
                return true;
            }
            if (transitionInfo.getType() == 1 && transitionInfo.getChanges().size() == 5 && change.getMode() == 4 && containCustomAnimation(change)) {
                Slog.d(TAG, "abortTransition type of TRANSIT_TO_BACK apply succeed! , change=" + change);
                return true;
            }
            if (change.hasFlags(4) && change.getMode() == 6 && transitionInfo.getType() == 6) {
                Slog.d(TAG, "abortTransition type of FLAG_TRANSLUCENT apply succeed! , change=" + change);
                return true;
            }
        }
        return false;
    }

    private boolean shouldAnimateAnimationOptions(TransitionInfo transitionInfo) {
        if (OplusActivityEmbeddingAnimationRunner.getInstance().useDefaultActivityAnimation(transitionInfo)) {
            return false;
        }
        if (OplusActivityEmbeddingAnimationRunner.getInstance().needUserActivityEmbeddingScene(transitionInfo)) {
            return true;
        }
        Iterator it = transitionInfo.getChanges().iterator();
        while (it.hasNext()) {
            if (!shouldAnimateAnimationOptions(((TransitionInfo.Change) it.next()).getAnimationOptions())) {
                return false;
            }
        }
        return true;
    }

    private boolean skipCustomAnimation(TransitionInfo transitionInfo) {
        TransitionInfo.Change change;
        TransitionInfo.AnimationOptions animationOptions;
        if (transitionInfo == null) {
            return false;
        }
        Iterator it = transitionInfo.getChanges().iterator();
        while (it.hasNext() && (animationOptions = (change = (TransitionInfo.Change) it.next()).getAnimationOptions()) != null && animationOptions.getType() == 1) {
            if (transitionInfo.getType() == 1 && change.getMode() == 1 && change.hasAllFlags(1540)) {
                Slog.d(TAG, "skipCustomAnimation, change=" + change);
                return true;
            }
            if (transitionInfo.getType() == 1 && TransitionUtil.isClosingType(change.getMode()) && change.hasFlags(512) && getComponentNameFromChange(change) != null && TRANSIT_ACTIVITY_BLACK_LIST.contains(getComponentNameFromChange(change).flattenToShortString())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        this.mAnimationRunner.cancelAnimationFromMerge();
    }

    public void onAnimationFinished(IBinder iBinder) {
        Transitions.TransitionFinishCallback transitionFinishCallbackRemove = this.mTransitionCallbacks.remove(iBinder);
        if (transitionFinishCallbackRemove != null) {
            transitionFinishCallbackRemove.onTransitionFinished(null);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("No finish callback found");
        }
    }

    public void onInit() {
        this.mTransitions.addHandler(this);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void setAnimScaleSetting(float f) {
        this.mAnimationRunner.setAnimScaleSetting(f);
    }

    public boolean shouldAnimate(TransitionInfo transitionInfo) {
        if (transitionInfo.getType() == 1017 || skipCustomAnimation(transitionInfo) || isWeChatAppBrandTransition(transitionInfo)) {
            return true;
        }
        boolean z = false;
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (!change.hasFlags(1024) && change.hasFlags(512)) {
                z = true;
            }
        }
        if (!z) {
            return false;
        }
        if (!containsNonEmbeddedChange(transitionInfo) || handleNonEmbeddedChanges(transitionInfo.getChanges()) || containsSettingAE(transitionInfo)) {
            return shouldAnimateAnimationOptions(transitionInfo);
        }
        return false;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (!shouldAnimate(transitionInfo)) {
            return false;
        }
        if (shouldAbortTransition(transitionInfo)) {
            transaction.apply();
            transitionFinishCallback.onTransitionFinished(null);
            return true;
        }
        this.mTransitionCallbacks.put(iBinder, transitionFinishCallback);
        this.mAnimationRunner.startAnimation(iBinder, transitionInfo, transaction, transaction2);
        return true;
    }

    private boolean shouldAnimateAnimationOptions(TransitionInfo.AnimationOptions animationOptions) {
        if (animationOptions == null) {
            return true;
        }
        if (animationOptions.getType() == 5) {
            return false;
        }
        if (animationOptions.getType() == 1) {
            return true;
        }
        return true ^ DefaultTransitionHandler.isSupportedOverrideAnimation(animationOptions);
    }
}
