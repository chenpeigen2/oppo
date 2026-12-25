package com.android.wm.shell.bubbles;

import android.annotation.Nullable;
import android.content.Context;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.graphics.ColorUtils;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.BubbleIconFactory;
import com.android.launcher3.util.UserIconInfo;
import com.android.users.UserType;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.appinfo.BubbleAppInfo;
import com.android.wm.shell.bubbles.appinfo.BubbleAppInfoProvider;
import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;
import com.android.wm.shell.bubbles.bar.BubbleBarLayerView;
import com.android.wm.shell.bubbles.model.BubbleIcon;
import com.android.wm.shell.bubbles.user.data.BubbleUserResolver;
import com.android.wm.shell.bubbles.user.model.BubbleUserInfo;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.bubbles.FlyoutDrawableLoader;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleViewInfoTask {
    private static final String TAG = "Bubbles";
    private final BubbleAppInfoProvider mAppInfoProvider;
    private final Executor mBgExecutor;
    private final Bubble mBubble;
    private final Callback mCallback;
    private final WeakReference<Context> mContext;
    private final WeakReference<BubbleExpandedViewManager> mExpandedViewManager;
    private final BubbleIconFactory mIconFactory;
    private final WeakReference<BubbleBarLayerView> mLayerView;
    private final Executor mMainExecutor;
    private final WeakReference<BubblePositioner> mPositioner;
    private final boolean mSkipInflation;
    private final WeakReference<BubbleStackView> mStackView;
    private final WeakReference<BubbleTaskViewFactory> mTaskViewFactory;
    private final BubbleUserResolver mUserResolver;
    private final AtomicBoolean mStarted = new AtomicBoolean();
    private final AtomicBoolean mCancelled = new AtomicBoolean();
    private final AtomicBoolean mFinished = new AtomicBoolean();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class BubbleViewInfo {
        String appName;
        BitmapInfo badgeBitmap;

        @Nullable
        BubbleBarExpandedView bubbleBarExpandedView;
        BubbleIcon bubbleIcon;
        int dotColor;

        @Nullable
        BubbleExpandedView expandedView;
        Bubble.FlyoutMessage flyoutMessage;

        @Nullable
        BadgedImageView imageView;
        BitmapInfo rawBadgeBitmap;
        ShortcutInfo shortcutInfo;

        @Nullable
        BubbleTaskView taskView;
        UserType userType;

        @VisibleForTesting
        @Nullable
        public static BubbleViewInfo populate(Context context, BubbleTaskViewFactory bubbleTaskViewFactory, BubblePositioner bubblePositioner, BubbleStackView bubbleStackView, BubbleIconFactory bubbleIconFactory, Bubble bubble, BubbleAppInfoProvider bubbleAppInfoProvider, boolean z, BubbleUserResolver bubbleUserResolver) {
            BubbleViewInfo bubbleViewInfo = new BubbleViewInfo();
            if (!z && !bubble.isInflated()) {
                BubbleLog.d("BubbleViewInfo.populate() inflating bubble view for key=%s", bubble.getKey());
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                BadgedImageView badgedImageView = (BadgedImageView) layoutInflaterFrom.inflate(R.layout.bubble_view, (ViewGroup) bubbleStackView, false);
                bubbleViewInfo.imageView = badgedImageView;
                badgedImageView.initialize(bubblePositioner);
                bubbleViewInfo.taskView = bubble.getOrCreateBubbleTaskView(bubbleTaskViewFactory);
                bubbleViewInfo.expandedView = (BubbleExpandedView) layoutInflaterFrom.inflate(R.layout.bubble_expanded_view, (ViewGroup) bubbleStackView, false);
            }
            if (!BubbleViewInfoTask.populateCommonInfo(bubbleViewInfo, context, bubble, bubbleIconFactory, bubbleAppInfoProvider, bubbleUserResolver)) {
                return null;
            }
            Bubble.FlyoutMessage flyoutMessage = bubble.getFlyoutMessage();
            bubbleViewInfo.flyoutMessage = flyoutMessage;
            if (flyoutMessage != null) {
                flyoutMessage.senderAvatar = FlyoutDrawableLoader.loadFlyoutDrawable(flyoutMessage.senderIcon, context);
            }
            return bubbleViewInfo;
        }

        @Nullable
        public static BubbleViewInfo populateForBubbleBar(Context context, BubbleTaskViewFactory bubbleTaskViewFactory, BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, Bubble bubble, BubbleAppInfoProvider bubbleAppInfoProvider, boolean z, BubbleUserResolver bubbleUserResolver) {
            BubbleViewInfo bubbleViewInfo = new BubbleViewInfo();
            if (!z && !bubble.isInflated()) {
                BubbleLog.d("BubbleViewInfo.populateForBubbleBar() inflating view for key=%s", bubble.getKey());
                bubbleViewInfo.taskView = bubble.getOrCreateBubbleTaskView(bubbleTaskViewFactory);
                bubbleViewInfo.bubbleBarExpandedView = (BubbleBarExpandedView) LayoutInflater.from(context).inflate(R.layout.bubble_bar_expanded_view, (ViewGroup) bubbleBarLayerView, false);
            }
            if (!BubbleViewInfoTask.populateCommonInfo(bubbleViewInfo, context, bubble, bubbleIconFactory, bubbleAppInfoProvider, bubbleUserResolver)) {
                return null;
            }
            bubbleViewInfo.flyoutMessage = bubble.getFlyoutMessage();
            return bubbleViewInfo;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Callback {
        void onBubbleViewsReady(Bubble bubble);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        BubbleViewInfoTask create(Bubble bubble, Context context, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, @Nullable BubbleStackView bubbleStackView, @Nullable BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, boolean z, Callback callback);
    }

    public BubbleViewInfoTask(Bubble bubble, Context context, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, @Nullable BubbleStackView bubbleStackView, @Nullable BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, boolean z, Callback callback, BubblePositioner bubblePositioner, BubbleAppInfoProvider bubbleAppInfoProvider, @ShellMainThread Executor executor, @ShellBackgroundThread Executor executor2, BubbleUserResolver bubbleUserResolver) {
        this.mBubble = bubble;
        this.mContext = new WeakReference<>(context);
        this.mExpandedViewManager = new WeakReference<>(bubbleExpandedViewManager);
        this.mTaskViewFactory = new WeakReference<>(bubbleTaskViewFactory);
        this.mPositioner = new WeakReference<>(bubblePositioner);
        this.mStackView = new WeakReference<>(bubbleStackView);
        this.mLayerView = new WeakReference<>(bubbleBarLayerView);
        this.mIconFactory = bubbleIconFactory;
        this.mAppInfoProvider = bubbleAppInfoProvider;
        this.mSkipInflation = z;
        this.mCallback = callback;
        this.mMainExecutor = executor;
        this.mBgExecutor = executor2;
        this.mUserResolver = bubbleUserResolver;
    }

    private static BubbleIcon getBubbleIcon(BubbleViewInfo bubbleViewInfo, Context context, Bubble bubble, BubbleIconFactory bubbleIconFactory, Drawable drawable, Drawable drawable2, UserIconInfo userIconInfo) {
        if (bubble.isApp()) {
            if (bubble.showAppBadge()) {
                bubbleIconFactory.getClass();
                return new BubbleIcon.AppIcon(bubbleIconFactory.createBadgedIconBitmap(drawable2, new BaseIconFactory.IconOptions().setBitmapGenerationMode(1).setUser(userIconInfo).setExtractedColor(0)));
            }
            bubbleIconFactory.getClass();
            return new BubbleIcon.AppIcon(bubbleIconFactory.createBadgedIconBitmap(drawable, new BaseIconFactory.IconOptions().setBitmapGenerationMode(1).setUser(userIconInfo).setExtractedColor(0)));
        }
        Drawable drawableLoadDrawable = null;
        try {
            ShortcutInfo shortcutInfo = bubbleViewInfo.shortcutInfo;
            Icon icon = bubble.getIcon();
            bubbleIconFactory.getClass();
            if (shortcutInfo != null) {
                drawableLoadDrawable = ((LauncherApps) context.getSystemService(LauncherApps.class)).getShortcutIconDrawable(shortcutInfo, context.getResources().getConfiguration().densityDpi);
            } else if (icon != null) {
                if (icon.getType() == 4 || icon.getType() == 6) {
                    context.grantUriPermission(context.getPackageName(), icon.getUri(), 1);
                }
                drawableLoadDrawable = icon.loadDrawable(context);
            }
        } catch (Exception unused) {
            Log.w("Bubbles", "Exception creating icon for the bubble: " + bubble.getKey());
        }
        if (drawableLoadDrawable != null) {
            drawable = drawableLoadDrawable;
        }
        bubbleIconFactory.getClass();
        return new BubbleIcon.Custom(bubbleIconFactory.createBadgedIconBitmap(drawable, new BaseIconFactory.IconOptions().setBitmapGenerationMode(1).setExtractedColor(0)).icon);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0(BubbleViewInfo bubbleViewInfo) {
        if (!this.mCancelled.get()) {
            updateViewInfo(bubbleViewInfo);
        }
        this.mFinished.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$1() {
        if (this.mCancelled.get()) {
            this.mFinished.set(true);
            return;
        }
        BubbleViewInfo bubbleViewInfoLoadViewInfo = loadViewInfo();
        if (this.mCancelled.get()) {
            this.mFinished.set(true);
            return;
        }
        Executor executor = this.mMainExecutor;
        BubbleViewInfoTask$$ExternalSyntheticLambda0 bubbleViewInfoTask$$ExternalSyntheticLambda0 = new BubbleViewInfoTask$$ExternalSyntheticLambda0();
        bubbleViewInfoTask$$ExternalSyntheticLambda0.f$0 = this;
        bubbleViewInfoTask$$ExternalSyntheticLambda0.f$1 = bubbleViewInfoLoadViewInfo;
        VarHandle.storeStoreFence();
        executor.execute(bubbleViewInfoTask$$ExternalSyntheticLambda0);
    }

    @Nullable
    private BubbleViewInfo loadViewInfo() {
        if (!verifyState()) {
            return null;
        }
        BubbleLog.d("BubbleViewInfoTask.loadViewInfo() key=%s", this.mBubble.getKey());
        BubbleBarLayerView bubbleBarLayerView = this.mLayerView.get();
        WeakReference<Context> weakReference = this.mContext;
        return bubbleBarLayerView != null ? BubbleViewInfo.populateForBubbleBar(weakReference.get(), this.mTaskViewFactory.get(), this.mLayerView.get(), this.mIconFactory, this.mBubble, this.mAppInfoProvider, this.mSkipInflation, this.mUserResolver) : BubbleViewInfo.populate(weakReference.get(), this.mTaskViewFactory.get(), this.mPositioner.get(), this.mStackView.get(), this.mIconFactory, this.mBubble, this.mAppInfoProvider, this.mSkipInflation, this.mUserResolver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean populateCommonInfo(BubbleViewInfo bubbleViewInfo, Context context, Bubble bubble, BubbleIconFactory bubbleIconFactory, BubbleAppInfoProvider bubbleAppInfoProvider, BubbleUserResolver bubbleUserResolver) {
        if (bubble.getShortcutInfo() != null) {
            bubbleViewInfo.shortcutInfo = bubble.getShortcutInfo();
        }
        BubbleAppInfo bubbleAppInfoResolveAppInfo = bubbleAppInfoProvider.resolveAppInfo(context, bubble);
        if (bubbleAppInfoResolveAppInfo == null) {
            return false;
        }
        Drawable appIcon = bubbleAppInfoResolveAppInfo.getAppIcon();
        Drawable badgeIcon = bubbleAppInfoResolveAppInfo.getBadgeIcon();
        if (bubbleAppInfoResolveAppInfo.getAppName() != null) {
            bubbleViewInfo.appName = bubbleAppInfoResolveAppInfo.getAppName();
        }
        BubbleUserInfo bubbleUserInfoResolve = bubbleUserResolver.resolve(bubble.getUser().getIdentifier());
        bubbleViewInfo.userType = bubbleUserInfoResolve.getUserType();
        UserIconInfo userIconInfo = new UserIconInfo(bubble.getUser(), bubbleUserInfoResolve.getUserType());
        bubbleViewInfo.bubbleIcon = getBubbleIcon(bubbleViewInfo, context, bubble, bubbleIconFactory, appIcon, badgeIcon, userIconInfo);
        BitmapInfo badgeBitmap = bubbleIconFactory.getBadgeBitmap(badgeIcon, userIconInfo, bubble.isImportantConversation());
        bubbleViewInfo.badgeBitmap = badgeBitmap;
        bubbleViewInfo.rawBadgeBitmap = bubble.isImportantConversation() ? bubbleIconFactory.getBadgeBitmap(badgeIcon, userIconInfo, false) : badgeBitmap;
        bubbleViewInfo.dotColor = ColorUtils.blendARGB(badgeBitmap.color, -1, 0.54f);
        bubbleViewInfo.dotColor = context.getColor(R.color.bubble_dot);
        return true;
    }

    private void updateViewInfo(@Nullable BubbleViewInfo bubbleViewInfo) {
        if (bubbleViewInfo == null || !verifyState()) {
            return;
        }
        BubbleLog.d("BubbleViewInfoTask.updateViewInfo() key=%s", this.mBubble.getKey());
        if (!this.mBubble.isInflated()) {
            if (bubbleViewInfo.expandedView != null) {
                BubbleLog.d("BubbleViewInfoTask.updateViewInfo() initializing floating expanded view key=%s", this.mBubble.getKey());
                bubbleViewInfo.expandedView.initialize(this.mExpandedViewManager.get(), this.mStackView.get(), this.mPositioner.get(), false, bubbleViewInfo.taskView);
            } else if (bubbleViewInfo.bubbleBarExpandedView != null) {
                BubbleLog.d("BubbleViewInfoTask.updateViewInfo() initializing bubble bar expanded view key=%s", this.mBubble.getKey());
                bubbleViewInfo.bubbleBarExpandedView.initialize(this.mExpandedViewManager.get(), this.mPositioner.get(), false, this.mBubble, bubbleViewInfo.taskView);
            }
        }
        this.mBubble.setViewInfo(bubbleViewInfo);
        Callback callback = this.mCallback;
        if (callback != null) {
            callback.onBubbleViewsReady(this.mBubble);
        }
        if (this.mBubble.isConvertingToBar() || this.mBubble.isConvertingToFloating()) {
            this.mBubble.getCurrentTransition().continueExpand();
        }
    }

    private void verifyCanStart() {
        if (this.mStarted.getAndSet(true)) {
            Path$$ExternalSyntheticBUOutline0.m$1("Task already started");
        }
    }

    private boolean verifyState() {
        return this.mExpandedViewManager.get().isShowingAsBubbleBar() ? this.mLayerView.get() != null : this.mStackView.get() != null;
    }

    public void cancel() {
        this.mCancelled.set(true);
    }

    public boolean isFinished() {
        return this.mFinished.get();
    }

    public void start() {
        verifyCanStart();
        if (this.mCancelled.get()) {
            this.mFinished.set(true);
            return;
        }
        Executor executor = this.mBgExecutor;
        BubbleViewInfoTask$$ExternalSyntheticLambda1 bubbleViewInfoTask$$ExternalSyntheticLambda1 = new BubbleViewInfoTask$$ExternalSyntheticLambda1();
        bubbleViewInfoTask$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(bubbleViewInfoTask$$ExternalSyntheticLambda1);
    }

    public void startSync() {
        verifyCanStart();
        if (this.mCancelled.get()) {
            this.mFinished.set(true);
        } else {
            updateViewInfo(loadViewInfo());
            this.mFinished.set(true);
        }
    }
}
