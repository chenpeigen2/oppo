package com.android.systemui.qs.external;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.metrics.LogMaker;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.service.quicksettings.IQSTileService;
import android.service.quicksettings.Tile;
import android.util.Log;
import android.view.IWindowManager;
import android.widget.Button;
import android.widget.Switch;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.DependencyEx;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.external.TileLifecycleManager;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.settings.DisplayTracker;
import com.oplusos.systemui.common.util.IconDrawableUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.base.BaseBinderCacheManager;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CustomTile extends QSTileImpl implements TileLifecycleManager.TileChangeListener, CustomTileInterface {
    public ActivityIntentHelper mActivityIntentHelper;
    public boolean mBindAppWhenListening;
    public ComponentName mComponent;
    public Locale mCurrentLocale;
    public CustomTileStatePersister mCustomTileStatePersister;
    public Icon mDefaultIcon;
    public CharSequence mDefaultLabel;
    public DisplayTracker mDisplayTracker;
    public Expandable mExpandableClicked;
    public AtomicBoolean mInitialDefaultIconFetched;
    public boolean mIsOplusQsTile;
    public boolean mIsShowingDialog;
    public boolean mIsTokenGranted;
    public TileServiceKey mKey;
    public boolean mListening;
    public IQSTileService mService;
    public TileServiceManager mServiceManager;
    public boolean mShoulDisableTile;
    public Tile mTile;
    public TileServices mTileServices;
    public IBinder mToken;
    public int mUser;
    public Context mUserContext;
    public IWindowManager mWindowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        CustomTile create(String str, Context context);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IconSupplier implements Supplier {
        public Drawable drawableF;
        public int originHash;

        public final boolean equals(Object obj) {
            if (!(obj instanceof IconSupplier)) {
                return this == obj;
            }
            IconSupplier iconSupplier = (IconSupplier) obj;
            return this.originHash == iconSupplier.originHash && this.drawableF.getIntrinsicHeight() == iconSupplier.drawableF.getIntrinsicHeight() && this.drawableF.getIntrinsicWidth() == iconSupplier.drawableF.getIntrinsicWidth();
        }

        @Override // java.util.function.Supplier
        public QSTile.Icon get() {
            Drawable.ConstantState constantState;
            Drawable drawable = this.drawableF;
            if (drawable == null || (constantState = drawable.getConstantState()) == null) {
                return null;
            }
            return new QSTileImpl.DrawableIcon(constantState.newDrawable());
        }
    }

    public static CustomTile create(Factory factory, String str, Context context) {
        if (!str.startsWith("custom(") || !str.endsWith(")")) {
            Path$$ExternalSyntheticBUOutline0.m("Bad custom tile spec: ".concat(str));
            return null;
        }
        String strM = LayoutNode$$ExternalSyntheticOutline0.m(1, 7, str);
        if (!strM.isEmpty()) {
            return factory.create(strM, context);
        }
        Path$$ExternalSyntheticBUOutline0.m("Empty custom tile spec action");
        return null;
    }

    public static ComponentName getComponentFromSpec(String str) {
        String strM = LayoutNode$$ExternalSyntheticOutline0.m(1, 7, str);
        if (!strM.isEmpty()) {
            return ComponentName.unflattenFromString(strM);
        }
        Path$$ExternalSyntheticBUOutline0.m("Empty custom tile spec action");
        return null;
    }

    public static String toSpec(ComponentName componentName) {
        return "custom(" + componentName.flattenToShortString() + ")";
    }

    public final void applyTileState(Tile tile, boolean z) {
        if (tile == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("applyTileState: TileService data=[");
        if (tile.getIcon() != null || z) {
            sb.append(" icon=");
            sb.append(tile.getIcon());
            this.mTile.setIcon(tile.getIcon());
        }
        if (tile.getCustomLabel() != null || z) {
            sb.append(" customLabel=");
            sb.append(tile.getCustomLabel());
            this.mTile.setLabel(tile.getCustomLabel());
        }
        if (tile.getSubtitle() != null || z) {
            sb.append(" subtitle=");
            sb.append(tile.getSubtitle());
            this.mTile.setSubtitle(tile.getSubtitle());
        }
        if (tile.getContentDescription() != null || z) {
            this.mTile.setContentDescription(tile.getContentDescription());
        }
        if (tile.getStateDescription() != null || z) {
            this.mTile.setStateDescription(tile.getStateDescription());
        }
        this.mTile.setActivityLaunchForClick(tile.getActivityLaunchForClick());
        sb.append(" state=");
        sb.append(tile.getState());
        this.mTile.setState(tile.getState());
        sb.append(" ]");
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, this.TAG, sb.toString());
        }
    }

    public final boolean bindServiceWhenClick() {
        TileServiceManager tileServiceManager = this.mServiceManager;
        if (tileServiceManager.mStateManager.isActiveTile()) {
            LogUtil.i(LogUtil.TAG_QS, this.TAG, "bindServiceWhenClick: true when isActiveTile");
            return true;
        }
        if (tileServiceManager.mStateManager.isOplusQsTile()) {
            LogUtil.i(LogUtil.TAG_QS, this.TAG, "bindServiceWhenClick: true when isOplusQsTile");
            return true;
        }
        boolean z = this.mBindAppWhenListening;
        String str = this.TAG;
        if (z) {
            LogUtil.i(LogUtil.TAG_QS, str, "bindServiceWhenClick: false as default");
            return false;
        }
        LogUtil.i(LogUtil.TAG_QS, str, "bindServiceWhenClick: true when not bindAppWhenListening");
        return true;
    }

    public final boolean bindServiceWhenListening() throws PackageManager.NameNotFoundException {
        TileServiceManager tileServiceManager = this.mServiceManager;
        this.mBindAppWhenListening = this.mTileServices.bindAppWhenListening(this.mComponent);
        if (isTileReady() && tileServiceManager.mStateManager.isActiveTile()) {
            LogUtil.i(LogUtil.TAG_QS, this.TAG, "bindServiceWhenListening: false when isActiveTile && isTileReady");
            return false;
        }
        boolean zIsOplusQsTile = tileServiceManager.mStateManager.isOplusQsTile();
        this.mIsOplusQsTile = zIsOplusQsTile;
        String str = this.TAG;
        if (!zIsOplusQsTile) {
            LogUtil.i(LogUtil.TAG_QS, str, "bindServiceWhenListening: true as default");
            return true;
        }
        LogUtil.i(LogUtil.TAG_QS, str, "bindServiceWhenListening: " + this.mBindAppWhenListening + " when isOplusQsTile");
        if (!this.mBindAppWhenListening) {
            tileServiceManager.mPendingBind = false;
            refreshState(null);
        }
        return this.mBindAppWhenListening;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        super.dump(printWriter, strArr);
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mBindAppWhenListening: "), this.mBindAppWhenListening, printWriter, "mShoulDisableTile: "), this.mShoulDisableTile, printWriter, "mIsOplusQsTile: "), this.mIsOplusQsTile, printWriter, "mCurrentLocale: ");
        sbM.append(this.mCurrentLocale);
        printWriter.println(sbM.toString());
        printWriter.println("CustomLabel: " + ((Object) this.mTile.getCustomLabel()));
        printWriter.println("Subtitle: " + ((Object) this.mTile.getSubtitle()));
        printWriter.println("mDefaultLabel: " + ((Object) this.mDefaultLabel));
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public ComponentName getComponent() {
        return this.mComponent;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        Intent className;
        Intent intent = new Intent("android.service.quicksettings.action.QS_TILE_PREFERENCES");
        intent.setPackage(this.mComponent.getPackageName());
        ResolveInfo resolveInfoResolveActivityAsUser = this.mContext.getPackageManager().resolveActivityAsUser(intent, 0, this.mUser);
        if (resolveInfoResolveActivityAsUser != null) {
            Intent intent2 = new Intent("android.service.quicksettings.action.QS_TILE_PREFERENCES");
            ActivityInfo activityInfo = resolveInfoResolveActivityAsUser.activityInfo;
            className = intent2.setClassName(activityInfo.packageName, activityInfo.name);
        } else {
            className = null;
        }
        if (className == null) {
            return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", this.mComponent.getPackageName(), null));
        }
        className.putExtra("android.intent.extra.COMPONENT_NAME", this.mComponent);
        className.putExtra("state", this.mTile.getState());
        return className;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 268;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final String getMetricsSpec() {
        return this.mComponent.getPackageName();
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public Tile getQsTile() {
        updateDefaultTileAndIcon();
        return this.mTile;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public long getStaleTimeout() {
        return (this.mHost.indexOf(getTileSpec()) * 60000) + 3600000;
    }

    @Override // com.android.systemui.plugins.qs.QSTile
    public Supplier<QSTile.Icon> getTileIconSupplier() {
        return getTileEx().buildTileIconSupplier(this.mTile.getIcon(), this.mDefaultIcon, this);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return getState().label;
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public int getUser() {
        return this.mUser;
    }

    public Context getUserContext() {
        return this.mUserContext;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        if (this.mTile.getState() == 0) {
            LogUtil.i(LogUtil.TAG_QS, this.TAG, "handle click returned --- Tile.STATE_UNAVAILABLE");
            return;
        }
        if (this.mShoulDisableTile) {
            LogUtil.i(LogUtil.TAG_QS, this.TAG, "handle click returned --- mShouldDisableTile");
            return;
        }
        this.mExpandableClicked = expandable;
        try {
            this.mWindowManager.addWindowToken(this.mToken, 2035, this.mDisplayTracker.getDefaultDisplayId(), (Bundle) null);
            this.mIsTokenGranted = true;
        } catch (RemoteException unused) {
        }
        try {
            if (bindServiceWhenClick()) {
                this.mServiceManager.setBindRequested(true);
                this.mService.onStartListening();
            }
            if (this.mTile.getActivityLaunchForClick() != null) {
                startActivityAndCollapse(this.mTile.getActivityLaunchForClick());
            } else {
                this.mService.onClick(this.mToken);
            }
            this.mTileServices.recalculateBindAllowance();
        } catch (RemoteException unused2) {
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        if (this.mIsTokenGranted) {
            try {
                this.mWindowManager.removeWindowToken(this.mToken, this.mDisplayTracker.getDefaultDisplayId());
            } catch (RemoteException unused) {
            }
        }
        this.mTileServices.freeService(this, this.mServiceManager);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleInitialize() {
        Tile state;
        CustomTileStatePersister customTileStatePersister = this.mCustomTileStatePersister;
        TileServiceManager tileServiceManager = this.mServiceManager;
        updateDefaultTileAndIcon();
        if (this.mInitialDefaultIconFetched.compareAndSet(false, true) && this.mDefaultIcon == null) {
            Log.w(this.TAG, "No default icon for " + getTileSpec() + ", destroying tile");
            this.mHost.removeTile(getTileSpec());
        }
        if (tileServiceManager.mStateManager.isToggleableTile()) {
            this.mState = newTileState();
            QSTile.State stateNewTileState = newTileState();
            this.mTmpState = stateNewTileState;
            QSTile.State state2 = this.mState;
            String str = this.mTileSpec;
            state2.spec = str;
            stateNewTileState.spec = str;
        }
        tileServiceManager.setTileChangeListener(this);
        if (!tileServiceManager.mStateManager.isActiveTile() || (state = customTileStatePersister.readState(this.mKey)) == null) {
            return;
        }
        this.mCurrentLocale = customTileStatePersister.getPrevLocale();
        applyTileState(state, false);
        tileServiceManager.mPendingBind = false;
        refreshState(null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        TileServiceManager tileServiceManager = this.mServiceManager;
        super.handleSetListening(z);
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        BaseBinderCacheManager baseBinderCacheManager = (BaseBinderCacheManager) DependencyEx.sDependency.getDependency(BaseBinderCacheManager.class);
        if (baseBinderCacheManager != null && z) {
            baseBinderCacheManager.createServiceInfoCache(this.mComponent, true);
        }
        if (z) {
            this.mTileServices.setListening(true, getComponent(), this.mUserContext);
        }
        try {
            if (z) {
                updateDefaultTileAndIcon();
                refreshState(null);
                if (bindServiceWhenListening()) {
                    tileServiceManager.setBindRequested(true);
                    this.mService.onStartListening();
                }
            } else {
                this.mExpandableClicked = null;
                this.mService.onStopListening();
                if (this.mIsTokenGranted && !this.mIsShowingDialog) {
                    try {
                        this.mWindowManager.removeWindowToken(this.mToken, this.mDisplayTracker.getDefaultDisplayId());
                    } catch (RemoteException unused) {
                    }
                    this.mIsTokenGranted = false;
                }
                this.mIsShowingDialog = false;
                tileServiceManager.setBindRequested(false);
            }
        } catch (RemoteException unused2) {
        }
        if (baseBinderCacheManager == null || z) {
            return;
        }
        baseBinderCacheManager.releaseServiceInfoInCache(this.mComponent);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        Drawable drawalbe;
        int iHashCode;
        Drawable drawableTintDrawable;
        int state2 = this.mTile.getState();
        boolean zShouldDisableTile = this.mTileServices.shouldDisableTile(this.mComponent);
        this.mShoulDisableTile = zShouldDisableTile;
        if (zShouldDisableTile) {
            LogUtil.i(LogUtil.TAG_QS, this.TAG, "handleUpdateState: should disable Tile");
            state2 = 0;
        }
        state.state = state2;
        try {
            drawalbe = IconDrawableUtil.getDrawalbe(this.mTile.getIcon(), this.mUserContext, this);
        } catch (Exception unused) {
            Log.w(this.TAG, "Invalid icon, forcing into unavailable state");
            state.state = 0;
            drawalbe = null;
        }
        if (drawalbe != null) {
            drawableTintDrawable = getTileEx().tintDrawable(drawalbe, state.state, this.mComponent);
            iHashCode = drawalbe.hashCode();
        } else {
            Icon icon = this.mDefaultIcon;
            if (icon != null) {
                Drawable drawableLoadDrawable = icon.loadDrawable(this.mUserContext);
                Drawable drawableTintDrawable2 = getTileEx().tintDrawable(drawableLoadDrawable, state.state, this.mComponent);
                iHashCode = drawableLoadDrawable != null ? drawableLoadDrawable.hashCode() : -1;
                drawableTintDrawable = drawableTintDrawable2;
            } else {
                iHashCode = -1;
                drawableTintDrawable = null;
            }
        }
        IconSupplier iconSupplier = new IconSupplier();
        iconSupplier.drawableF = drawableTintDrawable;
        iconSupplier.originHash = iHashCode;
        VarHandle.storeStoreFence();
        if (drawableTintDrawable != null && !Objects.equals(state.iconSupplier, iconSupplier)) {
            state.iconSupplier = iconSupplier;
        }
        CharSequence label = this.mTile.getLabel();
        state.label = label;
        state.functionName.setMainText(label);
        if (!state.toggleable) {
            state.toggleable = ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).isCustomTileCnTips(state.spec);
        }
        CharSequence subtitle = this.mTile.getSubtitle();
        if (subtitle == null || subtitle.length() <= 0) {
            state.secondaryLabel = null;
        } else {
            state.secondaryLabel = subtitle;
        }
        if (this.mTile.getContentDescription() != null) {
            state.contentDescription = this.mTile.getContentDescription();
        } else {
            state.contentDescription = state.label;
        }
        if (this.mTile.getStateDescription() != null) {
            state.stateDescription = this.mTile.getStateDescription();
        } else {
            state.stateDescription = null;
        }
        if (!(state instanceof QSTile.BooleanState)) {
            state.expandedAccessibilityClassName = Button.class.getName();
            return;
        }
        state.expandedAccessibilityClassName = Switch.class.getName();
        ((QSTile.BooleanState) state).value = state.state == 2;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return (this.mInitialDefaultIconFetched.get() && this.mDefaultIcon == null) ? false : true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        TileServiceManager tileServiceManager = this.mServiceManager;
        if (tileServiceManager == null || !tileServiceManager.mStateManager.isToggleableTile()) {
            QSTile.State state = new QSTile.State();
            state.toggleable = ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).isCustomTileCnTips(getTileSpec());
            state.state = 1;
            return state;
        }
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.toggleable = true;
        booleanState.state = 1;
        return booleanState;
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public final void onDialogHidden() {
        this.mIsShowingDialog = false;
        try {
            this.mWindowManager.removeWindowToken(this.mToken, this.mDisplayTracker.getDefaultDisplayId());
        } catch (RemoteException unused) {
        }
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public final void onDialogShown() {
        this.mIsShowingDialog = true;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final LogMaker populate(LogMaker logMaker) {
        return super.populate(logMaker).setComponentName(this.mComponent);
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public final void startActivityAndCollapse(PendingIntent pendingIntent) {
        if (!pendingIntent.isActivity()) {
            Log.i(this.TAG, "Intent not for activity.");
            return;
        }
        boolean z = this.mIsTokenGranted;
        String str = this.TAG;
        if (!z) {
            Log.i(str, "Launching activity before click");
        } else {
            Log.i(str, "The activity is starting");
            getTileEx().postStartActivityDismissingKeyguard(this.mExpandableClicked, pendingIntent, this.mExpandableClicked != null && this.mActivityIntentHelper.wouldPendingShowOverLockscreen(this.mUser, pendingIntent));
        }
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public final void startUnlockAndRun() {
        CustomTile$$ExternalSyntheticLambda0 customTile$$ExternalSyntheticLambda0 = new CustomTile$$ExternalSyntheticLambda0(1);
        customTile$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mActivityStarter.postQSRunnableDismissingKeyguard(customTile$$ExternalSyntheticLambda0);
    }

    public final void updateDefaultTileAndIcon() {
        Icon icon;
        Icon icon2;
        try {
            PackageManager packageManager = this.mUserContext.getPackageManager();
            BaseBinderCacheManager baseBinderCacheManager = (BaseBinderCacheManager) DependencyEx.sDependency.getDependency(BaseBinderCacheManager.class);
            ServiceInfo serviceInfoWithCache = baseBinderCacheManager != null ? baseBinderCacheManager.getServiceInfoWithCache(this.mComponent, 786432) : null;
            if (serviceInfoWithCache == null) {
                serviceInfoWithCache = packageManager.getServiceInfo(this.mComponent, 786432);
            }
            int i = serviceInfoWithCache.icon;
            if (i == 0) {
                i = serviceInfoWithCache.applicationInfo.icon;
            }
            int resId = 0;
            boolean z = this.mTile.getIcon() == null || (icon = this.mTile.getIcon()) == (icon2 = this.mDefaultIcon) || (icon != null && icon2 != null && icon.getType() == 2 && icon2.getType() == 2 && icon.getResId() == icon2.getResId() && Objects.equals(icon.getResPackage(), icon2.getResPackage()));
            Icon icon3 = this.mDefaultIcon;
            if (icon3 == null || icon3.getResId() != i) {
                if (LogUtil.getNormalDebug()) {
                    String str = this.TAG;
                    StringBuilder sb = new StringBuilder("updateDefaultTileAndIcon: icon = ");
                    sb.append(i);
                    sb.append(", lastIcon = ");
                    Icon icon4 = this.mDefaultIcon;
                    if (icon4 != null) {
                        resId = icon4.getResId();
                    }
                    sb.append(resId);
                    LogUtil.d(LogUtil.TAG_QS, str, sb.toString());
                }
                if (this.mDefaultIcon != null) {
                    IconDrawableUtil.removeInvalidatePackages(this.mComponent.getPackageName());
                }
                Icon iconCreateWithResource = i != 0 ? Icon.createWithResource(this.mComponent.getPackageName(), i) : null;
                this.mDefaultIcon = iconCreateWithResource;
                IconDrawableUtil.cleanPkgResource(iconCreateWithResource);
            }
            if (z) {
                this.mTile.setIcon(this.mDefaultIcon);
            }
            Locale locale = (this.mUserContext.getResources() == null || this.mUserContext.getResources().getConfiguration() == null) ? null : this.mUserContext.getResources().getConfiguration().locale;
            if (this.mDefaultLabel == null || (locale != null && this.mCurrentLocale != locale)) {
                this.mDefaultLabel = serviceInfoWithCache.loadLabel(packageManager);
                this.mCurrentLocale = locale;
                LogUtil.i(LogUtil.TAG_QS, this.TAG, "update default label, currentLocale: " + locale + " defaultLabel=" + ((Object) this.mDefaultLabel) + " customLabel=" + ((Object) this.mTile.getCustomLabel()));
                this.mTile.setLabel(null);
                this.mTile.setSubtitle(null);
                this.mTile.setStateDescription(null);
                this.mTile.setContentDescription(null);
                LogUtil.i(LogUtil.TAG_QS, this.TAG, "updateLabelWhenLocaleChanged: clear customLabel");
            }
            this.mTile.setDefaultLabel(this.mDefaultLabel);
        } catch (PackageManager.NameNotFoundException unused) {
            LogUtil.i(LogUtil.TAG_QS, this.TAG, "updateDefaultTileAndIcon NOT found " + this.mComponent);
            this.mDefaultIcon = null;
            this.mDefaultLabel = null;
        }
    }

    @Override // com.android.systemui.qs.external.CustomTileInterface
    public final void updateTileState(Tile tile, int i) {
        CustomTile$$ExternalSyntheticLambda1 customTile$$ExternalSyntheticLambda1 = new CustomTile$$ExternalSyntheticLambda1();
        customTile$$ExternalSyntheticLambda1.f$0 = this;
        customTile$$ExternalSyntheticLambda1.f$1 = tile;
        VarHandle.storeStoreFence();
        this.mHandler.post(customTile$$ExternalSyntheticLambda1);
    }
}
