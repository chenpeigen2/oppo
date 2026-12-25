package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.data.quickaffordance.utils.AffordanceUtils;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusWeChatPayQuickAffordanceConfig extends OplusLinkAffordanceConfig {
    public static final Companion Companion = new Companion();
    private static final String EXTRA_ID = "launch_type_offline_wallet";
    private static final String EXTRA_LAUNCH_TYPE = "LauncherUI.Shortcut.LaunchType";
    private static final String PKG_WECHAT = "com.tencent.mm";
    private static final String QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_PAY = "com.tencent.mm.ui.LauncherUI";
    private static final String TAG = "OplusWeChatPayQuickAffordanceConfig";
    private static final String WECHAT_PAYCODE_ACTION = "com.tencent.mm.ui.ShortCutDispatchAction";
    private static final String WECHAT_PAYCODE_SHORTCUT_ID = "launch_type_offline_wallet";
    private final Lazy activityStarter;
    private final ActivityStarter.Callback launchCallback;
    private final Flow lockScreenState;
    private final Lazy oplusKeyguardBottomAreaControllerLazy;
    private final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    private final UserManager userManager;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusWeChatPayQuickAffordanceConfig(Context context, Lazy lazy, Lazy lazy2, UserTracker userTracker, StatusBarKeyguardViewManager statusBarKeyguardViewManager, UserManager userManager) {
        super(context);
        this.activityStarter = lazy;
        this.oplusKeyguardBottomAreaControllerLazy = lazy2;
        this.userTracker = userTracker;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.userManager = userManager;
        this.lockScreenState = FlowKt.combine(childrenModeFlow(), ((OplusKeyguardBottomAreaController) lazy2.get()).updateQuickAffordanceFlow(), new OplusWeChatPayQuickAffordanceConfig$lockScreenState$1(this, null));
        OplusWeChatPayQuickAffordanceConfig$launchCallback$1 oplusWeChatPayQuickAffordanceConfig$launchCallback$1 = new OplusWeChatPayQuickAffordanceConfig$launchCallback$1();
        oplusWeChatPayQuickAffordanceConfig$launchCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.launchCallback = oplusWeChatPayQuickAffordanceConfig$launchCallback$1;
    }

    private final Intent getComponentIntent() {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putString(EXTRA_LAUNCH_TYPE, "launch_type_offline_wallet");
        intent.setAction(WECHAT_PAYCODE_ACTION);
        intent.putExtras(bundle);
        return intent;
    }

    private final Intent getShortcutIntent() {
        Object objM10817constructorimpl;
        List<ShortcutInfo> shortcuts;
        ShortcutInfo shortcutInfo;
        Intent intent;
        try {
            LauncherApps launcherApps = getLauncherApps();
            if (launcherApps != null) {
                LauncherApps.ShortcutQuery shortcutQuery = new LauncherApps.ShortcutQuery();
                shortcutQuery.setQueryFlags(524289);
                shortcutQuery.setPackage(PKG_WECHAT);
                shortcutQuery.setShortcutIds(CollectionsKt__CollectionsJVMKt.listOf("launch_type_offline_wallet"));
                shortcuts = launcherApps.getShortcuts(shortcutQuery, Process.myUserHandle());
            } else {
                shortcuts = null;
            }
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (shortcuts != null && shortcuts.size() > 0 && (shortcutInfo = shortcuts.get(0)) != null && (intent = shortcutInfo.getIntent()) != null) {
            return intent;
        }
        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("getShortcutIntent Exception :", thM10818exceptionOrNullimpl), null, null, 12);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusWeChatPayQuickAffordanceConfig-->getShortcutIntent id=launch_type_offline_wallet does not exist");
        }
        return null;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getClassName() {
        return QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_PAY;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public ComponentName getComponentName() {
        return new ComponentName(PKG_WECHAT, QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_PAY);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public Intent getHandleStartIntent() {
        Intent shortcutIntent = getShortcutIntent();
        return shortcutIntent == null ? getComponentIntent() : shortcutIntent;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public Drawable getIcon() {
        return FpQLHelper.Companion.getInstance(getContext()).getUxIconDrawable(getPackageName(), R.drawable.affordance_wechat_pay_new, false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return "wechat_pay";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getPackageName() {
        return PKG_WECHAT;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return R.drawable.affordance_wechat_pay_new;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Object getPickerScreenState(Continuation continuation) {
        if (isAvailable()) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isExpRegion()) {
                return new KeyguardQuickAffordanceConfig.PickerScreenState.Default(null);
            }
        }
        return KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ View getPreview(Context context) {
        return super.getPreview(context);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig
    public String getTitle() {
        Context context = getContext();
        if (context != null) {
            return context.getString(R.string.affordance_wechat_payment);
        }
        return null;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        Intent handleStartIntent = getHandleStartIntent();
        if (this.userManager.isUserUnlocked(this.userTracker.getUserId())) {
            AffordanceUtils.INSTANCE.setNeedMultiAppChooser(isNeedMultiAppChooser());
            ((ActivityStarter) this.activityStarter.get()).startActivity(handleStartIntent, false, this.launchCallback);
        } else {
            AffordanceUtils.startActivityUnlocked(getContext(), (ActivityStarter) this.activityStarter.get(), handleStartIntent, this.userTracker.getUserId());
        }
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusLinkAffordanceConfig, com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        String string;
        Context context = getContext();
        return (context == null || (string = context.getString(R.string.affordance_wechat_payment)) == null) ? "" : string;
    }
}
