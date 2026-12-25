package com.android.systemui.clipboardoverlay;

import android.app.KeyguardManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.PersistableBundle;
import android.os.UserHandle;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.CoreStartable;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.user.utils.UserScopedService;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.util.OpUtils;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ClipboardListener implements CoreStartable, ClipboardManager.OnPrimaryClipChangedListener {
    public static final Set ALLOWED_PACKAGES = Set.of("com.android.shell", "com.android.systemui");

    @VisibleForTesting
    static final String SHELL_PACKAGE = "com.android.shell";
    public final Executor mBgExecutor;
    public final UserTracker.Callback mCallback;
    public ClipboardManager mClipboardManagerForUser;
    public final UserScopedService mClipboardManagerProvider;
    public ClipboardOverlay mClipboardOverlay;
    public final ClipboardToast mClipboardToast;
    public final Context mContext;
    public KeyguardManager mKeyguardManagerForUser;
    public final UserScopedService mKeyguardManagerProvider;
    public final Executor mMainExecutor;
    public final Provider mOverlayProvider;
    public final UiEventLogger mUiEventLogger;
    public final UserTracker mUserTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface ClipboardOverlay {
        void setOnSessionCompleteListener(Runnable runnable);
    }

    public ClipboardListener(Context context, Provider provider, ClipboardToast clipboardToast, UserTracker userTracker, UserScopedService userScopedService, UserScopedService userScopedService2, UiEventLogger uiEventLogger, Executor executor, Executor executor2, ClipboardOverlaySuppressionController clipboardOverlaySuppressionController) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = anonymousClass1;
        this.mContext = context;
        this.mOverlayProvider = provider;
        this.mClipboardToast = clipboardToast;
        this.mClipboardManagerProvider = userScopedService;
        this.mKeyguardManagerProvider = userScopedService2;
        this.mUiEventLogger = uiEventLogger;
        this.mMainExecutor = executor;
        this.mBgExecutor = executor2;
        this.mUserTracker = userTracker;
        setUser(userTracker.getUserHandle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUser(UserHandle userHandle) {
        this.mClipboardManagerForUser = (ClipboardManager) this.mClipboardManagerProvider.forUser(userHandle);
        this.mKeyguardManagerForUser = (KeyguardManager) this.mKeyguardManagerProvider.forUser(userHandle);
    }

    @VisibleForTesting
    public static boolean shouldSuppressOverlay(ClipData clipData, String str, boolean z) {
        PersistableBundle extras;
        if ((!z && (str == null || !ALLOWED_PACKAGES.contains(str))) || clipData == null || (extras = clipData.getDescription().getExtras()) == null) {
            return false;
        }
        return extras.getBoolean(ClipboardOverlaySuppressionControllerImpl.EXTRA_SUPPRESS_OVERLAY, false);
    }

    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
    public final void onPrimaryClipChanged() {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isExpRegion() && !OpUtils.sIsClosedSuperFirewall) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_COMMON, "ClipboardListener", "the clipboard overlay function is not available in domestic areas");
            }
        } else {
            Executor executor = this.mBgExecutor;
            ClipboardListener$$ExternalSyntheticLambda0 clipboardListener$$ExternalSyntheticLambda0 = new ClipboardListener$$ExternalSyntheticLambda0(0);
            clipboardListener$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(clipboardListener$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mClipboardManagerForUser.addPrimaryClipChangedListener(this);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.clipboardoverlay.ClipboardListener$1, reason: invalid class name */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ ClipboardListener this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            super.onUserChanged(i, context);
            ClipboardListener clipboardListener = this.this$0;
            clipboardListener.mClipboardManagerForUser.removePrimaryClipChangedListener(clipboardListener);
            clipboardListener.setUser(clipboardListener.mUserTracker.getUserHandle());
            clipboardListener.mClipboardManagerForUser.addPrimaryClipChangedListener(clipboardListener);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }
}
