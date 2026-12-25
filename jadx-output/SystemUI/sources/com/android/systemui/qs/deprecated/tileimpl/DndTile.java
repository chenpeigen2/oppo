package com.android.systemui.qs.deprecated.tileimpl;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.service.notification.ZenModeConfig;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.Prefs;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.UserSettingObserver;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.qs.tiles.dialog.QSEnableDndDialogMetricsLogger;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DndTile extends QSTileImpl {
    public static final Intent ZEN_SETTINGS = new Intent("android.settings.ZEN_MODE_SETTINGS");
    public final ZenModeController mController;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public boolean mListening;
    public final AnonymousClass2 mPrefListener;
    public final QSEnableDndDialogMetricsLogger mQSDndDurationDialogLogger;
    public final AnonymousClass1 mSettingZenDuration;
    public final SharedPreferences mSharedPreferences;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.deprecated.tileimpl.DndTile$2, reason: invalid class name */
    public final class AnonymousClass2 implements SharedPreferences.OnSharedPreferenceChangeListener {
        public /* synthetic */ DndTile this$0;

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if ("DndTileCombinedIcon".equals(str) || "DndTileVisible".equals(str)) {
                this.this$0.refreshState(null);
            }
        }
    }

    static {
        new Intent("android.settings.ZEN_MODE_PRIORITY_SETTINGS");
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.qs.deprecated.tileimpl.DndTile$1] */
    public DndTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, ZenModeController zenModeController, SharedPreferences sharedPreferences, SecureSettings secureSettings, DialogTransitionAnimator dialogTransitionAnimator) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPrefListener = anonymousClass2;
        this.mController = zenModeController;
        this.mSharedPreferences = sharedPreferences;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mSettingZenDuration = new UserSettingObserver(secureSettings, this.mUiHandler, getHost().getUserContext().getUserId()) { // from class: com.android.systemui.qs.deprecated.tileimpl.DndTile.1
            @Override // com.android.systemui.qs.UserSettingObserver
            public final void handleValueChanged(int i, boolean z) {
                DndTile.this.refreshState(null);
            }
        };
        this.mQSDndDurationDialogLogger = new QSEnableDndDialogMetricsLogger(this.mContext);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return ZEN_SETTINGS;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 118;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_dnd_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        boolean z = ((QSTile.BooleanState) this.mState).value;
        ZenModeController zenModeController = this.mController;
        if (z) {
            ((ZenModeControllerImpl) zenModeController).setZen(this.TAG, null, 0);
            return;
        }
        int value = getValue();
        if (value == -1) {
            DndTile$$ExternalSyntheticLambda0 dndTile$$ExternalSyntheticLambda0 = new DndTile$$ExternalSyntheticLambda0();
            dndTile$$ExternalSyntheticLambda0.f$0 = this;
            dndTile$$ExternalSyntheticLambda0.f$1 = expandable;
            VarHandle.storeStoreFence();
            this.mUiHandler.post(dndTile$$ExternalSyntheticLambda0);
            return;
        }
        if (value == 0) {
            ((ZenModeControllerImpl) zenModeController).setZen(this.TAG, null, 1);
        } else {
            ZenModeControllerImpl zenModeControllerImpl = (ZenModeControllerImpl) zenModeController;
            zenModeControllerImpl.setZen(this.TAG, ZenModeConfig.toTimeCondition(this.mContext, value, this.mHost.getUserId(), true).id, 1);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleDestroy() {
        super.handleDestroy();
        setListening(false);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleSecondaryClick(Expandable expandable) {
        handleLongClick(expandable);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        Context context = this.mContext;
        AnonymousClass2 anonymousClass2 = this.mPrefListener;
        if (z) {
            Prefs.get(context).registerOnSharedPreferenceChangeListener(anonymousClass2);
        } else {
            Prefs.get(context).unregisterOnSharedPreferenceChangeListener(anonymousClass2);
        }
        setListening(true);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        ZenModeController zenModeController = this.mController;
        if (zenModeController == null) {
            return;
        }
        int iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : zenModeController.getZen();
        boolean z = iIntValue != 0;
        booleanState.dualTarget = true;
        booleanState.value = z;
        booleanState.state = z ? 2 : 1;
        booleanState.icon = QSTileImpl.maybeLoadResourceIcon(z ? R.drawable.qs_dnd_icon_on : R.drawable.qs_dnd_icon_off, this.mContext);
        booleanState.label = getTileLabel();
        booleanState.secondaryLabel = "";
        checkIfRestrictionEnforcedByAdminOnly("no_adjust_volume", booleanState);
        if (iIntValue != 1) {
            Context context = this.mContext;
            if (iIntValue == 2) {
                booleanState.contentDescription = context.getString(R.string.accessibility_quick_settings_dnd) + ", " + this.mContext.getString(R.string.accessibility_quick_settings_dnd_none_on) + ", " + ((Object) booleanState.secondaryLabel);
            } else if (iIntValue != 3) {
                booleanState.contentDescription = context.getString(R.string.accessibility_quick_settings_dnd);
            } else {
                booleanState.contentDescription = context.getString(R.string.accessibility_quick_settings_dnd) + ", " + this.mContext.getString(R.string.accessibility_quick_settings_dnd_alarms_on) + ", " + ((Object) booleanState.secondaryLabel);
            }
        } else {
            booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_dnd) + ", " + ((Object) booleanState.secondaryLabel);
        }
        booleanState.dualLabelContentDescription = this.mContext.getResources().getString(R.string.accessibility_quick_settings_open_settings, getTileLabel());
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
        booleanState.forceExpandIcon = getValue() == -1;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUserSwitch(int i) {
        super.handleUserSwitch(i);
        setUserId(i);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return this.mSharedPreferences.getBoolean("DndTileVisible", true);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.BooleanState newTileState() {
        return new QSTile.BooleanState();
    }
}
