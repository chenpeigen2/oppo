package com.android.systemui.qs.tileimpl;

import android.annotation.NonNull;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.metrics.LogMaker;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArraySet;
import android.util.Log;
import android.util.SparseArray;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.RestrictedLockUtils;
import com.android.settingslib.RestrictedLockUtilsInternal;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.animation.Expandable;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.QSEvent;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.external.CustomTile;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tile.QSTileEx;
import com.android.systemui.qs.tiles.InternetTileNewImpl;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.QsBgThread;
import com.oplusos.systemui.common.util.TileHandlerThread;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class QSTileImpl implements QSTile, LifecycleOwner, Dumpable {
    public final ActivityStarter mActivityStarter;
    public final H mClickHandler;
    public final Context mContext;
    public final AtomicInteger mCurrentTileUser;

    @VisibleForTesting
    protected RestrictedLockUtils.EnforcedAdmin mEnforcedAdmin;
    public final FalsingManager mFalsingManager;
    public final H mHandler;
    public final QSHost mHost;
    public final InstanceId mInstanceId;
    public final MetricsLogger mMetricsLogger;
    public final QSLogger mQSLogger;
    public volatile int mReadyState;
    public QSTile.State mState;
    public final StatusBarStateController mStatusBarStateController;
    public QSTileEx mTileEx;
    public String mTileSpec;
    public QSTile.State mTmpState;
    public final QsEventLogger mUiEventLogger;
    public final Handler mUiHandler;
    public int mUserId;
    public static final Object ARG_SHOW_TRANSIENT_ENABLING = new Object();
    public static final Object ARG_SHOW_TRANSIENT_DISABLING = new Object();
    public String TAG = "Tile.".concat(getClass().getSimpleName());
    public final boolean DEBUG = Log.isLoggable("Tile", 3);
    public final ArraySet mListeners = new ArraySet();
    public int mClickEventId = 0;
    public final ArraySet mCallbacks = new ArraySet();
    public final Object mStaleListener = new Object();
    public OplusQuickSettingsEx mQuickSettingsEx = null;
    public final LifecycleRegistry mLifecycle = new LifecycleRegistry(this);
    public final AtomicBoolean mIsDestroyed = new AtomicBoolean(false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public class DrawableIcon extends QSTile.Icon {
        public final Drawable mDrawable;
        public final Drawable mInvisibleDrawable;

        public DrawableIcon(Drawable drawable) {
            this.mDrawable = drawable;
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                this.mInvisibleDrawable = constantState.newDrawable();
                return;
            }
            if (!(drawable instanceof SignalDrawable)) {
                Log.w("QSTileImpl", "DrawableIcon: drawable has null ConstantState and is not a SignalDrawable");
            }
            this.mInvisibleDrawable = drawable;
        }

        public boolean equals(Object obj) {
            return (obj instanceof DrawableIcon) && ((DrawableIcon) obj).mDrawable == this.mDrawable;
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public final Drawable getDrawable(Context context) {
            return this.mDrawable;
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public final Drawable getInvisibleDrawable(Context context) {
            return this.mInvisibleDrawable;
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public final int hashCode() {
            return Objects.hash(this.mDrawable);
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public String toString() {
            return "DrawableIcon";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class DrawableIconWithRes extends DrawableIcon {
        public final int mId;

        public DrawableIconWithRes(Drawable drawable, int i) {
            super(drawable);
            this.mId = i;
        }

        @Override // com.android.systemui.qs.tileimpl.QSTileImpl.DrawableIcon
        public final boolean equals(Object obj) {
            return (obj instanceof DrawableIconWithRes) && ((DrawableIconWithRes) obj).mId == this.mId;
        }

        public int getResourceId() {
            return this.mId;
        }

        @Override // com.android.systemui.qs.tileimpl.QSTileImpl.DrawableIcon, com.android.systemui.plugins.qs.QSTile.Icon
        public final String toString() {
            return String.format("DrawableIconWithRes[resId=0x%08x]", Integer.valueOf(this.mId));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class ResourceIcon extends QSTile.Icon {
        public static final SparseArray ICONS = new SparseArray();
        public int mResId;

        public static synchronized QSTile.Icon get(int i) {
            QSTile.Icon icon;
            SparseArray sparseArray = ICONS;
            QSTile.Icon icon2 = (QSTile.Icon) sparseArray.get(i);
            icon = icon2;
            if (icon2 == null) {
                ResourceIcon resourceIcon = new ResourceIcon();
                resourceIcon.mResId = i;
                VarHandle.storeStoreFence();
                sparseArray.put(i, resourceIcon);
                icon = resourceIcon;
            }
            return icon;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof ResourceIcon) && ((ResourceIcon) obj).mResId == this.mResId;
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public final Drawable getDrawable(Context context) {
            return context.getDrawable(this.mResId);
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public final Drawable getInvisibleDrawable(Context context) {
            return context.getDrawable(this.mResId);
        }

        public int getResId() {
            return this.mResId;
        }

        @Override // com.android.systemui.plugins.qs.QSTile.Icon
        public final String toString() {
            return String.format("ResourceIcon[resId=0x%08x]", Integer.valueOf(this.mResId));
        }
    }

    /* renamed from: -$$Nest$mhandleSetListeningInternal, reason: not valid java name */
    public static void m6518$$Nest$mhandleSetListeningInternal(QSTileImpl qSTileImpl, Object obj, boolean z) {
        Handler handler = qSTileImpl.mUiHandler;
        boolean z2 = qSTileImpl.DEBUG;
        ArraySet arraySet = qSTileImpl.mListeners;
        if (z) {
            if (arraySet.add(obj) && qSTileImpl.mListeners.size() == 1) {
                if (z2) {
                    Log.d(qSTileImpl.TAG, "handleSetListening true");
                }
                qSTileImpl.handleSetListening(z);
                QSTileImpl$$ExternalSyntheticLambda0 qSTileImpl$$ExternalSyntheticLambda0 = new QSTileImpl$$ExternalSyntheticLambda0(2);
                qSTileImpl$$ExternalSyntheticLambda0.f$0 = qSTileImpl;
                VarHandle.storeStoreFence();
                handler.post(qSTileImpl$$ExternalSyntheticLambda0);
                return;
            }
            return;
        }
        if (arraySet.remove(obj) && qSTileImpl.mListeners.size() == 0) {
            if (z2) {
                Log.d(qSTileImpl.TAG, "handleSetListening false");
            }
            qSTileImpl.handleSetListening(z);
            QSTileImpl$$ExternalSyntheticLambda0 qSTileImpl$$ExternalSyntheticLambda02 = new QSTileImpl$$ExternalSyntheticLambda0(3);
            qSTileImpl$$ExternalSyntheticLambda02.f$0 = qSTileImpl;
            VarHandle.storeStoreFence();
            handler.post(qSTileImpl$$ExternalSyntheticLambda02);
        }
    }

    public QSTileImpl(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger) {
        Looper looper2;
        int i = 0;
        this.mClickHandler = new H(this, QsBgThread.INSTANCE.getThreadLooper(), i);
        AtomicInteger atomicInteger = new AtomicInteger();
        this.mCurrentTileUser = atomicInteger;
        this.mHost = qSHost;
        this.mContext = qSHost.getContext();
        this.mInstanceId = qsEventLogger.getNewInstanceId();
        this.mUiEventLogger = qsEventLogger;
        this.mUiHandler = handler;
        if (getQuickSettingsEx() == null || (looper2 = TileHandlerThread.getInstance().getLooper()) == null) {
            this.mHandler = new H(this, looper, i);
        } else {
            this.mHandler = new H(this, looper2, i);
        }
        this.mFalsingManager = falsingManager;
        this.mQSLogger = qSLogger;
        this.mMetricsLogger = metricsLogger;
        this.mStatusBarStateController = statusBarStateController;
        this.mActivityStarter = activityStarter;
        atomicInteger.set(qSHost.getUserId());
        this.mState = newTileState();
        QSTile.State stateNewTileState = newTileState();
        this.mTmpState = stateNewTileState;
        QSTile.State state = this.mState;
        String str = this.mTileSpec;
        state.spec = str;
        stateNewTileState.spec = str;
        QSTileImpl$$ExternalSyntheticLambda0 qSTileImpl$$ExternalSyntheticLambda0 = new QSTileImpl$$ExternalSyntheticLambda0(i);
        qSTileImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(qSTileImpl$$ExternalSyntheticLambda0);
    }

    public static DrawableIconWithRes maybeLoadResourceIcon(int i, Context context) {
        return new DrawableIconWithRes(context.getDrawable(i), i);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void addCallback(QSTile.Callback callback) {
        this.mHandler.obtainMessage(1, callback).sendToTarget();
    }

    public final void checkIfRestrictionEnforcedByAdminOnly(String str, QSTile.State state) {
        Context context = this.mContext;
        QSHost qSHost = this.mHost;
        RestrictedLockUtils.EnforcedAdmin enforcedAdminCheckIfRestrictionEnforced = RestrictedLockUtilsInternal.checkIfRestrictionEnforced(context, str, qSHost.getUserId());
        if (enforcedAdminCheckIfRestrictionEnforced == null || RestrictedLockUtilsInternal.hasBaseUserRestriction(this.mContext, str, qSHost.getUserId())) {
            state.disabledByPolicy = false;
            this.mEnforcedAdmin = null;
        } else {
            state.disabledByPolicy = true;
            this.mEnforcedAdmin = enforcedAdminCheckIfRestrictionEnforced;
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void click(Expandable expandable) {
        if (this.mQuickSettingsEx.isSeparateQSFullCollapse() && !this.mQuickSettingsEx.isDeviceInteractive()) {
            LogUtil.i(LogUtil.TAG_QS, this.TAG, "clicked ------ device could not interactive");
            return;
        }
        getTileEx().onClick();
        MetricsLogger metricsLogger = this.mMetricsLogger;
        LogMaker type = new LogMaker(925).setType(4);
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        metricsLogger.write(populate(type.addTaggedData(1592, Integer.valueOf(statusBarStateController.getState()))));
        this.mUiEventLogger.logWithInstanceId(QSEvent.QS_ACTION_CLICK, 0, getMetricsSpec(), getInstanceId());
        int i = this.mClickEventId;
        this.mClickEventId = i + 1;
        this.mQSLogger.logTileClick(this.mTileSpec, statusBarStateController.getState(), this.mState.state, i);
        String str = this.TAG;
        StringBuilder sb = new StringBuilder("clicked ------ state is :");
        sb.append(this.mState.state);
        sb.append(" canTips :");
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_QS, str, sb, this.mState.toggleable);
        this.mClickHandler.obtainMessage(2, new WeakReference(expandable)).sendToTarget();
        if (((OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class)).enableSeparateNotificationAndQS()) {
            return;
        }
        QSTile.State state = this.mState;
        boolean z = state instanceof QSTile.BooleanState;
        Context context = this.mContext;
        if (z) {
            QsStatisticUtil.collectShortcutsCenterEvent(context, getTileSpec(), ((QSTile.BooleanState) state).value ? "1" : "0");
        } else {
            QsStatisticUtil.collectShortcutsCenterEvent(context, getTileSpec());
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void destroy() {
        this.mIsDestroyed.set(true);
        this.mHandler.sendEmptyMessage(7);
    }

    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print(getClass().getSimpleName().concat(UserA11yQsShortcutsRepository.SETTING_SEPARATOR));
        printWriter.print("    ");
        printWriter.println(getState());
        printWriter.print("    ");
        printWriter.println("tile's userId = " + this.mUserId);
        printWriter.print("    ");
        printWriter.println("host's userId = " + getHost().getUserId());
        printWriter.print("    ");
        printWriter.println("mCallbacks = " + this.mCallbacks);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public int getCurrentTileUser() {
        return this.mCurrentTileUser.get();
    }

    public RestrictedLockUtils.EnforcedAdmin getEnforcedAdmin() {
        return this.mEnforcedAdmin;
    }

    public QSHost getHost() {
        return this.mHost;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public InstanceId getInstanceId() {
        return this.mInstanceId;
    }

    @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.mLifecycle;
    }

    public abstract Intent getLongClickIntent();

    @Override // com.android.systemui.plugins.qs.QSTile
    @Deprecated
    public int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public String getMetricsSpec() {
        return this.mTileSpec;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public Object getNextUiState(Expandable expandable) {
        QSTile.State state = this.mState;
        Object obj = state.uiState;
        QSTileEx.UiState uiState = QSTileEx.UiState.ON;
        if (obj == uiState) {
            return QSTileEx.UiState.OFF;
        }
        QSTileEx.UiState uiState2 = QSTileEx.UiState.OFF;
        if (obj == uiState2) {
            return uiState;
        }
        int i = state.state;
        if (i == 2) {
            return uiState2;
        }
        if (i == 1) {
            return uiState;
        }
        return null;
    }

    public final OplusQuickSettingsEx getQuickSettingsEx() {
        if (this.mQuickSettingsEx == null) {
            this.mQuickSettingsEx = (OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class);
        }
        return this.mQuickSettingsEx;
    }

    public long getStaleTimeout() {
        return 600000L;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public QSTile.State getState() {
        return this.mState;
    }

    public QSTileEx getTileEx() {
        if (this.mTileEx == null) {
            this.mTileEx = this.mHost.getQSTileEx(getTileSpec());
        }
        return this.mTileEx;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public abstract CharSequence getTileLabel();

    @Override // com.android.systemui.plugins.qs.QSTile
    public String getTileSpec() {
        return this.mTileSpec;
    }

    public abstract void handleClick(Expandable expandable);

    public void handleDestroy() {
        int i = 1;
        this.mHandler.mIsDestroyed2 = true;
        this.mQSLogger.logTileDestroyed(this.mTileSpec, "Handle destroy");
        if (this.mListeners.size() != 0) {
            handleSetListening(false);
            this.mListeners.clear();
        }
        this.mCallbacks.clear();
        this.mHandler.removeCallbacksAndMessages(null);
        Handler handler = this.mUiHandler;
        QSTileImpl$$ExternalSyntheticLambda0 qSTileImpl$$ExternalSyntheticLambda0 = new QSTileImpl$$ExternalSyntheticLambda0(i);
        qSTileImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(qSTileImpl$$ExternalSyntheticLambda0);
    }

    public void handleInitialize() {
    }

    public void handleLongClick(Expandable expandable) {
        if (getLongClickIntent() != null) {
            if (this.mState.state == 0 && (this instanceof CustomTile)) {
                return;
            }
            getTileEx().postStartActivityDismissingKeyguard(expandable, getLongClickIntent(), false);
        }
    }

    public final void handleRefreshState(Object obj) {
        getTileEx().preHandleUpdateSate(this, this.mTmpState);
        handleUpdateState(this.mTmpState, obj);
        getTileEx().postHandleUpdateState(this, this.mTmpState, this.mClickHandler);
        boolean zCopyTo = this.mTmpState.copyTo(this.mState);
        if (this.mReadyState == 1) {
            this.mReadyState = 2;
            zCopyTo = true;
        }
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mState.state, LogUtil.TAG_QS, this.TAG, RowView$$ExternalSyntheticOutline0.m("handleRefreshState: changed=", " state=", zCopyTo));
        }
        if (zCopyTo) {
            this.mQSLogger.logTileUpdated(this.mTileSpec, this.mState);
            if (!this.mCallbacks.isEmpty()) {
                for (int i = 0; i < this.mCallbacks.size(); i++) {
                    ((QSTile.Callback) this.mCallbacks.valueAt(i)).onStateChanged(this.mState);
                }
            }
        }
        this.mHandler.removeMessages(11);
        this.mHandler.sendEmptyMessageDelayed(11, getStaleTimeout());
        setListening(this.mStaleListener, false);
    }

    public void handleSecondaryClick(Expandable expandable) {
        handleClick(expandable);
    }

    public void handleSetListening(boolean z) {
        String str = this.mTileSpec;
        if (str != null) {
            this.mQSLogger.logTileChangeListening(str, z);
        }
        getTileEx().handleSetListening(this, z, this.mClickHandler);
    }

    @VisibleForTesting
    public void handleStale() {
        if (this.mListeners.isEmpty()) {
            setListening(this.mStaleListener, true);
        } else {
            refreshState(null);
        }
    }

    public abstract void handleUpdateState(QSTile.State state, Object obj);

    @Override // com.android.systemui.plugins.qs.QSTile
    public boolean handleUserOperation(Object obj) {
        handleClick(null);
        return true;
    }

    public void handleUserSwitch(int i) {
        LogUtil.i(LogUtil.TAG_QS, this.TAG, Fragment$5$$ExternalSyntheticOutline0.m(new StringBuilder("handleUserSwitch: oldUserId="), this.mUserId, i, " newUserId="));
        this.mUserId = i;
        handleRefreshState(null);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public boolean isAvailable() {
        return !(this instanceof InternetTileNewImpl);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isDestroyed() {
        return this.mIsDestroyed.get();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isListening() {
        return getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final boolean isTileReady() {
        return this.mReadyState == 2;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void longClick(Expandable expandable) {
        QSTile.State state = this.mState;
        if (!state.handlesLongClick) {
            LogUtil.i(LogUtil.TAG_QS, this.TAG, "longClicked ------ handlesLongClick is false, skip");
            return;
        }
        if (state.dualTarget && ((OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class)).enableSeparateNotificationAndQS()) {
            secondaryClick(null);
            return;
        }
        getTileEx().onLongClick();
        MetricsLogger metricsLogger = this.mMetricsLogger;
        LogMaker type = new LogMaker(366).setType(4);
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        metricsLogger.write(populate(type.addTaggedData(1592, Integer.valueOf(statusBarStateController.getState()))));
        this.mUiEventLogger.logWithInstanceId(QSEvent.QS_ACTION_LONG_PRESS, 0, getMetricsSpec(), getInstanceId());
        int i = this.mClickEventId;
        this.mClickEventId = i + 1;
        this.mQSLogger.logTileLongClick(this.mTileSpec, statusBarStateController.getState(), this.mState.state, i);
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mState.state, LogUtil.TAG_QS, this.TAG, new StringBuilder("longClicked ------ state is :"));
        this.mClickHandler.obtainMessage(4, i, 0, new WeakReference(expandable)).sendToTarget();
        if (((OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class)).enableSeparateNotificationAndQS()) {
            return;
        }
        QsStatisticUtil.collectShortcutsCenterEvent(this.mContext, "LongClick_" + getTileSpec());
    }

    public abstract QSTile.State newTileState();

    public final void onDetailToggle(Object obj) {
        getTileEx().onDetailToggle(this, obj, this.mClickHandler);
    }

    public final void onFwStateChanged(Object obj) {
        getTileEx().onFwStateChanged(this, obj, this.mClickHandler);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public LogMaker populate(LogMaker logMaker) {
        QSTile.State state = this.mState;
        if (state instanceof QSTile.BooleanState) {
            logMaker.addTaggedData(928, Integer.valueOf(((QSTile.BooleanState) state).value ? 1 : 0));
        }
        return logMaker.setSubtype(getMetricsCategory()).addTaggedData(927, Integer.valueOf(this.mHost.indexOf(this.mTileSpec)));
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void preloadForSecondaryClick(Expandable expandable) {
    }

    public final void refreshState(Object obj) {
        if (isListening()) {
            this.mHandler.obtainMessage(5, obj).sendToTarget();
        } else {
            Log.d(this.TAG, "refreshState: tile not listening, ignore");
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void releasePreloadedForSecondaryClick(Expandable expandable) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void removeCallback(QSTile.Callback callback) {
        this.mHandler.obtainMessage(9, callback).sendToTarget();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void removeCallbacks() {
        this.mHandler.sendEmptyMessage(8);
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void secondaryClick(Expandable expandable) {
        getTileEx().onSecondaryClick();
        MetricsLogger metricsLogger = this.mMetricsLogger;
        LogMaker type = new LogMaker(926).setType(4);
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        metricsLogger.write(populate(type.addTaggedData(1592, Integer.valueOf(statusBarStateController.getState()))));
        this.mUiEventLogger.logWithInstanceId(QSEvent.QS_ACTION_SECONDARY_CLICK, 0, getMetricsSpec(), getInstanceId());
        int i = this.mClickEventId;
        this.mClickEventId = i + 1;
        this.mQSLogger.logTileSecondaryClick(this.mTileSpec, statusBarStateController.getState(), this.mState.state, i);
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mState.state, LogUtil.TAG_QS, this.TAG, new StringBuilder("secondaryClick ------ state is :"));
        this.mClickHandler.obtainMessage(3, i, 0, new WeakReference(expandable)).sendToTarget();
        if (((OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class)).enableSeparateNotificationAndQS()) {
            return;
        }
        QsStatisticUtil.collectShortcutsCenterEvent(this.mContext, "SecondaryClick_" + getTileSpec());
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void setDetailListening(boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void setListening(Object obj, boolean z) {
        this.mHandler.obtainMessage(10, z ? 1 : 0, 0, obj).sendToTarget();
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void setTileSpec(String str) {
        this.mTileSpec = str;
        this.mState.spec = str;
        this.mTmpState.spec = str;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public void userSwitch(int i) {
        this.mCurrentTileUser.set(i);
        H h = this.mHandler;
        h.obtainMessage(6, i, 0).sendToTarget();
        h.sendEmptyMessage(11);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class H extends Handler {

        @VisibleForTesting
        static final int STALE = 11;
        public volatile boolean mIsDestroyed2;

        @VisibleForTesting
        private H(Looper looper) {
            super(looper);
            this.mIsDestroyed2 = false;
        }

        @Override // android.os.Handler
        public final void dispatchMessage(Message message) {
            if (!this.mIsDestroyed2) {
                super.dispatchMessage(message);
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, QSTileImpl.this.TAG, "Tile have been destroyed, msg.what = " + message.what + ", handleMessage return");
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            QSTileImpl qSTileImpl = QSTileImpl.this;
            QSTileEx tileEx = qSTileImpl.getTileEx();
            QSLogger qSLogger = qSTileImpl.mQSLogger;
            if (tileEx.onInterceptTileMessage(qSTileImpl, message, this)) {
                return;
            }
            try {
                int i = message.what;
                boolean z = true;
                if (i == 1) {
                    QSTile.Callback callback = (QSTile.Callback) message.obj;
                    qSTileImpl.mCallbacks.add(callback);
                    callback.onStateChanged(qSTileImpl.mState);
                    return;
                }
                if (i == 8) {
                    qSTileImpl.mCallbacks.clear();
                    return;
                }
                if (i == 9) {
                    qSTileImpl.mCallbacks.remove((QSTile.Callback) message.obj);
                    return;
                }
                if (i == 2) {
                    if (qSTileImpl.mState.disabledByPolicy) {
                        qSTileImpl.mActivityStarter.postStartActivityDismissingKeyguard(RestrictedLockUtils.getShowAdminSupportDetailsIntent$1(qSTileImpl.mEnforcedAdmin), 0);
                        return;
                    } else {
                        qSLogger.logHandleClick(qSTileImpl.mTileSpec, message.arg1);
                        qSTileImpl.handleClick((Expandable) ((WeakReference) message.obj).get());
                        return;
                    }
                }
                if (i == 3) {
                    qSLogger.logHandleSecondaryClick(qSTileImpl.mTileSpec, message.arg1);
                    qSTileImpl.handleSecondaryClick((Expandable) ((WeakReference) message.obj).get());
                    return;
                }
                if (i == 4) {
                    qSLogger.logHandleLongClick(qSTileImpl.mTileSpec, message.arg1);
                    qSTileImpl.handleLongClick((Expandable) ((WeakReference) message.obj).get());
                    return;
                }
                if (i == 5) {
                    qSTileImpl.handleRefreshState(message.obj);
                    return;
                }
                if (i == 6) {
                    qSTileImpl.handleUserSwitch(message.arg1);
                    return;
                }
                if (i == 7) {
                    qSTileImpl.handleDestroy();
                    return;
                }
                if (i == 10) {
                    Object obj = message.obj;
                    if (message.arg1 == 0) {
                        z = false;
                    }
                    QSTileImpl.m6518$$Nest$mhandleSetListeningInternal(qSTileImpl, obj, z);
                    return;
                }
                if (i == 11) {
                    qSTileImpl.handleStale();
                } else if (i == 12) {
                    qSTileImpl.handleInitialize();
                } else {
                    throw new IllegalArgumentException("Unknown msg: " + message.what);
                }
            } catch (Throwable th) {
                Log.w(qSTileImpl.TAG, FileProvider$$ExternalSyntheticOutline0.m("Error in ", (String) null), th);
            }
        }

        public /* synthetic */ H(QSTileImpl qSTileImpl, Looper looper, int i) {
            this(looper);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public final void refreshState() {
        refreshState(null);
    }
}
