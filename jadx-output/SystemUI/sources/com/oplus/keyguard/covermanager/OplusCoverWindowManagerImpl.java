package com.oplus.keyguard.covermanager;

import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.UserHandle;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.covermanager.OplusCoverWindowManagerEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.media.OplusMediaControllerEx$IMediaListener;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.statusbar.LockScreenNotificationDispatcher;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.hardware.devicecase.OplusDeviceCaseManager;
import com.oplus.hardware.devicecase.OplusDeviceCaseStateCallback;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.media.covermedia.OplusCoverMediaController;
import com.oplus.systemui.media.covermedia.OplusCoverMediaView;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusCoverWindowManagerImpl extends OplusCoverWindowManagerEx implements OplusMediaControllerEx$IMediaListener {
    private static final String COVER_SWITCH_KEY = "device_case_enabled";
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusCoverWindowManagerImpl";
    private View.OnAttachStateChangeListener attachStatelistener;
    private LockScreenNotificationDispatcher.LockScreenNotificationObserver lockScreenNotificationObserver;
    private final Context mContext;
    private OplusCoverMediaView mCoverMediaView;
    private final ContentObserver mCoverSwitchObserver;
    private Context mDisplayContext;
    private final KeyguardUpdateMonitorCallback mInfoCallback;
    public boolean mIsShowMediaView;
    private CoverView mKeyguardCoverView;
    private final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    private MediaDataManager mMediaDataManager;
    private OplusCoverNotificationView mNotificationIcons;
    private OplusCoverMediaController mOplusCoverMediaController;
    private final OplusDeviceCaseStateCallback mOplusDeviceStateCallback;
    private PowerManager mPM;
    public int mState;
    private FrameLayout mViewContainer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.covermanager.OplusCoverWindowManagerImpl$onMediaDataLoaded$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusCoverWindowManagerImpl this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    PowerManager powerManager = this.this$0.mPM;
                    if (powerManager != null) {
                        powerManager.userActivity(SystemClock.uptimeMillis(), false);
                        break;
                    }
                    break;
                default:
                    PowerManager powerManager2 = this.this$0.mPM;
                    if (powerManager2 != null) {
                        powerManager2.userActivity(SystemClock.uptimeMillis(), false);
                        break;
                    }
                    break;
            }
        }
    }

    public OplusCoverWindowManagerImpl(Context context, KeyguardUpdateMonitor keyguardUpdateMonitor, MediaDataManager mediaDataManager) {
        this.mContext = context;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mMediaDataManager = mediaDataManager;
        OplusCoverWindowManagerImpl$mOplusDeviceStateCallback$1 oplusCoverWindowManagerImpl$mOplusDeviceStateCallback$1 = new OplusCoverWindowManagerImpl$mOplusDeviceStateCallback$1();
        oplusCoverWindowManagerImpl$mOplusDeviceStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOplusDeviceStateCallback = oplusCoverWindowManagerImpl$mOplusDeviceStateCallback$1;
        final Handler handler = new Handler(Looper.getMainLooper());
        ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.oplus.keyguard.covermanager.OplusCoverWindowManagerImpl$mCoverSwitchObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                int i = Settings.Global.getInt(this.this$0.mContext.getContentResolver(), "device_case_enabled", 0);
                OplusNotificationLogger.logCoverMediaPanel("OplusCoverWindowManagerImpl", "CoverSwitchObserver Changed,coverSwitchState:" + i);
                if (i == 1) {
                    OplusDeviceCaseManager.getInstance().registerCallback(this.this$0.mContext.getMainExecutor(), this.this$0.mOplusDeviceStateCallback);
                } else {
                    OplusCoverWindowManagerImpl.access$notifyCoverStateChange(this.this$0, 0);
                    OplusDeviceCaseManager.getInstance().unregisterCallback(this.this$0.mOplusDeviceStateCallback);
                }
            }
        };
        this.mCoverSwitchObserver = contentObserver;
        if (OplusDeviceCaseManager.getInstance().isSupported()) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isTablet()) {
                OplusDeviceCaseManager.getInstance().registerCallback(context.getMainExecutor(), oplusCoverWindowManagerImpl$mOplusDeviceStateCallback$1);
                context.getContentResolver().registerContentObserver(Settings.Global.getUriFor(COVER_SWITCH_KEY), false, contentObserver);
                this.mPM = (PowerManager) context.getSystemService(PowerManager.class);
            }
        }
        OplusCoverWindowManagerImpl$mInfoCallback$1 oplusCoverWindowManagerImpl$mInfoCallback$1 = new OplusCoverWindowManagerImpl$mInfoCallback$1();
        oplusCoverWindowManagerImpl$mInfoCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mInfoCallback = oplusCoverWindowManagerImpl$mInfoCallback$1;
        OplusCoverWindowManagerImpl$attachStatelistener$1 oplusCoverWindowManagerImpl$attachStatelistener$1 = new OplusCoverWindowManagerImpl$attachStatelistener$1();
        oplusCoverWindowManagerImpl$attachStatelistener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.attachStatelistener = oplusCoverWindowManagerImpl$attachStatelistener$1;
        OplusCoverWindowManagerImpl$lockScreenNotificationObserver$1 oplusCoverWindowManagerImpl$lockScreenNotificationObserver$1 = new OplusCoverWindowManagerImpl$lockScreenNotificationObserver$1();
        oplusCoverWindowManagerImpl$lockScreenNotificationObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.lockScreenNotificationObserver = oplusCoverWindowManagerImpl$lockScreenNotificationObserver$1;
    }

    public static final void access$notifyCoverStateChange(OplusCoverWindowManagerImpl oplusCoverWindowManagerImpl, int i) {
        if (oplusCoverWindowManagerImpl.mState == i) {
            return;
        }
        oplusCoverWindowManagerImpl.mState = i;
        if (i == 0) {
            OplusNotificationLogger.logCoverMediaPanel(TAG, "DeviceCaseState Changed STATE_OPEN, remove CoverView");
            FrameLayout frameLayout = oplusCoverWindowManagerImpl.mViewContainer;
            if (frameLayout != null) {
                OplusDeviceCaseManager.getInstance().hideContentView(frameLayout);
            }
            oplusCoverWindowManagerImpl.mKeyguardUpdateMonitor.removeCallback(oplusCoverWindowManagerImpl.mInfoCallback);
            MediaDataManager mediaDataManager = oplusCoverWindowManagerImpl.mMediaDataManager;
            if (mediaDataManager != null) {
                mediaDataManager.removeListener(oplusCoverWindowManagerImpl);
            }
            oplusCoverWindowManagerImpl.mMediaDataManager = null;
            oplusCoverWindowManagerImpl.mDisplayContext = null;
            oplusCoverWindowManagerImpl.mIsShowMediaView = false;
            oplusCoverWindowManagerImpl.mViewContainer = null;
            oplusCoverWindowManagerImpl.mKeyguardCoverView = null;
            oplusCoverWindowManagerImpl.mCoverMediaView = null;
            ((LockScreenNotificationDispatcher) DependencyEx.sDependency.getDependency(LockScreenNotificationDispatcher.class)).unregisterObserver(oplusCoverWindowManagerImpl.lockScreenNotificationObserver);
            oplusCoverWindowManagerImpl.mOplusCoverMediaController = null;
        } else if (i == 1) {
            OplusNotificationLogger.logCoverMediaPanel(TAG, "DeviceCaseState Changed STATE_CLOSE, add CoverView");
            OplusDeviceCaseManager.getInstance().showContentView(oplusCoverWindowManagerImpl.getCoverView(), FlexibleUtils.FLEXIBLE_TASK_MENU_TO_SPLIT_SCREEN_EVENT, 0);
            oplusCoverWindowManagerImpl.mKeyguardUpdateMonitor.registerCallback(oplusCoverWindowManagerImpl.mInfoCallback);
            MediaDataManager mediaDataManager2 = oplusCoverWindowManagerImpl.mMediaDataManager;
            if (mediaDataManager2 != null) {
                mediaDataManager2.addListener(oplusCoverWindowManagerImpl);
            }
        }
        oplusCoverWindowManagerImpl.mKeyguardUpdateMonitor.updateFingerprintListeningState(2);
    }

    private final View getCoverView() throws NumberFormatException {
        MediaDataManager mediaDataManager = this.mMediaDataManager;
        boolean z = mediaDataManager != null && mediaDataManager.hasAnyMedia();
        OplusNotificationLogger.logCoverMediaPanel(TAG, "current media data is ->" + z);
        this.mIsShowMediaView = z;
        if (this.mViewContainer == null) {
            this.mDisplayContext = this.mContext;
            KeyguardUtils.Companion.getClass();
            int initialDisplayDensity = KeyguardUtils.Companion.getInitialDisplayDensity(false);
            int i = this.mContext.getResources().getConfiguration().densityDpi;
            int i2 = this.mContext.getResources().getDisplayMetrics().densityDpi;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("createViews initialDensityDpi:", initialDisplayDensity, i, ",current dpi:", ",displayMetrics:");
            sbM.append(i2);
            OplusNotificationLogger.logCoverMediaPanel(TAG, sbM.toString());
            if (this.mContext.getResources().getConfiguration().densityDpi != initialDisplayDensity || this.mContext.getResources().getDisplayMetrics().densityDpi != initialDisplayDensity) {
                Configuration configuration = new Configuration();
                configuration.setTo(this.mContext.getResources().getConfiguration());
                configuration.densityDpi = initialDisplayDensity;
                Context contextCreateConfigurationContext = this.mContext.createContextAsUser(new UserHandle(OsBinderCacheUtils.getCurrentUserId()), 1).createConfigurationContext(configuration);
                contextCreateConfigurationContext.getResources().getDisplayMetrics().densityDpi = initialDisplayDensity;
                this.mDisplayContext = contextCreateConfigurationContext;
            }
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.mDisplayContext).inflate(R.layout.oplus_cover_view_container, (ViewGroup) null);
            this.mViewContainer = frameLayout;
            if (frameLayout != null) {
                frameLayout.addOnAttachStateChangeListener(this.attachStatelistener);
            }
        }
        updateCurrentView$1();
        return this.mViewContainer;
    }

    public final View.OnAttachStateChangeListener getAttachStatelistener() {
        return this.attachStatelistener;
    }

    public final LockScreenNotificationDispatcher.LockScreenNotificationObserver getLockScreenNotificationObserver() {
        return this.lockScreenNotificationObserver;
    }

    @Override // com.android.keyguard.covermanager.OplusCoverWindowManagerEx
    public int getState() {
        return this.mState;
    }

    @Override // com.android.systemui.media.OplusMediaControllerEx$IMediaListener, com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    @Override // com.android.systemui.media.OplusMediaControllerEx$IMediaListener, com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("COVER onMediaDataLoaded() called with: curKeyHandling = [", str, "]. key = [", str, "], oldKey = [");
        sbM.append(str2);
        sbM.append("], data = [");
        sbM.append(mediaData);
        sbM.append("], immediately = [");
        sbM.append(z);
        sbM.append("] ");
        OplusNotificationLogger.logCoverMediaPanel(TAG, sbM.toString());
        if (!this.mIsShowMediaView && this.mState == 1) {
            updateCurrentView$1();
            Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            workHandler.post(anonymousClass1);
        }
    }

    @Override // com.android.systemui.media.OplusMediaControllerEx$IMediaListener, com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataRemoved(String str, boolean z) {
        OplusNotificationLogger.logCoverMediaPanel(TAG, "COVER onMediaDataRemoved() called with: key = [" + str + "], userInitiated = [" + z + "]");
        int i = 1;
        if (this.mState == 1) {
            updateCurrentView$1();
            Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            workHandler.post(anonymousClass1);
        }
    }

    public final void setAttachStatelistener(View.OnAttachStateChangeListener onAttachStateChangeListener) {
        this.attachStatelistener = onAttachStateChangeListener;
    }

    public final void setLockScreenNotificationObserver(LockScreenNotificationDispatcher.LockScreenNotificationObserver lockScreenNotificationObserver) {
        this.lockScreenNotificationObserver = lockScreenNotificationObserver;
    }

    public final void updateCurrentView$1() {
        Context context;
        Context context2;
        FrameLayout frameLayout = this.mViewContainer;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        MediaDataManager mediaDataManager = this.mMediaDataManager;
        boolean z = false;
        if (mediaDataManager != null && mediaDataManager.hasAnyMedia()) {
            z = true;
        }
        this.mIsShowMediaView = z;
        if (z) {
            if (this.mCoverMediaView == null && (context2 = this.mDisplayContext) != null) {
                OplusCoverMediaView oplusCoverMediaView = (OplusCoverMediaView) LayoutInflater.from(context2).inflate(R.layout.oplus_cover_media_view, (ViewGroup) null);
                this.mCoverMediaView = oplusCoverMediaView;
                if (oplusCoverMediaView != null) {
                    OplusCoverMediaController oplusCoverMediaController = new OplusCoverMediaController(oplusCoverMediaView, this.mMediaDataManager);
                    this.mOplusCoverMediaController = oplusCoverMediaController;
                    oplusCoverMediaController.init();
                }
            }
            FrameLayout frameLayout2 = this.mViewContainer;
            if (frameLayout2 != null) {
                frameLayout2.addView(this.mCoverMediaView);
                return;
            }
            return;
        }
        if (this.mKeyguardCoverView == null && (context = this.mDisplayContext) != null) {
            CoverView coverView = (CoverView) LayoutInflater.from(context).inflate(R.layout.oplus_cover_view, (ViewGroup) null);
            this.mKeyguardCoverView = coverView;
            OplusCoverNotificationView oplusCoverNotificationView = coverView != null ? (OplusCoverNotificationView) coverView.findViewById(R.id.notification_icons) : null;
            this.mNotificationIcons = oplusCoverNotificationView;
            if (oplusCoverNotificationView != null) {
                oplusCoverNotificationView.notifyNotificationChanged((ArrayList) ((LockScreenNotificationDispatcher) DependencyEx.sDependency.getDependency(LockScreenNotificationDispatcher.class)).getNotificationListOnKg());
            }
            ((LockScreenNotificationDispatcher) DependencyEx.sDependency.getDependency(LockScreenNotificationDispatcher.class)).registerObserver(this.lockScreenNotificationObserver);
        }
        FrameLayout frameLayout3 = this.mViewContainer;
        if (frameLayout3 != null) {
            frameLayout3.addView(this.mKeyguardCoverView);
        }
    }
}
